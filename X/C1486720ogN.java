package X;

import android.content.SharedPreferences;
import com.bytedance.android.live.core.setting.v2.update.SettingIncStrategy;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0ogN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486720ogN {
    public static final C1486720ogN LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final Map<String, InterfaceC466601kz> LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final boolean LJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1486720ogN.class, "enableInitPropsSettingCache", "getEnableInitPropsSettingCache()Z", 0);
        Reflection.property1(propertyReference1Impl);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl};
        LIZIZ = kPropertyArr;
        C1486720ogN c1486720ogN = new C1486720ogN();
        LIZ = c1486720ogN;
        LIZJ = MapsKt__MapsKt.mapOf(TuplesKt.to("storage", new InterfaceC466601kz() { // from class: X.0B7x
            @Override // X.InterfaceC466601kz
            public final JsonObject LIZ(List<String> params) {
                Intrinsics.checkNotNullParameter(params, "params");
                JsonObject jsonObject = new JsonObject();
                for (String key : params) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C1621630sBy.LJI(), "js_kv_methods_20191113", 0);
                    JsonObject jsonObject2 = new JsonObject();
                    jsonObject2.addProperty(key, sharedPreferences.getString(key, ""));
                    jsonObject.add(key, jsonObject2);
                }
                return jsonObject;
            }
        }), TuplesKt.to("setting", new C466501ky()));
        C0Q60 c0q60 = new C0Q60("enable_initial_props_setting_cache", Boolean.FALSE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)), false);
        ReadOnlyProperty readOnlyPropertyLIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        LIZLLL = readOnlyPropertyLIZ;
        LJ = ((Boolean) readOnlyPropertyLIZ.getValue(c1486720ogN, kPropertyArr[0])).booleanValue();
        SettingIncStrategy.LIZ(new InterfaceC937890aPA() { // from class: X.0ogM
            @Override // X.InterfaceC937890aPA
            public final void onSuccess() {
                C466501ky c466501ky;
                C1486720ogN.LIZ.getClass();
                InterfaceC466601kz interfaceC466601kz = C1486720ogN.LIZJ.get("setting");
                if ((interfaceC466601kz instanceof C466501ky) && (c466501ky = (C466501ky) interfaceC466601kz) != null) {
                    c466501ky.LIZ.clear();
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0043 A[Catch: all -> 0x006d, TryCatch #2 {all -> 0x006d, blocks: (B:3:0x0017, B:8:0x0031, B:11:0x0038, B:13:0x003c, B:26:0x0069, B:16:0x0043, B:21:0x005d, B:25:0x0067, B:20:0x0053, B:7:0x0027, B:18:0x0049, B:5:0x001d), top: B:52:0x0017, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.annie.param.GsonMap LIZ(android.net.Uri r14, android.net.Uri r15) {
        /*
            java.lang.String r7 = "initialProps"
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Throwable"
            java.lang.String r2 = "pa"
            java.lang.String r1 = "c.b.a.li.rev1.se.hy.com10.ini5"
            java.lang.String r0 = "scheme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            r3 = 1
            r12 = 0
            r9 = 0
            java.lang.String r0 = r14.getQueryParameter(r7)     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L43
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L26
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L26
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L26
            goto L31
        L26:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r1, r2, r5, r6)     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r0)     // Catch: java.lang.Throwable -> L6d
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L6d
        L31:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L38
            r4 = r9
        L38:
            org.json.JSONArray r4 = (org.json.JSONArray) r4     // Catch: java.lang.Throwable -> L6d
            if (r4 == 0) goto L43
            int r0 = r4.length()     // Catch: java.lang.Throwable -> L6d
            if (r0 <= 0) goto L43
            goto L69
        L43:
            java.lang.String r0 = r15.getQueryParameter(r7)     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L65
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L52
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L52
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L52
            goto L5d
        L52:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r1, r2, r5, r6)     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r0)     // Catch: java.lang.Throwable -> L6d
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L6d
        L5d:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L67
            r4 = r9
            goto L67
        L65:
            r4 = r9
            goto L69
        L67:
            org.json.JSONArray r4 = (org.json.JSONArray) r4     // Catch: java.lang.Throwable -> L6d
        L69:
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L6d
            goto L78
        L6d:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r1, r2, r5, r6)
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r4)
        L78:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
            if (r0 == 0) goto L7f
            r4 = r9
        L7f:
            org.json.JSONArray r4 = (org.json.JSONArray) r4
            if (r4 != 0) goto L84
            return r9
        L84:
            r0 = 448(0x1c0, float:6.28E-43)
            kotlin.jvm.internal.AFLambdaS328S0000000_30 r0 = kotlin.jvm.internal.AFLambdaS328S0000000_30.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS328S0000000_30 r0 = (kotlin.jvm.internal.AFLambdaS328S0000000_30) r0
            kotlin.Lazy r8 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            int r5 = r4.length()
            r2 = 0
        L95:
            if (r2 >= r5) goto Ldb
            java.lang.String r10 = r4.optString(r2)
            java.lang.String r0 = "optString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)
            java.lang.String r0 = ":"
            java.lang.String[] r11 = new java.lang.String[]{r0}
            r14 = 6
            r15 = 0
            r13 = r12
            java.util.List r7 = kotlin.text.StringsKt.split$default(r10, r11, r12, r13, r14, r15)
            java.lang.Object r6 = r7.get(r12)
            java.lang.String r6 = (java.lang.String) r6
            java.util.Map<java.lang.String, X.01kz> r0 = X.C1486720ogN.LIZJ
            java.lang.Object r1 = r0.get(r6)
            X.01kz r1 = (X.InterfaceC466601kz) r1
            if (r1 == 0) goto Ld8
            int r0 = r7.size()
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r3, r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.slice(r7, r0)
            com.google.gson.JsonObject r1 = r1.LIZ(r0)
            if (r1 == 0) goto Ld8
            java.lang.Object r0 = r8.getValue()
            com.google.gson.JsonObject r0 = (com.google.gson.JsonObject) r0
            r0.add(r6, r1)
        Ld8:
            int r2 = r2 + 1
            goto L95
        Ldb:
            boolean r0 = r8.isInitialized()
            if (r0 != 0) goto Le2
            return r9
        Le2:
            java.lang.Object r0 = r8.getValue()
            com.google.gson.JsonObject r0 = (com.google.gson.JsonObject) r0
            com.bytedance.android.annie.param.GsonMap r0 = com.bytedance.android.annie.param.UtilsKt.LJIIIIZZ(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1486720ogN.LIZ(android.net.Uri, android.net.Uri):com.bytedance.android.annie.param.GsonMap");
    }
}
