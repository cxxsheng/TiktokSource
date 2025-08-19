package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;

@ABKey("cjpay_webview_plugin_config")
/* renamed from: X.0pHj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1509880pHj {

    @Group
    public static final C1509870pHi LIZ;

    static {
        C1509870pHi c1509870pHi = new C1509870pHi();
        c1509870pHi.LJIIIIZZ();
        c1509870pHi.LJIIIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://cashier-e.doupay.com/dypay", "https://qr.95516.com/qrcGtwWeb-web/api/pay", "http://101.231.114.222:1010/qrcGtwWeb-web/api/pay"}));
        c1509870pHi.LJII();
        c1509870pHi.LJFF(CollectionsKt__CollectionsJVMKt.listOf("https://qr.95516.com/qrcGtwWeb-web/api/userAuth"));
        C1509890pHk c1509890pHk = new C1509890pHk();
        c1509890pHk.LJ(CollectionsKt__CollectionsJVMKt.listOf("client_key"));
        c1509890pHk.LIZLLL(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("redirectUrl", "redirect_uri")));
        c1509890pHk.LIZJ(MapsKt__MapsKt.mapOf(TuplesKt.to("client_key", "awrg4o4pulohh56j"), TuplesKt.to("response_type", "code"), TuplesKt.to("scope", "login_id")));
        c1509870pHi.LJI(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("https://qr.95516.com/qrcGtwWeb-web/api/userAuth", c1509890pHk)));
        LIZ = c1509870pHi;
    }
}
