package X;

import android.app.NotificationManager;
import android.content.Context;
import com.ss.android.message.util.ToolUtils;
import org.json.JSONArray;

/* renamed from: X.0HaT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C447820HaT implements InterfaceC447900Hab {
    public NotificationManager LIZ;

    @Override // X.InterfaceC447900Hab
    public void LIZIZ(Context context, C449400Hd1 c449400Hd1) {
    }

    @Override // X.InterfaceC447900Hab
    public JSONArray LIZJ(Context context) {
        return new JSONArray();
    }

    @Override // X.InterfaceC447900Hab
    public boolean LIZ(int i, Context context) {
        if (ToolUtils.LIZLLL(context) != i) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC447900Hab
    public void LIZLLL(Context context, C449400Hd1 c449400Hd1) {
        C448470HbW c448470HbW;
        C447790HaQ c447790HaQLIZJ = C0HZ3.LJIJJLI.LIZJ();
        if (c447790HaQLIZJ != null) {
            c448470HbW = c447790HaQLIZJ.LJJIII;
        } else {
            c448470HbW = null;
        }
        C449390Hd0.LIZ(context, c448470HbW, c449400Hd1.LJIIJ, c449400Hd1.LIZJ, null);
    }
}
