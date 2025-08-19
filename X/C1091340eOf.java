package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPConfigResponse;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LongPressPanelConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionConfig;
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
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0eOf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091340eOf implements InterfaceC1091370eOi {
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

    public final ConcurrentHashMap<String, Integer> LJIILJJIL() {
        return (ConcurrentHashMap) this.LJ.getValue();
    }

    public final ConcurrentHashMap<String, String> LJIILL() {
        return (ConcurrentHashMap) this.LIZLLL.getValue();
    }

    public final ConcurrentHashMap<String, List<LongPressPanelConfig>> LJIILLIIL() {
        return (ConcurrentHashMap) this.LIZJ.getValue();
    }

    public final ConcurrentHashMap<String, String> LJIIZILJ() {
        return (ConcurrentHashMap) this.LJFF.getValue();
    }

    public final void LJIJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storeKevaCommonHashAll all = ");
        sb.append(LJIILJJIL());
        C1091280eOZ.LIZJ(StringBuilderCache.release(sb));
        LJII().storeString("lpp_config_hash_all", GsonProtectorUtils.toJson(C1146850fqC.LIZ, new C01K4(LJIILJJIL())));
    }

    @Override // X.InterfaceC1091370eOi
    public final String LIZIZ(String enterFromWithSubScene) {
        Intrinsics.checkNotNullParameter(enterFromWithSubScene, "enterFromWithSubScene");
        String str = LJIILL().get(enterFromWithSubScene);
        if (str == null) {
            return "0";
        }
        return str;
    }

    @Override // X.InterfaceC1091370eOi
    public final boolean LJFF(String enterFromWithSubScene) {
        Intrinsics.checkNotNullParameter(enterFromWithSubScene, "enterFromWithSubScene");
        if (!LJIIZILJ().containsKey("common") && !LJIIZILJ().containsKey(enterFromWithSubScene)) {
            return false;
        }
        return true;
    }

    public final String LJIIJJI(String str) {
        Object objCreateFailure;
        try {
            objCreateFailure = LIZ().getString(str, "");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.lon1.pan1.rep3.lpp", "gcachas", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }

    public C1091340eOf(LPPConfigBaseRepo baseRepo) {
        Intrinsics.checkNotNullParameter(baseRepo, "baseRepo");
        this.LIZ = baseRepo;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(575));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(230));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(330));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(231));
    }

    @Override // X.InterfaceC1091370eOi
    public final boolean LJI(String enterFromWithSubScene) {
        Intrinsics.checkNotNullParameter(enterFromWithSubScene, "enterFromWithSubScene");
        LPPFunctionConfig.LPPFunctionConfigData lPPFunctionConfigData = LPPFunctionConfig.LIZ;
        Lazy lazy = LPPFunctionConfig.LIZJ;
        if ((((LPPFunctionConfig.LPPFunctionConfigData) lazy.getValue()).getLppFunctionConfigStyle() != 0 && ArraysKt___ArraysKt.contains(((LPPFunctionConfig.LPPFunctionConfigData) lazy.getValue()).getLppFunctionConfigSceneList(), enterFromWithSubScene)) || ((List) LPPFunctionConfig.LIZIZ.getValue()).contains(enterFromWithSubScene) || !LJIIZILJ().containsKey("default")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.util.ArrayList] */
    public final List<LongPressPanelConfig> LJIIL(String str) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            String[] stringArray = LJ().getStringArray(str, new String[0]);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            ?? arrayList = new ArrayList(stringArray.length);
            for (String str2 : stringArray) {
                arrayList.add((LongPressPanelConfig) C1146850fqC.LIZ.fromJson(str2, LongPressPanelConfig.class));
            }
            objectRef.element = arrayList;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.lon1.pan1.rep3.lpp", "gcacpancon", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return (List) objectRef.element;
    }

    public final void LJIJJLI(String str) {
        if (LJIILL().containsKey(str)) {
            String str2 = LJIILL().get(str);
            if (str2 == null) {
                str2 = "";
            }
            int iIntValue = 0;
            if (LJIILJJIL().containsKey(str2)) {
                Integer num = LJIILJJIL().get(str2);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                int i = iIntValue - 1;
                LJIILJJIL().put(str2, Integer.valueOf(i));
                if (i >= 1 && LJIILJJIL().contains(str2)) {
                    return;
                }
            }
            LJIILLIIL().remove(str2);
            LJIILJJIL().remove(str2);
            LJ().erase(str2);
        }
    }

    public final void LJIJI(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storeKevaEnterFromToHash = ");
        sb.append(str);
        sb.append(" -");
        sb.append(str2);
        C1091280eOZ.LIZ(StringBuilderCache.release(sb));
        LIZ().storeString(str, str2);
    }

    public final void LJIJJ(String str, List<LongPressPanelConfig> list) {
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
        sb.append("storeKevaHashToConfig = ");
        sb.append(str);
        sb.append(" - ");
        if (strArr != null) {
            numValueOf = Integer.valueOf(strArr.length);
        }
        sb.append(numValueOf);
        C1091280eOZ.LIZ(StringBuilderCache.release(sb));
        LJ().storeStringArray(str, strArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo.ConfigModuleRepoResult LJIILIIL(com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r9, com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPConfigType r10) {
        /*
            Method dump skipped, instructions count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1091340eOf.LJIILIIL(com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams, com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPConfigType):com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo.ConfigModuleRepoResult");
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
                for (Map.Entry<String, String> entry : LJIILL().entrySet()) {
                    if (Intrinsics.areEqual(entry.getValue(), requestHash)) {
                        LJIIZILJ().put(entry.getKey(), entry.getValue());
                    }
                }
                return;
            }
            if (effectiveList != null && !effectiveList.isEmpty()) {
                LJII().erase("lpp_config_hash_all");
                List<String> effectiveList2 = response.getEffectiveList();
                if (effectiveList2 != null && effectiveList2.contains("common")) {
                    LJIIZILJ().clear();
                    LJIIZILJ().put("common", dataHash);
                    LJIILL().clear();
                    LJIILLIIL().clear();
                    LJ().clear();
                    LIZ().clear();
                    LJIILL().put("common", dataHash);
                    LJIJI("common", dataHash);
                    LJIILLIIL().put(dataHash, response.getLongPressPanelConfigs());
                    LJIJJ(dataHash, response.getLongPressPanelConfigs());
                    LJIILJJIL().clear();
                    LJIILJJIL().put(dataHash, 1);
                    LJIJ();
                    return;
                }
                for (String str : effectiveList) {
                    LJIJJLI(str);
                    if (Intrinsics.areEqual(str, "default")) {
                        LJIJJLI(requestScene);
                        LJIIZILJ().remove(requestScene);
                        LJIILL().remove(requestScene);
                        LIZ().erase(requestScene);
                    }
                    LJIIZILJ().put(str, dataHash);
                    LJIILL().put(str, dataHash);
                    LJIJI(str, dataHash);
                    Integer num = LJIILJJIL().get(dataHash);
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    int i = iIntValue + 1;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(dataHash);
                    sb.append(" -> newHashCount = ");
                    sb.append(i);
                    C1091280eOZ.LIZ(StringBuilderCache.release(sb));
                    LJIILJJIL().put(dataHash, Integer.valueOf(i));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateConfigModules 循环结束 enterFromToHash = ");
                sb2.append(LJIIZILJ());
                C1091280eOZ.LIZ(StringBuilderCache.release(sb2));
                LJIJ();
                LJIILLIIL().put(dataHash, response.getLongPressPanelConfigs());
                LJIJJ(dataHash, response.getLongPressPanelConfigs());
                return;
            }
            C1091280eOZ.LIZIZ("updateLatestConfig error! respNew.effectiveList 不合法！");
            return;
        }
        C1091280eOZ.LIZIZ("updateLatestConfig error! respNew.dataHash 不合法！");
    }
}
