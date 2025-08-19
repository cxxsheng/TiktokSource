package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.c2feed.exp.C2TopHeaderRefactor;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.C2BottomTabEntranceStageManager$1;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.BaseEntranceConfig;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.C2BottomTabStyleConfig;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.DoubleCardEntranceConfig;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.DoubleCardTextEntranceConfig;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.IconEntranceConfig;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.IconTextEntranceConfig;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.exp.C2BottomTabEntranceExp;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.DoubleCardEntranceStageView;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.DoubleCardTextEntranceStageView;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.IconEntranceStageView;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.IconTextEntranceStageView;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2HomePageLongPressExp;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.setting.services.C2PreviewSettingImpl;
import com.ss.ugc.aweme.large_font_mode_impl.service.ElderModeServiceImpl;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0XaZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855560XaZ {
    public final Context LIZ;
    public final String LIZIZ;
    public final Map<String, C855530XaW> LIZJ;
    public final Map<String, BaseEntranceConfig> LIZLLL;
    public String LJ;
    public boolean LJFF;
    public final boolean LJI;
    public final CoroutineScope LJII;
    public boolean LJIIIIZZ;

    public static void LIZIZ() {
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            bottomTabAbility.ZD0("homepage_home", null, 6);
        }
    }

    public C855560XaZ(FragmentActivity context) {
        BaseEntranceConfig baseEntranceConfigLIZ;
        BaseEntranceConfig baseEntranceConfigLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = "C2BottomTabEntranceStageManager";
        this.LIZJ = new LinkedHashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZLLL = linkedHashMap;
        this.LJFF = true;
        this.LJI = ComplianceServiceProvider.businessService().isPersonalRecommendOn();
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()).plus(new C502720Jgp(CoroutineExceptionHandler.Key, this)));
        this.LJII = CoroutineScope;
        C855570Xaa c855570Xaa = (C855570Xaa) C2BottomTabEntranceExp.LIZIZ.getValue();
        if (Intrinsics.areEqual(c855570Xaa.LIZ(), Boolean.TRUE)) {
            C2BottomTabStyleConfig c2BottomTabStyleConfigLIZIZ = c855570Xaa.LIZIZ();
            if (c2BottomTabStyleConfigLIZIZ != null && c2BottomTabStyleConfigLIZIZ.LIZLLL()) {
                baseEntranceConfigLIZ = c2BottomTabStyleConfigLIZIZ.LIZ();
            } else {
                baseEntranceConfigLIZ = null;
            }
            C2BottomTabStyleConfig c2BottomTabStyleConfigLIZIZ2 = c855570Xaa.LIZIZ();
            if (c2BottomTabStyleConfigLIZIZ2 != null && c2BottomTabStyleConfigLIZIZ2.LIZLLL()) {
                baseEntranceConfigLIZIZ = c2BottomTabStyleConfigLIZIZ2.LIZIZ();
            } else {
                baseEntranceConfigLIZIZ = null;
            }
            if (baseEntranceConfigLIZ != null) {
                linkedHashMap.put("homepage_hot", baseEntranceConfigLIZ);
            }
            if (baseEntranceConfigLIZIZ != null) {
                linkedHashMap.put("homepage_square", baseEntranceConfigLIZIZ);
            }
            BuildersKt__Builders_commonKt.async$default(CoroutineScope, null, null, new C2BottomTabEntranceStageManager$1(c855570Xaa, this, null), 3, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(String str) {
        boolean z;
        BaseTabStageView iconEntranceStageView;
        boolean z2;
        this.LJ = str;
        if (this.LIZLLL.isEmpty()) {
            return;
        }
        if (this.LJIIIIZZ && this.LJFF && str != null) {
            BaseEntranceConfig baseEntranceConfig = (BaseEntranceConfig) ((LinkedHashMap) this.LIZLLL).get(str);
            if (baseEntranceConfig == null) {
                LIZIZ();
                return;
            }
            C1FJ0 c1fj0 = (C1FJ0) ((LinkedHashMap) this.LIZJ).get(str);
            if (c1fj0 == null) {
                Context context = this.LIZ;
                Intrinsics.checkNotNullParameter(context, "context");
                new Object() { // from class: X.0Xab
                }.getClass();
                c1fj0 = null;
                if (baseEntranceConfig instanceof IconTextEntranceConfig) {
                    IconTextEntranceConfig iconTextEntranceConfig = (IconTextEntranceConfig) baseEntranceConfig;
                    if (C2TopHeaderRefactor.LIZIZ().LIZIZ() == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    iconEntranceStageView = new IconTextEntranceStageView(context, iconTextEntranceConfig, new C855430XaM(z2, "#161616", "#BFFFFFFF", "#FFFFFF", "#161823", C2TopHeaderRefactor.LIZIZ().LJII() * 1000, 200L, CollectionsKt__CollectionsKt.mutableListOf("homepage_square")));
                } else if (baseEntranceConfig instanceof DoubleCardEntranceConfig) {
                    iconEntranceStageView = new DoubleCardEntranceStageView(context, (DoubleCardEntranceConfig) baseEntranceConfig, false);
                } else if (baseEntranceConfig instanceof DoubleCardTextEntranceConfig) {
                    iconEntranceStageView = new DoubleCardTextEntranceStageView(context, (DoubleCardTextEntranceConfig) baseEntranceConfig);
                } else if (baseEntranceConfig instanceof IconEntranceConfig) {
                    iconEntranceStageView = new IconEntranceStageView(context, (IconEntranceConfig) baseEntranceConfig);
                }
                iconEntranceStageView.setVisibility(4);
                c1fj0 = new C1FJ0(iconEntranceStageView) { // from class: X.0XaW
                    public static final /* synthetic */ int LJ = 0;
                    public final BaseTabStageView LIZLLL;

                    @Override // X.C1FJ0
                    public final void LIZ() {
                        this.LIZLLL.LIZIZ();
                    }

                    {
                        super(99, iconEntranceStageView);
                        this.LIZLLL = iconEntranceStageView;
                    }

                    @Override // X.C1FJ0
                    public final void LIZLLL(C1FJ0 disappear, C1FJ0 appear, int i, Function0<Unit> function0) {
                        Intrinsics.checkNotNullParameter(disappear, "disappear");
                        Intrinsics.checkNotNullParameter(appear, "appear");
                        this.LIZLLL.LJII(function0, disappear, appear);
                    }

                    @Override // X.C1FJ0
                    public final void LJFF(C1FJ0 disappear, C1FJ0 appear, int i, Function0<Unit> function0) {
                        Intrinsics.checkNotNullParameter(disappear, "disappear");
                        Intrinsics.checkNotNullParameter(appear, "appear");
                        this.LIZLLL.LJIIIIZZ(function0);
                    }
                };
                this.LIZJ.put(str, c1fj0);
            }
            if (!ElderModeServiceImpl.LJFF().isElderModeEnable() && this.LJI && C2HomePageLongPressExp.LIZJ()) {
                if (C2HomePageLongPressExp.LIZJ() && C2HomePageLongPressExp.LIZLLL().LIZIZ() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
                String strLIZIZ = c855730Xaq.LIZIZ("key_c2_hometab_show_with_icon", "");
                Locale locale = Locale.ROOT;
                String lowerCase = "NORMAL".toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                boolean zAreEqual = Intrinsics.areEqual(strLIZIZ, lowerCase);
                if (z && zAreEqual) {
                    LIZIZ();
                    return;
                }
                if (C2HomePageLongPressExp.LIZJ() && !C855670Xak.LIZ(C2PreviewSettingImpl.LJ().getSetting())) {
                    LIZIZ();
                    return;
                }
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null) {
                    bottomTabAbility.ZD0("homepage_home", c1fj0, 6);
                }
                if (C2HomePageLongPressExp.LIZJ() && C855670Xak.LIZ(C2PreviewSettingImpl.LJ().getSetting())) {
                    String strLIZIZ2 = c855730Xaq.LIZIZ("key_c2_hometab_show_with_icon", "");
                    Intrinsics.checkNotNullExpressionValue(strLIZIZ2, "getGeneralSettingStatus(...)");
                    if (strLIZIZ2.length() == 0) {
                        String lowerCase2 = "STRENGTHEN".toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        c855730Xaq.LJ("key_c2_hometab_show_with_icon", lowerCase2);
                        return;
                    }
                    return;
                }
                return;
            }
            LIZIZ();
            return;
        }
        LIZIZ();
    }
}
