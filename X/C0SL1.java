package X;

import com.bytedance.ies.nle.editor_jni.NLESegmentImageSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextSticker;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.editor.core.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SL1, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SL1 {
    public static C0SL9 LIZ(NLETrack nleTrack, NLETrackSlot nLETrackSlot) {
        String strLJIIJ;
        Intrinsics.checkNotNullParameter(nleTrack, "nleTrack");
        C0SL9 c0sl9 = (C0SL9) GsonUtil.LIZ(String.valueOf(nLETrackSlot), C0SL9.class);
        if (nLETrackSlot != null) {
            if (NLESegmentInfoSticker.LJIIIZ(nLETrackSlot.LJJLIIIJILLIZJL()) != null || NLESegmentImageSticker.LJIIIZ(nLETrackSlot.LJJLIIIJILLIZJL()) != null) {
                new Object() { // from class: X.02eK
                    public final String LIZ = "";
                    public final String LIZIZ = "";
                    public final String LIZJ = "";
                    public final float LIZLLL = 0.0f;
                    public final String LJ = "";
                    public final String LJFF = "";
                    public final String LJI = "";
                    public final String LJII = "";
                    public final String LJIIIIZZ = null;
                    public final int LJIIIZ = 0;

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C680102eK)) {
                            return false;
                        }
                        C680102eK c680102eK = (C680102eK) obj;
                        return Intrinsics.areEqual(this.LIZ, c680102eK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c680102eK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c680102eK.LIZJ) && Float.compare(this.LIZLLL, c680102eK.LIZLLL) == 0 && Intrinsics.areEqual(this.LJ, c680102eK.LJ) && Intrinsics.areEqual(this.LJFF, c680102eK.LJFF) && Intrinsics.areEqual(this.LJI, c680102eK.LJI) && Intrinsics.areEqual(this.LJII, c680102eK.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c680102eK.LJIIIIZZ) && this.LJIIIZ == c680102eK.LJIIIZ;
                    }

                    public final int hashCode() {
                        int iHashCode = ((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31;
                        String str = this.LJIIIIZZ;
                        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJIIIZ;
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("TextEffectInfo(name='");
                        sb.append(this.LJFF);
                        sb.append("')");
                        return StringBuilderCache.release(sb);
                    }
                };
                c0sl9.getClass();
            }
            if (C721520SBv.LJIJ(nLETrackSlot)) {
                NLESegmentTextSticker nLESegmentTextStickerLJIIIZ = NLESegmentTextSticker.LJIIIZ(nLETrackSlot.LJJLIIIJILLIZJL());
                if (nLESegmentTextStickerLJIIIZ != null && (strLJIIJ = nLESegmentTextStickerLJIIIZ.LJIIJ()) != null) {
                    Intrinsics.areEqual(strLJIIJ, "输入文字");
                }
                c0sl9.getClass();
            }
        }
        return c0sl9;
    }
}
