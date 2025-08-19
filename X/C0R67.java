package X;

import com.bytedance.scene.Scene;

/* renamed from: X.0R67, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R67 {
    public static final Scene LIZ(AbstractC2274651Dts abstractC2274651Dts) {
        if (abstractC2274651Dts == null) {
            return null;
        }
        for (Scene sceneLIZ : abstractC2274651Dts.getSceneList()) {
            if ((sceneLIZ instanceof InterfaceC693700R2v) || ((sceneLIZ instanceof AbstractC2274651Dts) && (sceneLIZ = LIZ((AbstractC2274651Dts) sceneLIZ)) != null && (sceneLIZ instanceof InterfaceC693700R2v))) {
                return sceneLIZ;
            }
        }
        return null;
    }
}
