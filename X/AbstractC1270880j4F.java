package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;

/* renamed from: X.0j4F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1270880j4F {
    public static volatile C1277020jE9 LIZLLL;
    public int LIZ;
    public final Context LIZIZ;
    public final int LIZJ = 2;

    public AbstractC1270880j4F() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        this.LIZ = (int) appContextManager.getBussinessVersionCode();
        this.LIZIZ = appContextManager.getApplicationContext();
    }

    public static C1277020jE9 LIZ() {
        if (LIZLLL == null) {
            synchronized (AbstractC1270880j4F.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C1277020jE9();
                }
            }
        }
        return LIZLLL;
    }
}
