package X;

import androidx.collection.RenamedLruCache;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.scene.Scene;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bOI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975790bOI {
    public static final RenamedLruCache<String, C1016640cSB> LIZ = new RenamedLruCache<>(20);
    public static final RenamedLruCache<String, Boolean> LIZIZ = new RenamedLruCache<>(20);

    public static C975780bOH LIZ(String baseUrl, final boolean z) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        IBuilder iBuilderAddInterceptor = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(baseUrl).addInterceptor(new Interceptor(z) { // from class: X.0cSA
            public final boolean a;
            public String b = "";
            public String c = "";
            public volatile boolean d = true;

            {
                this.a = z;
            }

            /* JADX WARN: Removed duplicated region for block: B:58:0x012a  */
            @Override // com.bytedance.retrofit2.intercept.Interceptor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.bytedance.retrofit2.SsResponse<?> intercept(com.bytedance.retrofit2.intercept.Interceptor.Chain r20) throws java.lang.Exception {
                /*
                    Method dump skipped, instructions count: 750
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1016630cSA.intercept(com.bytedance.retrofit2.intercept.Interceptor$Chain):com.bytedance.retrofit2.SsResponse");
            }

            public static void LIZ(C1016630cSA c1016630cSA, boolean z2, boolean z3, boolean z4, int i, String str, int i2) {
                if ((i2 & 1) != 0) {
                    z2 = false;
                }
                if ((i2 & 2) != 0) {
                    z3 = false;
                }
                if ((i2 & 4) != 0) {
                    z4 = false;
                }
                if ((i2 & 8) != 0) {
                    i = 0;
                }
                if ((i2 & 16) != 0) {
                    str = null;
                }
                if (c1016630cSA.d) {
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, c1016630cSA.b), TuplesKt.to("isPrefetch", String.valueOf(c1016630cSA.a)), TuplesKt.to("enterFrom", c1016630cSA.c));
                    if (c1016630cSA.a) {
                        mapMutableMapOf.put("lateRequest", String.valueOf(z4));
                        mapMutableMapOf.put("repeatRequest", String.valueOf(z3));
                    } else {
                        mapMutableMapOf.put("hasFocus", String.valueOf(z2));
                        mapMutableMapOf.put("errorCode", String.valueOf(i));
                        if (str == null) {
                            str = "";
                        }
                        mapMutableMapOf.put("errorMsg", str);
                    }
                    C1002310c54.LIZJ("life_mall_pre_request", mapMutableMapOf);
                }
            }
        });
        Intrinsics.checkNotNull(iBuilderAddInterceptor);
        return new C975780bOH(iBuilderAddInterceptor, z);
    }
}
