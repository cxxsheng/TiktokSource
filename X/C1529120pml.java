package X;

import android.net.Uri;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.interaction.predefine.fileLoader.MetaFileLoader;
import com.bytedance.ies.bullet.service.base.IPreLoadServiceKt;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0pml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529120pml {
    public static InterfaceC1529130pmm LIZ;
    public static final ConcurrentHashMap<String, C406020FpF> LIZIZ = new ConcurrentHashMap<>();

    public static List LIZIZ(String str) {
        C822880W9r c822880W9r;
        JSONObject jSONObject;
        JSONArray jSONArrayOptJSONArray;
        if (str == null) {
            return null;
        }
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null) {
            c822880W9r = (C822880W9r) iBulletSettingsService.obtainSettings(C822880W9r.class);
        } else {
            c822880W9r = null;
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getWasmDisableConfig configKey:");
        sb.append(str);
        sb.append(",wasmDisableList:");
        sb.append((Object) null);
        hybridLogger.i("XPredefine", StringBuilderCache.release(sb), null, null);
        if (c822880W9r == null || (jSONObject = c822880W9r.LIZ) == null || jSONObject.optJSONArray(str) == null || (jSONArrayOptJSONArray = c822880W9r.LIZ.optJSONArray(str)) == null) {
            return null;
        }
        return IPreLoadServiceKt.toStringList(jSONArrayOptJSONArray);
    }

    public static void LIZJ(Uri uri, C1529200pmt c1529200pmt) {
        String str = C518380KEn.d;
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "decodeUri.toString()");
        C518380KEn.d = string;
        C518390KEo c518390KEo = new C518390KEo();
        HashMap<String, C518390KEo> map = C518380KEn.e;
        String string2 = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "decodeUri.toString()");
        map.put(string2, c518390KEo);
        Boolean bool = c1529200pmt.LIZJ;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            LIZ = new MetaFileLoader(c1529200pmt);
            c518390KEo.LIZ = true;
            c518390KEo.LIZIZ = true;
            c518390KEo.LIZJ.clear();
            return;
        }
        c518390KEo.LIZIZ = Intrinsics.areEqual(c1529200pmt.LIZJ, bool2);
        c518390KEo.LIZ = true;
        c518390KEo.LIZJ.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.net.Uri r12, java.util.List r13) {
        /*
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "matchRule"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            boolean r0 = r13.isEmpty()
            if (r0 == 0) goto L15
            X.0pmm r0 = X.C1529120pml.LIZ
            if (r0 != 0) goto L15
            return
        L15:
            java.lang.String r0 = "predefine_config"
            java.lang.String r0 = com.bytedance.ies.bullet.service.router.RouterServiceKt.getQueryParameterSafely(r12, r0)
            java.util.List r2 = LIZIZ(r0)
            java.util.Iterator r5 = r13.iterator()
        L23:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L80
            java.lang.Object r7 = r5.next()
            java.lang.String r7 = (java.lang.String) r7
            if (r2 == 0) goto L7e
            boolean r1 = r2.contains(r7)
            r0 = 1
            if (r1 != r0) goto L7e
        L38:
            java.lang.String r3 = "uri.toString()"
            if (r0 == 0) goto L69
            X.0pmw r6 = new X.0pmw
            r8 = -1
            java.lang.String r10 = ""
            r11 = 1
            r6.<init>(r7, r8, r10, r11)
            java.util.HashMap<java.lang.String, X.0KEo> r4 = X.C518380KEn.e
            java.lang.String r0 = r12.toString()
            java.lang.Object r1 = r4.get(r0)
            X.0KEo r1 = (X.C518390KEo) r1
            if (r1 != 0) goto L59
            X.0KEo r1 = new X.0KEo
            r1.<init>()
        L59:
            java.util.ArrayList<X.0pmw> r0 = r1.LIZJ
            r0.add(r6)
            java.lang.String r0 = r12.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            r4.put(r0, r1)
            goto L23
        L69:
            X.0pmm r1 = X.C1529120pml.LIZ
            if (r1 != 0) goto L73
            java.lang.String r0 = "fileLoader"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r1 = 0
        L73:
            java.lang.String r0 = r12.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            r1.LIZ(r7, r0)
            goto L23
        L7e:
            r0 = 0
            goto L38
        L80:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1529120pml.LIZ(android.net.Uri, java.util.List):void");
    }
}
