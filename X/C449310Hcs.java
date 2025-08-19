package X;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.alliance.hipc.IpcProxyImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.proxy.IActualObjGetterForHandlerBeDynamicProxy;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.hook.proxy.AbsObjectProxy;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* renamed from: X.0Hcs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C449310Hcs implements IActualObjGetterForHandlerBeDynamicProxy {
    public final String TAG = "BaseInstrumentationServiceImpl";
    public IBinder mActivityManagerRemoteBinder;
    public IActualObjGetterForHandlerBeDynamicProxy mActualObjGetterForHandlerBeDynamicProxy;
    public volatile boolean mHasInitEd;
    public IInterface mIActivityManager;
    public int mStartInstrumentationFlag;
    public Method mStartInstrumentationMethod;

    public boolean isAndroidLHigher() {
        return true;
    }

    public boolean isAndroidOHigher() {
        if (Build.VERSION.SDK_INT >= 26) {
            return true;
        }
        return false;
    }

    private boolean isAndroidRHigher() {
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            if (i == 29 && Build.VERSION.PREVIEW_SDK_INT != 0) {
                return true;
            }
            return false;
        }
        return true;
    }

    private IInterface getIActivityManager() {
        Method methodLJ;
        try {
            if (isAndroidOHigher()) {
                methodLJ = C02ZK.LJ(ActivityManager.class, "getService", new Class[0]);
            } else {
                Class<?> clsLJFF = C02ZK.LJFF("android.app.ActivityManagerNative");
                if (clsLJFF != null) {
                    methodLJ = C02ZK.LJ(clsLJFF, "getDefault", new Class[0]);
                } else {
                    methodLJ = null;
                }
            }
            if (methodLJ != null) {
                return (IInterface) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLJ, null, new Object[0]);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.all.ser.im.BaseInstrumentationServiceImpl", "getIActivityManager", "java/lang/Exception", ProfileManager.VERSION);
            C0HTH.LIZJ("BaseInstrumentationServiceImpl", "Failed to get IActivityManager", e);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void initInstrumentationInternal() {
        boolean zLIZ;
        IBinder iBinderWhichDynamicProxyByMira;
        if (this.mHasInitEd) {
            return;
        }
        this.mActualObjGetterForHandlerBeDynamicProxy = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIPushCommonConfiguration.getActualObjGetterForHandlerBeDynamicProxy();
        C0HTH.LIZ("BaseInstrumentationServiceImpl", "initInstrumentation");
        C698802hL.LIZ();
        IInterface iActivityManager = getIActivityManager();
        this.mIActivityManager = iActivityManager;
        boolean z = false;
        if (iActivityManager == null) {
            zLIZ = false;
        } else {
            if (isAndroidRHigher()) {
                iBinderWhichDynamicProxyByMira = getIBinderWhichDynamicProxyByMira(this.mIActivityManager, C02ZK.LJFF("android.app.IActivityManager$Stub$Proxy"));
                zLIZ = true;
            } else if (isAndroidOHigher()) {
                Class<?> clsLJFF = C02ZK.LJFF("android.app.IActivityManager$Stub$Proxy");
                zLIZ = C449300Hcr.LIZ(this.mIActivityManager, clsLJFF, "android.app.IActivityManager$Stub", "TRANSACTION_startInstrumentation");
                iBinderWhichDynamicProxyByMira = getIBinderWhichDynamicProxyByMira(this.mIActivityManager, clsLJFF);
            } else {
                Class<?> clsLJFF2 = C02ZK.LJFF("android.app.ActivityManagerProxy");
                zLIZ = C449300Hcr.LIZ(this.mIActivityManager, clsLJFF2, "android.app.IActivityManager", "START_INSTRUMENTATION_TRANSACTION");
                iBinderWhichDynamicProxyByMira = getIBinderWhichDynamicProxyByMira(this.mIActivityManager, clsLJFF2);
            }
            this.mActivityManagerRemoteBinder = iBinderWhichDynamicProxyByMira;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("success get mActivityManagerRemoteBinder:");
            sb.append(this.mActivityManagerRemoteBinder);
            C0HTH.LIZ("BaseInstrumentationServiceImpl", StringBuilderCache.release(sb));
            if (isAndroidLHigher()) {
                Class<?> cls = this.mIActivityManager.getClass();
                Class cls2 = Integer.TYPE;
                this.mStartInstrumentationMethod = C02ZK.LJ(cls, "startInstrumentation", ComponentName.class, String.class, cls2, Bundle.class, C02ZK.LJFF("android.app.IInstrumentationWatcher"), C02ZK.LJFF("android.app.IUiAutomationConnection"), cls2, String.class);
            } else {
                Class<?> cls3 = this.mIActivityManager.getClass();
                Class cls4 = Integer.TYPE;
                this.mStartInstrumentationMethod = C02ZK.LJIIIIZZ(cls3, "startInstrumentation", ComponentName.class, String.class, cls4, Bundle.class, C02ZK.LJFF("android.app.IInstrumentationWatcher"), C02ZK.LJFF("android.app.IUiAutomationConnection"), cls4);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("success get mStartInstrumentationMethod:");
        sb2.append(this.mStartInstrumentationMethod);
        C0HTH.LIZ("BaseInstrumentationServiceImpl", StringBuilderCache.release(sb2));
        try {
            if (isAndroidOHigher()) {
                this.mStartInstrumentationFlag = ((Integer) C02ZK.LIZLLL(C02ZK.LJFF("android.app.IActivityManager$Stub"), "TRANSACTION_startInstrumentation").get(null)).intValue();
            } else {
                this.mStartInstrumentationFlag = ((Integer) C02ZK.LIZLLL(C02ZK.LJFF("android.app.IActivityManager"), "START_INSTRUMENTATION_TRANSACTION").get(null)).intValue();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.all.ser.im.BaseInstrumentationServiceImpl", "initInstrumentationInternal", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("success get mStartInstrumentationFlag:");
        sb3.append(this.mStartInstrumentationFlag);
        C0HTH.LIZ("BaseInstrumentationServiceImpl", StringBuilderCache.release(sb3));
        if (this.mStartInstrumentationMethod == null || !zLIZ) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Failed to init instrument, mStartInstrumentationMethod == null ? ");
            if (this.mStartInstrumentationMethod == null) {
                z = true;
            }
            sb4.append(z);
            sb4.append(" to oneway ret=");
            sb4.append(zLIZ);
            sb4.append(", ");
            sb4.append(this.mIActivityManager);
            C0HTH.LIZIZ("BaseInstrumentationServiceImpl", StringBuilderCache.release(sb4));
        } else {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("mStartInstrumentationMethod == null ?false  to oneway ret= true ");
            sb5.append(this.mIActivityManager);
            C0HTH.LIZ("BaseInstrumentationServiceImpl", StringBuilderCache.release(sb5));
        }
        this.mHasInitEd = true;
    }

    private IBinder getIBinderWhichDynamicProxyByMira(IInterface iInterface, Class<? extends IInterface> cls) throws SecurityException {
        IBinder actualBinderWhenHandlerBeDynamicProxy;
        try {
            Field fieldLIZLLL = C02ZK.LIZLLL(cls, "mRemote");
            if (fieldLIZLLL == null) {
                return null;
            }
            IInterface actualActivityManagerWhenHandlerBeDynamicProxy = getActualActivityManagerWhenHandlerBeDynamicProxy(iInterface, null);
            if (actualActivityManagerWhenHandlerBeDynamicProxy != null) {
                actualBinderWhenHandlerBeDynamicProxy = (IBinder) fieldLIZLLL.get(actualActivityManagerWhenHandlerBeDynamicProxy);
            } else {
                C0HTH.LIZIZ("BaseInstrumentationServiceImpl", "proxy is null");
                actualBinderWhenHandlerBeDynamicProxy = null;
            }
            if (actualBinderWhenHandlerBeDynamicProxy != null) {
                actualBinderWhenHandlerBeDynamicProxy = getActualBinderWhenHandlerBeDynamicProxy(actualBinderWhenHandlerBeDynamicProxy, null);
            }
            C0HTH.LIZ("BaseInstrumentationServiceImpl", "remote is " + actualBinderWhenHandlerBeDynamicProxy);
            return actualBinderWhenHandlerBeDynamicProxy;
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.all.ser.im.BaseInstrumentationServiceImpl", "getIBinderWhichDynamicProxyByMira", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.bytedance.common.proxy.IActualObjGetterForHandlerBeDynamicProxy
    public IBinder getActualBinderWhenHandlerBeDynamicProxy(IBinder iBinder, IActualObjGetterForHandlerBeDynamicProxy iActualObjGetterForHandlerBeDynamicProxy) {
        InvocationHandler invocationHandler;
        try {
        } catch (Throwable th) {
            th = th;
            invocationHandler = null;
        }
        if (Proxy.isProxyClass(iBinder.getClass())) {
            invocationHandler = Proxy.getInvocationHandler(iBinder);
            try {
                C0HTH.LIZLLL("BaseInstrumentationServiceImpl", "[getActualBinderWhenHandlerBeDynamicProxy]invocationHandler:" + invocationHandler);
            } catch (Throwable th2) {
                th = th2;
                CatcherTrace.reportThrowable(th, "c.b.all.ser.im.BaseInstrumentationServiceImpl", "getActualBinderWhenHandlerBeDynamicProxy", "java/lang/Throwable", ProfileManager.VERSION);
                C0HTH.LIZIZ("BaseInstrumentationServiceImpl", "error when getActualBinder!!!");
                C441590HDe.LIZ(new Throwable(), "can't get actual binder from proxy,please implementation IActualObjGetterForHandlerBeDynamicProxy, proxy is " + invocationHandler);
                return null;
            }
            if (invocationHandler instanceof IpcProxyImpl) {
                return getActualBinderWhenHandlerBeDynamicProxy((IBinder) C02ZK.LIZLLL(IpcProxyImpl.class, "mTarget").get(invocationHandler), null);
            }
            IBinder actualBinderWhenHandlerBeDynamicProxy = this.mActualObjGetterForHandlerBeDynamicProxy.getActualBinderWhenHandlerBeDynamicProxy(iBinder, null);
            if (actualBinderWhenHandlerBeDynamicProxy != null) {
                return getActualBinderWhenHandlerBeDynamicProxy(actualBinderWhenHandlerBeDynamicProxy, this);
            }
            C441590HDe.LIZ(new Throwable(), "can't get actual binder from proxy,please implementation IActualObjGetterForHandlerBeDynamicProxy, proxy is " + invocationHandler);
            return null;
        }
        return iBinder;
    }

    @Override // com.bytedance.common.proxy.IActualObjGetterForHandlerBeDynamicProxy
    public IInterface getActualActivityManagerWhenHandlerBeDynamicProxy(IInterface iInterface, IActualObjGetterForHandlerBeDynamicProxy iActualObjGetterForHandlerBeDynamicProxy) {
        InvocationHandler invocationHandler;
        try {
        } catch (Throwable th) {
            th = th;
            invocationHandler = null;
        }
        if (!Proxy.isProxyClass(iInterface.getClass())) {
            return iInterface;
        }
        IInterface actualActivityManagerWhenHandlerBeDynamicProxy = this.mActualObjGetterForHandlerBeDynamicProxy.getActualActivityManagerWhenHandlerBeDynamicProxy(iInterface, this);
        if (actualActivityManagerWhenHandlerBeDynamicProxy != null) {
            return getActualActivityManagerWhenHandlerBeDynamicProxy(actualActivityManagerWhenHandlerBeDynamicProxy, null);
        }
        invocationHandler = Proxy.getInvocationHandler(iInterface);
        try {
            C0HTH.LIZLLL("BaseInstrumentationServiceImpl", "invocationHandler:" + invocationHandler);
        } catch (Throwable th2) {
            th = th2;
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.BaseInstrumentationServiceImpl", "getActualActivityManagerWhenHandlerBeDynamicProxy", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZJ("BaseInstrumentationServiceImpl", "error when getActualObjWhenHandlerBeDynamicProxy!!! ", th);
            C441590HDe.LIZ(new Throwable(), "NULL_IActualObjGetterForHandlerBeDynamicProxy:proxy is " + invocationHandler);
            return null;
        }
        if (invocationHandler instanceof AbsObjectProxy) {
            Method methodLJ = C02ZK.LJ(AbsObjectProxy.class, "getTarget", new Class[0]);
            methodLJ.setAccessible(true);
            return getActualActivityManagerWhenHandlerBeDynamicProxy((IInterface) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLJ, invocationHandler, new Object[0]), null);
        }
        if (TextUtils.equals(invocationHandler.getClass().getName(), "com.ss.alive.monitor.association.start.handler.ActivityManagerHandler")) {
            return getActualActivityManagerWhenHandlerBeDynamicProxy((IInterface) C02ZK.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.alive.monitor.association.start.handler.ActivityManagerHandler"), "mBase").get(invocationHandler), null);
        }
        C0HTH.LIZIZ("BaseInstrumentationServiceImpl", iInterface + " is proxy, but is not AbsObjectProxy");
        C441590HDe.LIZ(new Throwable(), "NULL_IActualObjGetterForHandlerBeDynamicProxy:proxy is " + invocationHandler);
        return null;
    }

    public boolean startInstrumentationL(IBinder iBinder, ComponentName componentName, String str, int i, Bundle bundle, IInterface iInterface, IInterface iInterface2, int i2, String str2, int i3) {
        IBinder iBinderAsBinder;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startInstrumentationHigher, activityManager=");
        sb.append(iBinder);
        sb.append(", tranCode = ");
        sb.append(this.mStartInstrumentationFlag);
        C0HTH.LIZ("BaseInstrumentationServiceImpl", StringBuilderCache.release(sb));
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.app.IActivityManager");
            ComponentName.writeToParcel(componentName, parcelObtain);
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i);
            parcelObtain.writeBundle(bundle);
            IBinder iBinderAsBinder2 = null;
            if (iInterface == null) {
                iBinderAsBinder = null;
            } else {
                iBinderAsBinder = iInterface.asBinder();
            }
            parcelObtain.writeStrongBinder(iBinderAsBinder);
            if (iInterface2 != null) {
                iBinderAsBinder2 = iInterface2.asBinder();
            }
            parcelObtain.writeStrongBinder(iBinderAsBinder2);
            parcelObtain.writeInt(i2);
            parcelObtain.writeString(str2);
            return iBinder.transact(this.mStartInstrumentationFlag, parcelObtain, parcelObtain2, i3);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.all.ser.im.BaseInstrumentationServiceImpl", "startInstrumentationL", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                parcelObtain2.recycle();
                parcelObtain.recycle();
                return false;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    public boolean startInstrumentationO(IBinder iBinder, ComponentName componentName, String str, int i, Bundle bundle, IInterface iInterface, IInterface iInterface2, int i2, String str2, int i3) {
        IBinder iBinderAsBinder;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.app.IActivityManager");
            if (componentName != null) {
                parcelObtain.writeInt(1);
                componentName.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i);
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            IBinder iBinderAsBinder2 = null;
            if (iInterface == null) {
                iBinderAsBinder = null;
            } else {
                iBinderAsBinder = iInterface.asBinder();
            }
            parcelObtain.writeStrongBinder(iBinderAsBinder);
            if (iInterface2 != null) {
                iBinderAsBinder2 = iInterface2.asBinder();
            }
            parcelObtain.writeStrongBinder(iBinderAsBinder2);
            parcelObtain.writeInt(i2);
            parcelObtain.writeString(str2);
            parcelObtain.setDataPosition(0);
            parcelObtain2.setDataPosition(0);
            return iBinder.transact(this.mStartInstrumentationFlag, parcelObtain, parcelObtain2, i3);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.all.ser.im.BaseInstrumentationServiceImpl", "startInstrumentationO", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return false;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }
}
