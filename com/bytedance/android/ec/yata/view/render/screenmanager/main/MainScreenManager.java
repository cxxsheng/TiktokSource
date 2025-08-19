package com.bytedance.android.ec.yata.view.render.screenmanager.main;

import X.InterfaceC1829970xc0;
import X.InterfaceC1830020xc5;
import com.bytedance.android.ec.yata.YaTaInstance;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes53.dex */
public final class MainScreenManager {
    public static final /* synthetic */ KProperty[] LIZLLL;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 113));
    public final YaTaInstance LIZIZ;
    public final InterfaceC1830020xc5 LIZJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MainScreenManager.class), "renderTreeManager", "getRenderTreeManager()Lcom/bytedance/android/ec/yata/view/render/tree/IRenderTreeManager;");
        Reflection.property1(propertyReference1Impl);
        LIZLLL = new KProperty[]{propertyReference1Impl};
    }

    public final InterfaceC1829970xc0 LIZ() {
        Lazy lazy = this.LIZ;
        KProperty[] kPropertyArr = LIZLLL;
        return (InterfaceC1829970xc0) lazy.getValue();
    }

    public MainScreenManager(YaTaInstance yaTaInstance, InterfaceC1830020xc5 interfaceC1830020xc5) {
        this.LIZIZ = yaTaInstance;
        this.LIZJ = interfaceC1830020xc5;
    }
}
