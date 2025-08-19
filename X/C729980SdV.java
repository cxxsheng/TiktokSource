package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoComponentV2;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SdV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C729980SdV extends AbstractC729990SdW {
    public final /* synthetic */ InterfaceC741680SwN b;
    public final /* synthetic */ InfiniLivePhotoComponentV2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C729980SdV(InterfaceC741680SwN interfaceC741680SwN, InfiniLivePhotoComponentV2 infiniLivePhotoComponentV2) {
        super(interfaceC741680SwN);
        this.b = interfaceC741680SwN;
        this.c = infiniLivePhotoComponentV2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Boolean invoke(Long l, AbstractC729910SdO from) {
        boolean z;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        String effectUUidInNle;
        InfiniMusicPlayInfo infiniMusicPlayInfo;
        MutableLiveData mutableLiveDataDg0;
        MutableLiveData mutableLiveDataDg02;
        C723090SHw c723090SHw;
        InfiniMusicPlayInfo infiniMusicPlayInfo2;
        long jLongValue = l.longValue();
        Intrinsics.checkNotNullParameter(from, "from");
        if (!InfiniPackDataReviewerExtKt.LJJJJLL(this.b.getData())) {
            return Boolean.FALSE;
        }
        long j = 0;
        C723090SHw c723090SHw2 = null;
        lValueOf = null;
        lValueOf = null;
        lValueOf = null;
        lValueOf = null;
        Long lValueOf = null;
        c723090SHw2 = null;
        boolean z2 = false;
        if (Intrinsics.areEqual(from, C0S1D.LIZIZ)) {
            InfiniLivePhotoComponentV2 infiniLivePhotoComponentV2 = this.c;
            InterfaceC741680SwN interfaceC741680SwN = this.b;
            if (infiniLivePhotoComponentV2.getCreationData().getEditorData().getPackData().size() == 1) {
                InfiniPackLivePhotoData livePhotoData = interfaceC741680SwN.getData().getLivePhotoData();
                if (livePhotoData != null) {
                    livePhotoData.setInfoStickerDuration(0L);
                }
                C0SH7 c0sh7 = (C0SH7) infiniLivePhotoComponentV2.findReadyComponent(infiniLivePhotoComponentV2, C0SH7.class);
                if (c0sh7 != null && (mutableLiveDataDg02 = c0sh7.dg0()) != null && (c723090SHw = (C723090SHw) mutableLiveDataDg02.getValue()) != null && (infiniMusicPlayInfo2 = c723090SHw.LIZJ) != null) {
                    lValueOf = Long.valueOf(infiniMusicPlayInfo2.LIZIZ);
                }
            }
            C761940Tnx c761940Tnx = C761940Tnx.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("livephoto setInfoStickerPlayTime duration:");
            sb.append(0L);
            sb.append(", musicDuration:");
            sb.append(lValueOf);
            ToolsLogUtil.i(c761940Tnx, StringBuilderCache.release(sb));
            InfiniPackLivePhotoData livePhotoData2 = interfaceC741680SwN.getData().getLivePhotoData();
            if (livePhotoData2 != null) {
                Pair<List<CanvasClip>, List<String>> pairLIZ = ((InterfaceC730000SdX) infiniLivePhotoComponentV2.i.getValue()).LIZ(interfaceC741680SwN, livePhotoData2.getMode(), ((InterfaceC730000SdX) infiniLivePhotoComponentV2.i.getValue()).LIZJ(0L, lValueOf));
                if (pairLIZ != null) {
                    infiniLivePhotoComponentV2.t0(interfaceC741680SwN, pairLIZ.getFirst(), pairLIZ.getSecond(), false);
                }
            }
        } else if (Intrinsics.areEqual(from, C0SIF.LIZIZ)) {
            C0SH7 c0sh72 = (C0SH7) this.c.a.LJIILIIL(null, C0SH7.class);
            if (c0sh72 == null || (mutableLiveDataDg0 = c0sh72.dg0()) == null || (c723090SHw2 = (C723090SHw) mutableLiveDataDg0.getValue()) == null) {
                InfiniPackData data = this.b.getData();
                InfiniEditEffectData editPageEffectData = data.getEditPageEffectData();
                if ((editPageEffectData == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null || (effectUUidInNle = editPageSlideEffectMobModel.getEffectUUidInNle()) == null || effectUUidInNle.length() == 0) && !InfiniPackDataReviewerExtKt.LJIJI(data) && !InfiniPackDataReviewerExtKt.LJIILLIIL(data)) {
                    z = false;
                } else {
                    z = true;
                }
                if (CreationReviewerExtKt.H(this.c.getCreationData())) {
                    z2 = true;
                }
                if (z || z2) {
                    return Boolean.TRUE;
                }
            }
            InfiniLivePhotoComponentV2 infiniLivePhotoComponentV22 = this.c;
            InterfaceC741680SwN interfaceC741680SwN2 = this.b;
            if (c723090SHw2 != null && (infiniMusicPlayInfo = c723090SHw2.LIZJ) != null) {
                j = infiniMusicPlayInfo.LIZIZ;
            }
            infiniLivePhotoComponentV22.u0(j, interfaceC741680SwN2);
        } else {
            if (!Intrinsics.areEqual(from, C729940SdR.LIZIZ) && !Intrinsics.areEqual(from, C729930SdQ.LIZIZ)) {
                Intrinsics.areEqual(from, C0SID.LIZIZ);
                return Boolean.valueOf(z2);
            }
            this.c.u0(jLongValue, this.b);
        }
        z2 = true;
        return Boolean.valueOf(z2);
    }
}
