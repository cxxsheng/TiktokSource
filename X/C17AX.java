package X;

import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.17AX, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17AX {
    public final LinkedList<JSONObject> LIZ = new LinkedList<>();
    public boolean LIZIZ;
    public C17MI LIZJ;

    public final void LIZ(C17MI c17mi) {
        C17NE<?> c17neM8;
        this.LIZIZ = true;
        this.LIZJ = c17mi;
        while (!this.LIZ.isEmpty()) {
            JSONObject jSONObjectPoll = this.LIZ.poll();
            Intrinsics.checkNotNull(jSONObjectPoll);
            C17MI c17mi2 = this.LIZJ;
            if (c17mi2 != null && (c17neM8 = c17mi2.m8()) != null) {
                c17neM8.sendJsEvent("H5_webcastNotification", jSONObjectPoll);
            }
        }
    }
}
