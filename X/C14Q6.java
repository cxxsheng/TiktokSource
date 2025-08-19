package X;

import android.app.Dialog;
import com.bytedance.ies.xelement.overlay.ng.LynxOverlayDialogNG;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Q6, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14Q6 {
    public static final List<C14Q7> LIZ = new ArrayList();
    public static int LIZIZ;

    static {
        C14Q9.LIZ.LIZ = new C14Q4() { // from class: X.14Q5
            @Override // X.C14Q4
            public final ArrayList<Dialog> LIZ() {
                return C14Q6.LIZIZ();
            }

            @Override // X.C14Q4
            public final ArrayList<Integer> LIZIZ() {
                List<C14Q7> list = C14Q6.LIZ;
                ArrayList<Integer> arrayList = new ArrayList<>();
                Iterator it = ((ArrayList) C14Q6.LIZ).iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((C14Q7) it.next()).LIZIZ.getSign()));
                }
                return arrayList;
            }
        };
    }

    public static ArrayList LIZIZ() {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) LIZ).iterator();
        while (it.hasNext()) {
            arrayList.add(((C14Q7) it.next()).LIZIZ);
        }
        return arrayList;
    }

    public static String LIZ(LynxOverlayDialogNG dialogNG) {
        Intrinsics.checkNotNullParameter(dialogNG, "dialogNG");
        StringBuilder sb = new StringBuilder("default_overlay_id_");
        int i = LIZIZ;
        LIZIZ = i + 1;
        sb.append(i);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(DEFAULT_OV… sCurrentId++).toString()");
        ((ArrayList) LIZ).add(0, new C14Q7(string, dialogNG));
        return string;
    }

    public static void LIZJ(String str) {
        if (str != null) {
            Iterator it = ((ArrayList) LIZ).iterator();
            while (it.hasNext()) {
                C14Q7 c14q7 = (C14Q7) it.next();
                if (Intrinsics.areEqual(c14q7.LIZ, str)) {
                    ((ArrayList) LIZ).remove(c14q7);
                    return;
                }
            }
        }
    }
}
