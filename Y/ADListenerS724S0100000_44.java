package Y;

import X.C21474018u7;
import android.content.DialogInterface;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.ss.android.ad.lynx.api.ICallback;
import com.ss.android.excitingvideo.InsertScreenView;
import com.ss.android.excitingvideo.interstitial.CloseType;
import com.ss.android.excitingvideo.log.AdLog;
import com.ss.android.ugc.aweme.feed.cocreate.panel.CoCreatorPanel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.live.LiveDummyActivity;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.xigua.DownloadXiGuaHelper;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes40.dex */
public class ADListenerS724S0100000_44 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;

    public static final void onDismiss$3(ADListenerS724S0100000_44 aDListenerS724S0100000_44, DialogInterface dialogInterface) {
        ((LiveDummyActivity) aDListenerS724S0100000_44.l0).lambda$handleLiveSchema$0(dialogInterface);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
            case 2:
                onDismiss$2(this, dialogInterface);
                break;
            case 3:
                onDismiss$3(this, dialogInterface);
                break;
            case 4:
                onDismiss$4(this, dialogInterface);
                break;
            case 5:
                onDismiss$5(this, dialogInterface);
                break;
            case 6:
                onDismiss$6(this, dialogInterface);
                break;
            case 7:
                onDismiss$7(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$4(ADListenerS724S0100000_44 aDListenerS724S0100000_44, DialogInterface dialogInterface) {
        ((DownloadXiGuaHelper) aDListenerS724S0100000_44.l0).LJI = false;
    }

    public static final void onDismiss$5(ADListenerS724S0100000_44 aDListenerS724S0100000_44, DialogInterface dialogInterface) {
        ((DownloadXiGuaHelper) aDListenerS724S0100000_44.l0).LJI = false;
    }

    public ADListenerS724S0100000_44(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$6(ADListenerS724S0100000_44 aDListenerS724S0100000_44, DialogInterface dialogInterface) {
        ICallback callback = (ICallback) aDListenerS724S0100000_44.l0;
        Intrinsics.checkNotNullParameter(callback, "$callback");
        callback.invoke(Boolean.TRUE);
    }

    public static final void onDismiss$0(ADListenerS724S0100000_44 aDListenerS724S0100000_44, DialogInterface dialogInterface) {
        ((InsertScreenView) aDListenerS724S0100000_44.l0).reportShowOverEvent();
        InsertScreenView insertScreenView = (InsertScreenView) aDListenerS724S0100000_44.l0;
        if (!insertScreenView.mHasComplete) {
            insertScreenView.reportVideo("play_break");
        }
        ((InsertScreenView) aDListenerS724S0100000_44.l0).releaseVideo();
        InsertScreenView insertScreenView2 = (InsertScreenView) aDListenerS724S0100000_44.l0;
        InsertScreenView.IViewDismissListenerV2 iViewDismissListenerV2 = insertScreenView2.mViewDismissListener;
        if (iViewDismissListenerV2 != null) {
            CloseType closeType = insertScreenView2.mCloseType;
            if (closeType == null) {
                closeType = CloseType.UNKNOWN;
            }
            iViewDismissListenerV2.onDismiss(closeType.getDesc());
        }
    }

    public static final void onDismiss$2(ADListenerS724S0100000_44 aDListenerS724S0100000_44, DialogInterface dialogInterface) {
        CoCreatorPanel coCreatorPanel = (CoCreatorPanel) aDListenerS724S0100000_44.l0;
        DuxAlertDialog duxAlertDialog = coCreatorPanel.LJII;
        if (duxAlertDialog != null) {
            duxAlertDialog.dismiss();
        }
        Job job = coCreatorPanel.LJ.c;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        ((DialogShowingManager) coCreatorPanel.LJI.getValue()).setCoCreatorPanelShowing(false);
        QLiveData<Pair<String, Boolean>> qLiveData = coCreatorPanel.LIZLLL.c;
        String aid = coCreatorPanel.LIZ.getAid();
        if (aid == null) {
            aid = "";
        }
        qLiveData.setValue(new Pair<>(aid, Boolean.FALSE));
    }

    public static final void onDismiss$7(ADListenerS724S0100000_44 aDListenerS724S0100000_44, DialogInterface dialogInterface) {
        C21474018u7 this$0 = (C21474018u7) aDListenerS724S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AdLog.Log log = AdLog.get(this$0.LIZIZ);
        log.event("close");
        log.tag("detail_ad");
        log.adExtraData("close_type", this$0.LJII.getDesc());
        log.sendV3(null, true);
        InsertScreenView.IViewDismissListenerV2 iViewDismissListenerV2 = this$0.LIZJ.LIZJ;
        if (iViewDismissListenerV2 != null) {
            iViewDismissListenerV2.onDismiss(this$0.LJII.getDesc());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0098 A[PHI: r1
      0x0098: PHI (r1v1 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:32:0x0082, B:34:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onDismiss$1(Y.ADListenerS724S0100000_44 r18, android.content.DialogInterface r19) {
        /*
            long r9 = java.lang.System.currentTimeMillis()
            r3 = r18
            java.lang.Object r2 = r3.l0
            com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment r2 = (com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment) r2
            long r0 = r2.enterTime
            long r9 = r9 - r0
            boolean r0 = r2.chapterHeightSetByOutSide
            if (r0 == 0) goto Lb5
            int r0 = r2.getMaxPanelHeight()
            float r1 = (float) r0
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment r0 = (com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment) r0
            int r0 = r0.finalHeight
            float r0 = (float) r0
            float r1 = r1 / r0
            double r4 = (double) r1
            r1 = 4603579539098121011(0x3fe3333333333333, double:0.6)
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto Lb1
            r16 = 4
        L2a:
            java.lang.Object r4 = r3.l0
            com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment r4 = (com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment) r4
            X.19Tw r0 = r4.chapterListDialogParams
            r2 = 1
            r13 = 0
            if (r0 == 0) goto Laf
            int r0 = r0.LJFF
            if (r0 != r2) goto Laf
            r0 = 1
        L39:
            r1 = 0
            if (r0 == 0) goto La4
            java.lang.String r6 = "recommend_page"
        L3e:
            java.lang.Object r4 = r3.l0
            com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment r4 = (com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment) r4
            com.ss.android.ugc.aweme.feed.model.Aweme r7 = r4.aweme
            if (r7 == 0) goto La1
            int r0 = r7.chapterGenType
            if (r0 != r2) goto La1
            java.lang.String r14 = "aigc"
        L4c:
            X.19Tv r5 = X.C21588019Tv.LIZ
            int r4 = r4.getChapterSize()
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment r0 = (com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment) r0
            X.19Uf r0 = r0.chapterListFragment
            if (r0 == 0) goto L9f
            boolean r11 = r0.hK()
        L5e:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment r0 = (com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment) r0
            X.19Uf r0 = r0.chapterListFragment
            if (r0 == 0) goto L9d
            boolean r12 = r0.zH()
        L6a:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment r0 = (com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment) r0
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.videoItemParams
            if (r0 == 0) goto L9b
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJ()
            if (r0 == 0) goto L9b
            java.lang.String r15 = r0.getSearchParams()
        L7c:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment r0 = (com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment) r0
            X.19Tw r0 = r0.chapterListDialogParams
            if (r0 == 0) goto L98
            java.lang.String r1 = r0.LJII
            int r0 = r0.LJFF
            if (r0 != r2) goto L98
            java.lang.String r17 = "rec_page_sec_panel"
        L8c:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
            r19 = 12288(0x3000, float:1.7219E-41)
            r18 = r1
            X.C21588019Tv.LJII(r5, r6, r7, r8, r9, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return
        L98:
            java.lang.String r17 = "normal"
            goto L8c
        L9b:
            r15 = r1
            goto L7c
        L9d:
            r12 = 0
            goto L6a
        L9f:
            r11 = 0
            goto L5e
        La1:
            java.lang.String r14 = "ugc"
            goto L4c
        La4:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r4.videoItemParams
            if (r0 == 0) goto Lad
            java.lang.String r6 = r0.getEventType()
            goto L3e
        Lad:
            r6 = r1
            goto L3e
        Laf:
            r0 = 0
            goto L39
        Lb1:
            r16 = 5
            goto L2a
        Lb5:
            int r16 = r2.getCurrentHeightType()
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ADListenerS724S0100000_44.onDismiss$1(Y.ADListenerS724S0100000_44, android.content.DialogInterface):void");
    }
}
