package X;

import com.ss.android.ugc.tools.CukaieManifest;

/* renamed from: X.0vpy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final /* synthetic */ class C1761750vpy implements InterfaceC1761720vpv {
    public final /* synthetic */ C703870RcU LIZ;

    public /* synthetic */ C1761750vpy(C703870RcU c703870RcU) {
        this.LIZ = c703870RcU;
    }

    public final void LIZ(final InterfaceC1761730vpw interfaceC1761730vpw) {
        this.LIZ.getClass();
        C1122340fCf.LIZ("TaintSceneDetectModel", "lens_taint_scene_detect", new InterfaceC1098810eai() { // from class: X.0vpx
            @Override // X.InterfaceC1098810eai
            public final void onFail(String str) {
                interfaceC1761730vpw.onError();
                CukaieManifest.LIZJ();
            }

            @Override // X.InterfaceC1098810eai
            public final void onSuccess(String str) {
                interfaceC1761730vpw.onSuccess(str);
                CukaieManifest.LIZJ();
            }
        });
    }
}
