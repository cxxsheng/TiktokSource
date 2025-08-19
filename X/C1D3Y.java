package X;

import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "后续由 FTDHelper 统一维护当前展示状态", replaceWith = @ReplaceWith(expression = "FTDHelper", imports = {}))
/* renamed from: X.1D3Y, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D3Y {
    public static volatile FamiliarDotType LIZ;

    public static FamiliarDotType LIZ() {
        ITopTabAbility topTabAbility;
        ITopTabAbility topTabAbility2;
        ITopTabAbility topTabAbility3;
        FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
        if (familiarTabService.baseService().LLILZIL() && !C2209831BUc.LJIIJJI("FAMILIAR")) {
            LIZ = null;
        }
        if (familiarTabService.baseService().LLJ()) {
            InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
            ITopTabAbility topTabAbility4 = EzHomePage.getTopTabAbility();
            if ((topTabAbility4 == null || !topTabAbility4.isAvatarShowing("homepage_familiar")) && (((topTabAbility = EzHomePage.getTopTabAbility()) == null || topTabAbility.getBadgeStyle("homepage_familiar") != 1) && (((topTabAbility2 = EzHomePage.getTopTabAbility()) == null || topTabAbility2.getBadgeStyle("homepage_familiar") != 2) && ((topTabAbility3 = EzHomePage.getTopTabAbility()) == null || topTabAbility3.getBadgeStyle("homepage_familiar") != 3)))) {
                LIZ = null;
            }
        }
        return LIZ;
    }
}
