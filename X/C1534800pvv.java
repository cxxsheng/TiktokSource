package X;

import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.service.base.IRouterAbilityProvider;
import com.bytedance.ies.bullet.service.sdk.param.LaunchMode;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pvv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534800pvv {
    public static final /* synthetic */ int LIZ = 0;

    public static C1534820pvx LIZJ(BulletContext bulletContext) {
        if (bulletContext != null) {
            return new C1534820pvx(bulletContext.getSchemaModelUnion().LIZ, LaunchMode.MODE_UNSPECIFIED);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.bytedance.ies.bullet.core.BulletContext r19, com.bytedance.ies.bullet.base.utils.logger.LoggerContext r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 647
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1534800pvv.LIZ(com.bytedance.ies.bullet.core.BulletContext, com.bytedance.ies.bullet.base.utils.logger.LoggerContext):boolean");
    }

    public static boolean LIZIZ(String str, IRouterAbilityProvider iRouterAbilityProvider, String str2, List list) {
        boolean z;
        String str3 = str;
        LoggerContext loggerContext = new LoggerContext();
        if (str3 == null) {
            str3 = "";
        }
        loggerContext.pushStage("session_id", str3);
        char c = 2;
        char c2 = 3;
        if (list != null) {
            Iterator it = list.iterator();
            z = false;
            while (it.hasNext()) {
                IRouterAbilityProvider iRouterAbilityProvider2 = (IRouterAbilityProvider) it.next();
                String bulletTag = iRouterAbilityProvider2.getBulletTag();
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                Pair[] pairArr = new Pair[5];
                pairArr[0] = TuplesKt.to("bid", iRouterAbilityProvider2.getBid());
                pairArr[1] = TuplesKt.to("bulletTag", iRouterAbilityProvider.getBulletTag());
                pairArr[c] = TuplesKt.to("url", String.valueOf(iRouterAbilityProvider.getSchema()));
                pairArr[c2] = TuplesKt.to("RouterAbilityProvider", iRouterAbilityProvider2);
                pairArr[4] = TuplesKt.to("bulletTag", bulletTag);
                hybridLogger.i("forEach closeAffinity", "XRouter", MapsKt__MapsKt.mapOf(pairArr), loggerContext);
                if (!Intrinsics.areEqual(iRouterAbilityProvider2, iRouterAbilityProvider) && Intrinsics.areEqual(str2, bulletTag)) {
                    hybridLogger.i("XRouter", "do closeAffinity", MapsKt__MapsKt.mapOf(TuplesKt.to("bid", iRouterAbilityProvider2.getBid()), TuplesKt.to("bulletTag", iRouterAbilityProvider.getBulletTag()), TuplesKt.to("url", String.valueOf(iRouterAbilityProvider.getSchema())), TuplesKt.to("RouterAbilityProvider", iRouterAbilityProvider2), TuplesKt.to("bulletTag", bulletTag)), loggerContext);
                    iRouterAbilityProvider2.close();
                    z = true;
                }
                c = 2;
                c2 = 3;
            }
        } else {
            z = false;
        }
        HybridLogger.INSTANCE.i("XRouter", "closeAffinity result", MapsKt__MapsKt.mapOf(TuplesKt.to("bulletTag", iRouterAbilityProvider.getBulletTag()), TuplesKt.to("url", String.valueOf(iRouterAbilityProvider.getSchema())), TuplesKt.to("result", Boolean.valueOf(z))), loggerContext);
        return z;
    }
}
