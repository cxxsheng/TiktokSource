package X;

import android.text.TextUtils;
import com.bytedance.applog.AppLog;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.19jV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21663019jV {
    public static final /* synthetic */ int LIZ = 0;

    public static C21664919jo LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator it = ((CopyOnWriteArrayList) C21664919jo.LJJZ).iterator();
        while (it.hasNext()) {
            C21664919jo c21664919jo = (C21664919jo) it.next();
            if (str.equals(c21664919jo.LJIIIIZZ)) {
                return c21664919jo;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.19jW] */
    public static boolean LIZJ(final String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        ?? r2 = new Object() { // from class: X.19jW
            public final boolean LIZ(C21664919jo c21664919jo) {
                return str.equals(c21664919jo.LJIIIIZZ);
            }
        };
        Iterator it = ((CopyOnWriteArrayList) C21664919jo.LJJZ).iterator();
        while (it.hasNext()) {
            if (r2.LIZ((C21664919jo) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static String LIZIZ(InterfaceC21665219jr interfaceC21665219jr, String str) {
        if (AppLog.getInstance() != interfaceC21665219jr) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_");
            sb.append(interfaceC21665219jr.getAppId());
            return StringBuilderCache.release(sb);
        }
        return str;
    }
}
