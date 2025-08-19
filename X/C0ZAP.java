package X;

import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule;
import com.ss.android.ugc.aweme.discover.ui.status.SearchStatusName;
import com.ss.android.ugc.aweme.search.mob.SearchFreqControlShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZAP, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0ZAP extends StatusViewModule {
    public final void X0() {
        String str;
        SearchFreqControlShowMobEvent searchFreqControlShowMobEvent = new SearchFreqControlShowMobEvent();
        if (AccountProxyService.userService().isLogin()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        searchFreqControlShowMobEvent.LJJI("is_login", str);
        searchFreqControlShowMobEvent.post();
    }

    public final boolean W0() {
        C0ZHL c0zhlB0;
        SearchResultParam searchResultParamLJIIIZ;
        SearchResultParam searchResultParamLJIIIZ2;
        C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
        if ((!c2397761Imx.isUserWithPlayHistory() && c2397761Imx.hasViewHistoryPermission()) || (c0zhlB0 = B0()) == null || (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB0)) == null || !C0Z5D.LIZ(searchResultParamLJIIIZ.getFilterOption())) {
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null) {
                searchResultParamLJIIIZ2 = C897930Z4i.LJIIIZ(c0zhlB02);
            } else {
                searchResultParamLJIIIZ2 = null;
            }
            if (!C0YN2.LJII(searchResultParamLJIIIZ2)) {
                return false;
            }
        }
        return true;
    }

    public C0ZAP(StatusViewConfig statusViewConfig) {
        super(statusViewConfig);
    }

    public View V0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new DmtLoadingLayout(context);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule
    public C2259708mW I0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C2259708mW c2259708mW = new C2259708mW(context);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        builderCreateDefaultBuilder.setErrorViewStatus(U0(context));
        builderCreateDefaultBuilder.setEmptyViewStatus(T0(context));
        builderCreateDefaultBuilder.LJIIIZ(V0(context));
        c2259708mW.setBuilder(builderCreateDefaultBuilder);
        return c2259708mW;
    }

    public final DmtDefaultStatus U0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
        builder.title(R.string.__res_0x7f117947);
        builder.desc(R.string.__res_0x7f117854);
        builder.placeHolderDrawable(ThemeHelperKt.getLightDrawable(context, R.drawable.__res_0x7f0816fe));
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f117949, new ACListenerS58S0100000_21(this, 55));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        return dmtDefaultStatusBuild;
    }

    public final DmtDefaultStatus T0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
        builder.placeHolderDrawable(ThemeHelperKt.getLightDrawable(context, R.drawable.__res_0x7f0840c0));
        builder.LIZ.LJIJJLI = SearchStatusName.EMPTY.getType();
        builder.LJFF(context.getString(R.string.__res_0x7f11b499));
        builder.LIZJ(context.getString(R.string.__res_0x7f1178a4));
        builder.LIZ.LJIILLIIL = W0();
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        return dmtDefaultStatusBuild;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d3  */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void P0(X.C0Z15 r8) {
        /*
            r7 = this;
            java.lang.String r0 = "dataFetchStatus"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Throwable r2 = r8.LJI
            X.08mW r1 = r7.M0()
            r0 = 2
            android.view.View r6 = r1.getStatusView(r0)
            boolean r0 = r6 instanceof X.C0ZAZ
            if (r0 == 0) goto Ld8
            X.0ZAZ r6 = (X.C0ZAZ) r6
            if (r6 == 0) goto Ld8
            X.0ZHL r0 = r7.B0()
            if (r0 == 0) goto L86
            android.content.Context r5 = r0.LIZ
            if (r5 == 0) goto L86
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            if (r0 != 0) goto L2f
            if (r2 == 0) goto L2f
            java.lang.Throwable r0 = r2.getCause()
            if (r0 == 0) goto L2f
            r2 = r0
        L2f:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            if (r0 == 0) goto Ld3
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r2 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r2
            int r1 = r2.getErrorCode()
            r0 = 2483(0x9b3, float:3.48E-42)
            if (r1 == r0) goto L87
            r0 = 2484(0x9b4, float:3.481E-42)
            if (r1 != r0) goto Ld3
            r2.getErrorMsg()
            r7.X0()
            r0 = 2131866787(0x7f11b4a3, float:1.9367598E38)
            java.lang.String r1 = r5.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus$Builder r2 = new com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus$Builder
            r2.<init>(r5)
            r0 = 2131247296(0x7f0840c0, float:1.811112E38)
            r2.LIZLLL(r0)
            r2.LJFF(r1)
            com.ss.android.ugc.aweme.discover.ui.status.SearchStatusName r0 = com.ss.android.ugc.aweme.discover.ui.status.SearchStatusName.LIMIT
            int r0 = r0.getType()
            com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus r1 = r2.LIZ
            r1.LJIJJLI = r0
            r0 = 1
            r1.LJIIZILJ = r0
            com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus r1 = r2.build()
            java.lang.String r0 = "build(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        L77:
            r6.setStatus(r1)
            r7.S0()
            X.0Ys0 r0 = r7.L0()
            if (r0 == 0) goto L86
            r0.LLLLLLL()
        L86:
            return
        L87:
            X.0ZHL r0 = r7.B0()
            if (r0 == 0) goto L95
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig r0 = r0.LJ
            if (r0 == 0) goto L95
            java.lang.String r4 = r0.LIZ
            if (r4 != 0) goto L97
        L95:
            java.lang.String r4 = ""
        L97:
            r7.X0()
            com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus$Builder r3 = new com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus$Builder
            r3.<init>(r5)
            r0 = 2131252759(0x7f085617, float:1.8122201E38)
            r3.LIZLLL(r0)
            r0 = 2131866784(0x7f11b4a0, float:1.9367592E38)
            r3.title(r0)
            r0 = 2131866785(0x7f11b4a1, float:1.9367594E38)
            r3.desc(r0)
            com.ss.android.ugc.aweme.discover.ui.status.SearchStatusName r0 = com.ss.android.ugc.aweme.discover.ui.status.SearchStatusName.NEED_LOGIN
            int r1 = r0.getType()
            com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus r0 = r3.LIZ
            r0.LJIJJLI = r1
            com.bytedance.ies.dmt.ui.widget.ButtonStyle r2 = com.bytedance.ies.dmt.ui.widget.ButtonStyle.SOLID
            Y.ACListenerS0S1200000_2 r1 = new Y.ACListenerS0S1200000_2
            r0 = 11
            r1.<init>(r5, r7, r4, r0)
            r0 = 2131866783(0x7f11b49f, float:1.936759E38)
            r3.button(r2, r0, r1)
            com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus r1 = r3.build()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            if (r1 != 0) goto L77
        Ld3:
            com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus r1 = r7.U0(r5)
            goto L77
        Ld8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZAP.P0(X.0Z15):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00b6  */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Q0(X.C898510Z6o r14, java.util.Map r15) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZAP.Q0(X.0Z6o, java.util.Map):void");
    }
}
