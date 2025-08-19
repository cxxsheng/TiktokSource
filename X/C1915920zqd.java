package X;

import android.util.Log;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zqd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915920zqd<T> extends C1915910zqc<T> {
    public final Map<Observer<? super T>, Observer<? super T>> d;

    public C1915920zqd() {
        super(null, null);
        this.d = new LinkedHashMap();
    }

    @Override // X.C1915910zqc, androidx.lifecycle.LiveData
    public final void removeObserver(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (this.d.containsKey(observer)) {
            observer = this.d.remove(observer);
        }
        if ((observer instanceof Observer) && observer != null) {
            super.removeObserver(observer);
        }
    }

    @Override // X.C1915910zqc, androidx.lifecycle.LiveData
    public final void observeForever(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!this.d.containsKey(observer)) {
            this.d.put(observer, new C0PDE(observer));
        }
        Observer<? super T> observer2 = (Observer) ((LinkedHashMap) this.d).get(observer);
        if (observer2 != null) {
            super.observeForever(observer2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(Observer<? super T> observer) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        Object value;
        Intrinsics.checkNotNullParameter(observer, "observer");
        Object obj = ((WeakHashMap) this.c).get(observer);
        if (obj != 0) {
            observer = obj;
        }
        Field declaredField = LiveData.class.getDeclaredField("mObservers");
        declaredField.setAccessible(true);
        Object obj2 = declaredField.get(this);
        Method declaredMethod = obj2.getClass().getDeclaredMethod(FetchV3Method.METHOD_GET, Object.class);
        declaredMethod.setAccessible(true);
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, obj2, new Object[]{observer});
        if ((objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Map.Entry) && (value = ((Map.Entry) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).getValue()) != null) {
            Class<? super Object> superclass = value.getClass().getSuperclass();
            Intrinsics.checkNotNull(superclass);
            Field declaredField2 = superclass.getDeclaredField("mLastVersion");
            declaredField2.setAccessible(true);
            Field declaredField3 = LiveData.class.getDeclaredField("mVersion");
            declaredField3.setAccessible(true);
            declaredField2.set(value, declaredField3.get(this));
            return;
        }
        throw new NullPointerException("Wrapper can not be bull!");
    }

    @Override // X.C1915910zqc, androidx.lifecycle.LiveData
    public final void observe(LifecycleOwner owner, Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.observe(owner, observer);
        try {
            LIZ(observer);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.ev.bus13", "obs", "java/lang/Exception", ProfileManager.VERSION);
            C1916670zrq.LIZ.e("Dito", "BusMutableLiveData observe hook error," + e.getMessage() + ',' + Log.getStackTraceString(e));
        }
    }
}
