package X;

import Y.ACListenerS58S0100000_21;
import Y.AObjectS77S0200000_21;
import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.StatusViewOpt;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.status.SearchLoadingStatusFixExp;
import com.ss.android.ugc.aweme.discover.ui.status.SearchStatusName;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.mob.SearchFreqControlShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.EmptySpannable;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZAQ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZAQ extends StatusViewModule {
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule
    public final void S0() {
        C1214150hak.LJFF(M0(), 0);
        super.S0();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule, X.InterfaceC894620YwT
    public final void reset() {
        C1214150hak.LJFF(M0(), 0);
        super.reset();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule, X.InterfaceC894620YwT
    public final void showLoading() {
        C1214150hak.LJFF(M0(), 0);
        super.showLoading();
    }

    public final void V0() {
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

    public final boolean U0() {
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

    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void R0() {
        /*
            r4 = this;
            X.0ZHL r0 = r4.B0()
            if (r0 == 0) goto L4e
            X.0YAt r0 = r0.LIZLLL
            if (r0 == 0) goto L4e
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r3 = r0.iterator()
        L12:
            boolean r0 = r3.hasNext()
            r2 = 0
            if (r0 == 0) goto L4c
            java.lang.Object r1 = r3.next()
            boolean r0 = r1 instanceof X.InterfaceC899430ZAc
            if (r0 == 0) goto L12
        L21:
            boolean r0 = r1 instanceof X.InterfaceC899430ZAc
            if (r0 == 0) goto L26
            r2 = r1
        L26:
            X.0ZAc r2 = (X.InterfaceC899430ZAc) r2
            if (r2 == 0) goto L4e
            int r1 = r2.getHeight()
        L2e:
            X.08mW r0 = r4.M0()
            int r0 = X.C1214150hak.LIZ(r0)
            if (r0 == r1) goto L50
            X.08mW r0 = r4.M0()
            X.C1214150hak.LJFF(r0, r1)
            X.08mW r1 = r4.M0()
            X.0ZAX r0 = new X.0ZAX
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
            return
        L4c:
            r1 = r2
            goto L21
        L4e:
            r1 = 0
            goto L2e
        L50:
            super.R0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZAQ.R0():void");
    }

    public C0ZAQ(StatusViewConfig statusViewConfig) {
        super(statusViewConfig);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z12) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof C0Z12) {
            obj = next;
        }
        C0Z12 c0z12 = (C0Z12) obj;
        if (c0z12 != null) {
            c0z12.LJLLILLLL(moduleContext.LIZIZ, new AObjectS77S0200000_21(moduleContext, this, 30));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule
    public final C2259708mW I0(Context context) {
        C0ZHL c0zhlB0;
        Context context2;
        InterfaceC891850Ys0<FeedModel> interfaceC891850Ys0L0;
        Integer numO;
        Intrinsics.checkNotNullParameter(context, "context");
        C2259708mW c2259708mW = new C2259708mW(context);
        DmtLoadingLayout dmtLoadingLayout = new DmtLoadingLayout(c2259708mW.getContext());
        if (SearchLoadingStatusFixExp.LIZIZ && (c0zhlB0 = B0()) != null && (context2 = c0zhlB0.LIZ) != null && (interfaceC891850Ys0L0 = L0()) != null && (numO = interfaceC891850Ys0L0.o(context2)) != null) {
            dmtLoadingLayout.setBackgroundColor(numO.intValue());
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
        builder.title(R.string.__res_0x7f117947);
        builder.desc(R.string.__res_0x7f117854);
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f117949, new ACListenerS58S0100000_21(this, 53));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(context);
        builder2.LIZLLL(R.drawable.__res_0x7f0840be);
        builder2.LIZ.LJIJJLI = SearchStatusName.EMPTY.getType();
        builder2.LJFF(context.getString(R.string.__res_0x7f11b499));
        builder2.LIZJ(context.getString(R.string.__res_0x7f1178a4));
        builder2.LIZ.LJIILLIIL = U0();
        DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild2, "build(...)");
        builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild2);
        builderCreateDefaultBuilder.LJIIIZ(dmtLoadingLayout);
        c2259708mW.setBuilder(builderCreateDefaultBuilder);
        return c2259708mW;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0111  */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void P0(X.C0Z15 r14) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZAQ.P0(X.0Z15):void");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule
    public final void Q0(C898510Z6o c898510Z6o, Map map) {
        C0ZAZ c0zaz;
        C0ZHL c0zhlB0;
        Context context;
        CharSequence string;
        Integer numValueOf;
        Long lValueOf;
        FilterOption filterOption;
        SearchResultParam searchResultParamLJIIIZ;
        GlobalDoodleConfig globalDoodleConfigLJI;
        String string2;
        List<FeedStructModel> flatList;
        Boolean boolValueOf;
        reset();
        C0ZCK.N3.getClass();
        if (C0ZCL.LIZIZ(map)) {
            return;
        }
        SearchResultParam searchResultParamLJIIIZ2 = null;
        if (c898510Z6o != null && (flatList = c898510Z6o.getFlatList()) != null && (boolValueOf = Boolean.valueOf(flatList.isEmpty())) != null && !boolValueOf.booleanValue()) {
            return;
        }
        KeyEvent.Callback statusView = M0().getStatusView(1);
        if ((statusView instanceof C0ZAZ) && (c0zaz = (C0ZAZ) statusView) != null && (c0zhlB0 = B0()) != null && (context = c0zhlB0.LIZ) != null) {
            StatusViewConfig statusViewConfig = this.d;
            if (statusViewConfig == null || (string = statusViewConfig.getEmptyDesc()) == null) {
                if (U0()) {
                    EmptySpannable.EmptyType emptyType = EmptySpannable.EmptyType.MIX;
                    C0ZHL c0zhlB02 = B0();
                    if (c0zhlB02 != null) {
                        numValueOf = Integer.valueOf(C0YZN.LIZ(c0zhlB02));
                    } else {
                        numValueOf = null;
                    }
                    if (c898510Z6o != null && (globalDoodleConfigLJI = C898070Z4w.LJI(c898510Z6o)) != null) {
                        lValueOf = Long.valueOf(globalDoodleConfigLJI.filterEntranceShowDot);
                    } else {
                        lValueOf = null;
                    }
                    ALambdaS905S0100000_21 aLambdaS905S0100000_21 = new ALambdaS905S0100000_21(this, 107);
                    ALambdaS958S0100000_21 aLambdaS958S0100000_21 = new ALambdaS958S0100000_21(this, 18);
                    C0ZHL c0zhlB03 = B0();
                    if (c0zhlB03 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB03)) != null) {
                        filterOption = searchResultParamLJIIIZ.getFilterOption();
                    } else {
                        filterOption = null;
                    }
                    C0ZHL c0zhlB04 = B0();
                    if (c0zhlB04 != null) {
                        searchResultParamLJIIIZ2 = C897930Z4i.LJIIIZ(c0zhlB04);
                    }
                    string = C883020Ydl.LIZ(context, emptyType, numValueOf, lValueOf, aLambdaS905S0100000_21, aLambdaS958S0100000_21, filterOption, searchResultParamLJIIIZ2);
                } else {
                    string = context.getString(R.string.__res_0x7f1178a4);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
            }
            if (StatusViewOpt.LIZ()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                spannableStringBuilder.append((CharSequence) "(-30001)");
                string = new SpannableString(spannableStringBuilder);
            }
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
            builder.LIZLLL(R.drawable.__res_0x7f0840be);
            builder.LIZ.LJIJJLI = SearchStatusName.EMPTY.getType();
            StatusViewConfig statusViewConfig2 = this.d;
            if (statusViewConfig2 == null || (string2 = statusViewConfig2.getEmptyTitle()) == null) {
                string2 = context.getString(R.string.__res_0x7f11b499);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            builder.LJFF(string2);
            builder.LIZIZ(string);
            builder.LIZ.LJIILLIIL = U0();
            c0zaz.setStatus(builder.build());
            R0();
            InterfaceC891850Ys0<FeedModel> interfaceC891850Ys0L0 = L0();
            if (interfaceC891850Ys0L0 != null) {
                interfaceC891850Ys0L0.LLLLLLL();
            }
        }
    }
}
