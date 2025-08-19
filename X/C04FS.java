package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04FS, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04FS extends LinearLayout implements InterfaceC1092660eQn {
    public final FrameLayout a;

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d08a0;
    }

    @Override // X.InterfaceC1092660eQn
    public void setCellOnPressBackgroundRes(int i) {
    }

    @Override // X.InterfaceC1092660eQn
    public void setBackgroundRes(int i) {
        setBackgroundResource(i);
    }

    @Override // X.InterfaceC1092660eQn
    public final void LIZ(AbstractC1083370eBo item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.mas1.lay.IMGroupCreateEntryLayout", "com_ss_android_ugc_aweme_feed_ui_masklayer2_layout_IMGroupCreateEntryLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C04FS(Context context) {
        GenericDraweeHierarchy genericDraweeHierarchy;
        super(context);
        View.inflate(getContext(), getLayoutId(), this);
        setOrientation(1);
        setGravity(16);
        DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avatar);
        if (draweeView != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null) {
            genericDraweeHierarchy.setPlaceholderImage(R.drawable.__res_0x7f082879);
        }
        this.a = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avatar_container);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.desc);
    }
}
