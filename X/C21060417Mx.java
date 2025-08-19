package X;

import android.view.View;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarButton;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Mx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21060417Mx extends AbstractC1934707bC implements C07VH {
    public final C21070117Qq b;
    public final InterfaceC1640520sgR c;
    public final InterfaceC1642330sjM d;

    @Override // X.InterfaceC1933107aw
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
    }

    @Override // X.InterfaceC1933107aw
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
    }

    @Override // X.C07VH
    public final void onStart() {
        this.c.ok1().LIZ(RevToolbarButton.Lottery, this);
    }

    @Override // X.C07VH
    public final void onStop() {
        this.c.ok1().LIZLLL(RevToolbarButton.Lottery, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1934707bC, X.InterfaceC1933107aw
    public final boolean showRedDot() {
        if (C21071917Ri.LJ().LIZ != 1 || C21071917Ri.LJ().LJIILL != 1 || ((Boolean) C17GN.LIZIZ.getValue(null, C17GN.LIZ[0])).booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1933107aw
    public final void onClick(View view) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        C17GN.LIZIZ.setValue(null, C17GN.LIZ[0], Boolean.TRUE);
        this.c.ok1().LIZJ(RevToolbarButton.InteractGame, C1934107b6.LIZ);
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        String sceneName = this.d.getLiveMode().getSceneName();
        if (Intrinsics.areEqual(sceneName, UGCMonitor.TYPE_VIDEO)) {
            str = "video_live";
        } else if (Intrinsics.areEqual(sceneName, "audio")) {
            str = "voice_live";
        } else {
            str = "";
        }
        c1148680ft9.LIZ("live_type", str);
        c1148680ft9.LIZ("function_type2", ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getFunctionTypeForLog());
        C1148680ft9 c1148680ft92 = new C1148680ft9(c1148580fsz.LIZ);
        Map<String, String> openPlatformGameCommonLogMap = ((InterfaceC21088717Xu) C658270Pl8.LIZ(InterfaceC21088717Xu.class)).getOpenPlatformGameCommonLogMap();
        if (openPlatformGameCommonLogMap != null) {
            c1148680ft92.LIZIZ(openPlatformGameCommonLogMap);
        }
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0).LIZIZ("live_take_detail");
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_anchor_lottery_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            this.b.gj0().LIZ(Unit.INSTANCE);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public C21060417Mx(C21070117Qq lotteryContext, InterfaceC1640520sgR toolbarManagerProvider, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(lotteryContext, "lotteryContext");
        Intrinsics.checkNotNullParameter(toolbarManagerProvider, "toolbarManagerProvider");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.b = lotteryContext;
        this.c = toolbarManagerProvider;
        this.d = roomDataService;
    }
}
