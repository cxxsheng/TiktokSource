package X;

import android.app.Activity;
import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.MvChoosePhotoActivity;
import com.ss.android.ugc.aweme.album.extra.UploadContentNextEvent;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.album.utils.MediaModelObjectPool;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.CommentUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RJ5, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RJ5 implements C0QLQ {
    public final Activity a;
    public final long b;
    public final long c;
    public List<? extends MediaModel> d;
    public ShortVideoContext e;
    public InterfaceC679930Qey f;

    @Override // X.C0QLQ
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.C0QLQ
    public final void quit() {
    }

    @Override // X.C0QLQ
    public final void LIZ(Intent data) {
        String str;
        int i;
        String str2;
        String str3;
        String commentId;
        Object objValueOf;
        Object objValueOf2;
        String relationToReply;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(data, "data");
        List<? extends MediaModel> parcelableArrayListExtra = data.getParcelableArrayListExtra("key_choose_media_data");
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = CollectionsKt__CollectionsKt.emptyList();
        }
        this.d = parcelableArrayListExtra;
        this.e = (ShortVideoContext) data.getParcelableExtra("key_short_video_context");
        final List<? extends MediaModel> list = this.d;
        String userId = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedMediaData");
            list = null;
        }
        int size = list.size();
        int duration = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            long duration2 = (int) list.get(i5).getDuration();
            long j = this.b;
            if (duration2 <= j) {
                Activity activity = this.a;
                UIUtils.displayToast(activity, activity.getString(R.string.__res_0x7f11b560, Long.valueOf(j / 1000)));
                C678300QcL.LIZ(1);
                return;
            } else {
                duration += (int) list.get(i5).getDuration();
                if (list.get(i5).getType() == 4) {
                    i4++;
                }
            }
        }
        long j2 = duration;
        long j3 = this.b;
        if (j2 <= j3) {
            Activity activity2 = this.a;
            UIUtils.displayToast(activity2, activity2.getString(R.string.__res_0x7f11b560, Long.valueOf(j3 / 1000)));
            C678300QcL.LIZ(1);
            return;
        }
        long j4 = this.c;
        if (1 <= j4 && j4 < j2) {
            UIUtils.displayToast(this.a, R.string.__res_0x7f115eab);
            C678300QcL.LIZ(2);
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration_ms", duration);
        eventMapBuilderNewBuilder.appendParam("is_add_more", 1);
        eventMapBuilderNewBuilder.appendParam("mix_type", C677710QbO.LIZ(i4, list.size() - i4, 0));
        List<? extends MediaModel> list2 = this.d;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedMediaData");
            list2 = null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            MyMediaModel myMediaModelLIZLLL = MediaModelObjectPool.a.LIZLLL(((MediaModel) it.next()).getId());
            if (myMediaModelLIZLLL != null) {
                arrayList.add(myMediaModelLIZLLL);
            }
        }
        AvAlbumMobUtilsKt.LIZLLL(eventMapBuilderNewBuilder, arrayList);
        eventMapBuilderNewBuilder.appendParam("album_tab_name", C0QQO.LIZJ);
        ShortVideoContext shortVideoContext = this.e;
        if (shortVideoContext != null) {
            CommentVideoModel commentVideoModel = shortVideoContext.s;
            if (commentVideoModel != null && commentVideoModel.getType() == 0) {
                str2 = UGCMonitor.EVENT_COMMENT;
            } else {
                str2 = UGCMonitor.TYPE_VIDEO;
            }
            if (commentVideoModel != null && commentVideoModel.getDeleted()) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            if (!CommentUtils.LIZJ(shortVideoContext)) {
                commentId = "";
            } else if (commentVideoModel != null) {
                commentId = commentVideoModel.getCommentId();
            } else {
                commentId = null;
            }
            eventMapBuilderNewBuilder.appendParam("reply_comment_id", commentId);
            if (!CommentUtils.LIZJ(shortVideoContext)) {
                userId = "";
            } else if (commentVideoModel != null) {
                userId = commentVideoModel.getUserId();
            }
            eventMapBuilderNewBuilder.appendParam("reply_user_id", userId);
            eventMapBuilderNewBuilder = eventMapBuilderNewBuilder;
            if (!CommentUtils.LIZJ(shortVideoContext)) {
                objValueOf = "";
            } else {
                objValueOf = Integer.valueOf(shortVideoContext.s.getCommentRelationTag());
            }
            eventMapBuilderNewBuilder.appendParam("relation_tag", objValueOf);
            if (!CommentUtils.LIZJ(shortVideoContext)) {
                objValueOf2 = "";
            } else {
                objValueOf2 = Integer.valueOf(shortVideoContext.s.getCommentSelf());
            }
            eventMapBuilderNewBuilder.appendParam("is_author", objValueOf2);
            if (!CommentUtils.LIZJ(shortVideoContext)) {
                relationToReply = "";
            } else {
                relationToReply = shortVideoContext.s.getRelationToReply();
            }
            eventMapBuilderNewBuilder.appendParam("relation_tag_reply", relationToReply);
            if (!CommentUtils.LIZJ(shortVideoContext)) {
                str2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("reply_object", str2);
            if (!CommentUtils.LIZJ(shortVideoContext)) {
                str3 = "";
            }
            eventMapBuilderNewBuilder.appendParam("is_retain_sticker", str3);
            boolean z = list instanceof Collection;
            if (z && list.isEmpty()) {
                i2 = 0;
            } else {
                Iterator<T> it2 = list.iterator();
                i2 = 0;
                while (it2.hasNext()) {
                    if (((MediaModel) it2.next()).isLivePhotoType() && (i2 = i2 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
            eventMapBuilderNewBuilder.appendParam("selected_live_num", i2);
            if (z && list.isEmpty()) {
                i3 = 0;
            } else {
                Iterator<T> it3 = list.iterator();
                i3 = 0;
                while (it3.hasNext()) {
                    if (((MediaModel) it3.next()).isLivePhotoType() && (i3 = i3 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
            eventMapBuilderNewBuilder.appendParam("live_cnt", i3);
        }
        ShortVideoContext shortVideoContext2 = this.e;
        if (list.size() > 1) {
            str = "multiple_content";
        } else {
            str = "single_content";
        }
        int size2 = list.size() - i4;
        if (list.size() > 1) {
            i = 1;
        } else {
            i = 0;
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        new UploadContentNextEvent(shortVideoContext2, UGCMonitor.TYPE_VIDEO, str, size2, i4, i, eventMapBuilderNewBuilder, null, null, 384).LIZ();
        if (!this.a.isFinishing()) {
            Activity activity3 = this.a;
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f11854f);
            InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activity3, 1305, creativeStyleProgressBuilder);
            interfaceC679930QeyLIZ.show();
            this.f = interfaceC679930QeyLIZ;
        }
        C429380Glp c429380Glp = C429380Glp.LIZ;
        InterfaceC429390Glq interfaceC429390Glq = new InterfaceC429390Glq() { // from class: X.0RJ7
            @Override // X.InterfaceC429390Glq
            public final void LIZ() {
                InterfaceC679930Qey interfaceC679930Qey;
                C0RJ5 c0rj5 = this.LIZ;
                InterfaceC679930Qey interfaceC679930Qey2 = c0rj5.f;
                if (interfaceC679930Qey2 != null && interfaceC679930Qey2.isShowing() && (interfaceC679930Qey = c0rj5.f) != null) {
                    interfaceC679930Qey.dismiss();
                }
                C0RJ5 c0rj52 = this.LIZ;
                List<MediaModel> list3 = list;
                c0rj52.getClass();
                Intent intent = new Intent();
                intent.putParcelableArrayListExtra("key_choose_media_data", new ArrayList<>(list3));
                c0rj52.a.setResult(-1, intent);
                Activity activity4 = c0rj52.a;
                if (activity4 instanceof MvChoosePhotoActivity) {
                    ((MvChoosePhotoActivity) activity4).j4();
                } else {
                    activity4.finish();
                }
            }
        };
        c429380Glp.getClass();
        C429380Glp.LIZJ(list, interfaceC429390Glq, false);
    }

    public C0RJ5(Activity activity, long j, long j2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = j;
        this.c = j2;
    }
}
