package X;

import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;

/* renamed from: X.16kR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20904416kR {
    public static boolean LIZ() {
        if (!C20467514wA.LIZ.LIZ()) {
            return false;
        }
        float fFloatValue = ((Number) C671060QDt.LIZLLL.getValue(null, C671060QDt.LIZ[2])).floatValue();
        if (fFloatValue > 0.0f) {
            C21000716zy c21000716zy = C21000716zy.LIZ;
            c21000716zy.getClass();
            if (fFloatValue < ((Number) C21000716zy.LJFF.getValue(c21000716zy, C21000716zy.LIZIZ[3])).floatValue()) {
                return false;
            }
        }
        C21000716zy c21000716zy2 = C21000716zy.LIZ;
        c21000716zy2.getClass();
        if (!((Boolean) C21000716zy.LJII.getValue(c21000716zy2, C21000716zy.LIZIZ[5])).booleanValue() || PadConfigUtils.LIZJ() || PadConfigUtils.LIZJ() || FoldScreenUtils.LJFF()) {
            return false;
        }
        return true;
    }
}
