package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.snapboost.ClassList;
import com.bytedance.common.profilesdk.snapboost.ProfileEditor;
import com.bytedance.common.profilesdk.snapboost.SnapBoost;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D3l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337140D3l {
    public static final C337150D3m LIZ;
    public static final C333820Cw5 LIZIZ;
    public static final boolean LIZJ;

    public static boolean LIZIZ() {
        return LIZIZ.LJIIIIZZ();
    }

    public static boolean LIZJ() {
        return LIZ.LJFF();
    }

    public static boolean LIZLLL() {
        return LIZIZ.LJIIJ();
    }

    public static boolean LJ() {
        return LIZIZ.LJIIJJI();
    }

    public static boolean LJFF() {
        return LIZIZ.LJIILIIL();
    }

    public static boolean LJI() {
        return LIZ.LJII();
    }

    static {
        ECSettingKeys.getPDP_ENTER_PERF_OPT_SLICE_LAYOUT();
        LIZ = ECSettingKeys.getPDP_ENTER_PERF_OPT_V1();
        LIZIZ = ECSettingKeys.getPDP_ENTER_PERF_OPT_V2();
        LIZJ = ECExperiments.LJII();
    }

    public static boolean LIZ() {
        if (LJ()) {
            return true;
        }
        if (C335350CyY.LIZJ == 1) {
            Boolean boolLJII = LIZIZ.LJII();
            if (boolLJII != null) {
                if (!boolLJII.booleanValue()) {
                    return false;
                }
            } else {
                ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
                if (eCAppInfoService.isLegou() || eCAppInfoService.isDyLite()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static void LJIIIZ() {
        if (ECBaseHostService.INSTANCE.getIECHostAppInfo().getApplicationContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.shopping.slice.preload.SlcCodeWarmUp").getMethod("warmUp", new Class[0]), null, new Object[0]);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.anc.pdp5", "war1upsli2cod", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void LJII(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            ECLogService.INSTANCE.tag("PdpPerfOpt").i(msg);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.anc.pdp5", "l", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJIIIIZZ(List list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!SnapBoost.hasInited()) {
            Context applicationContext = ECBaseHostService.INSTANCE.getIECHostAppInfo().getApplicationContext();
            if (applicationContext == null) {
                return;
            } else {
                SnapBoost.init(applicationContext, false);
            }
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(SnapBoost.findClassList((String) it.next()));
        }
        SnapBoost.ProfileEditorBuilder profileEditorBuilderCreateEditorBuidler = SnapBoost.createEditorBuidler();
        profileEditorBuilderCreateEditorBuidler.name("ecom_pdp");
        profileEditorBuilderCreateEditorBuidler.version(ProfileManager.VERSION);
        ProfileEditor profileEditorBuild = profileEditorBuilderCreateEditorBuidler.build();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            profileEditorBuild.addClassList((ClassList) it2.next());
        }
        int iCommit = profileEditorBuild.commit();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        if (iCommit != ProfileEditor.RESULT_FAILED_UNSUPPORTED && iCommit != ProfileEditor.RESULT_FAILED_CREATE_LIST && iCommit != ProfileEditor.RESULT_FAILED_CREATE_PROFILE && iCommit != ProfileEditor.RESULT_FAILED_MERGE_CUR && iCommit != ProfileEditor.RESULT_COMPILED_NOIMAGE && iCommit != ProfileEditor.RESULT_FAILED_COMPILED) {
            LJII("preload classes ret=" + iCommit + " duration1=" + jCurrentTimeMillis2);
            return;
        }
        IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
        if (iShoppingPerfOptService == null || !iShoppingPerfOptService.preloadClassListScatter(arrayList)) {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                ((ClassList) it3.next()).tryPreloadClasses();
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            arrayList2.add(Integer.valueOf(((ClassList) it4.next()).getClassNames().size()));
        }
        int iSumOfInt = CollectionsKt___CollectionsKt.sumOfInt(arrayList2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload classes ret=");
        sb.append(iCommit);
        sb.append(" duration1=");
        sb.append(jCurrentTimeMillis2);
        sb.append(" duration2=");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis3);
        sb.append(" count=");
        sb.append(iSumOfInt);
        LJII(StringBuilderCache.release(sb));
    }
}
