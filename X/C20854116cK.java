package X;

import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.popviewmanager.DynamicPopViewTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16cK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20854116cK implements InterfaceC19822312aI {
    public static void LIZLLL(String str) {
        ALog.i("PopViewManager", str);
    }

    public static LynxInitDataWrapper LIZJ(InterfaceC19821612aB interfaceC19821612aB) {
        LynxInitDataWrapper lynxInitDataWrapper = new LynxInitDataWrapper();
        lynxInitDataWrapper.put("params", MapsKt__MapsKt.mapOf(TuplesKt.to("pop_id", interfaceC19821612aB.getId()), TuplesKt.to("pop_trigger", interfaceC19821612aB.getTrigger().getTag()), TuplesKt.to("pop_priority", String.valueOf(interfaceC19821612aB.getPriority()))));
        return lynxInitDataWrapper;
    }

    @Override // X.InterfaceC19822312aI
    public final void LIZ(InterfaceC19821612aB dynamicPopViewRegistry, String controllerSchema, FragmentActivity activity, final DynamicPopViewTask.AnonymousClass1.C00861 stateCallBack) {
        Intrinsics.checkNotNullParameter(dynamicPopViewRegistry, "dynamicPopViewRegistry");
        Intrinsics.checkNotNullParameter(controllerSchema, "controllerSchema");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(stateCallBack, "stateCallBack");
        BulletContainerView bulletContainerView = new BulletContainerView(activity, null, 0);
        C1541590q6s c1541590q6s = new C1541590q6s(activity);
        Object context = bulletContainerView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        c1541590q6s.LJFF((LifecycleOwner) context);
        bulletContainerView.setActivityWrapper(c1541590q6s);
        Uri uriOldToNew = BulletUriBuilder.oldToNew(controllerSchema);
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerHolder(LynxInitDataWrapper.class, LIZJ(dynamicPopViewRegistry));
        bulletContainerView.loadUri(uriOldToNew, null, contextProviderFactory, new IBulletLifeCycle.Base() { // from class: X.0cT5
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                stateCallBack.onLoadFailed();
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onLoadUriSuccess(uri, iKitViewService);
                stateCallBack.onLoadSuccess();
            }
        });
    }

    @Override // X.InterfaceC19822312aI
    public final void LIZIZ(final InterfaceC19821612aB dynamicPopViewRegistry, String schema, FragmentActivity activity, final DynamicPopViewTask.C2428691 stateCallBack) {
        Intrinsics.checkNotNullParameter(dynamicPopViewRegistry, "dynamicPopViewRegistry");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(stateCallBack, "stateCallBack");
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNull(uri);
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!Intrinsics.areEqual(uri.getHost(), "lynxview") && !Intrinsics.areEqual(uri.getHost(), "lynxview_popup")) {
            stateCallBack.onFailed();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DynamicPopView(");
            sb.append(dynamicPopViewRegistry.getId());
            sb.append(") not lynx view nor lynx popup");
            LIZLLL(StringBuilderCache.release(sb));
            return;
        }
        RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
        routerOpenConfig.setLynxInitData(LIZJ(dynamicPopViewRegistry));
        if (Intrinsics.areEqual(uri.getHost(), "lynxview_popup")) {
            routerOpenConfig.setUiLifecycleListener(new IBulletUILifecycleListener() { // from class: X.16cL
                @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onClose(IBulletUIComponent component) {
                    Intrinsics.checkNotNullParameter(component, "component");
                    C20854116cK c20854116cK = this.a;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("DynamicPopView(");
                    sb2.append(dynamicPopViewRegistry.getId());
                    sb2.append(") onClose");
                    String strRelease = StringBuilderCache.release(sb2);
                    c20854116cK.getClass();
                    C20854116cK.LIZLLL(strRelease);
                    stateCallBack.onDismissed();
                }

                @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onLoadSuccess(IBulletUIComponent component) {
                    Intrinsics.checkNotNullParameter(component, "component");
                    C20854116cK c20854116cK = this.a;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("DynamicPopView(");
                    sb2.append(dynamicPopViewRegistry.getId());
                    sb2.append(") onLoadSuccess");
                    String strRelease = StringBuilderCache.release(sb2);
                    c20854116cK.getClass();
                    C20854116cK.LIZLLL(strRelease);
                }

                @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onOpen(IBulletUIComponent component) {
                    Intrinsics.checkNotNullParameter(component, "component");
                    C20854116cK c20854116cK = this.a;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("DynamicPopView(");
                    sb2.append(dynamicPopViewRegistry.getId());
                    sb2.append(") onOpen");
                    String strRelease = StringBuilderCache.release(sb2);
                    c20854116cK.getClass();
                    C20854116cK.LIZLLL(strRelease);
                    stateCallBack.onShown();
                }

                @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onLoadFailed(IBulletUIComponent iBulletUIComponent, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    C20854116cK c20854116cK = this.a;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("DynamicPopView(");
                    sb2.append(dynamicPopViewRegistry.getId());
                    sb2.append(") onLoadFailed");
                    String strRelease = StringBuilderCache.release(sb2);
                    c20854116cK.getClass();
                    C20854116cK.LIZLLL(strRelease);
                    stateCallBack.onFailed();
                }
            });
        }
        boolean zOpen = BulletSdk.INSTANCE.open(activity, uri, routerOpenConfig, "default_bid");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DynamicPopView(");
        sb2.append(dynamicPopViewRegistry.getId());
        sb2.append(") open result: ");
        sb2.append(zOpen);
        LIZLLL(StringBuilderCache.release(sb2));
        if (!zOpen) {
            stateCallBack.onFailed();
        } else {
            if (!Intrinsics.areEqual(uri.getHost(), "lynxview")) {
                return;
            }
            stateCallBack.onDismissed();
        }
    }
}
