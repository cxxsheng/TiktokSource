package X;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.1BQP, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BQP {
    public static final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf("local_test", "integration", "douyin_outer_test", "lark_inhouse", "outer_test");
    public static final ArrayList<String> LIZIZ = CollectionsKt__CollectionsKt.arrayListOf("gray", "grey");

    @JvmStatic
    public static final TabRouteConfig LIZ() {
        String str = "";
        return new TabRouteConfig(str, str, str, 0);
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        String channel = AppContextManager.INSTANCE.getChannel();
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = channel.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return LIZIZ.contains(lowerCase);
    }

    @JvmStatic
    public static final boolean LJ() {
        String channel = AppContextManager.INSTANCE.getChannel();
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = channel.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return LIZ.contains(lowerCase);
    }

    @JvmStatic
    public static final Bundle LJIIIZ(TabRouteConfig tabRouteConfig) {
        Intrinsics.checkNotNullParameter(tabRouteConfig, "<this>");
        Bundle bundle = new Bundle();
        LJI(tabRouteConfig, bundle);
        return bundle;
    }

    @JvmStatic
    public static final String LIZJ(Intent intent) {
        if (intent == null) {
            return "";
        }
        if (intent.getData() != null && String.valueOf(intent.getData()).length() != 0) {
            return String.valueOf(intent.getData());
        }
        String stringExtra = intent.getStringExtra("uri_string");
        if (stringExtra == null) {
            String stringExtra2 = intent.getStringExtra("hp_original_uri");
            if (stringExtra2 == null) {
                return "";
            }
            return stringExtra2;
        }
        return stringExtra;
    }

    @JvmStatic
    public static final boolean LJFF(Intent intent) {
        if (intent == null) {
            return false;
        }
        if ((intent.getIntExtra("tab", -1) < 0 && TextUtils.isEmpty(intent.getStringExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB"))) || !TextUtils.isEmpty(intent.getStringExtra("route_cid"))) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0044 A[PHI: r6
      0x0044: PHI (r6v3 java.lang.String) = (r6v0 java.lang.String), (r6v4 java.lang.String) binds: [B:30:0x0042, B:28:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004c A[PHI: r6
      0x004c: PHI (r6v2 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String) binds: [B:30:0x0042, B:32:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.gateway.TabRouteConfig LJII(android.os.Bundle r15) {
        /*
            java.lang.String r11 = "enter_from"
            java.lang.String r14 = ""
            if (r15 == 0) goto Lc
            java.lang.String r8 = r15.getString(r11)
            if (r8 != 0) goto Ld
        Lc:
            r8 = r14
        Ld:
            java.lang.String r10 = "enter_method"
            if (r15 == 0) goto L17
            java.lang.String r9 = r15.getString(r10)
            if (r9 != 0) goto L18
        L17:
            r9 = r14
        L18:
            java.lang.String r13 = "hp_route_cid"
            if (r15 == 0) goto L22
            java.lang.String r7 = r15.getString(r13)
            if (r7 != 0) goto L23
        L22:
            r7 = r14
        L23:
            int r0 = r7.length()
            if (r0 != 0) goto L52
            r0 = 1
        L2a:
            java.lang.String r12 = "route_cid"
            if (r0 == 0) goto L37
            if (r15 == 0) goto L36
            java.lang.String r7 = r15.getString(r12)
            if (r7 != 0) goto L37
        L36:
            r7 = r14
        L37:
            if (r15 == 0) goto L41
            java.lang.String r0 = "hp_original_uri"
            java.lang.String r6 = r15.getString(r0)
            if (r6 != 0) goto L44
        L41:
            r6 = r14
            if (r15 == 0) goto L4c
        L44:
            java.lang.String r0 = "hp_intent_extra_bundle"
            android.os.Bundle r5 = r15.getBundle(r0)
            if (r5 != 0) goto L54
        L4c:
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            goto L54
        L52:
            r0 = 0
            goto L2a
        L54:
            android.net.Uri r1 = android.net.Uri.parse(r6)     // Catch: java.lang.Exception -> L59
            goto L66
        L59:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.gateway.TabTrafficGatewayUtil"
            java.lang.String r0 = "tabRouteConfigFromBundle"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            r1 = 0
        L66:
            int r0 = r7.length()
            if (r0 != 0) goto L84
            if (r1 == 0) goto L74
            java.lang.String r7 = com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt.getQueryParameterSafely(r1, r13)
            if (r7 != 0) goto L75
        L74:
            r7 = r14
        L75:
            int r0 = r7.length()
            if (r0 != 0) goto L84
            if (r1 == 0) goto L83
            java.lang.String r7 = com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt.getQueryParameterSafely(r1, r12)
            if (r7 != 0) goto L84
        L83:
            r7 = r14
        L84:
            int r0 = r8.length()
            if (r0 != 0) goto L93
            if (r1 == 0) goto L92
            java.lang.String r8 = com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt.getQueryParameterSafely(r1, r11)
            if (r8 != 0) goto L93
        L92:
            r8 = r14
        L93:
            int r0 = r9.length()
            if (r0 != 0) goto La3
            if (r1 == 0) goto La2
            java.lang.String r0 = com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt.getQueryParameterSafely(r1, r10)
            if (r0 == 0) goto La2
            r14 = r0
        La2:
            r9 = r14
        La3:
            com.ss.android.ugc.aweme.gateway.TabRouteConfig r0 = new com.ss.android.ugc.aweme.gateway.TabRouteConfig
            if (r15 != 0) goto Lac
            android.os.Bundle r15 = new android.os.Bundle
            r15.<init>()
        Lac:
            r0.<init>(r8, r9, r7, r15)
            r0.e = r6
            r0.f = r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1BQP.LJII(android.os.Bundle):com.ss.android.ugc.aweme.gateway.TabRouteConfig");
    }

    @JvmStatic
    public static final TabRouteConfig LJIIIIZZ(Intent intent) {
        Uri uri;
        boolean z;
        String queryParameterSafely;
        if (intent == null) {
            return LIZ();
        }
        TabRouteConfig tabRouteConfig = (TabRouteConfig) intent.getParcelableExtra("hp_route_config");
        if (tabRouteConfig != null) {
            return tabRouteConfig;
        }
        String strLIZJ = LIZJ(intent);
        try {
            uri = Uri.parse(strLIZJ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.gateway.TabTrafficGatewayUtil", "tabRouteConfigFromIntent", "java/lang/Exception", ProfileManager.VERSION);
            uri = null;
        }
        String stringExtra = intent.getStringExtra("hp_route_cid");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        int i = 0;
        if (stringExtra.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && (stringExtra = intent.getStringExtra("route_cid")) == null) {
            stringExtra = "";
        }
        if (stringExtra.length() == 0) {
            if (uri == null || (stringExtra = SchemaUtilsKt.getQueryParameterSafely(uri, "hp_route_cid")) == null) {
                stringExtra = "";
            }
            if (stringExtra.length() == 0 && (uri == null || (stringExtra = SchemaUtilsKt.getQueryParameterSafely(uri, "route_cid")) == null)) {
                stringExtra = "";
            }
        }
        String stringExtra2 = intent.getStringExtra("enter_from");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        if (stringExtra2.length() == 0 && (uri == null || (stringExtra2 = SchemaUtilsKt.getQueryParameterSafely(uri, "enter_from")) == null)) {
            stringExtra2 = "";
        }
        String stringExtra3 = intent.getStringExtra("enter_method");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        if (stringExtra3.length() == 0) {
            if (uri != null && (queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "enter_method")) != null) {
                str = queryParameterSafely;
            }
            stringExtra3 = str;
        }
        TabRouteConfig tabRouteConfig2 = new TabRouteConfig(stringExtra2, stringExtra3, stringExtra, i);
        Intrinsics.checkNotNullParameter(strLIZJ, "<set-?>");
        tabRouteConfig2.e = strLIZJ;
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        tabRouteConfig2.f = extras;
        return tabRouteConfig2;
    }

    @JvmStatic
    public static final void LJI(TabRouteConfig tabRouteConfig, Bundle toBundle) {
        Intrinsics.checkNotNullParameter(tabRouteConfig, "<this>");
        Intrinsics.checkNotNullParameter(toBundle, "toBundle");
        toBundle.putAll(tabRouteConfig.d);
        toBundle.putString("enter_from", tabRouteConfig.a);
        toBundle.putString("enter_method", tabRouteConfig.b);
        toBundle.putString("route_cid", tabRouteConfig.c);
        toBundle.putString("hp_original_uri", tabRouteConfig.e);
        toBundle.putBundle("hp_intent_extra_bundle", tabRouteConfig.f);
    }

    public static String LIZIZ(String str, String fallbackCid) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(fallbackCid, "fallbackCid");
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("route_cid");
            boolean z2 = false;
            if (queryParameter != null && queryParameter.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                String queryParameter2 = uri.getQueryParameter("hp_route_cid");
                if (queryParameter2 == null || queryParameter2.length() == 0) {
                    z2 = true;
                }
                if (z2) {
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    builderBuildUpon.appendQueryParameter("hp_route_cid", fallbackCid);
                    String string = builderBuildUpon.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return string;
                }
            }
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.gateway.TabTrafficGatewayUtil", "ensureRouteCid", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }

    @JvmStatic
    public static final void LJIIJ(Intent intent, Uri uri, String defaultCidPrefix) {
        String string;
        String stringExtra;
        String stringExtra2;
        String string2;
        String strRelease;
        String strReplace;
        String path;
        Intrinsics.checkNotNullParameter(defaultCidPrefix, "defaultCidPrefix");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trySetRouteCid() called with: uri = ");
        String host = null;
        if (uri != null) {
            string = uri.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(", route_cid = ");
        if (intent != null) {
            stringExtra = intent.getStringExtra("route_cid");
        } else {
            stringExtra = null;
        }
        sb.append(stringExtra);
        sb.append(", pushTab = ");
        if (intent != null) {
            stringExtra2 = intent.getStringExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB");
        } else {
            stringExtra2 = null;
        }
        sb.append(stringExtra2);
        StringBuilderCache.release(sb);
        if (intent == null) {
            return;
        }
        if (uri != null) {
            string2 = uri.toString();
        } else {
            string2 = null;
        }
        intent.putExtra("hp_original_uri", string2);
        if (LJFF(intent)) {
            if (uri != null) {
                strRelease = SchemaUtilsKt.getQueryParameterSafely(uri, "hp_route_cid");
            } else {
                strRelease = null;
            }
            if (TextUtils.isEmpty(strRelease)) {
                if (uri != null) {
                    strRelease = SchemaUtilsKt.getQueryParameterSafely(uri, "route_cid");
                } else {
                    strRelease = null;
                }
            }
            if (TextUtils.isEmpty(strRelease)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("hp_caller_default_");
                sb2.append(defaultCidPrefix);
                if (uri != null) {
                    host = uri.getHost();
                }
                sb2.append(host);
                if (uri == null || (path = uri.getPath()) == null || (strReplace = new Regex("/[^/]*\\d[^/]*").replace(path, "/{id}")) == null) {
                    strReplace = "";
                }
                sb2.append(strReplace);
                strRelease = StringBuilderCache.release(sb2);
            }
            intent.putExtra("route_cid", strRelease);
        }
    }
}
