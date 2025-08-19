package X;

import com.bytedance.kmp.launcher.GatewayHttpImpl;
import com.bytedance.multi.rpc.infz.IRpcInitService;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GLa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2334871GLa implements IRpcInitService {
    @Override // com.bytedance.multi.rpc.infz.IRpcInitService
    public final C1GLZ init() {
        C1GLV c1glv = new C1GLV();
        c1glv.LIZ = "aweme.snssdk.com";
        Map<String, String> baseUrlMap = MapsKt__MapsKt.mapOf(TuplesKt.to("PassportApiService", "ma.zijieapi.com"), TuplesKt.to("CommentService", "ma.zijieapi.com"), TuplesKt.to("OpenApiService", "ma.zijieapi.com"), TuplesKt.to("SubscribeNotificationService", "ma.zijieapi.com"), TuplesKt.to("HistoryApiService", "ma.zijieapi.com"), TuplesKt.to("TmaOpenAPiService", "ma.zijieapi.com"), TuplesKt.to("EffectApiService", "effect.snssdk.com"));
        Intrinsics.checkNotNullParameter(baseUrlMap, "baseUrlMap");
        c1glv.LIZIZ = baseUrlMap;
        C1GLZ c1glz = new C1GLZ(c1glv.LIZ, c1glv.LIZIZ, new GatewayHttpImpl());
        System.out.println((Object) "IRpcInitService init by SPI");
        return c1glz;
    }
}
