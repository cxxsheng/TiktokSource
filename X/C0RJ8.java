package X;

import Y.ACListenerS49S0100000_12;
import android.app.Activity;
import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.extra.UploadContentNextEvent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.cut.CutOptimizedCompressVideoHelper;
import com.ss.android.ugc.aweme.shortvideo.model.CommentUtils;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS1S1102200_16;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* renamed from: X.0RJ8, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RJ8 implements C0QLQ {
    public final Activity a;
    public final long b;
    public final long c;
    public ShortVideoContext d;
    public Job e;
    public CutOptimizedCompressVideoHelper f;
    public InterfaceC679930Qey g;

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
        ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("key_choose_media_data");
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = new ArrayList();
        }
        this.d = (ShortVideoContext) data.getParcelableExtra("key_short_video_context");
        int size = parcelableArrayListExtra.size();
        int duration = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            long duration2 = (int) ((MediaModel) parcelableArrayListExtra.get(i5)).getDuration();
            long j = this.b;
            if (duration2 <= j) {
                Activity activity = this.a;
                UIUtils.displayToast(activity, activity.getString(R.string.__res_0x7f11b560, Long.valueOf(j / 1000)));
                C678300QcL.LIZ(1);
                return;
            } else {
                duration += (int) ((MediaModel) parcelableArrayListExtra.get(i5)).getDuration();
                if (((MediaModel) parcelableArrayListExtra.get(i5)).getType() == 4) {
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
        eventMapBuilderNewBuilder.appendParam("mix_type", C677710QbO.LIZ(i4, parcelableArrayListExtra.size() - i4, 0));
        ShortVideoContext shortVideoContext = this.d;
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
            String userId = null;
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
            if (parcelableArrayListExtra.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it = parcelableArrayListExtra.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if (((MediaModel) it.next()).isLivePhotoType() && (i2 = i2 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
            eventMapBuilderNewBuilder.appendParam("selected_live_num", i2);
            if (parcelableArrayListExtra.isEmpty()) {
                i3 = 0;
            } else {
                Iterator it2 = parcelableArrayListExtra.iterator();
                i3 = 0;
                while (it2.hasNext()) {
                    if (((MediaModel) it2.next()).isLivePhotoType() && (i3 = i3 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
            eventMapBuilderNewBuilder.appendParam("live_cnt", i3);
            eventMapBuilderNewBuilder.appendParam("album_tab_name", C0QQO.LIZJ);
        }
        ShortVideoContext shortVideoContext2 = this.d;
        if (parcelableArrayListExtra.size() > 1) {
            str = "multiple_content";
        } else {
            str = "single_content";
        }
        int size2 = parcelableArrayListExtra.size() - i4;
        if (parcelableArrayListExtra.size() > 1) {
            i = 1;
        } else {
            i = 0;
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        new UploadContentNextEvent(shortVideoContext2, UGCMonitor.TYPE_VIDEO, str, size2, i4, i, eventMapBuilderNewBuilder, null, null, 384).LIZ();
        if (!this.a.isFinishing()) {
            InterfaceC679930Qey interfaceC679930Qey = this.g;
            if (interfaceC679930Qey != null) {
                interfaceC679930Qey.show();
            } else {
                Activity activity3 = this.a;
                CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                creativeStyleProgressBuilder.LIZ.LIZJ = this.a.getString(R.string.__res_0x7f112123);
                creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
                creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS49S0100000_12(this, 12);
                InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activity3, 1520, creativeStyleProgressBuilder);
                interfaceC679930QeyLIZ.show();
                this.g = interfaceC679930QeyLIZ;
            }
        }
        C683010Qjw.LJFF(parcelableArrayListExtra, AFLambdaS314S0000000_16.get$arr$(69), new ALambdaS896S0100000_12(this, 116));
    }

    public C0RJ8(Activity activity, long j, long j2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = j;
        this.c = j2;
    }

    public static void LJ(C0RJ8 c0rj8, int i, long j, long j2, C1ANJ c1anj) {
        c0rj8.getClass();
        CreativeMonitorExperiment.LJII("av_ve_import_compile", new ALambdaS1S1102200_16(i, j, j2, c1anj, 0, "", 0));
    }
}
