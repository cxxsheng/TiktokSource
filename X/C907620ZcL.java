package X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.setting.SettingKeyUtils;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0ZcL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C907620ZcL extends ConstraintLayout implements InterfaceC1525505rO {
    public static final int p = C0ZP9.LIZIZ(169.0f);
    public static final int q = C0ZP9.LIZIZ(130.0f);
    public final C0ZP4 a;
    public final SimpleDraweeView b;
    public final ImageView c;
    public final SimpleDraweeView d;
    public final TextView e;
    public final TextView f;
    public int g;
    public int h;
    public final List<? extends C0ZP4> i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f2679m;
    public String n;
    public String o;

    @Override // X.InterfaceC1525505rO
    public C907620ZcL getView() {
        return this;
    }

    public final C0ZP4 getScene() {
        return this.a;
    }

    @Override // X.InterfaceC1525505rO
    public /* bridge */ /* synthetic */ View getView() {
        getView();
        return this;
    }

    private final boolean getLoadNewLocal() {
        if (((Number) SettingKeyUtils.LIZIZ.getValue()).intValue() == 2) {
            return true;
        }
        return false;
    }

    private final boolean getLoadNewRemote() {
        if (((Number) SettingKeyUtils.LIZIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    private final boolean getLoadOldWay() {
        if (((Number) SettingKeyUtils.LIZIZ.getValue()).intValue() == 0) {
            return true;
        }
        return false;
    }

    public final void D1() {
        if (this.g == getWidth() && this.h == getHeight()) {
            return;
        }
        if (CollectionsKt___CollectionsKt.contains(this.i, this.a)) {
            this.e.setVisibility(8);
            this.f.setVisibility(8);
            this.c.setScaleX(0.6f);
            this.c.setScaleY(0.6f);
            C0ZP4 c0zp4 = this.a;
            LivePlayerScene.LIZ.getClass();
            if (Intrinsics.areEqual(c0zp4, LivePlayerScene.LJI)) {
                this.c.setVisibility(8);
                return;
            } else {
                this.c.setVisibility(0);
                return;
            }
        }
        if (getWidth() > 0 && (getWidth() < p || getHeight() < q * 2)) {
            this.c.setScaleX(0.7f);
            this.c.setScaleY(0.7f);
            this.e.setScaleX(0.7f);
            this.e.setScaleY(0.7f);
            this.f.setScaleX(0.7f);
            this.f.setScaleY(0.7f);
        }
        if (this.k) {
            this.d.setVisibility(0);
            this.e.setVisibility(8);
            this.f.setVisibility(8);
            this.c.setVisibility(8);
        } else {
            this.e.setVisibility(0);
            this.f.setVisibility(0);
        }
        this.g = getWidth();
        this.h = getHeight();
    }

    public final void E1() {
        boolean z;
        String strLIZIZ;
        int i;
        String str;
        if (getWidth() <= getHeight()) {
            z = true;
        } else {
            z = false;
        }
        C0ZP4 c0zp4 = this.a;
        LivePlayerScene.LIZ.getClass();
        if (Intrinsics.areEqual(c0zp4, LivePlayerScene.LIZIZ) && this.k) {
            this.d.setVisibility(0);
            C621960OKx.LIZ(this.d, this.f2679m);
            SimpleDraweeView simpleDraweeView = this.b;
            if (z) {
                str = this.n;
            } else {
                str = this.o;
            }
            C621960OKx.LIZ(simpleDraweeView, str);
            return;
        }
        this.d.setVisibility(8);
        if (!getLoadOldWay() && !getLoadNewRemote()) {
            SimpleDraweeView simpleDraweeView2 = this.b;
            if (z) {
                i = R.drawable.__res_0x7f08700f;
            } else {
                i = R.drawable.__res_0x7f08700e;
            }
            if (simpleDraweeView2 != null) {
                simpleDraweeView2.setImageURI(ImageRequestBuilder.newBuilderWithResourceId(i).getSourceUri());
                return;
            }
            return;
        }
        SimpleDraweeView simpleDraweeView3 = this.b;
        if (z) {
            strLIZIZ = ((C907650ZcO) LivePlayerService.INSTANCE.getConfig(C907650ZcO.class)).LIZLLL();
        } else {
            strLIZIZ = ((C907650ZcO) LivePlayerService.INSTANCE.getConfig(C907650ZcO.class)).LIZIZ();
        }
        C621960OKx.LIZ(simpleDraweeView3, strLIZIZ);
    }

    @Override // X.InterfaceC1525505rO
    public void setIllegalStatus(boolean z) {
        this.k = z;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        D1();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.LiveStatusErrorView", "com_bytedance_android_livesdk_player_LiveStatusErrorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i == 0) {
            if ((!getLoadOldWay() && !this.j) || this.l != this.k) {
                E1();
                this.j = true;
                this.l = this.k;
            }
            C0ZP4 c0zp4 = this.a;
            LivePlayerScene.LIZ.getClass();
            if (Intrinsics.areEqual(c0zp4, LivePlayerScene.LIZIZ) && this.k) {
                this.d.setVisibility(0);
                this.e.setVisibility(8);
                this.f.setVisibility(8);
                this.c.setVisibility(8);
            }
        }
        super.setVisibility(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C907620ZcL(Context context, C0ZP4 c0zp4) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = c0zp4;
        this.g = -1;
        this.h = -1;
        LivePlayerScene.LIZ.getClass();
        this.i = CollectionsKt__CollectionsKt.listOf((Object[]) new C0ZP4[]{LivePlayerScene.LJI, LivePlayerScene.LJIILJJIL, LivePlayerScene.LJIIIIZZ, LivePlayerScene.LJII});
        this.f2679m = "";
        this.n = "";
        this.o = "";
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4129, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hvc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jnt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wgs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._19y_res_0x7f0ab765);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nah);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.d = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        if (getLoadOldWay()) {
            E1();
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0ZcP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.D1();
            }
        });
    }

    @Override // X.InterfaceC1525505rO
    public final void LLLILZLLLI(String str, String str2, String str3) {
        this.f2679m = str;
        this.n = str2;
        this.o = str3;
    }

    @Override // X.InterfaceC1525505rO
    public final void ya(int i, int i2, int i3) {
        int iLJ;
        if (i > C0ZP9.LJ()) {
            iLJ = C0ZP9.LJ();
        } else {
            iLJ = i;
        }
        if (i > i2) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iLJ, i2);
            layoutParams.topMargin = i3;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0ZcM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c.setScaleX(0.7f);
                    this.a.c.setScaleY(0.7f);
                    this.a.e.setScaleX(0.7f);
                    this.a.e.setScaleY(0.7f);
                    this.a.f.setScaleX(0.7f);
                    this.a.f.setScaleY(0.7f);
                }
            });
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -1));
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0ZcN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.c.setScaleX(1.0f);
                this.a.c.setScaleY(1.0f);
                this.a.e.setScaleX(1.0f);
                this.a.e.setScaleY(1.0f);
                this.a.f.setScaleX(1.0f);
                this.a.f.setScaleY(1.0f);
            }
        });
    }
}
