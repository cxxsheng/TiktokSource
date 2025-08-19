package X;

import Y.ACListenerS9S0300000_8;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizlogic.diffusion.sharepanel.LinkShareIntensifyConfigSettings;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fcm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398290Fcm extends FrameLayout {
    public final Function0<Unit> a;

    public final Function0<Unit> getCloseDialog() {
        return this.a;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.h.ShareCreateGroupItemView", "com_ss_android_ugc_aweme_im_sdk_share_helper_ShareCreateGroupItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C398290Fcm(Context context, SharePackage sharePackage, Function0<Unit> closeDialog) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(closeDialog, "closeDialog");
        this.a = closeDialog;
        View.inflate(context, R.layout.__res_0x7f0d16a8, this);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.desc);
        if (textView != null) {
            String strLIZ = ((C1919150zvq) LinkShareIntensifyConfigSettings.LIZIZ.getValue()).LIZ();
            textView.setText((strLIZ == null || strLIZ.length() == 0) ? "建群分享" : strLIZ);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS9S0300000_8(context, this, sharePackage, 9));
    }
}
