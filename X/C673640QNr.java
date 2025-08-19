package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumPreviewBottom;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QNr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C673640QNr implements IFlowControlUIAlbum {
    public int LIZ = -1;

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final View getAlbumFirstItemView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final View getTopView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final String getUITag() {
        return "PoiFlowControlUIAlbum";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final boolean shouldShowAlbumFirstItemView() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final boolean isAlbumHideFirstItemIfNoPermission() {
        return IFlowControlUIAlbum.DefaultImpls.isAlbumHideFirstItemIfNoPermission(this);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        IFlowControlUIAlbum.DefaultImpls.setLifecycleOwner(this, lifecycleOwner);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final FlowControlUIAlbumPreviewBottom getPreviewBottomView(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FlowControlUIAlbumPreviewBottom(context) { // from class: X.03vV
            public DmtTextView a;

            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbumPreviewBottom
            public DmtTextView getSureTextView() {
                return this.a;
            }

            public final DmtTextView getTextView() {
                return this.a;
            }

            public final void setTextView(DmtTextView dmtTextView) {
                Intrinsics.checkNotNullParameter(dmtTextView, "<set-?>");
                this.a = dmtTextView;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1fad, (ViewGroup) null);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fj5);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.a = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                addView(viewInflate, new FrameLayout.LayoutParams(-1, -2));
            }

            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumPreviewBottom, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.flo.com.PoiFlowControlUIAlbumPreviewBottom", "com_ss_android_ugc_aweme_album_flow_common_PoiFlowControlUIAlbumPreviewBottom_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final FlowControlUIAlbumBottom getBottomView(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = this.LIZ;
        final boolean z = false;
        if (((i & 1) != 0 || (i & 2) != 0) && ((i & 4) != 0 || (i & 8) != 0)) {
            z = true;
        }
        return new FlowControlUIAlbumBottom(context, z) { // from class: X.042F
            public DmtTextView a;
            public View b;

            public final View getHint() {
                return this.b;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbumBottom
            public View getHintTextView() {
                return this.b;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbumBottom
            public DmtTextView getSureTextView() {
                return this.a;
            }

            public final DmtTextView getTextView() {
                return this.a;
            }

            public final void setHint(View view) {
                Intrinsics.checkNotNullParameter(view, "<set-?>");
                this.b = view;
            }

            public final void setTextView(DmtTextView dmtTextView) {
                Intrinsics.checkNotNullParameter(dmtTextView, "<set-?>");
                this.a = dmtTextView;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.flo.com.PoiFlowControlUIAlbumBottom", "com_ss_android_ugc_aweme_album_flow_common_PoiFlowControlUIAlbumBottom_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2091, (ViewGroup) null);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.t_h);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.a = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.t_g_res_0x7f0a8547);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                addView(viewInflate, new FrameLayout.LayoutParams(-1, -2));
                if (!z) {
                    this.b.setVisibility(4);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final void initData(int i, MutableLiveData<Integer> mediaSelectCntEvent) {
        Intrinsics.checkNotNullParameter(mediaSelectCntEvent, "mediaSelectCntEvent");
        this.LIZ = i;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final boolean showStoragePermissionGuideDialog(Context context, Function0<Unit> function0) {
        return IFlowControlUIAlbum.DefaultImpls.showStoragePermissionGuideDialog(this, context, function0);
    }
}
