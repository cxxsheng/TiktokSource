package X;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Fu3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2325721Fu3 extends C14YN {
    public JSONObject LIZ = new JSONObject();
    public String LIZIZ = "";

    @Override // X.InterfaceC2325731Fu4
    public final void LJIILIIL(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
    }

    @Override // X.InterfaceC2325731Fu4
    public final void LJIILL(String str) {
        if (str == null) {
            str = "";
        }
        this.LIZIZ = str;
    }

    public final void LJIIZILJ(String monitorKey) {
        Intrinsics.checkNotNullParameter(monitorKey, "monitorKey");
        Iterator<String> itKeys = this.LIZ.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = this.LIZ.opt(next);
            if (objOpt != null) {
                Intrinsics.checkNotNull(next);
                C2325971FuS.LIZJ(objOpt, monitorKey, next);
            }
        }
        C2325971FuS.LIZJ(this.LIZIZ, monitorKey, "log_id");
        C2325971FuS.LJFF(monitorKey, "initial");
        C2325971FuS.LJFF(monitorKey, "render_start");
        C2325971FuS.LJFF(monitorKey, "render_end");
    }
}
