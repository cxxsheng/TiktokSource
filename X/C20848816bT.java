package X;

import android.util.LruCache;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.projectscreen_impl.exp.CastSettingHelper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16bT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20848816bT<T> extends MutableLiveData<T> {
    public final String a;

    public C20848816bT(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.a = key;
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public void postValue(T t2) {
        LruCache<String, String> lruCache = CastSettingHelper.LIZ;
        String key = this.a;
        Intrinsics.checkNotNullParameter(key, "key");
        super.postValue(t2);
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public void setValue(T t2) {
        LruCache<String, String> lruCache = CastSettingHelper.LIZ;
        String key = this.a;
        Intrinsics.checkNotNullParameter(key, "key");
        if (!Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            postValue(t2);
        } else {
            super.setValue(t2);
        }
    }
}
