package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.sdk.components.common.RootComponentManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kk8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C530250Kk8 {
    public static RootComponentManager LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (RootComponentManager) ViewModelProviders.of(activity).get(RootComponentManager.class);
    }

    @JvmStatic
    public static MutableLiveData LIZIZ(FragmentActivity activity, Class clazz) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        RootComponentManager rootComponentManagerLIZ = LIZ(activity);
        rootComponentManagerLIZ.getClass();
        ((ConcurrentHashMap) rootComponentManagerLIZ.a.getValue()).putIfAbsent(clazz, new MutableLiveData());
        MutableLiveData mutableLiveData = (MutableLiveData) ((ConcurrentHashMap) rootComponentManagerLIZ.a.getValue()).get(clazz);
        Intrinsics.checkNotNull(mutableLiveData, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of com.ss.android.ugc.aweme.im.sdk.components.common.RootComponentManager.getComponent>");
        return mutableLiveData;
    }
}
