package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.LaunchMode;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pn5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529320pn5 implements IContainer {
    public Activity a;
    public BulletContext b;
    public BulletContainerView c;

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final void bindContainerId(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final boolean canBackPress() {
        return false;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final boolean canGoBack() {
        return false;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final void enterBackground() {
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final void enterForeground() {
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final void finish() {
        throw null;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final String getBDXTag() {
        return "";
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final ISchemaData getCurrentSchema() {
        return null;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final Context getSystemContext() {
        return null;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final String getViewType() {
        return "page";
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final void hideError() {
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final void hideLoading() {
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final void interceptBackPress(boolean z) {
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final void loadSchema(String schema, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(schema, "schema");
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final void onVisibleChange(boolean z, Boolean bool) {
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final <T> void registerWeakHolder(Class<T> clazz, T t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final void release() {
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final void reloadTemplate(Map<String, ? extends Object> map) {
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final void sendEvent(IEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final void showLoading() {
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final void updateData(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final void updateGlobalProps(Map<String, ? extends Object> globalProps) {
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final void updateScreenMetrics(int i, int i2) {
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final LaunchMode getBDXLaunchMode() {
        return LaunchMode.MODE_UNSPECIFIED;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final KitType getKitType() {
        return KitType.WEB;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final void close() {
        Activity activity = this.a;
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final Map<String, Long> getPerfMap() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final WeakReference<Context> getWeakContext() {
        return new WeakReference<>(this.a);
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final String getBid() {
        String bid;
        BulletContext bulletContext = this.b;
        if (bulletContext == null || (bid = bulletContext.getBid()) == null) {
            return "default_bid";
        }
        return bid;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final String getContainerId() {
        String sessionId;
        BulletContext bulletContext = this.b;
        if (bulletContext == null || (sessionId = bulletContext.getSessionId()) == null) {
            return "";
        }
        return sessionId;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final ContextProviderFactory getContextProviderFactory() {
        BulletContainerView bulletContainerView = this.c;
        if (bulletContainerView != null) {
            return bulletContainerView.getProviderFactory();
        }
        return null;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final ISchemaData getSchemaData() {
        BulletContext bulletContext = this.b;
        if (bulletContext != null) {
            return bulletContext.getSchemaData();
        }
        return null;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final String getCurrentUrl() {
        IWebKitViewService iWebKitViewService;
        String currentUrl;
        BulletContainerView bulletContainerView = this.c;
        IKitViewService kitView = null;
        if (bulletContainerView != null) {
            kitView = bulletContainerView.getKitView();
        }
        if (!(kitView instanceof IWebKitViewService) || (iWebKitViewService = (IWebKitViewService) kitView) == null || (currentUrl = iWebKitViewService.getCurrentUrl()) == null) {
            return "";
        }
        return currentUrl;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final View getKitView() {
        IKitViewService kitView;
        BulletContainerView bulletContainerView = this.c;
        if (bulletContainerView != null && (kitView = bulletContainerView.getKitView()) != null) {
            return kitView.realView();
        }
        return null;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final void goBack() {
        Activity activity;
        IKitViewService kitView;
        BulletContainerView bulletContainerView = this.c;
        if ((bulletContainerView != null && (kitView = bulletContainerView.getKitView()) != null && kitView.onBackPressed()) || (activity = this.a) == null) {
            return;
        }
        activity.onBackPressed();
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final void onEngineReady(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public final void reload(Map<String, ? extends Object> map) {
        IKitViewService kitView;
        BulletContainerView bulletContainerView = this.c;
        if (bulletContainerView != null && (kitView = bulletContainerView.getKitView()) != null) {
            kitView.reloadCurrentUrl();
        }
    }
}
