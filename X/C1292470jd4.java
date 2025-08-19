package X;

import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jd4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292470jd4 extends C0O4A {
    public Long LJ;
    public Long LJFF;
    public String LJI;
    public String LJII;
    public Integer LJIIIIZZ;
    public Integer LJIIIZ;

    public C1292470jd4() {
        super("ec_net_thread_priority_event");
    }

    @Override // X.C0O4A
    public final void LJ() {
        String string;
        boolean z;
        Long l = this.LJ;
        String string2 = null;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("handler_duration", string, c0dpf);
        Long l2 = this.LJFF;
        if (l2 != null) {
            string2 = l2.toString();
        }
        LIZJ("duration", string2, c0dpf);
        LIZJ("host", this.LJI, c0dpf);
        LIZJ(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, this.LJII, c0dpf);
        Integer num = this.LJIIIIZZ;
        if (num != null && Intrinsics.areEqual(num, this.LJIIIZ)) {
            z = true;
        } else {
            z = false;
        }
        LIZJ("tid_equals", String.valueOf(z), c0dpf);
    }
}
