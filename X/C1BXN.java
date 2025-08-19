package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.api.popview.CommonForceTrigger;
import com.ss.android.ugc.aweme.base.ui.bridge.HomeStructCommonBridgeServiceImpl;
import com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.config.ITabColorThemeManagerProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BXN, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BXN implements IHomeStructCommonBridgeService {
    public static final C1BXN LIZIZ = new C1BXN();
    public final /* synthetic */ IHomeStructCommonBridgeService LIZ;

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean A7() {
        return this.LIZ.A7();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String B7(boolean z) {
        return this.LIZ.B7(z);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final C1BT3 C7() {
        return this.LIZ.C7();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean D7(C1BUN config, String str, boolean z, String tag) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(tag, "tag");
        return this.LIZ.D7(config, str, z, tag);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final C1BS8 E7() {
        return this.LIZ.E7();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean F7() {
        return this.LIZ.F7();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final ITabColorThemeManagerProxy G7() {
        return this.LIZ.G7();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final C1FFD H7() {
        return this.LIZ.H7();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final C1BUQ I7(C1BNM tabContext, C1BUR bridge) {
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        return this.LIZ.I7(tabContext, bridge);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final C1BQW J7(C1BNM tabContext, C1BQU bridge) {
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        return this.LIZ.J7(tabContext, bridge);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String K7(int i) {
        return this.LIZ.K7(i);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean L7(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.LIZ.L7(tabId);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String LIZ(String parentTabId) {
        Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
        return this.LIZ.LIZ(parentTabId);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final long LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final C2307651FEi LIZLLL(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.LIZ.LIZLLL(tabId);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final InterfaceC19822612aL LJ(String componentId, CommonForceTrigger trigger) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        return this.LIZ.LJ(componentId, trigger);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String M7(Fragment fragment) {
        return this.LIZ.M7(fragment);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String N7(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.N7(activity);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final Bundle O7(TabRouteConfig tabRouteConfig) {
        Intrinsics.checkNotNullParameter(tabRouteConfig, "tabRouteConfig");
        return this.LIZ.O7(tabRouteConfig);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final C0XP8 P7(String str) {
        return this.LIZ.P7(str);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final int Q7() {
        return this.LIZ.Q7();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String R7() {
        return this.LIZ.R7();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean S7() {
        return this.LIZ.S7();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean T7() {
        return this.LIZ.T7();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final C1FK6 U7() {
        return this.LIZ.U7();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final C1BQJ V7(C2209221BRt tetrisPage) {
        Intrinsics.checkNotNullParameter(tetrisPage, "tetrisPage");
        return this.LIZ.V7(tetrisPage);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String W7() {
        return this.LIZ.W7();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final Object X7() {
        return this.LIZ.X7();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String Y7() {
        return this.LIZ.Y7();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final void Z7(View layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        this.LIZ.Z7(layout);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String a8() {
        return this.LIZ.a8();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final InterfaceC2207221BKb b8(C2207911BMs rootNode) {
        Intrinsics.checkNotNullParameter(rootNode, "rootNode");
        return this.LIZ.b8(rootNode);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final InterfaceC2211051BYu c8(Context context, ViewGroup container) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        return this.LIZ.c8(context, container);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean d8() {
        return this.LIZ.d8();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final AbstractC837770Wmy e8() {
        return this.LIZ.e8();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean f8(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.LIZ.f8(tabId);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String getCurUserId() {
        return this.LIZ.getCurUserId();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final String getServerDeviceId() {
        return this.LIZ.getServerDeviceId();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean isFoldDevice() {
        return this.LIZ.isFoldDevice();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean isMainActivity(Activity activity) {
        return this.LIZ.isMainActivity(activity);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean y7(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.LIZ.y7(tabId);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IHomeStructCommonBridgeService
    public final boolean z7() {
        return this.LIZ.z7();
    }

    public C1BXN() {
        IHomeStructCommonBridgeService iHomeStructCommonBridgeServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomeStructCommonBridgeService.class, false);
        if (serviceFromMap != null) {
            iHomeStructCommonBridgeServiceLJFF = (IHomeStructCommonBridgeService) serviceFromMap;
        } else {
            iHomeStructCommonBridgeServiceLJFF = HomeStructCommonBridgeServiceImpl.LJFF();
        }
        this.LIZ = iHomeStructCommonBridgeServiceLJFF;
    }
}
