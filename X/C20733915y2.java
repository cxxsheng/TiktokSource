package X;

import android.os.Handler;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15y2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20733915y2 extends AbstractC20734715yA {
    public final boolean LJIIIZ;
    public final String LJIIJ;
    public final UrlModel LJIIJJI;
    public final ImageUrlStruct LJIIL;
    public final Handler LJIILIIL;
    public final boolean LJIILJJIL;
    public final Aweme LJIILL;
    public final Video LJIILLIIL;
    public String LJIIZILJ;

    @Override // X.AbstractC20734715yA
    public final ImageUrlStruct LIZJ() {
        return this.LJIIL;
    }

    @Override // X.AbstractC20734715yA
    public final String LIZLLL() {
        return this.LJIIJ;
    }

    @Override // X.AbstractC20734715yA
    public final UrlModel LJ() {
        return this.LJIIJJI;
    }

    @Override // X.AbstractC20734715yA
    public final boolean LIZ() {
        return this.LJII.LIZIZ(this);
    }

    @Override // X.AbstractC20734715yA
    public final List<String> LIZIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{this.LIZJ, this.LJIIZILJ});
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJII() {
        /*
            r3 = this;
            boolean r0 = X.C019B.LIZ()
            r2 = 0
            if (r0 == 0) goto L1a
            boolean r0 = r3.LJIIIZ
            if (r0 == 0) goto L1a
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r1 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r1.selfWaterMarkSettingExperimentIsEnabled()
            if (r0 == 0) goto L1e
            r0 = 0
            boolean r0 = r1.isWaterMarkChecked(r0)
            if (r0 == 0) goto L1e
        L1a:
            boolean r0 = r3.LJIILJJIL
            if (r0 != 0) goto L1f
        L1e:
            r2 = 1
        L1f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20733915y2.LJII():boolean");
    }

    @Override // X.AbstractC20734715yA
    public final void LJFF(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.LJIILIIL.post(runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C20733915y2(X.C20726215wn r9, com.ss.ugc.aweme.ImageUrlStruct r10, boolean r11, com.ss.android.ugc.bytex.async.stack.TransmitHandler r12, X.C20733515xy r13, com.ss.android.ugc.aweme.feed.model.Aweme r14) {
        /*
            r8 = this;
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "handler"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            r8.<init>()
            java.lang.String r1 = ""
            r8.LJIIJ = r1
            r8.LJIIZILJ = r1
            boolean r0 = r9.LJFF
            r8.LJIIIZ = r0
            r8.LJIILL = r14
            X.15yN r0 = new X.15yN
            r0.<init>(r8)
            java.lang.String r2 = "<set-?>"
            r8.LJIIIIZZ = r0
            r8.LJIILIIL = r12
            com.ss.android.ugc.aweme.feed.share.task.downLoad.DownloadLivePhotoExecutor r0 = com.ss.android.ugc.aweme.feed.share.task.downLoad.DownloadLivePhotoExecutor.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            r8.LJII = r0
            r8.LJIILJJIL = r11
            int r0 = r9.LIZJ
            if (r0 <= 0) goto L3d
            r8.LIZIZ = r0
        L3d:
            r4 = 0
            r8.LJ = r4
            com.ss.android.ugc.aweme.feed.model.Video r3 = r10.video
            r8.LJIILLIIL = r3
            r7 = 0
            if (r3 == 0) goto Lbc
            com.ss.android.ugc.aweme.feed.model.VideoUrlModel r6 = r3.getPlayAddrH264()
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = r3.getDownloadAddr()
        L4f:
            com.ss.android.ugc.aweme.services.IExternalService$Companion r2 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            r0 = 1
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r2, r7, r0, r7)
            com.ss.android.ugc.aweme.services.external.IABTestService r0 = r0.abTestService()
            boolean r0 = r0.enableVEAddLiveVideoWaterMark()
            if (r0 == 0) goto La4
            if (r6 == 0) goto L66
            java.util.List r7 = r6.getUrlList()
        L66:
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r7)
            if (r0 != 0) goto La1
            r8.LJIIJJI = r6
        L6e:
            com.ss.android.ugc.aweme.base.model.UrlModel r2 = r8.LJIIJJI
            if (r2 == 0) goto L8d
            java.util.List r0 = r2.getUrlList()
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 != 0) goto L8d
            java.util.List r0 = r2.getUrlList()
            if (r0 == 0) goto L8a
            java.lang.Object r0 = r0.get(r4)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L8b
        L8a:
            r0 = r1
        L8b:
            r8.LJIIJ = r0
        L8d:
            java.lang.String r0 = r8.LJIIJ
            java.lang.String r0 = X.C20050113Qi.LIZJ(r0)
            java.lang.String r0 = X.C20737715ye.LIZIZ(r0, r3)
            if (r0 == 0) goto L9a
            r1 = r0
        L9a:
            r8.LJIIJ = r1
            r8.LJFF = r13
            r8.LJIIL = r10
            return
        La1:
            r8.LJIIJJI = r5
            goto L6e
        La4:
            boolean r0 = r8.LJII()
            if (r0 == 0) goto Lb9
            if (r6 == 0) goto Lb0
            java.util.List r7 = r6.getUrlList()
        Lb0:
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r7)
            if (r0 != 0) goto Lb9
            r8.LJIIJJI = r6
            goto L6e
        Lb9:
            r8.LJIIJJI = r5
            goto L6e
        Lbc:
            r6 = r7
            r5 = r7
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20733915y2.<init>(X.15wn, com.ss.ugc.aweme.ImageUrlStruct, boolean, com.ss.android.ugc.bytex.async.stack.TransmitHandler, X.15xy, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
