package X;

import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IFragmentDispatcher;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.api.host.IECLightMissionService;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0D59, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D59 implements ByteXGenericLifecycleObserver {
    public final DialogFragment a;
    public final FrameLayout b;
    public final ECStoreViewModel c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_START) {
            onStart();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        IAdapterService iAdapterService;
        IFragmentDispatcher fragmentDispatcher;
        DialogFragment dialogFragment = this.a;
        if (dialogFragment != null && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            fragmentDispatcher.onStart(dialogFragment, this.b);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        IAdapterService iAdapterService;
        IFragmentDispatcher fragmentDispatcher;
        DialogFragment dialogFragment = this.a;
        if (dialogFragment != null && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            fragmentDispatcher.onStop(dialogFragment, this.b);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        if (C0D5A.LIZIZ.size() > 0) {
            ((ArrayList) C0D5A.LIZ).add(C0D5A.LIZIZ);
        }
        C0D5A.LIZIZ = new ArrayList();
        if (!ECAppInfoService.INSTANCE.isSaas()) {
            C0D5B.LIZ(null);
            C0D5C.LIZ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        IAdapterService iAdapterService;
        IFragmentDispatcher fragmentDispatcher;
        DialogFragment dialogFragment = this.a;
        if (dialogFragment != null && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            fragmentDispatcher.onDestroy(dialogFragment);
        }
        if (C0D5A.LIZIZ.size() > 0) {
            ((ArrayList) C0D5A.LIZ).add(C0D5A.LIZIZ);
        }
        ArrayList arrayList = (ArrayList) C0D5A.LIZ;
        if (arrayList.size() > 0 && C0D5A.LIZIZ.size() > 0) {
            arrayList.remove(arrayList.size() - 1);
        }
        if (arrayList.size() > 0) {
            C0D5A.LIZIZ = (List) arrayList.get(arrayList.size() - 1);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        IShoppingPerfOptService iShoppingPerfOptService;
        IAdapterService iAdapterService;
        IFragmentDispatcher fragmentDispatcher;
        DialogFragment dialogFragment = this.a;
        if (dialogFragment != null && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            fragmentDispatcher.onPause(dialogFragment, this.b);
        }
        C329010CoK.LIZ.getClass();
        if (BusinessSample.LIZJ() == 3 && (iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class)) != null) {
            iShoppingPerfOptService.closeAnimDelay();
        }
        String entranceInfo = this.c.f.getEntranceInfo();
        if (entranceInfo != null) {
            try {
                if (new JSONObject(entranceInfo).optJSONObject("light_mission_detail") != null) {
                    C2399541Ipp c2399541Ipp = C2399541Ipp.LIZIZ;
                    IECLightMissionService iECLightMissionService = c2399541Ipp.getIECLightMissionService();
                    if (iECLightMissionService != null) {
                        iECLightMissionService.setPageType(null, null);
                    }
                    IECLightMissionService iECLightMissionService2 = c2399541Ipp.getIECLightMissionService();
                    if (iECLightMissionService2 != null) {
                        iECLightMissionService2.clearLongLinkTask();
                    }
                    Disposable disposable = C0D58.LIZ;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    C0D58.LIZ = null;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.ut.adt1", "hosho1iopau", "org/json/JSONException", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        IShoppingPerfOptService iShoppingPerfOptService;
        IAdapterService iAdapterService;
        IFragmentDispatcher fragmentDispatcher;
        DialogFragment dialogFragment = this.a;
        if (dialogFragment != null && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            fragmentDispatcher.onResume(dialogFragment, this.b);
        }
        C329010CoK.LIZ.getClass();
        if (BusinessSample.LIZJ() == 3 && (iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class)) != null) {
            iShoppingPerfOptService.openAnimDelay();
        }
        C0D58.LIZ(this.c.f.getEntranceInfo(), this.c.f.getSecShopId());
    }

    public C0D59(DialogFragment dialogFragment, FrameLayout rootView, ECStoreViewModel viewModel) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = dialogFragment;
        this.b = rootView;
        this.c = viewModel;
    }
}
