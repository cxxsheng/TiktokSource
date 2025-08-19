package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.model.AVTextExtraStructHelper;
import com.ss.ugc.aweme.creative.PublishModel;
import com.tt.appbrandimpl.PublishExtra;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Tdd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755540Tdd {
    public final PublishModel LIZ;
    public final StringBuilder LIZIZ;
    public final ArrayList<TextExtraStruct> LIZJ;

    public final PublishModel LIZ() {
        String string = this.LIZIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (string.length() > 0) {
            this.LIZ.setText(this.LIZIZ.toString());
        }
        if (!this.LIZJ.isEmpty()) {
            this.LIZ.setTextExtra(this.LIZJ);
        }
        return this.LIZ;
    }

    public final void LJFF(List list) {
        C755550Tde.LIZIZ(this.LIZIZ, list, this.LIZJ);
    }

    public C755540Tdd(PublishModel publishModel) {
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        this.LIZ = publishModel;
        this.LIZIZ = new StringBuilder();
        this.LIZJ = new ArrayList<>();
    }

    public final void LIZLLL(CommentVideoModel commentVideoModel) {
        PublishModel publishModel = this.LIZ;
        StringBuilder titleBuilder = this.LIZIZ;
        ArrayList<TextExtraStruct> structList = this.LIZJ;
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        Intrinsics.checkNotNullParameter(titleBuilder, "titleBuilder");
        Intrinsics.checkNotNullParameter(structList, "structList");
        if (commentVideoModel != null && !TextUtils.isEmpty(commentVideoModel.getUserName())) {
            if (commentVideoModel.isCommentType()) {
                String string = C765500Tth.LIZIZ().getString(R.string.__res_0x7f111690, commentVideoModel.getUserName());
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = C765500Tth.LIZIZ().getString(R.string.__res_0x7f11168f, string);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                titleBuilder.append(string2);
                titleBuilder.append(" ");
                int iIndexOf = titleBuilder.indexOf(string);
                structList.add(AVTextExtraStructHelper.LIZJ(iIndexOf, string.length() + iIndexOf, commentVideoModel));
            } else if (commentVideoModel.getReplyAwemeVersion() != 2) {
                String string3 = C765500Tth.LIZIZ().getString(R.string.__res_0x7f11b75f, commentVideoModel.getUserName());
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = C765500Tth.LIZIZ().getString(R.string.__res_0x7f11b75e, string3);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                titleBuilder.append(string4);
                titleBuilder.append(" ");
                int iIndexOf2 = titleBuilder.indexOf(string3);
                structList.add(AVTextExtraStructHelper.LIZJ(iIndexOf2, string3.length() + iIndexOf2, commentVideoModel));
            }
            publishModel.setFixChain(titleBuilder.toString());
            publishModel.setDisableDeleteTitleChain(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ugc.aweme.creative.PublishModel LIZIZ(com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r20) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C755540Tdd.LIZIZ(com.ss.android.ugc.aweme.shortvideo.ShortVideoContext):com.ss.ugc.aweme.creative.PublishModel");
    }

    public final void LJ(MicroAppModel microAppModel) {
        PublishExtra publishExtra;
        Integer numValueOf;
        StringBuilder titleBuilder = this.LIZIZ;
        ArrayList<TextExtraStruct> structList = this.LIZJ;
        Intrinsics.checkNotNullParameter(titleBuilder, "titleBuilder");
        Intrinsics.checkNotNullParameter(structList, "structList");
        if (microAppModel != null && (!TextUtils.isEmpty(microAppModel.getExtra())) && (publishExtra = (PublishExtra) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), microAppModel.getExtra(), PublishExtra.class)) != null) {
            List<String> hashTagList = publishExtra.getHashTagList();
            if (hashTagList != null && (!hashTagList.isEmpty())) {
                for (String str : hashTagList) {
                    titleBuilder.append("#");
                    titleBuilder.append(str);
                    titleBuilder.append(" ");
                }
            }
            String videoTitle = publishExtra.getVideoTitle();
            if (videoTitle != null) {
                ArrayList arrayList = new ArrayList();
                List<TaskMentionedUser> userList = publishExtra.getUserList();
                if (userList != null && (!userList.isEmpty())) {
                    for (TaskMentionedUser taskMentionedUser : userList) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('@');
                        sb.append(taskMentionedUser.getNickname());
                        arrayList.add(StringBuilderCache.release(sb));
                    }
                    Object[] array = arrayList.toArray();
                    Object[] objArrCopyOf = Arrays.copyOf(array, array.length);
                    String str2 = String.format(videoTitle, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    for (TaskMentionedUser taskMentionedUser2 : userList) {
                        String nickname = taskMentionedUser2.getNickname();
                        if (nickname == null) {
                            nickname = "";
                        }
                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str2, nickname, 0, false, 6, (Object) null) - 1;
                        if (iIndexOf$default >= 0) {
                            int length = iIndexOf$default + titleBuilder.length();
                            int i = length + 1;
                            String nickname2 = taskMentionedUser2.getNickname();
                            if (nickname2 != null) {
                                numValueOf = Integer.valueOf(nickname2.length());
                            } else {
                                numValueOf = null;
                            }
                            int iLJI = i + C0G0D.LJI(numValueOf);
                            String userId = taskMentionedUser2.getUserId();
                            if (userId == null) {
                                userId = "";
                            }
                            structList.add(AVTextExtraStructHelper.LIZ(length, iLJI, userId, taskMentionedUser2.getSecUid()));
                        }
                    }
                }
                try {
                    Object[] array2 = arrayList.toArray();
                    Object[] objArrCopyOf2 = Arrays.copyOf(array2, array2.length);
                    String str3 = String.format(videoTitle, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    titleBuilder.append(str3);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.int83", "amicappcha6", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    public final void LIZJ(String str, List list) {
        C755550Tde.LIZ(str, this.LIZIZ, list);
    }
}
