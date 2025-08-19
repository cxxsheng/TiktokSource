package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.WeakContainer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ixigua.utility.IStrongRefContainer;
import com.ixigua.utility.SimpleStrongRefContainer;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Iterator;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* renamed from: X.0wGW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1778210wGW extends Fragment implements IStrongRefContainer, CoroutineScope {
    public boolean c;
    public boolean d;
    public final TransmitHandler f;
    public final SimpleStrongRefContainer g;
    public final /* synthetic */ CoroutineScope h = CoroutineScopeKt.MainScope();
    public final C1778240wGZ e = new C1778240wGZ();

    public void _$_clearFindViewByIdCache() {
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.h.getCoroutineContext();
    }

    public void uV() {
    }

    static {
        Logger.debug();
    }

    public final void finishActivity() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        QmiHandler.removeCallbacksAndMessages2(this.f, null);
        this.d = false;
        _$_clearFindViewByIdCache();
    }

    public AbstractC1778210wGW() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AbsFragment_<init>_mKeyboardChangeHandler");
        this.f = transmitHandler;
        this.g = new SimpleStrongRefContainer();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (!getUserVisibleHint()) {
            return;
        }
        C1778240wGZ c1778240wGZ = this.e;
        if (c1778240wGZ.LIZIZ) {
            c1778240wGZ.LIZIZ = false;
            WeakContainer<InterfaceC1778220wGX> weakContainer = c1778240wGZ.LIZ;
            if (weakContainer != null && !weakContainer.isEmpty()) {
                Iterator<InterfaceC1778220wGX> it = c1778240wGZ.LIZ.iterator();
                while (it.hasNext()) {
                    InterfaceC1778220wGX next = it.next();
                    if (next != null) {
                        next.onPause();
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.c = true;
        if (!getUserVisibleHint()) {
            return;
        }
        C1778240wGZ c1778240wGZ = this.e;
        if (!c1778240wGZ.LIZIZ) {
            c1778240wGZ.LIZIZ = true;
            WeakContainer<InterfaceC1778220wGX> weakContainer = c1778240wGZ.LIZ;
            if (weakContainer != null && !weakContainer.isEmpty()) {
                Iterator<InterfaceC1778220wGX> it = c1778240wGZ.LIZ.iterator();
                while (it.hasNext()) {
                    InterfaceC1778220wGX next = it.next();
                    if (next != null) {
                        next.onResume();
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        C1778240wGZ c1778240wGZ = this.e;
        WeakContainer<InterfaceC1778220wGX> weakContainer = c1778240wGZ.LIZ;
        if (weakContainer != null && !weakContainer.isEmpty()) {
            Iterator<InterfaceC1778220wGX> it = c1778240wGZ.LIZ.iterator();
            while (it.hasNext()) {
                InterfaceC1778220wGX next = it.next();
                if (next != null) {
                    next.onStart();
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.c = false;
        C1778240wGZ c1778240wGZ = this.e;
        c1778240wGZ.LIZIZ = false;
        WeakContainer<InterfaceC1778220wGX> weakContainer = c1778240wGZ.LIZ;
        if (weakContainer != null && !weakContainer.isEmpty()) {
            Iterator<InterfaceC1778220wGX> it = c1778240wGZ.LIZ.iterator();
            while (it.hasNext()) {
                InterfaceC1778220wGX next = it.next();
                if (next != null) {
                    next.onStop();
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.d = false;
        C1778240wGZ c1778240wGZ = this.e;
        c1778240wGZ.LIZIZ = false;
        WeakContainer<InterfaceC1778220wGX> weakContainer = c1778240wGZ.LIZ;
        if (weakContainer != null && !weakContainer.isEmpty()) {
            Iterator<InterfaceC1778220wGX> it = c1778240wGZ.LIZ.iterator();
            while (it.hasNext()) {
                InterfaceC1778220wGX next = it.next();
                if (next != null) {
                    next.onDestroy();
                }
            }
            c1778240wGZ.LIZ.clear();
        }
        this.g.clear();
        Job job = (Job) getCoroutineContext().get(Job.Key);
        if (job != null) {
            job.cancel();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Scope cannot be cancelled because it does not have a job: ");
        sb.append(this);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override // com.ixigua.utility.IStrongRefContainer
    public final <T> T putToStrongRefContainer(T t2) {
        this.g.putToStrongRefContainer(t2);
        return t2;
    }

    public final <T extends View> T findViewById(int i) {
        View view = getView();
        if (view != null) {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("WORKAROUND_FOR_BUG_19917_KEY", true);
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        if (getFragmentManager() == null) {
            return;
        }
        Logger.debug();
        getUserVisibleHint();
        super.setUserVisibleHint(z);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.c = false;
        this.d = false;
        C1778250wGa c1778250wGa = new C1778250wGa() { // from class: X.0wGY
            @Override // X.C1778250wGa, X.InterfaceC1778220wGX
            public final void onPause() {
                this.LIZ.getClass();
            }

            @Override // X.C1778250wGa, X.InterfaceC1778220wGX
            public final void onResume() {
                this.LIZ.uV();
            }
        };
        C1778240wGZ c1778240wGZ = this.e;
        if (c1778240wGZ.LIZ == null) {
            c1778240wGZ.LIZ = new WeakContainer<>();
        }
        c1778240wGZ.LIZ.add(c1778250wGa);
        C1778240wGZ c1778240wGZ2 = this.e;
        WeakContainer<InterfaceC1778220wGX> weakContainer = c1778240wGZ2.LIZ;
        if (weakContainer != null && !weakContainer.isEmpty()) {
            Iterator<InterfaceC1778220wGX> it = c1778240wGZ2.LIZ.iterator();
            while (it.hasNext()) {
                InterfaceC1778220wGX next = it.next();
                if (next != null) {
                    next.onCreate();
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.d = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-fragment");
        }
    }
}
