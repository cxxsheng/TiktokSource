package X;

import androidx.fragment.app.Fragment;
import com.bytedance.apm.ApmAgent;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.presenter.FeedFetchPresenter;
import com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager;
import com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedRetryRequestManager;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13vT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20208413vT extends FeedFetchPresenter implements InterfaceC1020820cYv {
    public final BaseListFragmentPanel i;
    public int j;
    public boolean k;

    @Override // X.C2244551CmQ
    public final void unBindModel() {
        super.unBindModel();
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ
    public final void unBindView() {
        super.unBindView();
        ALog.i("RecommendFeedFetchPresenter", "unBindView");
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x01af  */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v43, types: [X.0G80] */
    /* JADX WARN: Type inference failed for: r0v45, types: [X.0G80] */
    /* JADX WARN: Type inference failed for: r0v49, types: [X.0G80] */
    /* JADX WARN: Type inference failed for: r0v59, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0G80] */
    @Override // com.ss.android.ugc.aweme.feed.presenter.FeedFetchPresenter, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSuccess() {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20208413vT.onSuccess():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20208413vT(Fragment fragment) {
        super(0);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.j = -1;
        this.k = true;
        if (fragment instanceof C20234413zf) {
            this.i = ((C20234413zf) fragment).v;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FeedFetchPresenter
    @Deprecated(message = "please use sendRequestWithFrom instead")
    public final boolean LJJJLIIL(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1267010iy0.LIZ();
        return super.LJJJLIIL(Arrays.copyOf(params, params.length));
    }

    @Override // X.C2244551CmQ
    public final void bindModel(C0G80 c0g80) {
        AbstractC1022640cbr abstractC1022640cbr = (AbstractC1022640cbr) c0g80;
        super.bindModel(abstractC1022640cbr);
        if (abstractC1022640cbr instanceof C1020630cYc) {
            C1020630cYc c1020630cYc = (C1020630cYc) abstractC1022640cbr;
            c1020630cYc.getClass();
            FeedNetRecoverManager feedNetRecoverManager = c1020630cYc.s;
            feedNetRecoverManager.getClass();
            feedNetRecoverManager.e = this;
            FeedRetryRequestManager feedRetryRequestManager = c1020630cYc.f2817t;
            feedRetryRequestManager.getClass();
            feedRetryRequestManager.d = this;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FeedFetchPresenter, X.C2244551CmQ
    @Deprecated(level = DeprecationLevel.ERROR, message = "please use sendRequestWithFrom instead", replaceWith = @ReplaceWith(expression = "sendRequestWithFrom()", imports = {}))
    public final boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1267010iy0.LIZ();
        return super.sendRequest(Arrays.copyOf(params, params.length));
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FeedFetchPresenter, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        Aweme currentAweme;
        super.onFailed(exc);
        BaseListFragmentPanel baseListFragmentPanel = this.i;
        if (baseListFragmentPanel != null && (currentAweme = baseListFragmentPanel.getCurrentAweme()) != null && this.g.equals("load_more")) {
            SplashAdServices.getSplashAdService().LJJIIJZLJL().LIZIZ(currentAweme);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0G80] */
    @Override // X.InterfaceC1020820cYv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(X.AbstractC1020580cYX r5) {
        /*
            r4 = this;
            java.lang.String r0 = "param"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = r5 instanceof X.C1020590cYY
            r3 = 1
            if (r0 != 0) goto L2f
            boolean r0 = r5 instanceof X.C1020510cYQ
            if (r0 == 0) goto L31
            X.0G80 r0 = r4.getModel()
            if (r0 == 0) goto L31
            java.lang.Object r0 = r0.getData()
            com.ss.android.ugc.aweme.feed.model.FeedItemList r0 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r0
            if (r0 == 0) goto L31
            java.util.List r1 = r0.getItems()
            if (r1 == 0) goto L31
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L37
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L37
        L2f:
            r4.f = r3
        L31:
            int r0 = r4.j
            r4.LJJLI(r0, r5)
            return
        L37:
            java.util.Iterator r2 = r1.iterator()
        L3b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader r1 = com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader.LIZ
            java.lang.String r0 = r0.getAid()
            r1.getClass()
            boolean r0 = com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader.LJIIJJI(r0)
            if (r0 != 0) goto L3b
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20208413vT.LJJII(X.0cYX):void");
    }

    public final void LJJJLZIJ(String str) {
        if (!ApmAgent.getServiceSwitch(str)) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("network_speed", Double.valueOf(C13Q2.LIZ().LIZ));
        eventMapBuilderNewBuilder.appendParam("network_speed_timestamp", C13Q2.LIZ().LIZIZ);
        eventMapBuilderNewBuilder.appendParam("network_status", TTNetInit.getEffectiveConnectionType());
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.presenter.RecommendFeedFetchPresenter", "com.ss.android.ugc.aweme.feed.presenter.RecommendFeedFetchPresenter", "reportNetInfoEvent", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x010d  */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0G80] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJLI(int r9, X.AbstractC1020580cYX r10) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20208413vT.LJJLI(int, X.0cYX):boolean");
    }
}
