package X;

import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TH2, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TH2 {
    public static boolean LIZ() {
        Iterator it = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getClass(), ((C20786516Fo) C2317371Fga.LIZJ).LIZLLL())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00af  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r4) {
        /*
            java.lang.String r3 = "getLiveActivityClass(...)"
            if (r4 == 0) goto L65
            boolean r0 = r4.fromDraft()
            if (r0 != 0) goto L2f
            boolean r0 = r4.publishFromLive()
            if (r0 == 0) goto L2f
            boolean r0 = LIZ()
            if (r0 == 0) goto L2f
            X.0TtB r0 = X.C2317371Fga.LIZJ
            X.16Fo r0 = (X.C20786516Fo) r0
            java.lang.Class r2 = r0.LIZLLL()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            X.0GHI r1 = X.C0GHI.LIZIZ
            java.lang.String r0 = "publish container is live"
            X.C1G59.LJIILIIL(r1, r0)
        L28:
            X.0TtB r0 = X.C2317371Fga.LIZJ
            X.16Fo r0 = (X.C20786516Fo) r0
            r0.LIZ = r2
            return
        L2f:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r4.getEditReportModel()
            java.lang.String r1 = r0.getShootEnterFrom()
            java.lang.String r0 = "groot_page"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L65
            boolean r0 = r4.fromDraft()
            if (r0 != 0) goto L65
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0T2c r1 = r0.LJIIZILJ()
            java.lang.String r0 = r4.mShootPreviousPage
            if (r0 == 0) goto L63
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
        L55:
            java.lang.Class r2 = r1.LJJJ(r0)
            if (r2 != 0) goto L28
            X.0TtB r0 = X.C2317371Fga.LIZJ
            r0.getClass()
            java.lang.Class<com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity> r2 = com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.class
            goto L28
        L63:
            r0 = 0
            goto L55
        L65:
            if (r4 == 0) goto Laf
            boolean r0 = r4.publishInCommentPanel()
            if (r0 == 0) goto L89
            com.ss.android.ugc.aweme.framework.services.ServiceManager r1 = com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            java.lang.Class<com.ss.android.ugc.aweme.services.external.ICommentService> r0 = com.ss.android.ugc.aweme.services.external.ICommentService.class
            java.lang.Object r0 = r1.getService(r0)
            com.ss.android.ugc.aweme.services.external.ICommentService r0 = (com.ss.android.ugc.aweme.services.external.ICommentService) r0
            if (r0 == 0) goto L81
            java.lang.Class r2 = r0.getCommentActivityClass()
            if (r2 != 0) goto L28
        L81:
            X.0TtB r0 = X.C2317371Fga.LIZJ
            r0.getClass()
            java.lang.Class<com.ss.android.ugc.aweme.main.MainActivity> r2 = com.ss.android.ugc.aweme.main.MainActivity.class
            goto L28
        L89:
            boolean r0 = r4.publishLiveDuet()
            if (r0 == 0) goto Laf
            X.0TtB r0 = X.C2317371Fga.LIZJ
            X.16Fo r0 = (X.C20786516Fo) r0
            java.lang.Class r2 = r0.LIZLLL()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService r0 = com.ss.android.ugc.aweme.live_ad.LiveAdOuterService.LJIIL()
            r0.LJIIJJI()
            java.lang.Throwable r1 = new java.lang.Throwable
            r1.<init>()
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment r0 = com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LIZ
            java.lang.String r0 = "合拍时LivePlayActivity被回收"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r1, r0)
            goto L28
        Laf:
            X.0TtB r0 = X.C2317371Fga.LIZJ
            r0.getClass()
            java.lang.Class<com.ss.android.ugc.aweme.main.MainActivity> r2 = com.ss.android.ugc.aweme.main.MainActivity.class
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TH2.LIZIZ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e8  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r3) {
        /*
            java.lang.String r0 = "publishData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData
            if (r0 == 0) goto L13
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData r3 = (com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData) r3
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r3.getEditModel()
            LIZIZ(r0)
            return
        L13:
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData
            if (r0 == 0) goto Lf1
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData r3 = (com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData) r3
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r2 = r3.getCreationData()
            java.lang.String r3 = "getLiveActivityClass(...)"
            if (r2 == 0) goto L84
            boolean r0 = r2.fromDraft()
            if (r0 != 0) goto L4c
            com.ss.ugc.aweme.live.LiveModel r0 = r2.getLiveModel()
            if (r0 == 0) goto L4c
            boolean r0 = LIZ()
            if (r0 == 0) goto L4c
            X.0TtB r0 = X.C2317371Fga.LIZJ
            X.16Fo r0 = (X.C20786516Fo) r0
            java.lang.Class r2 = r0.LIZLLL()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            X.0GHI r1 = X.C0GHI.LIZIZ
            java.lang.String r0 = "publish container is live"
            X.C1G59.LJIILIIL(r1, r0)
        L45:
            X.0TtB r0 = X.C2317371Fga.LIZJ
            X.16Fo r0 = (X.C20786516Fo) r0
            r0.LIZ = r2
            return
        L4c:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r2.getEditReportModel()
            java.lang.String r1 = r0.getShootEnterFrom()
            java.lang.String r0 = "groot_page"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L84
            boolean r0 = r2.fromDraft()
            if (r0 != 0) goto L84
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0T2c r1 = r0.LJIIZILJ()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniShootModel r0 = r2.getShootModel()
            java.lang.String r0 = r0.getShootPreviousPage()
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            java.lang.Class r2 = r1.LJJJ(r0)
            if (r2 != 0) goto L45
            X.0TtB r0 = X.C2317371Fga.LIZJ
            r0.getClass()
            java.lang.Class<com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity> r2 = com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.class
            goto L45
        L84:
            r1 = 1
            if (r2 == 0) goto Lb8
            com.ss.android.ugc.aweme.comment.model.CommentVideoModel r0 = r2.getCommentVideoModel()
            if (r0 == 0) goto Lb8
            boolean r0 = r0.getPublishInCommentPanel()
            if (r0 != r1) goto Lb8
            r0 = 1
        L94:
            if (r0 == 0) goto Lba
            boolean r0 = r2.fromDraft()
            if (r0 != 0) goto Lbc
            com.ss.android.ugc.aweme.framework.services.ServiceManager r1 = com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            java.lang.Class<com.ss.android.ugc.aweme.services.external.ICommentService> r0 = com.ss.android.ugc.aweme.services.external.ICommentService.class
            java.lang.Object r0 = r1.getService(r0)
            com.ss.android.ugc.aweme.services.external.ICommentService r0 = (com.ss.android.ugc.aweme.services.external.ICommentService) r0
            if (r0 == 0) goto Lb0
            java.lang.Class r2 = r0.getCommentActivityClass()
            if (r2 != 0) goto L45
        Lb0:
            X.0TtB r0 = X.C2317371Fga.LIZJ
            r0.getClass()
            java.lang.Class<com.ss.android.ugc.aweme.main.MainActivity> r2 = com.ss.android.ugc.aweme.main.MainActivity.class
            goto L45
        Lb8:
            r0 = 0
            goto L94
        Lba:
            if (r2 == 0) goto Le8
        Lbc:
            com.ss.ugc.aweme.live.LiveModel r0 = r2.getLiveModel()
            if (r0 == 0) goto Le8
            boolean r0 = X.C748290TGu.LIZLLL(r0)
            if (r0 != r1) goto Le8
            X.0TtB r0 = X.C2317371Fga.LIZJ
            X.16Fo r0 = (X.C20786516Fo) r0
            java.lang.Class r2 = r0.LIZLLL()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService r0 = com.ss.android.ugc.aweme.live_ad.LiveAdOuterService.LJIIL()
            r0.LJIIJJI()
            java.lang.Throwable r1 = new java.lang.Throwable
            r1.<init>()
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment r0 = com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LIZ
            java.lang.String r0 = "合拍时LivePlayActivity被回收"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r1, r0)
            goto L45
        Le8:
            X.0TtB r0 = X.C2317371Fga.LIZJ
            r0.getClass()
            java.lang.Class<com.ss.android.ugc.aweme.main.MainActivity> r2 = com.ss.android.ugc.aweme.main.MainActivity.class
            goto L45
        Lf1:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TH2.LIZJ(com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData):void");
    }
}
