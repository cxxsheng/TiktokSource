package com.bytedance.als.ui.group;

import X.AbstractC2274651Dts;
import X.C1386540m4n;
import X.C2269431DlS;
import X.C2274291DtI;
import X.C703120RbH;
import X.C717470RyQ;
import X.InterfaceC1386550m4o;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.ui.Visibility;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class UIGroupLogicComponent<T extends InterfaceC383470Ety> extends LogicComponent<T> implements InterfaceC383470Ety, InterfaceC680210QfQ, InterfaceC1386550m4o {
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final UIGroupLogicComponent c;
    public final String d;
    public int e;
    public Visibility f;
    public AbstractC2274651Dts g;
    public boolean h;
    public final C1386540m4n i;

    public abstract int A0();

    public int B0() {
        return 0;
    }

    public abstract void u0(AbstractC2274651Dts abstractC2274651Dts);

    @Override // com.bytedance.als.LogicComponent
    public T getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    public final AbstractC2274651Dts z0() {
        AbstractC2274651Dts abstractC2274651Dts = this.g;
        if (abstractC2274651Dts != null) {
            return abstractC2274651Dts;
        }
        Intrinsics.throwUninitializedPropertyAccessException("childContainerGroupScene");
        return null;
    }

    public final void clear() {
        Scene sceneFindSceneByTag = this.a.findSceneByTag(this.d);
        if (sceneFindSceneByTag != null) {
            if (B0() != 0) {
                this.a.remove(sceneFindSceneByTag, B0());
            } else {
                this.a.remove(sceneFindSceneByTag);
            }
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public void onDestroy() {
        super.onDestroy();
        if (this.h) {
            this.a.unregisterChildSceneLifecycleCallbacks(this.i);
            this.h = false;
        }
    }

    public final void s0() throws Resources.NotFoundException {
        if (!this.h) {
            this.a.registerChildSceneLifecycleCallbacks(this.i, false);
            this.h = true;
        }
        this.a.add(this.e, z0(), this.d);
    }

    @Override // com.bytedance.als.LogicComponent
    public void onCreate() {
        super.onCreate();
        if (this.a.findSceneByTag(this.d) != null) {
            AbstractC2274651Dts abstractC2274651Dts = this.a;
            String tag = this.d;
            Intrinsics.checkNotNullParameter(abstractC2274651Dts, "<this>");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Scene sceneFindSceneByTag = abstractC2274651Dts.findSceneByTag(tag);
            if (sceneFindSceneByTag != null) {
                abstractC2274651Dts.remove(sceneFindSceneByTag);
            }
        }
        Visibility visibility = this.f;
        if (visibility == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultVisibility");
            visibility = null;
        }
        if (visibility == Visibility.SHOW) {
            show();
        }
    }

    public final void show() {
        if (this.g == null) {
            final int iA0 = A0();
            this.g = new AbstractC2274651Dts(iA0) { // from class: X.0Qjn
                public final int a;

                {
                    this.a = iA0;
                }

                @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
                public final void onCreate(Bundle bundle) {
                    super.onCreate(bundle);
                    List<Scene> sceneList = getSceneList();
                    Intrinsics.checkNotNullExpressionValue(sceneList, "sceneList");
                    Iterator it = CollectionsKt___CollectionsKt.toList(sceneList).iterator();
                    while (it.hasNext()) {
                        remove((Scene) it.next());
                    }
                }

                @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
                public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
                    return onCreateView(layoutInflater, viewGroup, bundle);
                }

                @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
                public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(container, "container");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, this.a, container, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
                    return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                }
            };
            if (this.a.findSceneByTag(this.d) != null) {
                AbstractC2274651Dts abstractC2274651Dts = this.a;
                String tag = this.d;
                Intrinsics.checkNotNullParameter(abstractC2274651Dts, "<this>");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Scene sceneFindSceneByTag = abstractC2274651Dts.findSceneByTag(tag);
                if (sceneFindSceneByTag != null) {
                    abstractC2274651Dts.remove(sceneFindSceneByTag);
                }
            }
            this.a.disableSupportRestore();
            s0();
            return;
        }
        if (this.a.isShowing(z0())) {
            return;
        }
        if (this.a.isAdded(z0())) {
            this.a.show(z0());
        } else {
            s0();
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0m4n] */
    public UIGroupLogicComponent(AbstractC2274651Dts parentGroupScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentGroupScene, "parentGroupScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentGroupScene;
        this.b = diContainer;
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.bytedance.als.ui.group.UIGroupLogicComponent");
        this.c = this;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIGroupLogicComponent#");
        sb.append(getClass().getName());
        sb.append('#');
        sb.append(UUID.randomUUID());
        this.d = StringBuilderCache.release(sb);
        this.e = -1;
        this.i = new C703120RbH(this) { // from class: X.0m4n
            public final /* synthetic */ UIGroupLogicComponent<T> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.C703120RbH, X.InterfaceC2274701Dtx
            public final void LJIJJ(Scene scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (Intrinsics.areEqual(scene, this.LIZ.z0())) {
                    this.LIZ.a.unregisterChildSceneLifecycleCallbacks(this);
                    UIGroupLogicComponent<T> uIGroupLogicComponent = this.LIZ;
                    uIGroupLogicComponent.h = false;
                    uIGroupLogicComponent.u0(uIGroupLogicComponent.z0());
                }
            }
        };
    }

    public static AlsComponentBuilder t0(UIGroupLogicComponent uIGroupLogicComponent, Function1 init) {
        uIGroupLogicComponent.getClass();
        Intrinsics.checkNotNullParameter(init, "init");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uIGroupLogicComponent);
        sb.append(" UIGroupLogicComponent attach{} start");
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        AlsComponentBuilder alsComponentBuilder = new AlsComponentBuilder(AlsDSLKt.LJIIJ(null, uIGroupLogicComponent.z0(), null));
        init.invoke(alsComponentBuilder);
        alsComponentBuilder.LIZ.LJII();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(uIGroupLogicComponent);
        sb2.append(" UIGroupLogicComponent attach{} end");
        C2269431DlS.LIZ(StringBuilderCache.release(sb2));
        return alsComponentBuilder;
    }

    public static void x0(UIGroupLogicComponent uIGroupLogicComponent, Function1 init) {
        uIGroupLogicComponent.getClass();
        Intrinsics.checkNotNullParameter(init, "init");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uIGroupLogicComponent);
        sb.append(" UIGroupLogicComponent data{} start");
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        C717470RyQ c717470RyQLIZLLL = C2274291DtI.LIZLLL(null, uIGroupLogicComponent.z0(), false, uIGroupLogicComponent.b, 4);
        init.invoke(c717470RyQLIZLLL.c);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(uIGroupLogicComponent);
        sb2.append(" UIGroupLogicComponent data{} end");
        C2269431DlS.LIZ(StringBuilderCache.release(sb2));
        c717470RyQLIZLLL.Yk1();
    }
}
