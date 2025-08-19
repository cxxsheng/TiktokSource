package X;

import X.AbstractC1719310ujW;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent;
import com.ss.android.ugc.aweme.im.sdk.components.common.RootComponentManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L2t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC540800L2t<T extends AbstractC1719310ujW> extends LiveDataComponent<T> implements InterfaceC540820L2v {
    public final FragmentActivity h;

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent, com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.InterfaceC540820L2v
    public final FragmentActivity getActivity() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final LifecycleOwner getLifeCycleOwner() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.InterfaceC566740M4n
    public Lifecycle getLifecycleCompat() {
        Lifecycle lifecycle = this.h.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onDestroy() {
        super.onDestroy();
        RootComponentManager rootComponentManagerLIZ = C530250Kk8.LIZ(this.h);
        rootComponentManagerLIZ.getClass();
        ((ConcurrentHashMap) rootComponentManagerLIZ.a.getValue()).remove(getClass());
    }

    public AbstractC540800L2t(FragmentActivity mActivity) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        this.h = mActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final <V extends View> V LJIILIIL(int i) {
        if (this instanceof AbstractC530220Kk5) {
            return (V) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.h.getWindow()), i);
        }
        if (this instanceof InterfaceC540810L2u) {
            View view = ((InterfaceC540810L2u) this).getFragment().getView();
            if (view != null) {
                return (V) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
            }
            return null;
        }
        return (V) this.h.findViewById(i);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILLIIL(BaseImComponent parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.d = this;
        getLifecycleCompat().addObserver(this);
        RootComponentManager rootComponentManagerLIZ = C530250Kk8.LIZ(this.h);
        rootComponentManagerLIZ.getClass();
        ((ConcurrentHashMap) rootComponentManagerLIZ.a.getValue()).putIfAbsent(getClass(), new MutableLiveData());
        LiveData liveData = (LiveData) ((ConcurrentHashMap) rootComponentManagerLIZ.a.getValue()).get(getClass());
        if (liveData != null) {
            liveData.setValue(this);
        }
    }
}
