package X;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0TVH, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TVH {
    public static final C0TVH LIZ = new C0TVH();

    public static ArrayList LIZ(String srcDir) {
        Intrinsics.checkNotNullParameter(srcDir, "srcDir");
        File[] fileArrListFiles = new File(srcDir).listFiles();
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(fileArrListFiles);
        ArrayList arrayList2 = new ArrayList();
        for (File file : fileArrListFiles) {
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) absolutePath, (CharSequence) "custom_sticker", false, 2, (Object) null)) {
                arrayList2.add(file);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(((File) it.next()).getAbsolutePath());
        }
        return arrayList;
    }
}
