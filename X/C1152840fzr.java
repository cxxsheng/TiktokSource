package X;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.lynx.CloseType;
import com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyFloatBarViewManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.model.PageLoadReason;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0fzr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1152840fzr implements InterfaceC1152050fya {
    public final ContextProviderFactory a;

    @Override // X.InterfaceC1152050fya
    public final void close(CloseType closeType) {
    }

    @Override // X.InterfaceC1152050fya
    public final boolean enableAutoRetry() {
        return false;
    }

    @Override // X.InterfaceC1152050fya
    public final InterfaceC1155450g44 getLuckyCatView() {
        return null;
    }

    @Override // X.InterfaceC1152050fya
    public final C1157710g7i getViewPageHook() {
        return null;
    }

    @Override // X.InterfaceC1152050fya
    public final boolean isPageVisible() {
        return false;
    }

    @Override // X.InterfaceC1152050fya
    public final boolean isTab() {
        return false;
    }

    @Override // X.InterfaceC1152050fya
    public final boolean isThisFragmentSelected() {
        return false;
    }

    @Override // X.InterfaceC1152050fya
    public final Bundle getExtra() {
        return new Bundle();
    }

    @Override // X.InterfaceC1152050fya
    public final boolean isDebug() {
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        return luckyCatConfigManager.isDebug();
    }

    @Override // X.InterfaceC1152050fya
    public final String getContainerID() {
        IBulletContainer iBulletContainer;
        IContextProvider provider = this.a.getProvider(IBulletContainer.class);
        if (provider != null && (iBulletContainer = (IBulletContainer) provider.provideInstance()) != null) {
            return iBulletContainer.getSessionId();
        }
        return null;
    }

    @Override // X.InterfaceC1152050fya
    public final String getCurrentUrl() {
        IBulletContainer iBulletContainer;
        BulletContext bulletContext;
        SchemaModelUnion schemaModelUnion;
        ISchemaData iSchemaData;
        Uri originUrl;
        IContextProvider provider = this.a.getProvider(IBulletContainer.class);
        String string = null;
        if (provider != null && (iBulletContainer = (IBulletContainer) provider.provideInstance()) != null && (bulletContext = iBulletContainer.getBulletContext()) != null && (schemaModelUnion = bulletContext.getSchemaModelUnion()) != null && (iSchemaData = schemaModelUnion.LIZ) != null && (originUrl = iSchemaData.getOriginUrl()) != null) {
            string = originUrl.toString();
        }
        return C1155470g46.LJI(string);
    }

    @Override // X.InterfaceC1152050fya
    public final String getSchema() {
        IBulletContainer iBulletContainer;
        BulletContext bulletContext;
        SchemaModelUnion schemaModelUnion;
        ISchemaData iSchemaData;
        Uri originUrl;
        IContextProvider provider = this.a.getProvider(IBulletContainer.class);
        if (provider == null || (iBulletContainer = (IBulletContainer) provider.provideInstance()) == null || (bulletContext = iBulletContainer.getBulletContext()) == null || (schemaModelUnion = bulletContext.getSchemaModelUnion()) == null || (iSchemaData = schemaModelUnion.LIZ) == null || (originUrl = iSchemaData.getOriginUrl()) == null) {
            return null;
        }
        return originUrl.toString();
    }

    public C1152840fzr(ContextProviderFactory contextProviderFactory) {
        this.a = contextProviderFactory;
    }

    @Override // X.InterfaceC1152050fya
    public final void loadUrl(PageLoadReason pageLoadReason) {
        IContextProvider provider;
        IBulletContainer iBulletContainer;
        if (pageLoadReason == PageLoadReason.PAGE_RELOAD && (provider = this.a.getProvider(IBulletContainer.class)) != null && (iBulletContainer = (IBulletContainer) provider.provideInstance()) != null) {
            iBulletContainer.reLoadUri();
        }
    }

    @Override // X.InterfaceC1152050fya
    public final void onPageReady(boolean z) {
        String strReplace$default;
        LuckyFloatBarViewManager luckyFloatBarViewManager = LuckyFloatBarViewManager.c;
        String schema = getSchema();
        luckyFloatBarViewManager.getClass();
        if (schema != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(schema, "preload_popup", "show_on_success", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryShow url: ");
        sb.append(strReplace$default);
        C1160410gC4.LIZJ("LuckyBulletCardViewManager", StringBuilderCache.release(sb));
        WeakReference<View> weakReference = luckyFloatBarViewManager.LJIJJLI().get(strReplace$default);
        if (weakReference != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showView url: ");
            sb2.append(strReplace$default);
            C1160410gC4.LIZJ("LuckyBulletCardViewManager", StringBuilderCache.release(sb2));
            View view = weakReference.get();
            if (view != null) {
                if (view.getVisibility() != 0) {
                    view.setVisibility(0);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("already VISIBLE: ");
                    sb3.append(strReplace$default);
                    C1160410gC4.LIZJ("LuckyBulletCardViewManager", StringBuilderCache.release(sb3));
                    return;
                }
            }
            LuckyFloatBarViewManager.LJIJJ(view);
        }
    }
}
