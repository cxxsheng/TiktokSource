package X;

import com.bytedance.android.ec.window.base.common.datachannel.ECWindowProductForm;
import com.bytedance.android.ec.window.base.common.datachannel.ECWindowSourceMethod;
import com.bytedance.android.ec.window.base.common.datachannel.ECWindowStoreType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nn7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608540Nn7 {
    public final ECWindowStoreType LIZ;
    public final ECWindowSourceMethod LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final ECWindowProductForm LJ;
    public final String LJFF;
    public final String LJI;
    public final Map<String, String> LJII;

    public C608540Nn7(ECWindowStoreType store_type, ECWindowSourceMethod source_method, ECWindowProductForm product_form, String kolId, String secKolId, Map map) {
        Intrinsics.checkNotNullParameter(store_type, "store_type");
        Intrinsics.checkNotNullParameter(source_method, "source_method");
        Intrinsics.checkNotNullParameter(product_form, "product_form");
        Intrinsics.checkNotNullParameter(kolId, "kolId");
        Intrinsics.checkNotNullParameter(secKolId, "secKolId");
        this.LIZ = store_type;
        this.LIZIZ = source_method;
        this.LIZJ = "store_page";
        this.LIZLLL = "product_card";
        this.LJ = product_form;
        this.LJFF = kolId;
        this.LJI = secKolId;
        this.LJII = map;
    }
}
