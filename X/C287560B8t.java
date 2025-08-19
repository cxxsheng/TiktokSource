package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B8t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C287560B8t extends ViewModel {
    public static final C287560B8t a = new C287560B8t();
    public static final C5733025g<Boolean> b;
    public static final C5733025g<Boolean> c;
    public static final C5733025g<Boolean> d;
    public static boolean e;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.025g, X.025g<java.lang.Boolean>] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.025g, X.025g<java.lang.Boolean>] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.025g, X.025g<java.lang.Boolean>] */
    static {
        final String str = "refreshDeviceList";
        b = new MutableLiveData<T>(str) { // from class: X.025g
            {
                Intrinsics.checkNotNullParameter(str, "key");
            }

            @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
            public final void setValue(T t2) {
                if (!Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
                    postValue(t2);
                } else {
                    super.setValue(t2);
                }
            }
        };
        final String str2 = "liveStart";
        c = new MutableLiveData<T>(str2) { // from class: X.025g
            {
                Intrinsics.checkNotNullParameter(str2, "key");
            }

            @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
            public final void setValue(T t2) {
                if (!Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
                    postValue(t2);
                } else {
                    super.setValue(t2);
                }
            }
        };
        final String str3 = "tryPushMsgFromScan";
        d = new MutableLiveData<T>(str3) { // from class: X.025g
            {
                Intrinsics.checkNotNullParameter(str3, "key");
            }

            @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
            public final void setValue(T t2) {
                if (!Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
                    postValue(t2);
                } else {
                    super.setValue(t2);
                }
            }
        };
    }
}
