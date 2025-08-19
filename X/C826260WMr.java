package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;

/* renamed from: X.0WMr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C826260WMr<T> extends MutableLiveData<T> {
    @Override // androidx.lifecycle.LiveData
    public final void observe(LifecycleOwner lifecycleOwner, Observer<? super T> observer) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        Object value;
        super.observe(lifecycleOwner, observer);
        try {
            Field declaredField = LiveData.class.getDeclaredField("mObservers");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Method declaredMethod = obj.getClass().getDeclaredMethod(FetchV3Method.METHOD_GET, Object.class);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, obj, new Object[]{observer});
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null && (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Map.Entry) && (value = ((Map.Entry) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).getValue()) != null) {
                Field declaredField2 = value.getClass().getSuperclass().getDeclaredField("mLastVersion");
                declaredField2.setAccessible(true);
                Field declaredField3 = LiveData.class.getDeclaredField("mVersion");
                declaredField3.setAccessible(true);
                declaredField2.set(value, declaredField3.get(this));
                return;
            }
            throw new NullPointerException("observerWraper is null");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.co.ut.liv604", "ho", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
