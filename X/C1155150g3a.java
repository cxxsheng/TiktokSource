package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxFragment;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0g3a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155150g3a extends LuckyCatLynxFragment implements InterfaceC1154250g28 {
    public InterfaceC1154300g2D z;

    @Override // com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxFragment
    public final void _$_clearFindViewByIdCache() {
    }

    @Override // com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ug/sdk/luckycat/impl/lynx/LynxTaskTabFragment";
    }

    @Override // com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LynxTaskTabFragment";
    }

    @Override // com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxFragment, androidx.fragment.app.Fragment
    public final /* synthetic */ void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxFragment, androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        InterfaceC1154300g2D interfaceC1154300g2D = this.z;
        if (interfaceC1154300g2D != null) {
            ((C1154310g2E) interfaceC1154300g2D).LIZJ();
        }
    }

    @Override // com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxFragment
    public final Map<String, Object> vV() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("isTaskTab", 1);
        return linkedHashMap;
    }

    @Override // com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxFragment, X.InterfaceC1152050fya
    public final boolean enableAutoRetry() {
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("common", "enable_lynx_auto_retry");
        if (objLJIIJ instanceof Boolean) {
            return ((Boolean) objLJIIJ).booleanValue();
        }
        return true;
    }

    @Override // X.InterfaceC1154250g28
    public final void iQ() throws JSONException {
        InterfaceC1154300g2D interfaceC1154300g2D = this.z;
        if (interfaceC1154300g2D != null) {
            C1154310g2E c1154310g2E = (C1154310g2E) interfaceC1154300g2D;
            c1154310g2E.LIZIZ = true;
            if (c1154310g2E.LIZ) {
                c1154310g2E.LIZJ.getClass();
                C1154350g2I.LIZIZ(true);
            }
        }
        onPageVisible();
    }

    @Override // X.InterfaceC1154250g28
    public final void mH() throws JSONException {
        InterfaceC1154300g2D interfaceC1154300g2D = this.z;
        if (interfaceC1154300g2D != null) {
            ((C1154310g2E) interfaceC1154300g2D).LIZIZ = false;
        }
        this.c = false;
        InterfaceC1155450g44 interfaceC1155450g44 = this.g;
        if (interfaceC1155450g44 != null) {
            interfaceC1155450g44.onHide();
            sendPageVisibleEvent(false);
        }
        C1157710g7i c1157710g7i = this.r;
        if (c1157710g7i != null) {
            c1157710g7i.LJIIL();
        }
    }

    public C1155150g3a() {
        Bundle bundle = new Bundle();
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        String lynxTabTaskUrl = luckyCatConfigManager.getLynxTabTaskUrl();
        if (C633902So.LIZIZ(lynxTabTaskUrl)) {
            lynxTabTaskUrl = C1155740g4X.LIZ(null, lynxTabTaskUrl, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("task_url: ");
            sb.append(lynxTabTaskUrl);
            C1160410gC4.LIZJ("LuckyCatLynxFragment", StringBuilderCache.release(sb));
        }
        bundle.putString("luckycat_lynx_bundle_scheme", lynxTabTaskUrl);
        C1156380g5Z.LIZIZ(lynxTabTaskUrl, false);
        setArguments(bundle);
        this.k = true;
    }

    @Override // com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxFragment
    public final void sendPageVisibleEvent(boolean z) throws JSONException {
        super.sendPageVisibleEvent(z);
    }

    @Override // com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        C1154310g2E c1154310g2ELJJJIL;
        InterfaceC1154330g2G interfaceC1154330g2G = (InterfaceC1154330g2G) UgServiceMgr.get(InterfaceC1154330g2G.class);
        if (interfaceC1154330g2G != null && (c1154310g2ELJJJIL = interfaceC1154330g2G.LJJJIL()) != null) {
            c1154310g2ELJJJIL.LIZIZ();
        } else {
            c1154310g2ELJJJIL = null;
        }
        this.z = c1154310g2ELJJJIL;
        super.onCreate(bundle);
    }
}
