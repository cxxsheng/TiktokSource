package X;

import android.content.Context;
import android.graphics.Rect;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.experiment.SeekBarHotZoneCheckOpt;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarState;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.PhotosSeekBarLongPressExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tkG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1681330tkG implements InterfaceC1681710tks {
    public final Context a;
    public Rect b = new Rect();
    public Rect c = new Rect();
    public long d;
    public final /* synthetic */ VideoSeekBarControlV1 e;

    @Override // X.InterfaceC1681710tks
    public final Context LIZIZ() {
        return this.a;
    }

    @Override // X.InterfaceC1681710tks
    public final Rect LJFF() {
        return this.b;
    }

    @Override // X.InterfaceC1681710tks
    public final Rect LJII() {
        return this.c;
    }

    @Override // X.InterfaceC1681710tks
    public final Aweme getCurrentAweme() {
        return this.e.E;
    }

    @Override // X.InterfaceC1681710tks
    public final String getEventType() {
        return this.e.W;
    }

    @Override // X.InterfaceC1681710tks
    public final InterfaceC1681720tkt LIZLLL() {
        InterfaceC1681720tkt interfaceC1681720tkt;
        VideoSeekBarControlV1 videoSeekBarControlV1 = this.e;
        C1657890t8S c1657890t8S = videoSeekBarControlV1.V;
        if (c1657890t8S == null || (interfaceC1681720tkt = c1657890t8S.a) == null) {
            return videoSeekBarControlV1.a;
        }
        return interfaceC1681720tkt;
    }

    public final boolean LIZ() {
        IPinchViewModel iPinchViewModelLJIILL = this.e.LJIILL();
        if (iPinchViewModelLJIILL != null && iPinchViewModelLJIILL.Eg1()) {
            return true;
        }
        IPinchViewModel iPinchViewModelLJIILL2 = this.e.LJIILL();
        if (iPinchViewModelLJIILL2 != null && iPinchViewModelLJIILL2.XA0()) {
            return true;
        }
        return false;
    }

    public final boolean LJ() {
        Aweme aweme;
        if (!((Boolean) PhotosSeekBarLongPressExperiment.LIZ.getValue()).booleanValue() || (aweme = this.e.E) == null || !C21629519e6.LJJJIL(aweme) || AwemeUtilKt.isFromNotes(aweme) || !this.e.LJIJJLI()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1681710tks
    public final boolean LJIIIZ() {
        InterfaceC1681720tkt interfaceC1681720tkt;
        VideoSeekBarControlV1 videoSeekBarControlV1 = this.e;
        C1657890t8S c1657890t8S = videoSeekBarControlV1.V;
        if (c1657890t8S != null) {
            interfaceC1681720tkt = c1657890t8S.a;
        } else {
            interfaceC1681720tkt = null;
        }
        if (!Intrinsics.areEqual(interfaceC1681720tkt, videoSeekBarControlV1.a) || LIZ()) {
            return false;
        }
        VideoSeekBarControlV1 videoSeekBarControlV12 = this.e;
        if (videoSeekBarControlV12.K || videoSeekBarControlV12.LJIILJJIL()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1681710tks
    public final boolean enableLongPress() {
        boolean zLJ;
        VideoSeekBarControlV1 videoSeekBarControlV1 = this.e;
        Aweme aweme = videoSeekBarControlV1.E;
        if (aweme == null) {
            return false;
        }
        IBaseListFragmentPanel iBaseListFragmentPanel = videoSeekBarControlV1.T;
        String eventType = null;
        if (iBaseListFragmentPanel != null) {
            eventType = iBaseListFragmentPanel.getEventType();
        }
        boolean zAreEqual = Intrinsics.areEqual(eventType, "homepage_hot");
        boolean zLIZ = LIZ();
        if (C21629519e6.LJJJIL(aweme)) {
            zLJ = LJ();
        } else if (this.e.a.getVisibility() == 0 && this.e.a.getState() != SeekBarState.State.FROZEN && aweme.duration != null) {
            zLJ = true;
        } else {
            zLJ = false;
        }
        if (!zAreEqual || !zLJ || zLIZ) {
            return false;
        }
        VideoSeekBarControlV1 videoSeekBarControlV12 = this.e;
        if (videoSeekBarControlV12.g2) {
            return false;
        }
        DialogShowingManager.Companion companion = DialogShowingManager.Companion;
        Context context = videoSeekBarControlV12.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (companion.getInstance(context).isAnyDialogShowing(true)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v67, types: [T, java.lang.Integer] */
    @Override // X.InterfaceC1681710tks
    public final Rect getDelegateBound() {
        Integer numValueOf;
        String aid;
        InterfaceC1681720tkt interfaceC1681720tkt;
        Integer numValueOf2;
        String aid2;
        Integer numValueOf3;
        String aid3;
        if (((Boolean) SeekBarHotZoneCheckOpt.LIZ.getValue()).booleanValue() && this.c.bottom != this.e.a.getBottom() && System.currentTimeMillis() > this.d + ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            this.d = System.currentTimeMillis();
            VideoSeekBarControlV1 videoSeekBarControlV1 = this.e;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hot zone error, bottom:  ");
            sb.append(this.e.a.getBottom());
            sb.append(" origin ");
            sb.append(this.c);
            sb.append(", expand:");
            sb.append(this.b);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(",eT: ");
            sb2.append(videoSeekBarControlV1.W);
            sb2.append(",ps:");
            IBaseListFragmentPanel iBaseListFragmentPanel = videoSeekBarControlV1.T;
            if (iBaseListFragmentPanel != null) {
                numValueOf2 = Integer.valueOf(iBaseListFragmentPanel.getCurIndex());
            } else {
                numValueOf2 = null;
            }
            sb2.append(numValueOf2);
            sb2.append(",id:");
            Aweme aweme = videoSeekBarControlV1.E;
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            sb2.append(aid2);
            sb2.append(",pl:");
            sb2.append(videoSeekBarControlV1.T);
            sb2.append(",hs:");
            sb2.append(videoSeekBarControlV1.hashCode());
            sb2.append(",tc:");
            sb2.append(videoSeekBarControlV1.f11120J);
            sb2.append(",st:");
            sb2.append(videoSeekBarControlV1.a.getState());
            sb2.append(",v:");
            sb2.append(videoSeekBarControlV1.a.getVisibility());
            CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb2));
            C1681410tkO.LIZ.getClass();
            C1681410tkO.LIZ(this);
            C1681290tkC c1681290tkC = this.e.U;
            if (c1681290tkC != null) {
                c1681290tkC.Yk1();
            }
            C1681420tkP c1681420tkP = this.e.L1;
            if (c1681420tkP != null) {
                c1681420tkP.LIZ();
            }
            VideoSeekBarControlV1 videoSeekBarControlV12 = this.e;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("after correct, origin ");
            sb3.append(this.c);
            sb3.append(", expand:");
            sb3.append(this.b);
            String strRelease2 = StringBuilderCache.release(sb3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease2);
            sb4.append(",eT: ");
            sb4.append(videoSeekBarControlV12.W);
            sb4.append(",ps:");
            IBaseListFragmentPanel iBaseListFragmentPanel2 = videoSeekBarControlV12.T;
            if (iBaseListFragmentPanel2 != null) {
                numValueOf3 = Integer.valueOf(iBaseListFragmentPanel2.getCurIndex());
            } else {
                numValueOf3 = null;
            }
            sb4.append(numValueOf3);
            sb4.append(",id:");
            Aweme aweme2 = videoSeekBarControlV12.E;
            if (aweme2 != null) {
                aid3 = aweme2.getAid();
            } else {
                aid3 = null;
            }
            sb4.append(aid3);
            sb4.append(",pl:");
            sb4.append(videoSeekBarControlV12.T);
            sb4.append(",hs:");
            sb4.append(videoSeekBarControlV12.hashCode());
            sb4.append(",tc:");
            sb4.append(videoSeekBarControlV12.f11120J);
            sb4.append(",st:");
            sb4.append(videoSeekBarControlV12.a.getState());
            sb4.append(",v:");
            sb4.append(videoSeekBarControlV12.a.getVisibility());
            CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb4));
        }
        VideoSeekBarControlV1 videoSeekBarControlV13 = this.e;
        C1657890t8S c1657890t8S = videoSeekBarControlV13.V;
        if (c1657890t8S != null && (interfaceC1681720tkt = c1657890t8S.a) != null && !Intrinsics.areEqual(interfaceC1681720tkt, videoSeekBarControlV13.a)) {
            Rect delegateBound = interfaceC1681720tkt.getDelegateBound();
            if (delegateBound != null) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("getD, refactor");
                sb5.append(",eT: ");
                sb5.append(videoSeekBarControlV13.W);
                CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb5));
                return delegateBound;
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("getD = null");
            sb6.append(",eT: ");
            sb6.append(videoSeekBarControlV13.W);
            CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb6));
        }
        Rect rect = new Rect(this.b);
        if (C1IUN.LIZJ.d(this.e.W)) {
            rect = C1076070e02.LIZIZ(rect);
            VideoSeekBarControlV1 videoSeekBarControlV14 = this.e;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("getD, mix:");
            sb7.append(rect.toShortString());
            String strRelease3 = StringBuilderCache.release(sb7);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(strRelease3);
            sb8.append(",eT: ");
            sb8.append(videoSeekBarControlV14.W);
            CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb8));
        }
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null && ecommerceServiceLIZIZ.LJJLIIIJL(this.e.E)) {
            rect = C1076070e02.LIZIZ(rect);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = 0;
        }
        callScope.getCallResult();
        if (this.e.LJIILJJIL()) {
            Rect rect2 = new Rect(rect);
            rect2.top = this.c.bottom - ECDensityUtil.INSTANCE.getDp(24);
            return rect2;
        }
        VideoSeekBarControlV1 videoSeekBarControlV15 = this.e;
        if (videoSeekBarControlV15.K) {
            Rect rect3 = new Rect(this.c);
            int paddingBottom = rect3.bottom - this.e.a.getPaddingBottom();
            ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
            int dp = paddingBottom - eCDensityUtil.getDp(50);
            rect3.bottom = dp;
            rect3.top = dp - eCDensityUtil.getDp(48);
            return rect3;
        }
        IBaseListFragmentPanel iBaseListFragmentPanel3 = videoSeekBarControlV15.T;
        if (iBaseListFragmentPanel3 != null && iBaseListFragmentPanel3.disableExpandSeekbarArea()) {
            VideoSeekBarControlV1 videoSeekBarControlV16 = this.e;
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("getD, disable expand");
            sb9.append(",eT: ");
            sb9.append(videoSeekBarControlV16.W);
            CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb9));
            return this.c;
        }
        VideoSeekBarControlV1 videoSeekBarControlV17 = this.e;
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("seek bar:[");
        sb10.append(this.e.a.getTop());
        sb10.append(',');
        sb10.append(this.e.a.getBottom());
        sb10.append("],origin: ");
        sb10.append(this.b);
        sb10.append(", curExpandedBound = ");
        sb10.append(rect);
        sb10.append(",visibility:");
        sb10.append(this.e.a.getVisibility());
        String strRelease4 = StringBuilderCache.release(sb10);
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append(strRelease4);
        sb11.append(",eT: ");
        sb11.append(videoSeekBarControlV17.W);
        sb11.append(",ps:");
        IBaseListFragmentPanel iBaseListFragmentPanel4 = videoSeekBarControlV17.T;
        if (iBaseListFragmentPanel4 != null) {
            numValueOf = Integer.valueOf(iBaseListFragmentPanel4.getCurIndex());
        } else {
            numValueOf = null;
        }
        sb11.append(numValueOf);
        sb11.append(",id:");
        Aweme aweme3 = videoSeekBarControlV17.E;
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        sb11.append(aid);
        sb11.append(",pl:");
        sb11.append(videoSeekBarControlV17.T);
        sb11.append(",hs:");
        sb11.append(videoSeekBarControlV17.hashCode());
        sb11.append(",tc:");
        sb11.append(videoSeekBarControlV17.f11120J);
        sb11.append(",st:");
        sb11.append(videoSeekBarControlV17.a.getState());
        sb11.append(",v:");
        sb11.append(videoSeekBarControlV17.a.getVisibility());
        CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb11));
        return rect;
    }

    public C1681330tkG(VideoSeekBarControlV1 videoSeekBarControlV1) {
        this.e = videoSeekBarControlV1;
        this.a = videoSeekBarControlV1.a.getContext();
        ScreenUtils.getScreenWidth(UGFileUtilsKt.getContext());
        this.d = -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0288  */
    @Override // X.InterfaceC1681710tks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1681330tkG.LIZJ(int, int):boolean");
    }
}
