package X;

import com.bytedance.bpea.basics.CertContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0iMc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243830iMc {
    public static final CopyOnWriteArraySet<InterfaceC1243850iMe> LIZ = new CopyOnWriteArraySet<>();

    public static void LIZ(CertContext certContext, Function2 function2) {
        boolean z;
        int i = 0;
        C1243840iMd c1243840iMd = new C1243840iMd(0, "invokeEndSuccess");
        Iterator<InterfaceC1243850iMe> it = LIZ.iterator();
        String strRelease = "";
        loop0: while (true) {
            z = false;
            while (it.hasNext()) {
                c1243840iMd = it.next().LIZ(certContext);
                if (c1243840iMd.LIZIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append('_');
                    sb.append(c1243840iMd.LIZIZ);
                    strRelease = StringBuilderCache.release(sb);
                }
                if (z || c1243840iMd.LIZIZ()) {
                    z = true;
                }
            }
        }
        if (z) {
            if (!c1243840iMd.LIZIZ()) {
                i = -1;
            }
            function2.invoke(Integer.valueOf(i), strRelease);
        }
    }
}
