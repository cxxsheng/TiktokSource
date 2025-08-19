package X;

import com.ss.android.ugc.aweme.im.abtest.IMHamletImageShareSetting;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848530y5w extends C1848510y5u {
    @Override // X.C1848510y5u, X.InterfaceC1727300uwP
    public final List<InterfaceC1727360uwV> LIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC1727340uwT() { // from class: X.0y5v
            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (IMHamletImageShareSetting.LIZ()) {
                    String string = this.LIZ.LIZ.getExtras().getString("enter_panel_from");
                    if (string == null) {
                        string = this.LIZ.LIZJ();
                    }
                    linkedHashMap.put("enter_panel_from", string);
                    String string2 = this.LIZ.LIZ.getExtras().getString("enter_panel_method");
                    if (string2 == null) {
                        string2 = this.LIZ.LIZLLL();
                    }
                    linkedHashMap.put("enter_panel_method", string2);
                    return linkedHashMap;
                }
                linkedHashMap.put("enter_panel_from", this.LIZ.LIZJ());
                linkedHashMap.put("enter_panel_method", this.LIZ.LIZLLL());
                return linkedHashMap;
            }
        });
    }

    @Override // X.C1848510y5u, X.InterfaceC1727300uwP
    public final List<String> LIZIZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("enter_panel_from");
        arrayList.add("enter_panel_method");
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1848530y5w(SharePackage sharePackage) {
        super(sharePackage);
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }
}
