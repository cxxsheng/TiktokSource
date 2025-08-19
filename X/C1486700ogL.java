package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.api.ProfitApi;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.vip.view.VipEmojiTemplatePanel;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ogL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1486700ogL implements InterfaceC1148620ft3, C07VH {
    @Override // X.C07VH
    public void onStart() {
    }

    @Override // X.C07VH
    public void onStop() {
    }

    @Override // X.InterfaceC1148640ft5
    public InterfaceC1576470r18 getPrivilegeSlardarMonitor() {
        return C1640310sg6.LIZ;
    }

    public BaseStatelessMethod<?, ?> provideJsbImpl(String jsbName, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(jsbName, "jsbName");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (Intrinsics.areEqual(jsbName, "hasCart")) {
            return new C07HP(dataCenter);
        }
        if (Intrinsics.areEqual(jsbName, "openCart")) {
            return new C1485960of9(dataCenter);
        }
        return null;
    }

    @Override // X.InterfaceC1148640ft5
    public void showVipEmojiTemplatePanel(String requestPage, String authorId) {
        FragmentActivity fragmentActivity;
        VipEmojiTemplatePanel vipEmojiTemplatePanelC80;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        if (C1641000shD.LIZIZ()) {
            InterfaceC21215117tS interfaceC21215117tS = (InterfaceC21215117tS) C658270Pl8.LIZ(InterfaceC21215117tS.class);
            boolean zCheckPluginLoaded = interfaceC21215117tS.checkPluginLoaded("m.l.plugin.veffect_engine");
            boolean zCheckPluginLoaded2 = interfaceC21215117tS.checkPluginLoaded("m.l.plugin.tools_plugin");
            if (!zCheckPluginLoaded || !zCheckPluginLoaded2) {
                C21198317qk.LIZIZ(C1621630sBy.LJJIII(R.string.__res_0x7f11b7a6), 0);
                return;
            }
        }
        boolean z = !((C17O1) C658270Pl8.LIZ(C17O1.class)).kT();
        Activity currentActivity = ((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
            ScopeManager scopeManager = ScopeManager.LIZ;
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            scopeManager.getClass();
            InterfaceC1115340f1N interfaceC1115340f1N = (InterfaceC1115340f1N) ScopeManager.LJFF(companion, InterfaceC1115340f1N.class);
            if (interfaceC1115340f1N != null && (vipEmojiTemplatePanelC80 = interfaceC1115340f1N.c80(requestPage, authorId, z)) != null) {
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                InterfaceC1115340f1N.a3.getClass();
                vipEmojiTemplatePanelC80.show(supportFragmentManager, "VipEmojiTemplatePanel");
            }
        }
    }

    @Override // X.InterfaceC1148640ft5
    public Single<C12M5<C2520509nU>> uploadVipCustomEmoji(int i, String authorId, MultipartTypedOutput typedOutput) {
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(typedOutput, "typedOutput");
        Single<C12M5<C2520509nU>> singleSingleOrError = ((ProfitApi) ((InterfaceC1430390nDW) C658270Pl8.LIZ(InterfaceC1430390nDW.class)).getService(ProfitApi.class)).uploadSubscribeCustomEmoji(i, authorId, typedOutput).singleOrError();
        Intrinsics.checkNotNullExpressionValue(singleSingleOrError, "singleOrError(...)");
        return RxUtilKt.LJFF(singleSingleOrError);
    }
}
