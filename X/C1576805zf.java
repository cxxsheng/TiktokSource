package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.05zf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1576805zf extends MiddlewareRoomWidget implements InterfaceC1576105zY {
    public final List<String> a = CollectionsKt__CollectionsKt.mutableListOf("homepage_follow", "homepage_follow_ecom", "homepage_ecom_follow");
    public final int b = 100;
    public final int c = 1;
    public final int d = 1;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        C1633706Lc.LIZJ(this);
        LayerContext componentContext = getComponentContext();
        if (componentContext != null) {
            C1572805z1.LJIILJJIL(componentContext, InterfaceC1576105zY.class, this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        LayerContext componentContext = getComponentContext();
        if (componentContext != null) {
            C1572805z1.LJIILL(componentContext, InterfaceC1576105zY.class);
        }
    }

    @Override // X.InterfaceC1576105zY
    public final void Wx0(float f) {
        IRoom value;
        InterfaceC1591810rPs interfaceC1591810rPsLJI;
        InterfaceC1162204Zt<IRoom> room;
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(getComponentContext());
        if (interfaceC1540405tnLIZIZ != null) {
            interfaceC1540405tnLIZIZ.D70();
        }
        C1627510sLS c1627510sLS = this.dataContext;
        FragmentActivity fragmentActivityIi = null;
        if (c1627510sLS != null && (interfaceC1591810rPsLJI = C1689206ch.LJI(c1627510sLS)) != null && (room = interfaceC1591810rPsLJI.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        if (C285200Azr.LIZIZ(value)) {
            if ((!this.a.contains(C278020AoH.LJIILL().getReqFrom()) || ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) && f == 0.0f) {
                Bundle bundle = new Bundle();
                bundle.putString("pull_type", "draw");
                bundle.putBoolean("bundle_extra_direct_expend_drawer", true);
                RxBus.LIZJ().LIZ(new C1127404Mj("draw", null));
                InterfaceC1540405tn interfaceC1540405tnLIZIZ2 = C1572805z1.LIZIZ(getComponentContext());
                if (interfaceC1540405tnLIZIZ2 != null) {
                    fragmentActivityIi = interfaceC1540405tnLIZIZ2.ii();
                }
                C1EL5.LIZLLL(fragmentActivityIi, true, bundle, this.dataCenter, false);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0067, code lost:
    
        if (r7 != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ab, code lost:
    
        if (r5 == false) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a9  */
    @Override // X.InterfaceC1576105zY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean kr0(float r14, float r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1576805zf.kr0(float, float, boolean):boolean");
    }
}
