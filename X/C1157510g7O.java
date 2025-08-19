package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0g7O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1157510g7O implements InterfaceC1155450g44 {
    public final ContextProviderFactory a;

    @Override // X.InterfaceC1155450g44
    public final void LIZ(JSONObject jSONObject) {
    }

    @Override // X.InterfaceC1155450g44
    public final C1156400g5b LIZIZ(String str) {
        return null;
    }

    @Override // X.InterfaceC1155450g44
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1155450g44
    public final void destroy() {
    }

    @Override // X.InterfaceC1155450g44
    public final View getRealView() {
        return null;
    }

    @Override // X.InterfaceC1155450g44
    public final void initView() {
    }

    @Override // X.InterfaceC1155450g44
    public final boolean isShowing() {
        return false;
    }

    @Override // X.InterfaceC1155450g44
    public final void loadUrl(String str) {
    }

    @Override // X.InterfaceC1155450g44
    public final void onClose() {
    }

    @Override // X.InterfaceC1155450g44
    public final void onHide() {
    }

    @Override // X.InterfaceC1155450g44
    public final void onOpen() {
    }

    @Override // X.InterfaceC1155450g44
    public final void onShow() {
    }

    @Override // X.InterfaceC1155450g44
    public final void registerXBridges(List<Class<? extends XBridgeMethod>> list) {
    }

    @Override // X.InterfaceC1155450g44
    public final void setGlobalProps(Map<String, ? extends Object> map) {
    }

    @Override // X.InterfaceC1155450g44
    public final void updateScreenMetrics(int i, int i2) {
    }

    public C1157510g7O(ContextProviderFactory contextProviderFactory) {
        this.a = contextProviderFactory;
    }

    @Override // X.InterfaceC1155450g44
    public final void sendEvent(String str, JSONObject jSONObject) {
        IContextProvider provider;
        IBulletContainer iBulletContainer;
        IKitViewService kitView;
        Object objJsonObjectToJavaOnlyMap;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        if (luckyCatConfigManager.isDebug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try send event : ");
            sb.append(str);
            sb.append("  params : ");
            if (jSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            StringBuilderCache.release(sb);
        }
        if (!StringsKt__StringsKt.isBlank(str)) {
            ArrayList arrayList = new ArrayList();
            if (jSONObject != null && (objJsonObjectToJavaOnlyMap = C1157470g7K.b.jsonObjectToJavaOnlyMap(jSONObject)) != null) {
                arrayList.add(objJsonObjectToJavaOnlyMap);
            }
            ContextProviderFactory contextProviderFactory = this.a;
            if (contextProviderFactory != null && (provider = contextProviderFactory.getProvider(IBulletContainer.class)) != null && (iBulletContainer = (IBulletContainer) provider.provideInstance()) != null && (kitView = iBulletContainer.getKitView()) != null) {
                kitView.sendEvent(str, arrayList, false);
            }
        }
    }
}
