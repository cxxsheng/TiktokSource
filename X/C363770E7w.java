package X;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.chain.core.EventChain$mainHandler$2;
import com.bytedance.android.ec.yata.chain.trigger.ChainCenter;
import com.bytedance.android.ec.yata.chain.trigger.ChainListenerManager;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.init.IYataSdkConfig;
import com.bytedance.android.ec.yata.common.init.YataSDK;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* renamed from: X.0E7w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363770E7w implements InterfaceC362520E3b {
    public static final /* synthetic */ KProperty[] LJIIIZ;
    public boolean LJ;
    public C1GLP LJII;
    public final C1GLO LJIIIIZZ;
    public final Map<String, AbstractC20318614Vp> LIZ = new LinkedHashMap();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(6));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(177));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((EventChain$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.ec.yata.chain.core.EventChain$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "EventChain$mainHandler$2_invoke");
            return transmitHandler;
        }
    });
    public final ChainListenerManager LJFF = new ChainListenerManager();
    public final ChainCenter LJI = new ChainCenter(this);

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C363770E7w.class), "threadExecutor", "getThreadExecutor()Lcom/bytedance/android/ec/yata/common/executor/IYataExecutor;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C363770E7w.class), "exprAbility", "getExprAbility()Lcom/bytedance/android/ec/yata/common/expr/IExprFunctionAbility;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C363770E7w.class), "mainHandler", "getMainHandler()Landroid/os/Handler;");
        Reflection.property1(propertyReference1Impl3);
        LJIIIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final InterfaceC20326114Ym LIZJ() {
        Lazy lazy = this.LIZIZ;
        KProperty[] kPropertyArr = LJIIIZ;
        return (InterfaceC20326114Ym) lazy.getValue();
    }

    @Override // X.InterfaceC362520E3b
    public final boolean LIZ() {
        return this.LJ;
    }

    public final YataErrorManager LIZIZ() {
        return this.LJIIIIZZ.LIZIZ();
    }

    public C363770E7w(String str, C1GLS c1gls) {
        this.LJIIIIZZ = c1gls;
        new Object() { // from class: X.0Eiu
            public final Map<String, Object> LIZ;

            {
                ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
                reentrantReadWriteLock.readLock();
                reentrantReadWriteLock.writeLock();
                this.LIZ = new LinkedHashMap();
            }
        };
        c1gls.getClass();
        if (c1gls.LIZ == null) {
            c1gls.LIZ = new YataErrorManager(str, new InterfaceC363740E7t() { // from class: X.0E6y
                @Override // X.InterfaceC363740E7t
                public final void LIZ(C363660E7l c363660E7l) {
                }

                @Override // X.InterfaceC363740E7t
                public final boolean isDestroyed() {
                    return this.LIZ.LJ;
                }

                @Override // X.InterfaceC363740E7t
                public final void LIZIZ(Map map) {
                    YataSDK.INSTANCE.getClass();
                    IYataSdkConfig iYataSdkConfigLIZ = YataSDK.LIZ();
                    if (iYataSdkConfigLIZ != null) {
                        iYataSdkConfigLIZ.LIZ("yata_client_sdk_error", new JSONObject(GsonProtectorUtils.toJson(C363130E5k.LIZ(), map)));
                    }
                }
            });
        }
    }
}
