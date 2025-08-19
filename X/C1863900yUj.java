package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.experiment.ImRedPointSizeOpt;
import com.ss.android.ugc.aweme.im.zoom.IMViewZoomHelper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yUj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1863900yUj extends FrameLayout {
    public static final /* synthetic */ int j = 0;
    public final View a;
    public final DmtTextView b;
    public DuxBadgeView c;
    public DmtTextView d;
    public final DuxImageView e;
    public final DuxImageView f;
    public int g;
    public boolean h;
    public int i;

    public final int getBubbleType() {
        return this.i;
    }

    public final int getUnreadCount() {
        return this.g;
    }

    public final void LIZ() {
        DuxImageView duxImageView = this.e;
        if (duxImageView != null && duxImageView.getVisibility() == 0) {
            DuxImageView duxImageView2 = this.e;
            if (duxImageView2 != null) {
                duxImageView2.setVisibility(8);
            }
            C1862040yRj.LIZ = false;
        }
    }

    public final void LIZJ() {
        String str;
        CharSequence text;
        StringBuilder sb = StringBuilderCache.get();
        if (this.h) {
            str = "已选中";
        } else {
            str = "未选中";
        }
        sb.append(str);
        sb.append(", ");
        DmtTextView dmtTextView = this.b;
        if (dmtTextView != null) {
            text = dmtTextView.getText();
        } else {
            text = null;
        }
        sb.append((Object) text);
        sb.append(", ");
        sb.append(C0FEA.LIZ(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ(this.a, StringBuilderCache.release(sb));
    }

    public final void LIZIZ() {
        DuxImageView duxImageView;
        DuxImageView duxImageView2;
        int i = this.i;
        int i2 = 99;
        if (i != 1) {
            if (i != 2 && i != 3) {
                return;
            }
            DmtTextView dmtTextView = this.d;
            if (dmtTextView != null) {
                if (this.g <= 0 || ((duxImageView2 = this.f) != null && duxImageView2.getVisibility() == 0)) {
                    dmtTextView.setVisibility(8);
                } else {
                    dmtTextView.setVisibility(0);
                    int i3 = this.g;
                    if (i3 <= 99) {
                        i2 = i3;
                    }
                    dmtTextView.setText(String.valueOf(i2));
                }
            }
            DuxBadgeView duxBadgeView = this.c;
            if (duxBadgeView == null) {
                return;
            }
            duxBadgeView.setVisibility(8);
            return;
        }
        DuxBadgeView duxBadgeView2 = this.c;
        if (duxBadgeView2 != null) {
            if (this.g <= 0 || ((duxImageView = this.f) != null && duxImageView.getVisibility() == 0)) {
                duxBadgeView2.setVisibility(8);
            } else {
                duxBadgeView2.setVisibility(0);
                int i4 = this.g;
                if (i4 <= 99) {
                    i2 = i4;
                }
                duxBadgeView2.setCount(i2);
                PlatformAbility.LIZIZ.getAwemeMain().e0(duxBadgeView2, String.valueOf(i2));
            }
        }
        DmtTextView dmtTextView2 = this.d;
        if (dmtTextView2 == null) {
            return;
        }
        dmtTextView2.setVisibility(8);
    }

    public final void setBubbleType(int i) {
        this.i = i;
    }

    public final void setSelectTab(boolean z) {
        this.h = z;
    }

    public final void setUnreadCount(int i) {
        this.g = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mes11.vie4.IMTextTab", "com_ss_android_ugc_aweme_message2_viewpager_IMTextTab_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setUnreadCountBubbleType(int i) {
        this.i = i;
        DuxBadgeView duxBadgeView = null;
        DmtTextView dmtTextView = null;
        DmtTextView dmtTextView2 = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    View view = this.a;
                    if (view != null) {
                        dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zv5);
                    }
                    this.d = dmtTextView;
                    if (dmtTextView != null) {
                        AhaUtil.Companion.getClass();
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        dmtTextView.setTextColor(C829940WaL.LIZ(context, R.color.__res_0x7f060198));
                        return;
                    }
                    return;
                }
                return;
            }
            View view2 = this.a;
            if (view2 != null) {
                dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.zv5);
            }
            this.d = dmtTextView2;
            if (dmtTextView2 == null) {
                return;
            }
            AhaUtil.Companion.getClass();
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            dmtTextView2.setTextColor(C829940WaL.LIZ(context2, R.color.__res_0x7f060156));
            return;
        }
        View view3 = this.a;
        if (view3 != null) {
            duxBadgeView = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.zt2);
        }
        this.c = duxBadgeView;
        if (duxBadgeView == null) {
            return;
        }
        AhaUtil.Companion.getClass();
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        duxBadgeView.setTextColor(C829940WaL.LIZ(context3, R.color.ConstTextInverse));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1863900yUj(Context context, String text, boolean z, int i, int i2, Integer num) {
        int iIntValue;
        DmtTextView dmtTextView;
        DuxImageView duxImageView;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        this.i = 1;
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d1c9c, this, true, -1);
        this.a = viewLIZIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(iIntValue, -1));
        setClipChildren(false);
        if (num == null) {
            IMExtKt.LJIILLIIL(1.0f, this);
        }
        DuxImageView duxImageView2 = null;
        if (viewLIZIZ != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.zv3);
        } else {
            dmtTextView = null;
        }
        this.b = dmtTextView;
        if (viewLIZIZ != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.zta);
        } else {
            duxImageView = null;
        }
        this.f = duxImageView;
        if (viewLIZIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.ld7);
            duxImageView2 = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.vrm);
        }
        this.e = duxImageView2;
        setUnreadCountBubbleType(i2);
        DuxBadgeView duxBadgeView = this.c;
        if (duxBadgeView != null) {
            duxBadgeView.LJJ(ImRedPointSizeOpt.LIZ().LIZ(), (int) (ImRedPointSizeOpt.LIZ().LIZIZ() * IMViewZoomHelper.LIZ()));
        }
        this.g = i;
        LIZIZ();
        if (i > 0) {
            LIZ();
        }
        this.h = z;
        if (dmtTextView != null) {
            dmtTextView.setText(text);
        }
        LIZJ();
        if (this.h) {
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
            }
            LIZ();
        } else {
            if (dmtTextView == null) {
                return;
            }
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198));
        }
    }
}
