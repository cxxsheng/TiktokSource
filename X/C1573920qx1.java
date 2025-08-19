package X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxEnv;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0qx1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1573920qx1 {
    public String LIZ;
    public Float LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public String[] LJI;
    public final Map<String, Object> LJII;
    public final List<AbstractC1574070qxG> LJIIIIZZ;
    public final C1565490qjQ LJIIIZ;
    public final LokiComponentContextHolder LJIIJ;
    public final Map<String, C1573950qx4> LJIIJJI;
    public final List<Object> LJIIL;
    public C1573940qx3 LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;

    public C1573920qx1() {
        throw null;
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1573920qx1) {
            return CheckNpe.checkEqual(((C1573920qx1) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LokiLynxInitParams:%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public static boolean LIZ(String str, String funcName) {
        Intrinsics.checkNotNullParameter(funcName, "funcName");
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        try {
            return TextUtils.equals(ProfileManager.VERSION, Uri.parse(str).getQueryParameter(funcName));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_lynx_api.LokiLynxInitParams", "enableFunction", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Result.m1869exceptionOrNullimpl(objCreateFailure);
            return false;
        }
    }

    public C1573920qx1(C1565490qjQ resourceConfig, LokiComponentContextHolder contextHolder, List list, String str) {
        Context applicationContext;
        Locale locale;
        String appName;
        Intrinsics.checkNotNullParameter(resourceConfig, "resourceConfig");
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        this.LJIIIZ = resourceConfig;
        this.LJIIJ = contextHolder;
        this.LJIIJJI = null;
        this.LJIIL = list;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = str;
        this.LJII = new LinkedHashMap();
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null && (applicationContext = iHostContextDepend.getApplicationContext()) != null) {
            Pair[] pairArr = new Pair[12];
            LynxEnv lynxEnvInst = LynxEnv.inst();
            Intrinsics.checkNotNullExpressionValue(lynxEnvInst, "LynxEnv.inst()");
            pairArr[0] = TuplesKt.to("lynxSdkVersion", lynxEnvInst.getLynxVersion());
            pairArr[1] = TuplesKt.to("screenWidth", Integer.valueOf(C1542080q7f.LJ(applicationContext, C1542080q7f.LIZJ(applicationContext))));
            pairArr[2] = TuplesKt.to("screenHeight", Integer.valueOf(C1542080q7f.LJ(applicationContext, C1542080q7f.LIZIZ(applicationContext))));
            pairArr[3] = TuplesKt.to("statusBarHeight", Integer.valueOf(C1542080q7f.LJ(applicationContext, C1542080q7f.LIZLLL(applicationContext))));
            pairArr[4] = TuplesKt.to("deviceModel", Build.MODEL);
            pairArr[5] = TuplesKt.to("os", "android");
            pairArr[6] = TuplesKt.to("osVersion", Build.VERSION.RELEASE);
            if (Build.VERSION.SDK_INT >= 24) {
                locale = LocaleList.getDefault().get(0);
            } else {
                locale = Locale.getDefault();
            }
            StringBuilder sb = StringBuilderCache.get();
            Intrinsics.checkNotNullExpressionValue(locale, "locale");
            sb.append(locale.getLanguage());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(locale.getCountry());
            pairArr[7] = TuplesKt.to("language", StringBuilderCache.release(sb));
            pairArr[8] = TuplesKt.to("deviceBrand", Build.BRAND);
            Resources resources = applicationContext.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "context.resources");
            pairArr[9] = TuplesKt.to("density", Float.valueOf(resources.getDisplayMetrics().density));
            IHostContextDepend iHostContextDepend2 = C1544500qBZ.LIZLLL;
            pairArr[10] = TuplesKt.to("appName", (iHostContextDepend2 == null || (appName = iHostContextDepend2.getAppName()) == null) ? "" : appName);
            IHostContextDepend iHostContextDepend3 = C1544500qBZ.LIZLLL;
            pairArr[11] = TuplesKt.to("appId", Integer.valueOf(iHostContextDepend3 != null ? iHostContextDepend3.getAppId() : 0));
            this.LJII = MapsKt__MapsKt.mutableMapOf(pairArr);
        }
        this.LJIIIIZZ = new ArrayList();
    }
}
