package X;

/* renamed from: X.1FUl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2311841FUl implements C0RSK {
    @Override // X.C0RSK
    public final Integer getDefaultCameraFacing() {
        return Integer.valueOf(C2268221DjV.LIZ().LJIJJLI().getCameraPosition(1));
    }

    public C2311841FUl() {
        C2317371Fga.LJIIL.getClass();
        if (C2201991Azy.LIZ().LIZ.getBoolean("key_first_use_camera", true)) {
            C2317371Fga.LJIIL.getClass();
            C2201991Azy.LIZ().LJIIIZ("key_first_use_camera", false);
            LIZ(1);
        }
    }

    @Override // X.C0RSK
    public final void LIZ(int i) {
        C2268221DjV.LIZ().LJIJJLI().setCameraPosition(i);
    }
}
