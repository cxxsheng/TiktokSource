package X;

import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09BB, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09BB extends ViewModel {
    public final HashMap<String, Object> a = new HashMap<>();
    public final HashMap<String, NextLiveData<C09BC>> b = new HashMap<>();
    public LifecycleOwner c;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.a.clear();
        this.b.clear();
        this.c = null;
    }

    public C09BB() {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "InteractStickerViewModel_<init>_handler");
    }

    public final void Yk1(String key, Observer observer) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!TextUtils.isEmpty(key)) {
            NextLiveData<C09BC> nextLiveData = this.b.get(key);
            if (nextLiveData == null) {
                nextLiveData = new NextLiveData<>();
                if (this.a.containsKey(key)) {
                    nextLiveData.setValue(new C09BC(key, this.a.get(key)));
                }
                this.b.put(key, nextLiveData);
            }
            LifecycleOwner lifecycleOwner = this.c;
            Intrinsics.checkNotNull(lifecycleOwner);
            nextLiveData.observe(lifecycleOwner, observer, false);
        }
    }
}
