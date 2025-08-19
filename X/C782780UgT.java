package X;

import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UgT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C782780UgT {
    public static boolean LIZ;
    public static List<? extends C1619770s8y> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    public static List LIZ() {
        C781870Uf0 c781870Uf0;
        if (LIZ) {
            return LIZIZ;
        }
        String strLJII = SharedPrefHelper.LIZJ(C1621630sBy.LJI(), "live_dynamic_strategy_data").LJII("strategy_data", "");
        Intrinsics.checkNotNullExpressionValue(strLJII, "getString(...)");
        if (TextUtils.isEmpty(strLJII)) {
            c781870Uf0 = new C781870Uf0(CollectionsKt__CollectionsKt.emptyList());
        } else {
            try {
                Object objFromJson = GsonHelper.get().fromJson(strLJII, C781870Uf0.class);
                Intrinsics.checkNotNull(objFromJson);
                c781870Uf0 = (C781870Uf0) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.dyn1.im.sou.dyn24", "tstr3d", "java/lang/Exception", ProfileManager.VERSION);
                c781870Uf0 = new C781870Uf0(CollectionsKt__CollectionsKt.emptyList());
            }
        }
        List<C1619770s8y> listLIZ = c781870Uf0.LIZ();
        LIZIZ = listLIZ;
        LIZ = true;
        return listLIZ;
    }

    public static void LIZIZ(final String newVersion, final List newStrategyList) {
        Intrinsics.checkNotNullParameter(newVersion, "newVersion");
        Intrinsics.checkNotNullParameter(newStrategyList, "newStrategyList");
        if (new SettingKey<Boolean>() { // from class: X.081M
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            Intrinsics.checkNotNull(Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0Uf1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C782780UgT.LIZJ(newVersion, newStrategyList);
                }
            }));
        } else {
            LIZJ(newVersion, newStrategyList);
        }
        LIZIZ = newStrategyList;
        LIZ = true;
        ArrayList arrayList = new ArrayList();
        Iterator it = newStrategyList.iterator();
        while (it.hasNext()) {
            String str = ((C1619770s8y) it.next()).LIZIZ;
            if (str != null) {
                arrayList.add(str);
            }
        }
        List strategy = CollectionsKt___CollectionsKt.toList(arrayList);
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        C1620030s9O.LJI("DynamicStrategy_memory_cache", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action", "update"), TuplesKt.to("version", newVersion), TuplesKt.to("strategy", strategy)));
    }

    public static void LIZJ(String version, List list) {
        String json;
        SharedPrefHelper sharedPrefHelperLIZJ = SharedPrefHelper.LIZJ(C1621630sBy.LJI(), "live_dynamic_strategy_data");
        try {
            json = GsonHelper.get().toJson(new C781870Uf0(list));
            Intrinsics.checkNotNull(json);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.dyn1.im.sou.dyn24", "tjstr", "java/lang/Exception", ProfileManager.VERSION);
            json = "";
        }
        sharedPrefHelperLIZJ.LJIIIZ(json, "strategy_data");
        sharedPrefHelperLIZJ.LIZ();
        SharedPrefHelper sharedPrefHelperLIZJ2 = SharedPrefHelper.LIZJ(C1621630sBy.LJI(), "live_dynamic_strategy_info");
        sharedPrefHelperLIZJ2.LJIIIZ(version, "strategy_version");
        sharedPrefHelperLIZJ2.LIZ();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((C1619770s8y) it.next()).LIZIZ;
            if (str != null) {
                arrayList.add(str);
            }
        }
        List strategy = CollectionsKt___CollectionsKt.toList(arrayList);
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        C1620030s9O.LJI("DynamicStrategy_memory_cache", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action", "update"), TuplesKt.to("version", version), TuplesKt.to("strategy", strategy)));
    }
}
