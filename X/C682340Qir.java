package X;

import android.os.Bundle;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordAsyncLoadingScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C682340Qir extends LogicComponent<C0GU8> implements C0GU8, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final C682340Qir c;
    public RecordAsyncLoadingScene d;
    public final C680150QfK e;
    public final C682310Qio f;
    public final List<InterfaceC682330Qiq> g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0GU8
    public final void removeScene() {
        RecordAsyncLoadingScene recordAsyncLoadingScene = this.d;
        if (recordAsyncLoadingScene != null) {
            recordAsyncLoadingScene.removeScene();
        }
    }

    @Override // X.C0GU8
    public final boolean isShowing() {
        if (this.d != null && this.f.a) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C682340Qir.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        h = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        NavigationScene navigationSceneLIZ = C0GY5.LIZ(this.b);
        if (navigationSceneLIZ != null) {
            navigationSceneLIZ.LLJJIJIL(this, this.f);
        }
    }

    @Override // X.C0GU8
    public final void t7() {
        if (isShowing()) {
            HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(this);
            QmiHandler.setName2(handlerC285110Azi, "RecordAsyncLoadingComponent_tryAgainAsyncState");
            handlerC285110Azi.post(new Runnable() { // from class: X.0Qis
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecordAsyncLoadingScene recordAsyncLoadingScene = this.a.d;
                    if (recordAsyncLoadingScene != null) {
                        recordAsyncLoadingScene.resetView("network_failed");
                    }
                }
            });
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        NavigationScene navigationSceneLIZ = C0GY5.LIZ(this.b);
        if (navigationSceneLIZ != null) {
            C682310Qio c682310Qio = this.f;
            C20342614c1.LIZ();
            ((ArrayList) navigationSceneLIZ.k).remove(c682310Qio);
        }
        RecordAsyncLoadingScene recordAsyncLoadingScene = this.d;
        if (recordAsyncLoadingScene != null) {
            recordAsyncLoadingScene.dispose();
        }
        this.d = null;
    }

    @Override // X.C0GU8
    public final void KG0(InterfaceC682330Qiq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.g).add(listener);
    }

    @Override // X.C0GU8
    public final void changeUILoading(int i) {
        if (isShowing()) {
            RecordAsyncLoadingScene recordAsyncLoadingScene = this.d;
            if (recordAsyncLoadingScene != null) {
                recordAsyncLoadingScene.dispose();
            }
            RecordAsyncLoadingScene recordAsyncLoadingScene2 = this.d;
            if (recordAsyncLoadingScene2 != null) {
                recordAsyncLoadingScene2.changeUILoading(i);
            }
        }
    }

    @Override // X.C0GU8
    public final void YS(Bundle bundle) {
        NavigationScene navigationSceneLIZ;
        AbstractC2275091Dua sceneAnimatorExecutor;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (Intrinsics.areEqual(((ShortVideoContext) this.e.getValue(this, h[0])).getEditReportModel().getShootWay(), "duet")) {
            C1G59.LIZJ(C0GE0.LIZIZ, "record in duet");
            return;
        }
        if (isShowing() || ((navigationSceneLIZ = C0GY5.LIZ(this.b)) != null && C703150RbK.LIZIZ(navigationSceneLIZ, RecordAsyncLoadingScene.class))) {
            C1G59.LIZJ(C0GE0.LIZIZ, "is showing view");
            return;
        }
        C1G59.LIZJ(C0GE0.LIZIZ, "show view");
        RecordAsyncLoadingScene recordAsyncLoadingScene = new RecordAsyncLoadingScene(this.a);
        recordAsyncLoadingScene.setArguments(bundle);
        this.d = recordAsyncLoadingScene;
        C2268861DkX c2268861DkX = new C2268861DkX();
        c2268861DkX.LIZ = true;
        RecordAsyncLoadingScene recordAsyncLoadingScene2 = this.d;
        if (recordAsyncLoadingScene2 != null) {
            sceneAnimatorExecutor = recordAsyncLoadingScene2.getSceneAnimatorExecutor();
        } else {
            sceneAnimatorExecutor = null;
        }
        Intrinsics.checkNotNull(sceneAnimatorExecutor);
        c2268861DkX.LIZJ = sceneAnimatorExecutor;
        NavigationScene navigationSceneLIZ2 = C0GY5.LIZ(this.b);
        if (navigationSceneLIZ2 != null) {
            RecordAsyncLoadingScene recordAsyncLoadingScene3 = this.d;
            Intrinsics.checkNotNull(recordAsyncLoadingScene3);
            navigationSceneLIZ2.LLLILZLLLI(recordAsyncLoadingScene3, c2268861DkX.LIZ());
        }
    }

    public C682340Qir(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = this;
        this.e = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.f = new C682310Qio(this);
        this.g = new ArrayList();
    }
}
