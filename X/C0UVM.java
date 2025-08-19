package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPConfigType;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPHostGuestType;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPModuleStruct;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LongPressPanelConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UVM, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UVM {
    public static final List<LPPModuleStruct> LIZ(List<LongPressPanelConfig> list, Aweme aweme, LPPConfigType lppConfigType) {
        LPPHostGuestType lPPHostGuestType;
        List<LPPModuleStruct> panelModules;
        Object next;
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(lppConfigType, "lppConfigType");
        if (Intrinsics.areEqual(AccountProxyService.userService().getCurUserId(), aweme.getAuthorUid())) {
            lPPHostGuestType = LPPHostGuestType.HOST;
        } else {
            lPPHostGuestType = LPPHostGuestType.GUEST;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            panelModules = null;
            if (it.hasNext()) {
                next = it.next();
                LongPressPanelConfig longPressPanelConfig = (LongPressPanelConfig) next;
                Integer configType = longPressPanelConfig.getConfigType();
                int value = lppConfigType.getValue();
                if (configType != null && configType.intValue() == value) {
                    z = true;
                } else {
                    z = false;
                }
                if (longPressPanelConfig.getHostGuestType() != null && !Intrinsics.areEqual(longPressPanelConfig.getHostGuestType(), lPPHostGuestType.getValue())) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (longPressPanelConfig.getPanelModules() != null && (!r0.isEmpty())) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z && z2 && z3) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        LongPressPanelConfig longPressPanelConfig2 = (LongPressPanelConfig) next;
        if (longPressPanelConfig2 != null) {
            panelModules = longPressPanelConfig2.getPanelModules();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("List<PanelConfig>.getRunnableConfig result = ");
        sb.append(panelModules);
        C1091280eOZ.LIZ(StringBuilderCache.release(sb));
        return panelModules;
    }
}
