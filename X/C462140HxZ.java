package X;

import java.util.Locale;

/* renamed from: X.0HxZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C462140HxZ {
    public static C462140HxZ LJ;
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";

    public static C462140HxZ LIZ() {
        if (LJ == null) {
            LJ = Locale.getDefault().toString().startsWith("zh") ? new C462140HxZ() { // from class: X.0Hxb
                {
                    this.LIZ = "您确定要取消支付吗？";
                    this.LIZIZ = "确定";
                    this.LIZJ = "取消";
                    this.LIZLLL = "提示";
                }
            } : new C462140HxZ() { // from class: X.0Hxa
                {
                    this.LIZ = "Are you sure you want to cancel the payment?";
                    this.LIZIZ = "OK";
                    this.LIZJ = "CANCEL";
                    this.LIZLLL = "Information";
                }
            };
        }
        return LJ;
    }
}
