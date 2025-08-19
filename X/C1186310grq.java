package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0grq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1186310grq extends C1186290gro {
    @Override // X.C1186290gro
    public final void LIZ() {
        super.LIZ();
        DmtDefaultView emptyDefaultView = getEmptyDefaultView();
        if (emptyDefaultView != null) {
            emptyDefaultView.LIZLLL(Boolean.TRUE);
        }
    }

    @Override // X.C1186290gro
    public DmtDefaultStatus getStatus() {
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        builder.placeHolderDrawable(ThemeHelperKt.getLightDrawable(context, R.drawable.__res_0x7f0840c0));
        builder.title(R.string.__res_0x7f11b499);
        builder.desc(R.string.__res_0x7f11b49a);
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        return dmtDefaultStatusBuild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (JatoBoostLancet.isEnable("dispatchScrollViewTouchEvent")) {
            PlayerJatoHelper.onViewScroll();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // X.C1186290gro, android.widget.ScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.SearchLightEmptyView", "com_ss_android_ugc_aweme_discover_widget_SearchLightEmptyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1186310grq(Context context, int i) {
        super(context, i, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1186310grq(Context context, boolean z) {
        super(context, -1, z);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
