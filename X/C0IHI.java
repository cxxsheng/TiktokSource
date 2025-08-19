package X;

import android.app.Application;
import android.text.TextUtils;
import java.util.HashMap;

/* renamed from: X.0IHI, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0IHI {
    public final Application LIZ;
    public final HashMap<String, C0IHK> LIZIZ = new HashMap<>();

    public C0IHI(Application application) {
        if (application != null) {
            this.LIZ = application;
            return;
        }
        throw new RuntimeException("Godzilla init, application is null");
    }

    public final void LIZ(C0IHK c0ihk) {
        String strLIZIZ = c0ihk.LIZIZ();
        if (!TextUtils.isEmpty(strLIZIZ)) {
            if (this.LIZIZ.get(strLIZIZ) == null) {
                this.LIZIZ.put(strLIZIZ, c0ihk);
                return;
            }
            throw new RuntimeException(String.format("%s plugin is already exist", strLIZIZ));
        }
        throw new RuntimeException(String.format("%s plugin name is null", c0ihk.getClass().getName()));
    }
}
