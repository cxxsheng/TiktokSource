package X;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.host.api.split.IECChangeOrientationListener;
import com.bytedance.android.ec.host.api.split.IECPadSplitService;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.pad_api.multi_screen.ec.IECSplitService;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DUv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2260981DUv implements IECPadSplitService {
    public static final C2260981DUv LIZ = new C2260981DUv();
    public static final Map<IECChangeOrientationListener, Observer<C1I11>> LIZIZ = new LinkedHashMap();

    @Override // com.bytedance.android.ec.host.api.split.IECPadSplitService
    public final boolean LJI() {
        return C2396821IlR.LIZIZ.LJIILL();
    }

    @Override // com.bytedance.android.ec.host.api.split.IECPadSplitService
    public final int LIZ() {
        return IECSplitService.LIZ.getInstance().LIZ();
    }

    @Override // com.bytedance.android.ec.host.api.split.IECPadSplitService
    public final int getScreenHeight() {
        DuxWindowAdaptManager.INSTANCE.getClass();
        AvailableWindowSize availableWindowSizeLJI = DuxWindowAdaptManager.LJI(null);
        if (availableWindowSizeLJI != null) {
            return availableWindowSizeLJI.LIZLLL;
        }
        return 0;
    }

    @Override // com.bytedance.android.ec.host.api.split.IECPadSplitService
    public final boolean isInPadLandscapeMode() {
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        DuxWindowAdaptManager.INSTANCE.getClass();
        return iPadMultiScreenDelegate.LIZLLL(DuxWindowAdaptManager.LJI(null).LIZJ, DuxWindowAdaptManager.LJI(null).LIZLLL);
    }

    @Override // com.bytedance.android.ec.host.api.split.IECPadSplitService
    public final boolean LIZJ(FragmentActivity fragmentActivity) {
        return IPadMultiScreenDelegate.INSTANCE.LJIILL(fragmentActivity, null);
    }

    @Override // com.bytedance.android.ec.host.api.split.IECPadSplitService
    public final boolean LJFF(Activity activity) {
        return DetailPagePanelProxy.LJ(activity);
    }

    @Override // com.bytedance.android.ec.host.api.split.IECPadSplitService
    public final boolean LJ(FragmentActivity fragmentActivity) {
        return Intrinsics.areEqual(IPadMultiScreenDelegate.INSTANCE.LJJIIZI(fragmentActivity), "shop_container");
    }

    @Override // com.bytedance.android.ec.host.api.split.IECPadSplitService
    public final void removeChangeOrientationListener(IECChangeOrientationListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Map<IECChangeOrientationListener, Observer<C1I11>> map = LIZIZ;
        Observer observer = (Observer) ((LinkedHashMap) map).get(listener);
        if (observer != null) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            DuxWindowAdaptManager.LJIJJ(observer);
            map.remove(listener);
        }
    }

    @Override // com.bytedance.android.ec.host.api.split.IECPadSplitService
    public final void addChangeOrientationListener(final IECChangeOrientationListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        removeChangeOrientationListener(listener);
        C1227850hwq c1227850hwq = new C1227850hwq((View) null);
        c1227850hwq.LIZIZ = 3;
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.1DUx
            @Override // X.InterfaceC1297170jke
            public final void onChange(C1I11 windowSizeUpdate) {
                Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                if (C2260981DUv.LIZ.isInPadLandscapeMode()) {
                    listener.onchange(1);
                } else {
                    listener.onchange(0);
                }
            }
        };
        duxWindowAdaptManager.getClass();
        LIZIZ.put(listener, DuxWindowAdaptManager.LJ(c1227850hwq, false, interfaceC1297170jke));
    }

    @Override // com.bytedance.android.ec.host.api.split.IECPadSplitService
    public final void LIZIZ(FragmentActivity fragmentActivity, Function0 function0) {
        if ((fragmentActivity instanceof FragmentActivity) && fragmentActivity != null) {
            IPadMultiScreenDelegate.INSTANCE.LIZJ(fragmentActivity, true, null, function0);
        }
    }

    @Override // com.bytedance.android.ec.host.api.split.IECPadSplitService
    public final void LIZLLL(Activity activity, DialogFragment dialogFragment, String type) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!(activity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activity) == null || dialogFragment == null) {
            return;
        }
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        if (iPadMultiScreenDelegate.LJIILL(fragmentActivity, type)) {
            iPadMultiScreenDelegate.LIZJ(fragmentActivity, true, null, null);
        } else {
            iPadMultiScreenDelegate.LJJIJ(fragmentActivity, type, 1, new ALambdaS879S0100000_48(dialogFragment, 77));
        }
    }
}
