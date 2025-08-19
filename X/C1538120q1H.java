package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.bytedance.android.annie.ng.config.PrerenderConfig;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.services.IPiaLifeCycleService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0q1H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1538120q1H {
    public static final C1GBA LIZ;

    static {
        C1GBA c1gba = new C1GBA();
        c1gba.LIZ = "annie";
        c1gba.LJI = new C1G1G<Map<String, ?>>() { // from class: X.0q1G
            @Override // X.C1G1G
            public final Map<String, ?> create() {
                return create(null);
            }

            @Override // X.C1G1G
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final Map<String, ?> create(Object obj) {
                C1538190q1O c1538190q1O;
                String str;
                String str2 = null;
                if (obj instanceof C1538190q1O) {
                    c1538190q1O = (C1538190q1O) obj;
                } else {
                    c1538190q1O = null;
                }
                Context context = C1GBB.LIZ;
                if (c1538190q1O != null) {
                    str = c1538190q1O.LIZ;
                    str2 = c1538190q1O.LIZIZ;
                } else {
                    str = null;
                }
                C2399231IpK c2399231IpKLIZ = AnnieEnv.LIZ(context, str, str2, "host", false);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(C1439530nSG.LIZIZ(c2399231IpKLIZ));
                return linkedHashMap;
            }
        };
        c1gba.LIZJ = new C1G1G() { // from class: X.0q0p
            @Override // X.C1G1G
            public final Object create() {
                return new C1537830q0o();
            }

            @Override // X.C1G1G
            public final Object create(Object obj) {
                return create();
            }
        };
        c1gba.LIZIZ = new C1G1G() { // from class: X.0q0s
            @Override // X.C1G1G
            public final Object create() {
                return C1486200ofX.LIZIZ(new StringBuilder());
            }

            @Override // X.C1G1G
            public final Object create(Object obj) {
                return create();
            }
        };
        LIZ = c1gba;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    @JvmStatic
    public static final boolean LIZ(String str, C1538380q1h annieContext) {
        ?? LIZJ;
        Intrinsics.checkNotNullParameter(annieContext, "annieContext");
        IPiaLifeCycleService iPiaLifeCycleServiceLIZ = C1526070phq.LIZ();
        if (iPiaLifeCycleServiceLIZ != null) {
            LIZJ = iPiaLifeCycleServiceLIZ.LIZJ(str);
        } else {
            LIZJ = 0;
        }
        String monitorID = annieContext.getMonitorID();
        if (monitorID != null) {
            ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, annieContext.getBizKey())).LJJJLIIL().LIZJ(monitorID, "is_pia", LIZJ);
        }
        return LIZJ;
    }

    public static void LIZIZ(String str, String str2, String str3, C1538380q1h annieContext) {
        Uri uri;
        String queryParameter;
        Object objValueOf;
        PrerenderConfig mPrerenderConfig;
        Intrinsics.checkNotNullParameter(annieContext, "annieContext");
        if (str2 == null || !LIZ(str2, annieContext)) {
            return;
        }
        if (str != null) {
            List<String> listLIZ = AnnieConfigSettingKeys.LIVE_SKIP_PIA_WARMUP.LIZ();
            Intrinsics.checkNotNullExpressionValue(listLIZ, "LIVE_SKIP_PIA_WARMUP.value");
            Iterator<T> it = listLIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) next, false, 2, (Object) null)) {
                    if (next != null) {
                        String bizKey = annieContext.getBizKey();
                        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
                        AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get(bizKey);
                        if ((annieBizConfig == null || (mPrerenderConfig = annieBizConfig.getMPrerenderConfig()) == null || mPrerenderConfig.LIZIZ) && (queryParameter = (uri = Uri.parse(str)).getQueryParameter("url")) != null) {
                            String queryParameter2 = uri.getQueryParameter("prerender_cache_key");
                            try {
                                Uri uri2 = Uri.parse(queryParameter);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(uri2.getScheme());
                                sb.append(':');
                                if (uri2.getPort() == -1) {
                                    objValueOf = "";
                                } else {
                                    objValueOf = Integer.valueOf(uri2.getPort());
                                }
                                sb.append(objValueOf);
                                sb.append("//");
                                sb.append(uri2.getHost());
                                sb.append(uri2.getPath());
                                String strRelease = StringBuilderCache.release(sb);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(strRelease);
                                sb2.append('_');
                                sb2.append(queryParameter2);
                                if (C1538730q2G.LIZLLL(bizKey, StringBuilderCache.release(sb2))) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(str2);
                                    sb3.append(" is in skip list and has prerenderCard, skip warmup");
                                    C1484260ocP.LIZLLL("PiaCore", StringBuilderCache.release(sb3), false);
                                    return;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.ann.se.pre7.ann14", "hapre16car", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("解析schema种的url失败:");
                                sb4.append(str);
                                C1484260ocP.LIZIZ("Annie", StringBuilderCache.release(sb4), false);
                            }
                        }
                    }
                }
            }
        }
        IPiaLifeCycleService iPiaLifeCycleServiceLIZ = C1526070phq.LIZ();
        if (iPiaLifeCycleServiceLIZ != null) {
            if (str3 == null) {
                str3 = "";
            }
            String strLIZJ = C1486200ofX.LIZJ(null, str2, str3);
            iPiaLifeCycleServiceLIZ.LIZ(new C1538190q1O(str, strLIZJ), strLIZJ, "annie");
        }
    }
}
