package X;

import java.util.HashMap;

/* renamed from: X.12HT, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12HT {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Throwable th) {
        HashMap map = new HashMap();
        map.put("error_msg", String.valueOf(th.getMessage()));
        map.put("error_class", th.getClass().toString());
        C19769412Gj.LIZJ("Exception", map);
    }
}
