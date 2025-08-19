package X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.discover.commodity.optimize.ECSearchTaskOptStrategy;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gp1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1184560gp1 {
    public static final WeakHashMap<Context, HashMap<Integer, Context>> LIZ = new WeakHashMap<>();

    public static Context LIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        ECSearchTaskOptStrategy.LIZ.getClass();
        if (ECSearchTaskOptStrategy.LIZIZ()) {
            WeakHashMap<Context, HashMap<Integer, Context>> weakHashMap = LIZ;
            if (weakHashMap.get(context) != null) {
                HashMap<Integer, Context> map = weakHashMap.get(context);
                Intrinsics.checkNotNull(map);
                if (map.get(Integer.valueOf(i)) != null) {
                    HashMap<Integer, Context> map2 = weakHashMap.get(context);
                    Intrinsics.checkNotNull(map2);
                    Context context2 = map2.get(Integer.valueOf(i));
                    Intrinsics.checkNotNull(context2);
                    return context2;
                }
            }
        }
        Resources resources = AppContextManager.INSTANCE.getApplicationContext().getResources();
        Configuration configuration = new Configuration();
        configuration.setTo(resources.getConfiguration());
        configuration.uiMode = (configuration.uiMode & (-49)) | i;
        Context contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(context.getApplicationContext(), configuration);
        OldPluginService.createIPluginServicebyMonsterPlugin(false).supportAssetManager(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext.getResources().getAssets());
        if (ECSearchTaskOptStrategy.LIZIZ()) {
            WeakHashMap<Context, HashMap<Integer, Context>> weakHashMap2 = LIZ;
            if (weakHashMap2.get(context) == null) {
                HashMap<Integer, Context> map3 = new HashMap<>();
                map3.put(Integer.valueOf(i), contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext);
                weakHashMap2.put(context, map3);
            } else {
                HashMap<Integer, Context> map4 = weakHashMap2.get(context);
                if (map4 != null) {
                    map4.put(Integer.valueOf(i), contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext);
                }
            }
        }
        Intrinsics.checkNotNull(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext);
        return contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext;
    }

    public static Drawable LIZJ(int i, int i2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ContextCompat.getDrawable(LIZ(i2, context), i);
    }

    public static int LIZIZ(Context context, int i, int i2, boolean z) {
        int i3;
        Integer numLJIILJJIL;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C160800cl.LIZ && !z) {
            if (i2 == 16) {
                i3 = 1;
            } else {
                i3 = 2;
            }
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && (numLJIILJJIL = iSearchBusinessServiceLIZIZ.LJIILJJIL(i3, i, context)) != null) {
                return numLJIILJJIL.intValue();
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LIZ(i2, context), i);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LIZ(i2, context), i);
    }
}
