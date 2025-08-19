package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BZi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294470BZi extends FrameLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C294470BZi(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(80), UtilityKotlinExtentionsKt.LJIIJ(96)));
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.v.CommonIconEntryView", "com_bytedance_android_livesdk_chatroom_view_CommonIconEntryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(String bgImageUrl, C0AOY c0aoy) {
        Intrinsics.checkNotNullParameter(bgImageUrl, "bgImageUrl");
        HSImageView hSImageView = new HSImageView(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, new ViewGroup.LayoutParams(-1, -1));
        C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(hSImageView.getContext());
        c1615680s2NLJIIJJI.LJII(bgImageUrl);
        c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.FIT_XY);
        c1615680s2NLJIIJJI.LJFF(hSImageView);
        addView(hSImageView);
        if (c0aoy != null) {
            int i = c0aoy.LIZIZ;
            if (i > 0 && c0aoy.LIZJ > 0) {
                UIUtils.updateLayout(this, UtilityKotlinExtentionsKt.LJIIJ(i), UtilityKotlinExtentionsKt.LJIIJ(c0aoy.LIZJ));
            }
            List<C0AOW> list = c0aoy.LIZ;
            if (list != null) {
                for (C0AOW c0aow : list) {
                    HSImageView hSImageView2 = new HSImageView(getContext());
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(c0aow.LIZLLL), UtilityKotlinExtentionsKt.LJIIJ(c0aow.LJ));
                    layoutParams.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(c0aow.LIZIZ);
                    layoutParams.topMargin = UtilityKotlinExtentionsKt.LJIIJ(c0aow.LIZJ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView2, layoutParams);
                    C1615680s2N c1615680s2NLJIIJJI2 = C1615680s2N.LJIIJJI(hSImageView2.getContext());
                    c1615680s2NLJIIJJI2.LJII(c0aow.LIZ);
                    c1615680s2NLJIIJJI2.LIZLLL(UtilityKotlinExtentionsKt.LJIIJ(c0aow.LJFF));
                    c1615680s2NLJIIJJI2.LIZ(ImageView.ScaleType.FIT_XY);
                    c1615680s2NLJIIJJI2.LJFF(hSImageView2);
                    addView(hSImageView2);
                }
            }
        }
    }
}
