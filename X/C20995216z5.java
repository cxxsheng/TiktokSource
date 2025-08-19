package X;

import Y.AObjectS104S1100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.live.revlink.impl.pk.ui.MultiOptFrameLayout;
import com.bytedance.android.live.revlink.link.domain.anchorimpl.DoubleRematchType;
import com.bytedance.android.livesdk.revenue.user.RevLiveFollowScene;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16z5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20995216z5 implements InterfaceC20894416ip {
    public final Context LIZ;
    public final IRoom LIZIZ;
    public final DataCenter LIZJ;
    public final FrameLayout LIZLLL;
    public final C20994916z2 LJ;
    public final View LJFF;
    public final C20995316z6 LJI;
    public final C17AQ LJII;
    public final C20996616zJ LJIIIIZZ;
    public final C1640870sh0 LJIIIZ;

    @Override // X.InterfaceC20921516nC
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC20921516nC
    public final C20996616zJ LJI() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC20894416ip
    public final C1640870sh0 LJII() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC20894416ip
    public final boolean LJIIIIZZ() {
        C1460060nzN adventureService = ((InterfaceC20938116ps) C1486680ogJ.LIZ(InterfaceC20938116ps.class)).getAdventureService();
        if (adventureService != null && adventureService.LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20921516nC
    public final void LIZLLL(C20921816nF config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJI.LIZIZ(config);
    }

    @Override // X.InterfaceC20894416ip
    public final void LJIIIZ(Map<String, String> map) {
        PluginProperty<Map<String, String>> pluginProperty = LivePluginProperties.LIZ;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, map);
    }

    @Override // X.InterfaceC20921516nC
    public final void LJIIJ(C20977616wF layoutStatus) {
        Intrinsics.checkNotNullParameter(layoutStatus, "layoutStatus");
        C20995316z6 c20995316z6 = this.LJI;
        RectF visibleArea = layoutStatus.LIZIZ;
        c20995316z6.getClass();
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        c20995316z6.LJI = visibleArea;
        c20995316z6.LIZ();
        this.LJ.LIZIZ(layoutStatus);
    }

    @Override // X.InterfaceC20894416ip
    public final View LIZJ(DoubleRematchType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C20889116hy.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return new C210032170x(this.LIZ, this.LIZIZ, this.LIZJ);
        }
        return new C210033170y(this.LIZ, this.LIZIZ, this.LIZJ);
    }

    @Override // X.InterfaceC20921516nC
    public final Disposable LJ(String str, String source, AObjectS46S0000000_43 onSuccess, AObjectS332S0100000_43 onFail) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        return this.LJII.LIZIZ(str, source, onSuccess, onFail);
    }

    @Override // X.InterfaceC20921516nC
    public final Disposable LJFF(String uid, RevLiveFollowScene scene, AObjectS104S1100000_43 onSuccess, AObjectS332S0100000_43 onFail) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        return this.LJII.LIZ(uid, scene, onSuccess, onFail);
    }

    public C20995216z5(Context context, IRoom iRoom, DataCenter dataCenter, FrameLayout containerView, C20994916z2 windowServiceImpl, WidgetManager widgetManager, MultiOptFrameLayout lynxCentralContainer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(windowServiceImpl, "windowServiceImpl");
        Intrinsics.checkNotNullParameter(widgetManager, "widgetManager");
        Intrinsics.checkNotNullParameter(lynxCentralContainer, "lynxCentralContainer");
        this.LIZ = context;
        this.LIZIZ = iRoom;
        this.LIZJ = dataCenter;
        this.LIZLLL = containerView;
        this.LJ = windowServiceImpl;
        this.LJFF = lynxCentralContainer;
        this.LJI = new C20995316z6(context, containerView);
        this.LJII = new C17AQ(context);
        this.LJIIIIZZ = new C20996616zJ(widgetManager);
        this.LJIIIZ = new C1640870sh0();
    }
}
