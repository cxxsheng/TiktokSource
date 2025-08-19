package X;

import android.text.TextUtils;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0izP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267880izP {
    public final Map<String, C1267870izO<AbstractC1267890izQ<?>>> LIZ = new ConcurrentHashMap();
    public volatile C1267870izO<AbstractC1267890izQ<?>> LIZIZ;
    public volatile C1267870izO<AbstractC1267890izQ<?>> LIZJ;

    public static boolean LIZJ(String str) {
        if (!TextUtils.isEmpty(str) && !"0".equals(str)) {
            return true;
        }
        return false;
    }

    public final C1267870izO<AbstractC1267890izQ<?>> LIZIZ(String str) {
        if (LIZJ(str)) {
            return (C1267870izO) ((ConcurrentHashMap) this.LIZ).get(str);
        }
        return this.LIZIZ;
    }

    public static C1267870izO LIZ(C1267870izO c1267870izO, String str) {
        if (str != null) {
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.push(c1267870izO);
            while (!arrayDeque.isEmpty()) {
                C1267870izO c1267870izO2 = (C1267870izO) arrayDeque.pop();
                if (str.equals(c1267870izO2.LIZJ.LIZIZ)) {
                    return c1267870izO2;
                }
                Iterator it = ((CopyOnWriteArrayList) c1267870izO2.LIZIZ).iterator();
                while (it.hasNext()) {
                    arrayDeque.push(it.next());
                }
            }
            return null;
        }
        return null;
    }
}
