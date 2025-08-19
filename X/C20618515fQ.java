package X;

import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15fQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20618515fQ {
    public static void LIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!C326750Ckg.LIZ()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((ArrayList) C15ZJ.LIZ((InFeedProductV2) it.next())).iterator();
            while (it2.hasNext()) {
                C0OL7.LIZLLL(new C0OL7(((C15WD) it2.next()).LIZIZ, new C1886380z4z("ec_mall_infeed", "mall_infeed_product_image")));
            }
        }
    }
}
