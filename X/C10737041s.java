package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.041s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10737041s extends FrameLayout {
    public RemoteImageView a;
    public TextView b;

    public final RemoteImageView getIcon() {
        return this.a;
    }

    public final TextView getText() {
        return this.b;
    }

    public final void setIcon(RemoteImageView remoteImageView) {
        this.a = remoteImageView;
    }

    public final void setText(TextView textView) {
        this.b = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10737041s(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout.inflate(context, R.layout.__res_0x7f0d167b, this);
        this.a = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.icon);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.text);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.tagsetting.pic.TagApplicationSubTitleView", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_tagsetting_picker_TagApplicationSubTitleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
