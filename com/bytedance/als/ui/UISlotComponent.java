package com.bytedance.als.ui;

import X.AbstractC2274651Dts;
import X.C1984707jG;
import X.InterfaceC383470Ety;
import com.bytedance.als.ui.UIScene;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public abstract class UISlotComponent<API_COMPONENT extends InterfaceC383470Ety, SCENE extends UIScene<STATE, ACTION>, STATE, ACTION> extends UIStateComponent<API_COMPONENT, STATE, ACTION> {
    public final AbstractC2274651Dts _parentScene;
    public Visibility defaultVisibility;
    public final int hideAnimationRes;
    public final Lazy scene$delegate;
    public final Function0<SCENE> sceneInstance;
    public final String sceneTag;
    public final int showAnimationRes;
    public int slotId;
    public Class<?> uiClass;

    public int getHideAnimationRes() {
        return this.hideAnimationRes;
    }

    public Function0<SCENE> getSceneInstance() {
        return this.sceneInstance;
    }

    public int getShowAnimationRes() {
        return this.showAnimationRes;
    }

    public final int getSlotId$als_release() {
        return this.slotId;
    }

    public final Visibility getDefaultVisibility$als_release() {
        Visibility visibility = this.defaultVisibility;
        if (visibility != null) {
            return visibility;
        }
        Intrinsics.throwUninitializedPropertyAccessException("defaultVisibility");
        return null;
    }

    public final SCENE getScene() {
        return (SCENE) this.scene$delegate.getValue();
    }

    public final Class<?> getUiClass$als_release() {
        Class<?> cls = this.uiClass;
        if (cls != null) {
            return cls;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiClass");
        return null;
    }

    public void hide() {
        C1984707jG.LIZ(new ALambdaS880S0100000_49((UISlotComponent) this, 4));
    }

    public void show() {
        C1984707jG.LIZ(new ALambdaS880S0100000_49((UISlotComponent) this, 7));
    }

    @Override // com.bytedance.als.LogicComponent
    public void onCreate() {
        super.onCreate();
        Scene sceneFindSceneByTag = this._parentScene.findSceneByTag(this.sceneTag);
        if (sceneFindSceneByTag != null) {
            this._parentScene.remove(sceneFindSceneByTag);
        }
        if (getDefaultVisibility$als_release() == Visibility.SHOW) {
            show();
        }
    }

    public final void setSlotId$als_release(int i) {
        this.slotId = i;
    }

    public final void setDefaultVisibility$als_release(Visibility visibility) {
        Intrinsics.checkNotNullParameter(visibility, "<set-?>");
        this.defaultVisibility = visibility;
    }

    public final void setUiClass$als_release(Class<?> cls) {
        Intrinsics.checkNotNullParameter(cls, "<set-?>");
        this.uiClass = cls;
    }

    public UISlotComponent(AbstractC2274651Dts _parentScene) {
        Intrinsics.checkNotNullParameter(_parentScene, "_parentScene");
        this._parentScene = _parentScene;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UISlotComponent#");
        sb.append(getClass().getName());
        sb.append('#');
        sb.append(UUID.randomUUID());
        this.sceneTag = StringBuilderCache.release(sb);
        this.scene$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49((UISlotComponent) this, 5));
        this.sceneInstance = new ALambdaS880S0100000_49((UISlotComponent) this, 6);
    }
}
