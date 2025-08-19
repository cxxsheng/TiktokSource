package X;

import Y.ARunnableS167S0200000_35;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.intelligent.IntelligentData;
import com.oplus.pantanal.seedling.util.Logger;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1BfM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214691BfM {
    public static final String LIZIZ(SeedlingCard seedlingCard) {
        Intrinsics.checkNotNullParameter(seedlingCard, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[serviceId:");
        sb.append(seedlingCard.getServiceId());
        sb.append(' ');
        sb.append(seedlingCard.getWidgetCode());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public static final String LIZJ(String prefix, Object... items) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(items, "items");
        return Intrinsics.stringPlus(prefix, ArraysKt___ArraysKt.joinToString$default(items, "&", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
    }

    public static final <T> void LJ(T t2, ExecutorService executor, Function1<? super T, Unit> run) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(run, "run");
        Logger.INSTANCE.d("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("runOnCardThread:", t2));
        executor.submit(new ARunnableS167S0200000_35(run, t2, 1));
    }

    public static final void LJFF(JSONObject jSONObject, JSONObject target, String... key) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(key, "key");
        for (String str : key) {
            if (target.has(str)) {
                jSONObject.put(str, target.opt(str));
                Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(3000004)", str + " = " + target.opt(str));
            }
        }
    }

    public static final int LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return Integer.parseInt(str);
        } catch (Throwable th) {
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("parseInt error:", thM1869exceptionOrNullimpl.getMessage()));
                return -1;
            }
            return -1;
        }
    }

    public static final Map LIZLLL(Context context, IntelligentData intelligentData) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(intelligentData, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        HashMap map = new HashMap();
        map.put("pkgName", context.getPackageName());
        try {
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 1).versionName;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("getAppVersionName error:", thM1869exceptionOrNullimpl));
        }
        map.put("appVersionName", "");
        map.put("event", intelligentData.getEvent());
        map.put("eventCode", String.valueOf(intelligentData.getEventCode()));
        map.put("seedling_support_ver", "3.0.4");
        Logger.INSTANCE.d("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("genTraceTags tags:", map));
        return map;
    }
}
