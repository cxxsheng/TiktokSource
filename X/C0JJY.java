package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;

/* renamed from: X.0JJY, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JJY extends LinearLayout {
    public int a;
    public int b;
    public RoundedImageView c;
    public int d;
    public int e;
    public TextView f;
    public int g;
    public int h;
    public final int i;
    public final int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f1621m;
    public boolean n;

    public int getItemHeight() {
        return this.h;
    }

    public int getItemWidth() {
        return this.g;
    }

    public int getIconMarginWidth() {
        return Math.max((this.l - this.i) / 2, 0);
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.n) {
            C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_host_custom_click", null, null, null);
            c473260IaPLIZ.LIZ.kv("params_title", this.f.getText());
            c473260IaPLIZ.LIZ();
        }
        return super.performClick();
    }

    public void setReportHostCustomClickEvent(boolean z) {
        this.n = z;
    }

    public void setIcon(Drawable drawable) {
        this.c.setImageDrawable(drawable);
    }

    public void setLabel(String str) {
        this.f.setText(str);
    }

    public void LIZ(int i) {
        addView(this.c);
        addView(this.f);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.v.MenuItemView", "com_minigame_merge_miniapp_titlemenu_view_MenuItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            onClickListener = new C0E4J(this, onClickListener);
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            onClickListener = new OnClickListenerDelegate(this, onClickListener);
        }
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            onClickListener = new AdViewOnClickDelegate(onClickListener);
        } else {
            if (onClickListener != null) {
            }
            super.setOnClickListener(onClickListener);
        }
        if (C1254720ieB.LIZIZ) {
            onClickListener = new ViewOnClickListenerC303160Bnj(onClickListener);
        }
        super.setOnClickListener(onClickListener);
    }

    public C0JJY(Context context, MenuItemStyle menuItemStyle) throws Resources.NotFoundException {
        super(context);
        this.i = 48;
        this.j = 48;
        this.k = 12;
        this.l = 62;
        this.f1621m = 6;
        this.n = true;
        LIZIZ(context, menuItemStyle, 0);
    }

    public C0JJY(Context context, MenuItemStyle menuItemStyle, int i) throws Resources.NotFoundException {
        super(context);
        this.i = 48;
        this.j = 48;
        this.k = 12;
        this.l = 62;
        this.f1621m = 6;
        this.n = true;
        LIZIZ(context, menuItemStyle, R.id.quc);
    }

    public final void LIZIZ(Context context, MenuItemStyle menuItemStyle, int i) throws Resources.NotFoundException {
        Context applicationContext = context.getApplicationContext();
        boolean zLIZLLL = C491400J8t.LIZLLL();
        if (zLIZLLL) {
            this.k = 12;
            this.l = 64;
            this.f1621m = 8;
        }
        float dimension = applicationContext.getResources().getDimension(R.dimen.__res_0x7f0707ba);
        if (zLIZLLL) {
            dimension = applicationContext.getResources().getDimension(R.dimen.__res_0x7f0707bb);
        }
        this.a = (int) C496360JRv.LIZIZ(this.i);
        this.b = (int) C496360JRv.LIZIZ(this.j);
        this.c = new RoundedImageView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, new LinearLayout.LayoutParams(this.a, this.b));
        this.c.setImageDrawable(new ColorDrawable(-1));
        int iLIZIZ = (int) C496360JRv.LIZIZ(this.k);
        this.c.setPadding(iLIZIZ, iLIZIZ, iLIZIZ, iLIZIZ);
        RoundedImageView roundedImageView = this.c;
        roundedImageView.setId(View.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(roundedImageView, "com.minigame.merge.miniapp.titlemenu.view.MenuItemView.initView()");
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (menuItemStyle == MenuItemStyle.LIST_STYLE) {
            gradientDrawable.setColor(ResUtils.getColor(applicationContext, R.color.__res_0x7f0612ef));
            if (zLIZLLL) {
                gradientDrawable.setColor(ResUtils.getColor(applicationContext, R.color.__res_0x7f060e6c));
            }
            gradientDrawable.setShape(1);
            gradientDrawable.setUseLevel(false);
        } else {
            gradientDrawable.setColor(ResUtils.getColor(applicationContext, R.color.__res_0x7f060e6c));
            float morePanelItemCornerRadiusRatio = BdpCustomUiConfig.getMorePanelItemCornerRadiusRatio();
            int i2 = (int) (this.b * morePanelItemCornerRadiusRatio);
            if (morePanelItemCornerRadiusRatio == 0.5d) {
                gradientDrawable.setShape(1);
            } else {
                gradientDrawable.setCornerRadius(i2);
            }
        }
        this.c.setBackground(gradientDrawable);
        this.d = (int) C496360JRv.LIZIZ(this.l);
        this.e = (int) C496360JRv.LIZIZ(14.0f);
        this.f = new TextView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.d, -2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, layoutParams);
        this.f.setTextColor(ResUtils.getColor(applicationContext, R.color.__res_0x7f060e1a));
        this.f.setGravity(17);
        this.f.setTextSize(0, dimension);
        this.f.setMaxLines(2);
        this.f.setEllipsize(TextUtils.TruncateAt.END);
        this.f.setLineSpacing(C496360JRv.LIZIZ(2.0f), 1.0f);
        layoutParams.topMargin = (int) C496360JRv.LIZIZ(this.f1621m);
        LIZ(i);
        int i3 = this.a;
        int i4 = this.d;
        if (i3 < i4) {
            i3 = i4;
        }
        this.g = i3;
        this.h = this.b + this.e + layoutParams.topMargin;
        setOrientation(1);
        setGravity(17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-2, -2));
    }
}
