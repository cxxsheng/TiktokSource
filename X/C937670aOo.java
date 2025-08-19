package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;

/* renamed from: X.0aOo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937670aOo {
    public boolean LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public long LJ;
    public final Context LJFF;
    public String LJI;
    public String LJII;
    public int LJIIIIZZ;
    public String LJIIIZ;
    public Bundle LJIIJ;

    public final String LIZ() {
        if (this.LIZ) {
            return "push";
        }
        if (TextUtils.equals("share_alert", this.LJII)) {
            return "share_alert";
        }
        if (TextUtils.equals("live_reflow", this.LJII)) {
            return "live_reflow";
        }
        return "webview";
    }

    public final String LIZIZ() {
        if (this.LIZ) {
            return "push";
        }
        if (TextUtils.equals("share_alert", this.LJII)) {
            int i = this.LJIIIIZZ;
            if (i == 31) {
                return "live_take_page";
            }
            if (i == 5) {
                return "token";
            }
            return "";
        }
        return "";
    }

    public C937670aOo(Context context) {
        this.LJFF = context;
    }
}
