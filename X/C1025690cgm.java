package X;

import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cgm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1025690cgm extends C0O4A {
    public String LJ;
    public String LJFF;
    public String LJI;
    public Long LJII;
    public String LJIIIIZZ;
    public Integer LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public Integer LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;

    static {
        new Object() { // from class: X.0chG
        };
    }

    @Override // X.C0O4A
    public final void LJ() {
        String string;
        String string2;
        String str = this.LJ;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("group_id", str, c0dpf);
        LIZJ("author_id", this.LJFF, c0dpf);
        LIZJ("commodity_id", this.LJI, c0dpf);
        Long l = this.LJII;
        String string3 = null;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        LIZJ("commodity_type", string, c0dpf);
        LIZJ("enter_from", this.LJIIIIZZ, c0dpf);
        Integer num = this.LJIIIZ;
        if (num != null) {
            string2 = num.toString();
        } else {
            string2 = null;
        }
        LIZJ("follow_status", string2, c0dpf);
        LIZJ("ecom_entrance_form", this.LJIIJ, c0dpf);
        LIZJ("product_id", this.LJIIJJI, c0dpf);
        LIZJ("request_id", this.LJIIL, c0dpf);
        LIZJ("content_type", this.LJIILIIL, c0dpf);
        Integer num2 = this.LJIILJJIL;
        if (num2 != null) {
            string3 = num2.toString();
        }
        LIZJ("is_selling_pt", string3, c0dpf);
        LIZJ("selling_pt_info", this.LJIILL, c0dpf);
        LIZJ(Scene.SCENE_SERVICE, this.LJIILLIIL, c0dpf);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1025690cgm(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
