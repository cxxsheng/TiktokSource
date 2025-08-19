package X;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0acD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945980acD extends FrameLayout implements InterfaceC953320ao3<C951280akl> {
    public final ImageView a;

    @Override // X.InterfaceC953320ao3
    public final /* bridge */ /* synthetic */ void LJI(C951280akl c951280akl) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C945980acD(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d405b, this, true);
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rxc);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.v.pro230", "com_bytedance_android_live_profile_ui_component_view_ProfileSpreadIconView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC953320ao3
    public final void LIZ(C951280akl data, NewProfileUser user) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.InterfaceC953320ao3
    public final void LIZIZ(C951280akl data, NewProfileUser user) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.InterfaceC953320ao3
    public final void LJFF(C951280akl data, ProfileSkin skin) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(skin, "skin");
        ProfileCustomSkin profileCustomSkin = skin.skin;
        if (profileCustomSkin != null) {
            try {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(profileCustomSkin.followInfoColor);
                ImageView imageView = this.a;
                if (imageView != null) {
                    imageView.setColorFilter(Color.argb(51, Color.red(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), Color.green(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), Color.blue(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor)));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.v.pro230", "loski", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadSkin error: ");
                sb.append(e.getMessage());
                ALogger.e("ProfileSpreadIconView", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // X.InterfaceC953320ao3
    public final void LIZJ(C951280akl c951280akl, NewProfileUser newProfileUser, InterfaceC945950acA interfaceC945950acA) {
        C945990acE.LIZ(newProfileUser, interfaceC945950acA);
    }
}
