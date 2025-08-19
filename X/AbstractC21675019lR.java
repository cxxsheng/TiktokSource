package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.19lR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public abstract class AbstractC21675019lR implements InterfaceC21668419kN {
    public static final Map<String, InterfaceC21668419kN> LIZJ = new ConcurrentHashMap();
    public String LIZ;
    public final List<String> LIZIZ;

    public AbstractC21675019lR() {
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logger@");
        sb.append(hashCode());
        arrayList.add(StringBuilderCache.release(sb));
    }

    public static String LJIIZILJ(String str, Object... objArr) {
        char cCharAt;
        String string;
        try {
            StringBuilder sb = new StringBuilder();
            if (objArr.length != 0 && str.contains("{}")) {
                int length = str.length();
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    char cCharAt2 = str.charAt(i);
                    if (i < length - 1) {
                        cCharAt = str.charAt(i + 1);
                    } else {
                        cCharAt = ' ';
                    }
                    if (cCharAt2 == '{' && cCharAt == '}') {
                        if (i2 < objArr.length) {
                            int i3 = i2 + 1;
                            Object obj = objArr[i2];
                            if (obj != null) {
                                string = obj.toString();
                            } else {
                                string = "";
                            }
                            sb.append(string);
                            i2 = i3;
                        }
                        i++;
                    } else {
                        sb.append(cCharAt2);
                    }
                    i++;
                }
            } else {
                sb.append(str);
            }
            return sb.toString();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.log.AbstractAppLogLogger", "for", "java/lang/Throwable", ProfileManager.VERSION);
            return str;
        }
    }

    public void LJIJ(int i, int i2, List<String> list, Throwable th, String str, Object... objArr) {
        List<String> list2;
        InterfaceC21675519lW interfaceC21675519lW;
        if (C21675219lT.LIZ.isEmpty() && ((ConcurrentHashMap) C21675219lT.LIZIZ).isEmpty()) {
            return;
        }
        C21675419lV c21675419lV = new C21675419lV();
        String str2 = this.LIZ;
        C21675619lX c21675619lX = c21675419lV.LIZ;
        c21675619lX.LIZ = str2;
        c21675619lX.LIZLLL = i;
        c21675619lX.LIZJ = i2;
        String name = ThreadMethodProxy.currentThread().getName();
        C21675619lX c21675619lX2 = c21675419lV.LIZ;
        c21675619lX2.LIZIZ = name;
        c21675619lX2.LJII = th;
        if (list != null && list.size() > 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.LIZIZ);
            arrayList.addAll(list);
            list2 = arrayList;
        } else {
            list2 = this.LIZIZ;
        }
        c21675419lV.LIZ.LJ = list2;
        String strLJIIZILJ = LJIIZILJ(str, objArr);
        C21675619lX c21675619lX3 = c21675419lV.LIZ;
        c21675619lX3.LJFF = strLJIIZILJ;
        C21675219lT.LIZ(c21675619lX3);
        String str3 = this.LIZ;
        if (str3 != null && str3.length() > 0 && (interfaceC21675519lW = (InterfaceC21675519lW) ((ConcurrentHashMap) C21675219lT.LIZIZ).get(str3)) != null) {
            interfaceC21675519lW.LIZ(c21675619lX3);
        }
    }
}
