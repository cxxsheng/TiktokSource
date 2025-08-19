package X;

import com.bytedance.common.profilesdk.ProfileManager;

/* renamed from: X.15hO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20630715hO extends C0O4A {
    public boolean LJ;
    public boolean LJFF;

    public C20630715hO() {
        super("kol_request_cache_event");
    }

    @Override // X.C0O4A
    public final void LJ() {
        String str;
        boolean z = this.LJ;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("hit_cache", str, c0dpf);
        if (!this.LJFF) {
            str2 = "0";
        }
        LIZJ("is_preload", str2, c0dpf);
    }
}
