package X;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EEp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2282241EEp extends C0O4A {
    public String LJ;
    public String LJFF;
    public Boolean LJI;
    public String LJII;

    public C2282241EEp() {
        super("ecom_mall_guide_bubble_show_state");
        this.LJI = Boolean.FALSE;
        this.LJII = "";
    }

    @Override // X.C0O4A
    public final void LJ() {
        String str;
        String str2 = this.LJ;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("msg_type", str2, c0dpf);
        LIZJ("msg_sub_type", this.LJFF, c0dpf);
        if (Intrinsics.areEqual(this.LJI, Boolean.TRUE)) {
            str = ProfileManager.VERSION;
        } else {
            str = "2";
        }
        LIZJ("is_show_success", str, c0dpf);
        LIZJ("show_fail_reason", this.LJII, c0dpf);
    }
}
