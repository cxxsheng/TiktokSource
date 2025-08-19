package com.bytedance.android.live.broadcastgame.openplatform.interacttools;

import X.C1479350oUU;
import X.C21116817db;
import X.C21117317dg;
import X.InterfaceC21118217dp;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.live.componentsmarket.api.draggable.DraggableComponentState;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class DraggableComponentDataStore extends BaseMVIDataStore<DraggableComponentDataStore> {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final FrameLayout.LayoutParams e;
    public final ViewGroup f;
    public final ReadOnlyProperty g;
    public final ReadOnlyProperty h;
    public final ReadOnlyProperty i;
    public final ReadOnlyProperty j;
    public final ReadOnlyProperty k;
    public final ReadOnlyProperty l;

    /* renamed from: m, reason: collision with root package name */
    public final ReadOnlyProperty f5730m;
    public final InterfaceC21118217dp n;
    public final InterfaceC21118217dp o;
    public final InterfaceC21118217dp p;
    public final InterfaceC21118217dp q;
    public final InterfaceC21118217dp r;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DraggableComponentDataStore.class, "currentShowMode", "getCurrentShowMode()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(DraggableComponentDataStore.class, "currentShowPosition", "getCurrentShowPosition()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(DraggableComponentDataStore.class, "currentShowStyle", "getCurrentShowStyle()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(DraggableComponentDataStore.class, "currentPayload", "getCurrentPayload()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(DraggableComponentDataStore.class, "currentPlaceHolderHeight", "getCurrentPlaceHolderHeight()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(DraggableComponentDataStore.class, "enableDrag", "getEnableDrag()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(DraggableComponentDataStore.class, "currentVisibility", "getCurrentVisibility()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(DraggableComponentDataStore.class, "_placeHolderHeight", "get_placeHolderHeight()I", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(DraggableComponentDataStore.class, "_currentShowModel", "get_currentShowModel()Lcom/bytedance/android/live/componentsmarket/api/draggable/DraggableComponentState$Mode;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(DraggableComponentDataStore.class, "_currentShowStyle", "get_currentShowStyle()Lcom/bytedance/android/live/componentsmarket/api/draggable/DraggableComponentState$Style;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(DraggableComponentDataStore.class, "_currentLayout", "get_currentLayout()Lcom/bytedance/android/live/componentsmarket/api/draggable/model/DraggableLayout;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(DraggableComponentDataStore.class, "_currentPayload", "get_currentPayload()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl12);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
    }

    public final void LJIIIIZZ(C1479350oUU layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        LIZLLL(null, new ALambdaS516S0200000_43(this, layout, 11));
    }

    public final void LJIIIZ(DraggableComponentState.Mode style) {
        Intrinsics.checkNotNullParameter(style, "style");
        LIZLLL(null, new ALambdaS516S0200000_43(this, style, 12));
    }

    public DraggableComponentDataStore(String pluginId, FrameLayout.LayoutParams layoutParams, ViewGroup rootView) {
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.e = layoutParams;
        this.f = rootView;
        C21117317dg c21117317dgLIZ = LJFF(DraggableComponentState.Mode.EXPAND).LIZ();
        KProperty<Object>[] kPropertyArr = s;
        C21116817db c21116817dbLIZ = c21117317dgLIZ.LIZ(kPropertyArr[0]);
        this.g = c21116817dbLIZ;
        C21116817db c21116817dbLIZ2 = LJFF(new C1479350oUU(0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f)).LIZ().LIZ(kPropertyArr[1]);
        this.h = c21116817dbLIZ2;
        C21116817db c21116817dbLIZ3 = LJFF(DraggableComponentState.Style.DEFAULT).LIZ().LIZ(kPropertyArr[2]);
        this.i = c21116817dbLIZ3;
        C21116817db c21116817dbLIZ4 = LJFF("").LIZ().LIZ(kPropertyArr[3]);
        this.j = c21116817dbLIZ4;
        C21116817db c21116817dbLIZ5 = LJFF(0).LIZ().LIZ(kPropertyArr[4]);
        this.k = c21116817dbLIZ5;
        this.l = LJFF(Boolean.FALSE).LIZ().LIZ(kPropertyArr[5]);
        this.f5730m = LJFF(Boolean.TRUE).LIZ().LIZ(kPropertyArr[6]);
        this.n = (InterfaceC21118217dp) c21116817dbLIZ5.getValue(this, kPropertyArr[4]);
        this.o = (InterfaceC21118217dp) c21116817dbLIZ.getValue(this, kPropertyArr[0]);
        this.p = (InterfaceC21118217dp) c21116817dbLIZ3.getValue(this, kPropertyArr[2]);
        this.q = (InterfaceC21118217dp) c21116817dbLIZ2.getValue(this, kPropertyArr[1]);
        this.r = (InterfaceC21118217dp) c21116817dbLIZ4.getValue(this, kPropertyArr[3]);
        new CompositeDisposable();
    }
}
