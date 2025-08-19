package X;

import com.GlobalProxyLancet;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1Dsj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2273941Dsj {
    public static void LIZ(ClassLoader classLoader, File file) throws IllegalAccessException, IllegalArgumentException {
        Object obj = C638502Ui.LIZ(classLoader.getClass(), "pathList").get(classLoader);
        List arrayList = (List) C638502Ui.LIZ(obj.getClass(), "nativeLibraryDirectories").get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList(2);
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (file.equals(it.next())) {
                it.remove();
                break;
            }
        }
        arrayList.add(0, file);
        List arrayList2 = (List) C638502Ui.LIZ(obj.getClass(), "systemNativeLibraryDirectories").get(obj);
        if (arrayList2 == null) {
            arrayList2 = new ArrayList(2);
        }
        ArrayList arrayList3 = new ArrayList(arrayList.size() + arrayList2.size() + 1);
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        C638502Ui.LIZ(obj.getClass(), "nativeLibraryPathElements").set(obj, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C638502Ui.LIZIZ(obj, "makePathElements", List.class, File.class, List.class), obj, new Object[]{arrayList3, null, new ArrayList()}));
    }
}
