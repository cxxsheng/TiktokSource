package X;

import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import java.util.concurrent.Callable;

/* renamed from: X.0l3e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final /* synthetic */ class CallableC1347390l3e implements Callable {
    public final /* synthetic */ C1344260kyb a;
    public final /* synthetic */ InterfaceC1344270kyc b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;

    public /* synthetic */ CallableC1347390l3e(C1344260kyb c1344260kyb, InterfaceC1344270kyc interfaceC1344270kyc, int i, String str) {
        this.a = c1344260kyb;
        this.b = interfaceC1344270kyc;
        this.c = i;
        this.d = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        String str2;
        C1344260kyb c1344260kyb = this.a;
        InterfaceC1344270kyc interfaceC1344270kyc = this.b;
        int i = this.c;
        String str3 = this.d;
        c1344260kyb.getClass();
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(C1184410gom.LIZ(c1344260kyb.itemView));
        if (c1344260kyb.h == 1) {
            if (c1344260kyb.e) {
                str2 = "photo_album";
            } else {
                str2 = "photo_tool";
            }
            searchResultClickMobEventLIZIZ.LJZ(str2);
        }
        if (c1344260kyb.e) {
            str = "album";
        } else {
            str = "tool";
        }
        searchResultClickMobEventLIZIZ.LJLLJ(str);
        searchResultClickMobEventLIZIZ.LJLLILLLL(interfaceC1344270kyc.id());
        searchResultClickMobEventLIZIZ.LJLJL(Integer.valueOf(i));
        searchResultClickMobEventLIZIZ.LJLJLJ(interfaceC1344270kyc.name());
        searchResultClickMobEventLIZIZ.LJJI("aladdin_button_type", str3);
        searchResultClickMobEventLIZIZ.LJZI(str3);
        searchResultClickMobEventLIZIZ.LJLI(c1344260kyb.f);
        searchResultClickMobEventLIZIZ.appendExtraParams(C02JM.LIZ(c1344260kyb.i));
        searchResultClickMobEventLIZIZ.post();
        return null;
    }
}
