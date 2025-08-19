package X;

import com.bytedance.android.livesdk.gift.model.IImageTemplate;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17P8, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17P8 {
    public static IImageTemplate LIZJ;
    public static final List<String> LIZ = new ArrayList();
    public static final List<String> LIZIZ = new ArrayList();
    public static boolean LIZLLL = true;

    public static void LIZ(IImageTemplate imageTemplate) {
        Intrinsics.checkNotNullParameter(imageTemplate, "imageTemplate");
        LIZJ = imageTemplate;
        List<String> domainList = imageTemplate.getDomainList();
        if (domainList != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(domainList);
            ArrayList arrayList2 = (ArrayList) LIZIZ;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
    }
}
