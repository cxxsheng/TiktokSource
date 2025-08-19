package X;

import android.net.Uri;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fWE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134470fWE implements InterfaceC1132390fSs {
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static final C1134470fWE LIZ = new C1134470fWE();
    public static boolean LIZLLL = true;

    public static void LJII(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", enterFrom);
        jSONObject.put("from_page", C1144030fle.LIZ.getCurrentPageName());
        EventCenter.enqueueEvent(new Event("onTaskPageVisible", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
    }

    public static void LJFF(String enterFrom) throws JSONException {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enterFrom", enterFrom);
        jSONObject.put("isTreasureShow", LIZIZ);
        EventCenter.enqueueEvent(new Event("enterGoldTaskFrom", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send enter from event to FE: ");
        sb.append(enterFrom);
        sb.append(", is treasure show: ");
        sb.append(LIZIZ);
        ALog.d("JsEventHelper", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00dc A[PHI: r6
      0x00dc: PHI (r6v1 java.lang.String) = 
      (r6v0 java.lang.String)
      (r6v0 java.lang.String)
      (r6v0 java.lang.String)
      (r6v0 java.lang.String)
      (r6v2 java.lang.String)
     binds: [B:12:0x003d, B:14:0x0043, B:22:0x0089, B:46:0x00d9, B:47:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(X.C1133120fU3 r8) {
        /*
            com.ss.android.ugc.aweme.goldbooster_api.ability.GoldService r1 = com.ss.android.ugc.aweme.goldbooster_api.ability.GoldService.INSTANCE
            java.lang.Class<X.0fSs> r0 = X.InterfaceC1132390fSs.class
            com.ss.android.ugc.aweme.goldbooster_api.ability.IGoldAbility r5 = r1.query(r0)
            X.0fSs r5 = (X.InterfaceC1132390fSs) r5
            java.lang.String r1 = "enter_from"
            java.lang.String r6 = ""
            if (r8 == 0) goto L24
            java.lang.String r0 = r8.LIZJ()
            java.util.Map r0 = X.C537801wT.LIZJ(r0)
            if (r0 == 0) goto L24
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r4 = r0.get(r1)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 != 0) goto L25
        L24:
            r4 = r6
        L25:
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            r3.put(r1, r4)
            java.lang.String r2 = "schema"
            r3.put(r2, r6)
            if (r8 == 0) goto La7
            X.0fWA r0 = X.C1134430fWA.LIZ
            java.lang.String r8 = r8.LIZLLL()
            r0.getClass()
            if (r8 == 0) goto Ldc
            int r0 = r8.length()
            if (r0 == 0) goto Ldc
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0fWu> r1 = X.C1134430fWA.LJJ
            java.lang.String r0 = "playlet"
            java.lang.Object r0 = r1.get(r0)
            X.0fWu r0 = (X.InterfaceC1134890fWu) r0
            if (r0 == 0) goto Ld1
            org.json.JSONObject r7 = r0.getAwemeInfo()
            if (r7 == 0) goto Ld1
            java.lang.String r1 = X.C1134430fWA.LIZ()
            java.lang.String r0 = "biz_param"
            r7.put(r0, r1)
            java.lang.String r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r7)
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            int r0 = r7.length()
            if (r0 <= 0) goto L89
            android.net.Uri r0 = android.net.Uri.parse(r8)
            android.net.Uri$Builder r1 = r0.buildUpon()
            java.lang.String r0 = "buildUpon(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "forward_server"
            r1.appendQueryParameter(r0, r7)
            android.net.Uri r0 = r1.build()
            java.lang.String r8 = r0.toString()
        L89:
            if (r8 == 0) goto Ldc
            com.ss.android.ugc.aweme.IProxySchemaService r0 = com.ss.android.ugc.aweme.goldbooster_api.dummy.ProxySchemaDummyServiceImpl.LIZ()
            if (r0 == 0) goto L97
            java.lang.String r1 = r0.replaceSchema(r8)
            if (r1 != 0) goto L9a
        L97:
            r1 = r8
            if (r1 == 0) goto Ld9
        L9a:
            int r0 = r1.length()
            if (r0 == 0) goto Ld9
            java.lang.String r0 = LJ(r1, r4)
            r3.put(r2, r0)
        La7:
            java.lang.String r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r3, r2)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto Lc9
            java.lang.String r1 = com.ss.android.ugc.aweme.goldbooster.manager.ProcessBarManager.LIZJ
            if (r1 == 0) goto Lc2
            com.ss.android.ugc.aweme.IProxySchemaService r0 = com.ss.android.ugc.aweme.goldbooster_api.dummy.ProxySchemaDummyServiceImpl.LIZ()
            if (r0 == 0) goto Lc2
            java.lang.String r0 = r0.replaceSchema(r1)
            if (r0 == 0) goto Lc2
            r1 = r0
        Lc2:
            java.lang.String r0 = LJ(r1, r4)
            r3.put(r2, r0)
        Lc9:
            if (r5 == 0) goto Ld0
            java.lang.String r0 = "task_page_warm_enter_v2"
            r5.sendEvent(r0, r3)
        Ld0:
            return
        Ld1:
            java.lang.String r1 = "PlayletIncentiveNetHelper"
            java.lang.String r0 = "getJumpSchema getAwemeInfo is null"
            X.C779860Ubl.LIZIZ(r1, r0)
            goto L89
        Ld9:
            if (r8 == 0) goto Ldc
            r6 = r8
        Ldc:
            java.lang.String r0 = LJ(r6, r4)
            r3.put(r2, r0)
            goto La7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1134470fWE.LJI(X.0fU3):void");
    }

    public static String LJ(String str, String str2) {
        if (str != null) {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.appendQueryParameter("enter_from", str2);
            return builderBuildUpon.build().toString();
        }
        return str;
    }

    @Override // X.InterfaceC1132390fSs
    public final void sendEvent(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        EventCenter.enqueueEvent(new Event(eventName, System.currentTimeMillis(), new DefaultXReadableMapImpl(params)));
    }
}
