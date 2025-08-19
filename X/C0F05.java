package X;

/* renamed from: X.0F05, reason: invalid class name */
/* loaded from: classes54.dex */
public final /* synthetic */ class C0F05 {
    /* JADX WARN: Multi-variable type inference failed */
    public static long LIZIZ(InterfaceC371130Ea4 interfaceC371130Ea4, float f) {
        float fontScale;
        float[] fArr = C883060Ydp.LIZ;
        if (interfaceC371130Ea4.getFontScale() >= 1.03f && !((Boolean) C0F06.LIZ.getValue()).booleanValue()) {
            C0F04 c0f04LIZ = C883060Ydp.LIZ(interfaceC371130Ea4.getFontScale());
            if (c0f04LIZ != null) {
                fontScale = c0f04LIZ.LIZIZ(f);
            } else {
                fontScale = f / interfaceC371130Ea4.getFontScale();
            }
            return C0FIE.LIZIZ(fontScale);
        }
        return C0FIE.LIZIZ(f / interfaceC371130Ea4.getFontScale());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static float LIZ(InterfaceC371120Ea3 interfaceC371120Ea3, long j) {
        if (C392090FIu.LIZ(C0FIR.LIZIZ(j), 4294967296L)) {
            float[] fArr = C883060Ydp.LIZ;
            if (interfaceC371120Ea3.getFontScale() >= 1.03f && !((Boolean) C0F06.LIZ.getValue()).booleanValue()) {
                C0F04 c0f04LIZ = C883060Ydp.LIZ(interfaceC371120Ea3.getFontScale());
                if (c0f04LIZ == null) {
                    return C0FIR.LIZJ(j) * interfaceC371120Ea3.getFontScale();
                }
                return c0f04LIZ.LIZ(C0FIR.LIZJ(j));
            }
            return C0FIR.LIZJ(j) * interfaceC371120Ea3.getFontScale();
        }
        "Only Sp can convert to Px".toString();
        throw new IllegalStateException("Only Sp can convert to Px");
    }
}
