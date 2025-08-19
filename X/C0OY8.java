package X;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import java.util.Map;

/* renamed from: X.0OY8, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OY8 implements InterfaceC19884712kM<C0OR9> {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ Map LIZJ;
    public final /* synthetic */ Map LIZLLL;
    public final /* synthetic */ String LJ;

    @Override // X.InterfaceC19884712kM
    public final C21386718g2<C0OR9> execute() {
        FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
        if (C624970OWm.LJII()) {
            filterNullArrayList.add(C19884912kO.LIZ("sec_author_id", this.LIZ));
        } else {
            filterNullArrayList.add(C19884912kO.LIZ("author_id", this.LIZIZ));
        }
        Map map = this.LIZJ;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                filterNullArrayList.add(C19884912kO.LIZ((String) entry.getKey(), (String) entry.getValue()));
            }
        }
        FilterNullArrayList filterNullArrayList2 = new FilterNullArrayList();
        Map map2 = this.LIZLLL;
        if (map2 != null) {
            for (Map.Entry entry2 : map2.entrySet()) {
                filterNullArrayList2.add(C19884912kO.LIZ((String) entry2.getKey(), (String) entry2.getValue()));
            }
        }
        Map<String, String> mapLIZ = C19884412kJ.LIZ(filterNullArrayList);
        String str = this.LJ;
        C0OYE.LIZ(str, filterNullArrayList);
        String strLIZ = C0OY7.LIZ(str, filterNullArrayList);
        C2214511Bf4.LIZIZ(strLIZ, "post", filterNullArrayList);
        return C0OY9.LIZJ((ECApiData) C0OY9.LJII(C19884012kF.LIZIZ(strLIZ, filterNullArrayList, true, filterNullArrayList2), C0OR9.class), mapLIZ, null);
    }

    public C0OY8(String str, String str2, String str3, Map map, Map map2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = map;
        this.LIZLLL = map2;
        this.LJ = str3;
    }
}
