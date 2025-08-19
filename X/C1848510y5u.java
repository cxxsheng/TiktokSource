package X;

import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1848510y5u implements InterfaceC1727300uwP {
    public final SharePackage LIZ;

    @Override // X.InterfaceC1727300uwP
    public List<InterfaceC1727360uwV> LIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC1727340uwT() { // from class: X.0y5t
            @Override // X.AbstractC1727340uwT
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("enter_from", this.LIZ.LIZJ());
                linkedHashMap.put("enter_method", this.LIZ.LIZLLL());
                return linkedHashMap;
            }
        });
    }

    @Override // X.InterfaceC1727300uwP
    public List<String> LIZIZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("enter_from");
        arrayList.add("enter_method");
        return arrayList;
    }

    public final String LIZJ() {
        String string = this.LIZ.getExtras().getString("enter_from");
        if (string == null) {
            return "";
        }
        return string;
    }

    public final String LIZLLL() {
        String string = this.LIZ.getExtras().getString("enter_method");
        if (string == null || string.length() == 0) {
            return "click_share_button";
        }
        return string;
    }

    public C1848510y5u(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.LIZ = sharePackage;
    }
}
