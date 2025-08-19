package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPConfigResponse;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LongPressPanelConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionConfigV2;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo.LPPConfigBaseRepo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0eOg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091350eOg implements InterfaceC1091370eOi {
    public static final Map<String, Boolean> LJI = new LinkedHashMap();
    public final /* synthetic */ InterfaceC1091370eOi LIZ;
    public volatile boolean LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    @Override // X.InterfaceC1091370eOi
    public final Keva LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // X.InterfaceC1091370eOi
    public final Keva LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // X.InterfaceC1091370eOi
    public final Keva LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // X.InterfaceC1091370eOi
    public final Keva LJ() {
        return this.LIZ.LJ();
    }

    @Override // X.InterfaceC1091370eOi
    public final Keva LJII() {
        return this.LIZ.LJII();
    }

    @Override // X.InterfaceC1091370eOi
    public final Keva LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // X.InterfaceC1091370eOi
    public final Keva LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    public final ConcurrentHashMap<String, Integer> LJIILIIL() {
        return (ConcurrentHashMap) this.LJ.getValue();
    }

    public final ConcurrentHashMap<String, String> LJIILJJIL() {
        return (ConcurrentHashMap) this.LIZLLL.getValue();
    }

    public final ConcurrentHashMap<String, List<LongPressPanelConfig>> LJIILL() {
        return (ConcurrentHashMap) this.LIZJ.getValue();
    }

    public final ConcurrentHashMap<String, String> LJIILLIIL() {
        return (ConcurrentHashMap) this.LJFF.getValue();
    }

    public final void LJIIZILJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("v2 storeKevaCommonHashAll all = ");
        sb.append(LJIILIIL());
        C1091280eOZ.LIZJ(StringBuilderCache.release(sb));
        LJIIIZ().storeString("lpp_config_hash_all_v2", GsonProtectorUtils.toJson(C1146850fqC.LIZ, new C01K4(LJIILIIL())));
    }

    @Override // X.InterfaceC1091370eOi
    public final String LIZIZ(String enterFromWithSubScene) {
        Intrinsics.checkNotNullParameter(enterFromWithSubScene, "enterFromWithSubScene");
        String str = LJIILJJIL().get(enterFromWithSubScene);
        if (str == null) {
            return "0";
        }
        return str;
    }

    @Override // X.InterfaceC1091370eOi
    public final boolean LJFF(String enterFromWithSubScene) {
        Intrinsics.checkNotNullParameter(enterFromWithSubScene, "enterFromWithSubScene");
        if (!LJIILLIIL().containsKey("common") && !LJIILLIIL().containsKey(enterFromWithSubScene)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1091370eOi
    public final boolean LJI(String enterFromWithSubScene) {
        Intrinsics.checkNotNullParameter(enterFromWithSubScene, "enterFromWithSubScene");
        if (!LPPFunctionConfigV2.LIZJ(enterFromWithSubScene) && LJIILLIIL().containsKey("default")) {
            return true;
        }
        return false;
    }

    public final String LJIIJJI(String str) {
        Object objCreateFailure;
        try {
            objCreateFailure = LJIIJ().getString(str, "");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.lon1.pan1.rep3.LPPConfigModuleV2Repo", "gcachas", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }

    public C1091350eOg(LPPConfigBaseRepo baseRepo) {
        Intrinsics.checkNotNullParameter(baseRepo, "baseRepo");
        this.LIZ = baseRepo;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(576));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(232));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(331));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(233));
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.util.ArrayList] */
    public final List<LongPressPanelConfig> LJIIL(String str) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            String[] stringArray = LIZLLL().getStringArray(str, new String[0]);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            ?? arrayList = new ArrayList(stringArray.length);
            for (String str2 : stringArray) {
                arrayList.add((LongPressPanelConfig) C1146850fqC.LIZ.fromJson(str2, LongPressPanelConfig.class));
            }
            objectRef.element = arrayList;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.lon1.pan1.rep3.LPPConfigModuleV2Repo", "gcacpancon", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return (List) objectRef.element;
    }

    public final void LJIJJ(String str) {
        if (LJIILJJIL().containsKey(str)) {
            String str2 = LJIILJJIL().get(str);
            if (str2 == null) {
                str2 = "";
            }
            int iIntValue = 0;
            if (LJIILIIL().containsKey(str2)) {
                Integer num = LJIILIIL().get(str2);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                int i = iIntValue - 1;
                LJIILIIL().put(str2, Integer.valueOf(i));
                if (i >= 1 && LJIILIIL().contains(str2)) {
                    return;
                }
            }
            LJIILL().remove(str2);
            LJIILIIL().remove(str2);
            LIZLLL().erase(str2);
        }
    }

    public final void LJIJ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("v2 storeKevaEnterFromToHash = ");
        sb.append(str);
        sb.append(" -");
        sb.append(str2);
        C1091280eOZ.LIZ(StringBuilderCache.release(sb));
        LJIIJ().storeString(str, str2);
    }

    public final void LJIJI(String str, List<LongPressPanelConfig> list) {
        String[] strArr;
        Integer numValueOf = null;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(GsonProtectorUtils.toJson(C1146850fqC.LIZ, it.next()));
            }
            strArr = (String[]) arrayList.toArray(new String[0]);
        } else {
            strArr = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("v2 storeKevaHashToConfig = ");
        sb.append(str);
        sb.append(" - ");
        if (strArr != null) {
            numValueOf = Integer.valueOf(strArr.length);
        }
        sb.append(numValueOf);
        C1091280eOZ.LIZ(StringBuilderCache.release(sb));
        LIZLLL().storeStringArray(str, strArr);
    }

    @Override // X.InterfaceC1091370eOi
    public final void LJIIIIZZ(LPPConfigResponse response, String requestHash, String requestScene) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(requestHash, "requestHash");
        Intrinsics.checkNotNullParameter(requestScene, "requestScene");
        String dataHash = response.getDataHash();
        List<String> effectiveList = response.getEffectiveList();
        if (dataHash != null && dataHash.length() != 0 && !Intrinsics.areEqual(dataHash, "0")) {
            if (Intrinsics.areEqual(response.getDataHash(), requestHash)) {
                for (Map.Entry<String, String> entry : LJIILJJIL().entrySet()) {
                    if (Intrinsics.areEqual(entry.getValue(), requestHash)) {
                        LJIILLIIL().put(entry.getKey(), entry.getValue());
                    }
                }
                return;
            }
            if (effectiveList != null && !effectiveList.isEmpty()) {
                LJIIIZ().erase("lpp_config_hash_all_v2");
                List<String> effectiveList2 = response.getEffectiveList();
                if (effectiveList2 != null && effectiveList2.contains("common")) {
                    LJIILLIIL().clear();
                    LJIILLIIL().put("common", dataHash);
                    LJIILJJIL().clear();
                    LJIILL().clear();
                    LIZLLL().clear();
                    LJIIJ().clear();
                    LJIILJJIL().put("common", dataHash);
                    LJIJ("common", dataHash);
                    LJIILL().put(dataHash, response.getLongPressPanelConfigs());
                    LJIJI(dataHash, response.getLongPressPanelConfigs());
                    LJIILIIL().clear();
                    LJIILIIL().put(dataHash, 1);
                    LJIIZILJ();
                    return;
                }
                for (String str : effectiveList) {
                    LJIJJ(str);
                    if (Intrinsics.areEqual(str, "default")) {
                        LJIJJ(requestScene);
                        LJIILLIIL().remove(requestScene);
                        LJIILJJIL().remove(requestScene);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("v2 clearEnterFromToHash = ");
                        sb.append(requestScene);
                        C1091280eOZ.LIZ(StringBuilderCache.release(sb));
                        LIZ().erase(requestScene);
                    }
                    LJIILLIIL().put(str, dataHash);
                    LJIILJJIL().put(str, dataHash);
                    LJIJ(str, dataHash);
                    Integer num = LJIILIIL().get(dataHash);
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    int i = iIntValue + 1;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("v2 ");
                    sb2.append(dataHash);
                    sb2.append(" -> newHashCount = ");
                    sb2.append(i);
                    C1091280eOZ.LIZ(StringBuilderCache.release(sb2));
                    LJIILIIL().put(dataHash, Integer.valueOf(i));
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("v2 updateConfigModules 循环结束 enterFromToHash = ");
                sb3.append(LJIILLIIL());
                C1091280eOZ.LIZ(StringBuilderCache.release(sb3));
                LJIIZILJ();
                LJIILL().put(dataHash, response.getLongPressPanelConfigs());
                LJIJI(dataHash, response.getLongPressPanelConfigs());
                return;
            }
            C1091280eOZ.LIZIZ("v2 updateLatestConfig error! respNew.effectiveList 不合法！");
            return;
        }
        C1091280eOZ.LIZIZ("v2 updateLatestConfig error! respNew.dataHash 不合法！");
    }
}
