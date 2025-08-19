package com.bytedance.android.ec.yata.common.executor;

import X.AbstractC20325814Yj;
import X.AbstractC20326314Yo;
import X.C20325514Yg;
import X.InterfaceC20326114Ym;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes37.dex */
public final class YataExecutor implements InterfaceC20326114Ym {
    public static final /* synthetic */ KProperty[] LIZLLL;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(13));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(12));

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(YataExecutor.class), "parallelQueue", "getParallelQueue()Lcom/bytedance/android/ec/yata/common/executor/ITaskQueue;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(YataExecutor.class), "mainQueue", "getMainQueue()Lcom/bytedance/android/ec/yata/common/executor/MainQueue;");
        Reflection.property1(propertyReference1Impl2);
        LIZLLL = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC20326114Ym
    public final ExecutorService LIZ() {
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        Intrinsics.checkExpressionValueIsNotNull(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "Executors.newSingleThreadExecutor()");
        return executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor;
    }

    @Override // X.InterfaceC20326114Ym
    public final void LIZLLL() {
        Lazy lazy = this.LIZJ;
        KProperty[] kPropertyArr = LIZLLL;
        ((C20325514Yg) lazy.getValue()).LIZ();
    }

    @Override // X.InterfaceC20326114Ym
    public final void destroy() {
        Lazy lazy = this.LIZIZ;
        KProperty[] kPropertyArr = LIZLLL;
        ((AbstractC20325814Yj) lazy.getValue()).LIZIZ();
        C20325514Yg c20325514Yg = (C20325514Yg) this.LIZJ.getValue();
        synchronized (c20325514Yg.LIZJ) {
            c20325514Yg.LIZ = true;
            ((ArrayList) c20325514Yg.LIZJ).clear();
        }
        Lazy lazy2 = c20325514Yg.LIZIZ;
        KProperty[] kPropertyArr2 = C20325514Yg.LJFF;
        QmiHandler.removeCallbacksAndMessages2((Handler) lazy2.getValue(), null);
        YaTaLog yaTaLog = YaTaLog.INSTANCE;
        AFLambdaS339S0000000_41 aFLambdaS339S0000000_41 = AFLambdaS339S0000000_41.get$arr$(11);
        yaTaLog.getClass();
        YaTaLog.LJI("YataExecutor", aFLambdaS339S0000000_41);
    }

    @Override // X.InterfaceC20326114Ym
    public final void LIZJ(String str, final Function0<Unit> function0) {
        Lazy lazy = this.LIZIZ;
        KProperty[] kPropertyArr = LIZLLL;
        AbstractC20325814Yj abstractC20325814Yj = (AbstractC20325814Yj) lazy.getValue();
        abstractC20325814Yj.getClass();
        abstractC20325814Yj.LIZ(new AbstractC20326314Yo() { // from class: X.14Yk
            @Override // X.AbstractC20326314Yo
            public final void LIZ() {
                function0.invoke();
            }
        }, 0L);
    }

    @Override // X.InterfaceC20326114Ym
    public final void LIZIZ(String str, final Function0<Unit> function0) {
        Lazy lazy = this.LIZJ;
        KProperty[] kPropertyArr = LIZLLL;
        C20325514Yg c20325514Yg = (C20325514Yg) lazy.getValue();
        KProperty[] kPropertyArr2 = C20325514Yg.LJFF;
        c20325514Yg.getClass();
        AbstractC20326314Yo abstractC20326314Yo = new AbstractC20326314Yo() { // from class: X.14Yl
            @Override // X.AbstractC20326314Yo
            public final void LIZ() {
                function0.invoke();
            }
        };
        synchronized (c20325514Yg.LIZJ) {
            if (c20325514Yg.LIZ) {
                YaTaLog yaTaLog = YaTaLog.INSTANCE;
                AFLambdaS339S0000000_41 aFLambdaS339S0000000_41 = AFLambdaS339S0000000_41.get$arr$(7);
                yaTaLog.getClass();
                YaTaLog.LIZJ("MainQueue", aFLambdaS339S0000000_41);
            } else {
                ((ArrayList) c20325514Yg.LIZJ).add(abstractC20326314Yo);
            }
        }
    }
}
