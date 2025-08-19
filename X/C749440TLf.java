package X;

import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.videoquality.model.VEVideoEncodeConfigParams;
import com.ss.ugc.aweme.creative.AspectRatioData;
import dmt.av.video.SynthesisSettingsResolverKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TLf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749440TLf implements C1IAC {
    public final CreationData LIZ;
    public final InfiniPackData LIZIZ;
    public final InterfaceC749450TLg LIZJ;

    @Override // X.C1IAC
    public final int LIZJ() {
        return 0;
    }

    @Override // X.C1IAC
    public final boolean LJII() {
        return false;
    }

    @Override // X.C1IAC
    public final AspectRatioData LJIJI() {
        return null;
    }

    @Override // X.C1IAC
    public final BaseShortVideoContext LIZ() {
        return this.LIZ;
    }

    @Override // X.C1IAC
    public final int[] LIZIZ() {
        return this.LIZJ.LIZIZ();
    }

    @Override // X.C1IAC
    public final boolean LJIIJ() {
        return CreationReviewerExtKt.k(this.LIZ);
    }

    @Override // X.C1IAC
    public final boolean LJIJ() {
        return InfiniPackDataReviewerExtKt.LJIJI(this.LIZIZ);
    }

    @Override // X.C1IAC
    public final boolean LJIJJ() {
        return C0TA7.LJ(this.LIZ);
    }

    @Override // X.C1IAC
    public final boolean LJIL() {
        return InfiniPackDataReviewerExtKt.LJJII(this.LIZIZ);
    }

    @Override // X.C1IAC
    public final boolean LJJIJ() {
        return InfiniPackDataReviewerExtKt.LJJL(this.LIZIZ);
    }

    @Override // X.C1IAC
    public final boolean kf() {
        return CreationReviewerExtKt.LLLF(this.LIZ);
    }

    @Override // X.C1IAC
    public final boolean sf() {
        return InfiniPackDataReviewerExtKt.LJJJLL(this.LIZIZ);
    }

    @Override // X.C1IAC
    public final boolean LIZLLL() {
        Intrinsics.checkNotNullParameter(this.LIZ, "<this>");
        return false;
    }

    @Override // X.C1IAC
    public final void LJ() {
        Intrinsics.checkNotNullParameter(null, "string");
        this.LIZIZ.getSyntheticData().setSmartCompileResult(null);
    }

    @Override // X.C1IAC
    public final int LJFF() {
        return this.LIZIZ.getSyntheticData().getVeColorSpace();
    }

    @Override // X.C1IAC
    public final int LJIIIZ() {
        return this.LIZIZ.getSyntheticData().getWatermarkVideoHeight();
    }

    @Override // X.C1IAC
    public final boolean LJIILL() {
        Intrinsics.checkNotNullParameter(this.LIZ, "<this>");
        return false;
    }

    @Override // X.C1IAC
    public final boolean LJIJJLI() {
        return !InfiniPackDataReviewerExtKt.LJJLIIIJILLIZJL(this.LIZIZ);
    }

    @Override // X.C1IAC
    public final boolean LJJI() {
        return this.LIZ.getPublishModel().isEditPageSaveLocal();
    }

    @Override // X.C1IAC
    public final CompileProbeResult LJJII() {
        return this.LIZIZ.getSyntheticData().getCompileProbeResult();
    }

    @Override // X.C1IAC
    public final int lf() {
        return this.LIZIZ.getSyntheticData().getWatermarkVideoWidth();
    }

    @Override // X.C1IAC
    public final boolean LJI() {
        return SynthesisSettingsResolverKt.LIZJ(new C0TEP(null, this.LIZ, 1).LIZIZ(0));
    }

    @Override // X.C1IAC
    public final boolean LJIIIIZZ() {
        if (!InfiniPackDataReviewerExtKt.LJIILL(this.LIZIZ) && !InfiniPackDataReviewerExtKt.LJII(this.LIZIZ)) {
            return false;
        }
        return true;
    }

    @Override // X.C1IAC
    public final int LJIIL() {
        return ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) this.LIZIZ.getOriginDataList())).getOriginHeight();
    }

    @Override // X.C1IAC
    public final int LJIILLIIL() {
        return ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) this.LIZIZ.getOriginDataList())).getOriginWidth();
    }

    @Override // X.C1IAC
    public final int LJIIZILJ() {
        if (InfiniPackDataReviewerExtKt.LJJJJJL(this.LIZIZ)) {
            return 0;
        }
        return ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) this.LIZIZ.getOriginDataList())).getOriginFps();
    }

    @Override // X.C1IAC
    public final boolean LJJ() {
        List<StickerItemModel> list;
        InfiniPackData infiniPackData = this.LIZIZ;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        InfoStickerModel infoStickerModel = infiniPackData.getStickerData().getInfoStickerModel();
        if (infoStickerModel != null && (list = infoStickerModel.stickers) != null) {
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((StickerItemModel) it.next()).isTextSticker()) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @Override // X.C1IAC
    public final void LJIILJJIL(VEVideoEncodeConfigParams baseParams) {
        Intrinsics.checkNotNullParameter(baseParams, "baseParams");
        baseParams.setResizeMode(1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
    
        if (com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.K(r1, com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode.VIDEO) == false) goto L23;
     */
    @Override // X.C1IAC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIIJJI(int r4) {
        /*
            r3 = this;
            java.lang.String r2 = X.C705090ReS.LIZ()
            boolean r0 = r3.LJIJJ()
            if (r0 == 0) goto L56
            int r0 = r2.length()
            if (r0 <= 0) goto L56
            boolean r0 = X.C705070ReQ.LIZ()
            if (r0 != 0) goto L55
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.settings.ToolsVqUploadCompileSupportHdBps.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L56
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r1 = r3.LIZ
            java.util.List<java.lang.String> r0 = com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt.LIZ
            java.lang.String r0 = "creationData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.y(r1)
            if (r0 != 0) goto L55
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLLLLLLLL(r1)
            if (r0 != 0) goto L55
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLF(r1)
            if (r0 != 0) goto L55
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.m(r1)
            if (r0 != 0) goto L55
            com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode r0 = com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode.IMAGE
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.K(r1, r0)
            if (r0 != 0) goto L55
            com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode r0 = com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode.VIDEO
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.K(r1, r0)
            if (r0 == 0) goto L56
        L55:
            return r2
        L56:
            java.lang.String r1 = X.C011W.LIZ()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C749440TLf.LJIIJJI(int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0228  */
    @Override // X.C1IAC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(java.lang.Integer[] r14) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C749440TLf.LJIILIIL(java.lang.Integer[]):void");
    }

    public C749440TLf(CreationData creation, InfiniPackData packData, InterfaceC749450TLg more) {
        Intrinsics.checkNotNullParameter(creation, "creation");
        Intrinsics.checkNotNullParameter(packData, "packData");
        Intrinsics.checkNotNullParameter(more, "more");
        this.LIZ = creation;
        this.LIZIZ = packData;
        this.LIZJ = more;
    }
}
