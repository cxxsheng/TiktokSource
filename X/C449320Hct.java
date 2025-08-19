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
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.proxy.IActualObjGetterForHandlerBeDynamicProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.hook.proxy.AbsObjectProxy;
import com.bytedance.platform.ka.UnDeadLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* renamed from: X.0Hct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C449320Hct implements IActualObjGetterForHandlerBeDynamicProxy {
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
            CatcherTrace.reportThrowable(e, "c.b.pla.ka.BaseInstrumentationServiceImpl", "getIActivityManager", "java/lang/Exception", ProfileManager.VERSION);
            UnDeadLog.e("BaseInstrumentationServiceImpl", "Failed to get IActivityManager", e);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0146 A[Catch: Exception -> 0x0178, all -> 0x01ee, TryCatch #2 {Exception -> 0x0178, blocks: (B:32:0x013f, B:34:0x0146, B:35:0x015f), top: B:56:0x013f, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x015f A[Catch: Exception -> 0x0178, all -> 0x01ee, TRY_LEAVE, TryCatch #2 {Exception -> 0x0178, blocks: (B:32:0x013f, B:34:0x0146, B:35:0x015f), top: B:56:0x013f, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01a6 A[Catch: all -> 0x01ee, TryCatch #4 {, blocks: (B:3:0x0001, B:7:0x0007, B:8:0x0027, B:10:0x002f, B:12:0x0035, B:22:0x007d, B:24:0x00a3, B:25:0x00dc, B:32:0x013f, B:34:0x0146, B:38:0x0187, B:46:0x01d3, B:47:0x01ea, B:42:0x01a6, B:45:0x01b6, B:35:0x015f, B:37:0x0179, B:26:0x00f5, B:15:0x0047, B:17:0x004d, B:21:0x0077, B:18:0x005e, B:19:0x006e, B:31:0x012d), top: B:59:0x0001, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void initInstrumentationInternal() {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C449320Hct.initInstrumentationInternal():void");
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
                UnDeadLog.e("BaseInstrumentationServiceImpl", "proxy is null");
                actualBinderWhenHandlerBeDynamicProxy = null;
            }
            if (actualBinderWhenHandlerBeDynamicProxy != null) {
                actualBinderWhenHandlerBeDynamicProxy = getActualBinderWhenHandlerBeDynamicProxy(actualBinderWhenHandlerBeDynamicProxy, null);
            }
            UnDeadLog.d("BaseInstrumentationServiceImpl", "remote is " + actualBinderWhenHandlerBeDynamicProxy);
            return actualBinderWhenHandlerBeDynamicProxy;
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.pla.ka.BaseInstrumentationServiceImpl", "getIBinderWhichDynamicProxyByMira", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.bytedance.common.proxy.IActualObjGetterForHandlerBeDynamicProxy
    public IBinder getActualBinderWhenHandlerBeDynamicProxy(IBinder iBinder, IActualObjGetterForHandlerBeDynamicProxy iActualObjGetterForHandlerBeDynamicProxy) {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pla.ka.BaseInstrumentationServiceImpl", "getActualBinderWhenHandlerBeDynamicProxy", "java/lang/Throwable", ProfileManager.VERSION);
            UnDeadLog.e("BaseInstrumentationServiceImpl", "error when getActualBinder!!!");
        }
        if (Proxy.isProxyClass(iBinder.getClass())) {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(iBinder);
            if (invocationHandler instanceof C440720H9v) {
                return getActualBinderWhenHandlerBeDynamicProxy((IBinder) C02ZK.LIZLLL(C440720H9v.class, "mTarget").get(invocationHandler), null);
            }
            IBinder actualBinderWhenHandlerBeDynamicProxy = this.mActualObjGetterForHandlerBeDynamicProxy.getActualBinderWhenHandlerBeDynamicProxy(iBinder, null);
            if (actualBinderWhenHandlerBeDynamicProxy != null) {
                return getActualBinderWhenHandlerBeDynamicProxy(actualBinderWhenHandlerBeDynamicProxy, this);
            }
            throw new RuntimeException("can't get actual binder from proxy,please implementation IActualObjGetterForHandlerBeDynamicProxy, proxy is ".concat(iBinder.getClass().getName()));
        }
        return iBinder;
    }

    @Override // com.bytedance.common.proxy.IActualObjGetterForHandlerBeDynamicProxy
    public IInterface getActualActivityManagerWhenHandlerBeDynamicProxy(IInterface iInterface, IActualObjGetterForHandlerBeDynamicProxy iActualObjGetterForHandlerBeDynamicProxy) {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pla.ka.BaseInstrumentationServiceImpl", "getActualActivityManagerWhenHandlerBeDynamicProxy", "java/lang/Throwable", ProfileManager.VERSION);
            UnDeadLog.e("BaseInstrumentationServiceImpl", "error when getActualObjWhenHandlerBeDynamicProxy!!!");
        }
        if (!Proxy.isProxyClass(iInterface.getClass())) {
            return iInterface;
        }
        InvocationHandler invocationHandler = Proxy.getInvocationHandler(iInterface);
        if (invocationHandler instanceof AbsObjectProxy) {
            Method methodLJ = C02ZK.LJ(AbsObjectProxy.class, "getTarget", new Class[0]);
            methodLJ.setAccessible(true);
            return getActualActivityManagerWhenHandlerBeDynamicProxy((IInterface) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLJ, invocationHandler, new Object[0]), null);
        }
        if (TextUtils.equals(invocationHandler.getClass().getName(), "com.ss.alive.monitor.association.start.handler.ActivityManagerHandler")) {
            return getActualActivityManagerWhenHandlerBeDynamicProxy((IInterface) C02ZK.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.alive.monitor.association.start.handler.ActivityManagerHandler"), "mBase").get(invocationHandler), null);
        }
        IInterface actualActivityManagerWhenHandlerBeDynamicProxy = this.mActualObjGetterForHandlerBeDynamicProxy.getActualActivityManagerWhenHandlerBeDynamicProxy(iInterface, this);
        if (actualActivityManagerWhenHandlerBeDynamicProxy != null) {
            return getActualActivityManagerWhenHandlerBeDynamicProxy(actualActivityManagerWhenHandlerBeDynamicProxy, null);
        }
        UnDeadLog.e("BaseInstrumentationServiceImpl", iInterface + " is proxy, but is not AbsObjectProxy");
        throw new RuntimeException("can't get actual activityManager from proxy,please implementation IActualObjGetterForHandlerBeDynamicProxy, proxy is ".concat(iInterface.getClass().getName()));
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
            iBinder.transact(this.mStartInstrumentationFlag, parcelObtain, parcelObtain2, i3);
            return true;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.pla.ka.BaseInstrumentationServiceImpl", "startInstrumentationO", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return false;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    public boolean startInstrumentationL(IBinder iBinder, ComponentName componentName, String str, int i, Bundle bundle, IInterface iInterface, IInterface iInterface2, int i2, String str2, int i3) {
        IBinder iBinderAsBinder;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startInstrumentationHigher, activityManager=");
        sb.append(iBinder);
        sb.append(", tranCode = ");
        sb.append(this.mStartInstrumentationFlag);
        UnDeadLog.d("BaseInstrumentationServiceImpl", StringBuilderCache.release(sb));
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
            iBinder.transact(this.mStartInstrumentationFlag, parcelObtain, parcelObtain2, i3);
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return true;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.pla.ka.BaseInstrumentationServiceImpl", "startInstrumentationL", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                parcelObtain2.recycle();
                parcelObtain.recycle();
                return false;
            } catch (Throwable th2) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th2;
            }
        }
    }
}
