package X;

import android.widget.TextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.EditNextBtnConfig;
import com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy;
import com.ss.android.ugc.aweme.familiar.QuickPublishBtnConfig;
import com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TQZ, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TQZ {
    public static final boolean LIZ(VideoPublishEditModel editModel) {
        int i;
        EditNextBtnConfig nextBtnConfig;
        Integer visibility;
        QuickPublishBtnConfig quickPublishBtnConfig;
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        if (!editModel.getEditContextModel().isVideoComposerCreation()) {
            return false;
        }
        EditUiConfigSessionReference editUiConfigSessionReference = editModel.editUiConfig;
        Integer visibility2 = null;
        if (editUiConfigSessionReference != null && (quickPublishBtnConfig = editUiConfigSessionReference.getQuickPublishBtnConfig()) != null) {
            visibility2 = quickPublishBtnConfig.getVisibility();
        }
        if (visibility2 != null && visibility2.intValue() == 8) {
            i = 1;
        } else {
            i = 2;
        }
        EditUiConfigSessionReference editUiConfigSessionReference2 = editModel.editUiConfig;
        if (editUiConfigSessionReference2 != null && (nextBtnConfig = editUiConfigSessionReference2.getNextBtnConfig()) != null && (visibility = nextBtnConfig.getVisibility()) != null && visibility.intValue() == 8) {
            i--;
        }
        if (i != 1) {
            return false;
        }
        return true;
    }

    public static final void LIZLLL(DmtTextView dmtTextView, VideoPublishEditModel editModel) {
        EditNextBtnConfig nextBtnConfig;
        String text;
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        EditUiConfigSessionReference editUiConfigSessionReference = editModel.editUiConfig;
        DmtTextView dmtTextView2 = null;
        if (editUiConfigSessionReference != null && (nextBtnConfig = editUiConfigSessionReference.getNextBtnConfig()) != null && (text = nextBtnConfig.getText()) != null && (dmtTextView instanceof TextView) && dmtTextView != null) {
            dmtTextView.setText(text);
        }
        if (editModel.isOriginTextMode()) {
            boolean z = dmtTextView instanceof TextView;
            if (z) {
                if (dmtTextView != null) {
                    dmtTextView.setText(C534990Krm.LIZ(R.string.__res_0x7f1171b4));
                }
                if (z) {
                    if (dmtTextView != null) {
                        dmtTextView.setContentDescription(C534990Krm.LIZ(R.string.__res_0x7f1171b4));
                    }
                    if (z) {
                        dmtTextView2 = dmtTextView;
                    }
                }
            }
            if (dmtTextView2 != null) {
                dmtTextView2.setText("发作品");
            }
            if (z && dmtTextView != null) {
                dmtTextView.setContentDescription("发作品");
            }
        }
        if (dmtTextView != null) {
            C1473905j4.LIZIZ(dmtTextView);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZIZ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r3, int r4, com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy r5) {
        /*
            java.lang.String r0 = "editModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "familiarToolsService"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = X.C0TQX.LIZIZ(r3)
            r2 = 1
            if (r0 == 0) goto L12
            return r2
        L12:
            boolean r0 = LIZ(r3)
            if (r0 != 0) goto L30
            X.0RXo r0 = X.C701690RXo.LJ()
            com.ss.android.ugc.aweme.shortvideo.AVNationalTask r0 = r0.LIZLLL
            if (r0 != 0) goto L30
            X.0RXo r0 = X.C701690RXo.LJ()
            com.ss.android.ugc.aweme.shortvideo.AVMusic r0 = r0.LIZ
            if (r0 == 0) goto L49
            com.ss.android.ugc.aweme.shortvideo.AVChallenge r0 = r0.challenge
            if (r0 == 0) goto L49
            boolean r0 = r0.isCommerce
            if (r0 != r2) goto L49
        L30:
            boolean r0 = r3.isAvatarStory()
            if (r0 != 0) goto L47
            boolean r0 = r3.isBackgroundStory()
            if (r0 != 0) goto L47
            r1 = 0
        L3d:
            boolean r0 = r3.isBirthdayBlessMv()
            if (r0 != 0) goto L46
            if (r1 != 0) goto L46
            r2 = 0
        L46:
            return r2
        L47:
            r1 = 1
            goto L3d
        L49:
            com.ss.android.ugc.aweme.shortvideo.AVChallenge r0 = X.C701580RXd.LIZ
            if (r0 == 0) goto L52
            boolean r0 = r0.isCommerce
            if (r0 != r2) goto L52
            goto L30
        L52:
            java.util.List r1 = r3.getChallenges()
            if (r1 == 0) goto L65
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L8c
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L8c
        L65:
            com.ss.android.ugc.aweme.challenge.ChallengeCenter r0 = r3.getChallengeCenter()
            if (r0 == 0) goto La1
            java.util.ArrayList r1 = r0.getNonRedundantChallenges()
            if (r1 == 0) goto La1
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto La1
            java.util.Iterator r1 = r1.iterator()
        L7b:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto La1
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.shortvideo.AVChallenge r0 = (com.ss.android.ugc.aweme.shortvideo.AVChallenge) r0
            boolean r0 = r0.isCommerce
            if (r0 == 0) goto L7b
            goto L30
        L8c:
            java.util.Iterator r1 = r1.iterator()
        L90:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L65
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.shortvideo.AVChallenge r0 = (com.ss.android.ugc.aweme.shortvideo.AVChallenge) r0
            boolean r0 = r0.isCommerce
            if (r0 == 0) goto L90
            goto L30
        La1:
            com.ss.android.ugc.aweme.comment.model.CommentVideoModel r0 = r3.commentVideoModel
            if (r0 == 0) goto Lad
            int r1 = r0.getType()
            r0 = 5
            if (r1 != r0) goto Lad
            goto L30
        Lad:
            boolean r0 = X.C0TQX.LIZJ(r3, r5)
            if (r0 != 0) goto L30
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r3.getEditContextModel()
            if (r0 == 0) goto L30
            int r0 = r0.getEditPageBottomButtonStyle()
            if (r0 != r2) goto L30
            boolean r0 = r3.isSocialExpressStory()
            if (r0 != 0) goto L30
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TQZ.LIZIZ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel, int, com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy):boolean");
    }

    public static final boolean LIZJ(VideoPublishEditModel editModel, int i, IFamiliarToolsServiceProxy familiarToolsService) {
        EditUiConfigSessionReference editUiConfigSessionReference;
        EditContextModel editContextModel;
        EditNextBtnConfig nextBtnConfig;
        Integer visibility;
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(familiarToolsService, "familiarToolsService");
        if (C0TQX.LIZIZ(editModel) || (((editUiConfigSessionReference = editModel.editUiConfig) != null && (nextBtnConfig = editUiConfigSessionReference.getNextBtnConfig()) != null && (visibility = nextBtnConfig.getVisibility()) != null && visibility.intValue() == 8) || ((editContextModel = editModel.getEditContextModel()) != null && editContextModel.getEditPageBottomButtonStyle() == 1 && !editModel.isSocialExpressStory()))) {
            return true;
        }
        String shootWay = editModel.getEditReportModel().getShootWay();
        if (!Intrinsics.areEqual(shootWay, "fast_shoot_label") && !Intrinsics.areEqual(shootWay, "fast_folder_finish") && !Intrinsics.areEqual(shootWay, "fast_shoot_publish") && !Intrinsics.areEqual(shootWay, "fast_shoot_start") && !Intrinsics.areEqual(shootWay, "fast_shoot_more") && !Intrinsics.areEqual(shootWay, "fast_shoot_again") && !Intrinsics.areEqual(shootWay, "fast_record_day") && (!Intrinsics.areEqual(shootWay, "diary_shoot") || C2268221DjV.LIZ().LIZLLL().LIZ())) {
            if (Intrinsics.areEqual(editModel.getEditReportModel().getShootWay(), "mask_story") && !editModel.fromDraft()) {
                return true;
            }
            if (!editModel.isSocialExpressStory() || C0TQX.LIZJ(editModel, familiarToolsService)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
