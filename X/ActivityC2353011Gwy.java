package X;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ixigua.commonui.uikit.bar.XGTitleBar;
import com.ixigua.commonui.view.SSViewPager;
import com.ixigua.utility.ImmersedStatusBarUtils;
import com.ixigua.utility.XGUIUtils;
import com.ixigua.videomanage.search.CreateVideoManageSearchActivity;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1Gwy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class ActivityC2353011Gwy extends C0L1O {
    public XGTitleBar a;
    public SSViewPager b;
    public C281540Atx c;
    public RelativeLayout l;

    /* renamed from: m, reason: collision with root package name */
    public RelativeLayout f4939m;
    public TextView n;
    public TextView o;
    public ImageView p;
    public ImageView q;
    public RecyclerView r;
    public RecyclerView s;

    /* renamed from: t, reason: collision with root package name */
    public View f4940t;
    public View u;
    public final List<String> d = new ArrayList();
    public final List<Integer> e = new ArrayList();
    public final List<String> f = new ArrayList();
    public final List<Integer> g = new ArrayList();
    public int h = 1;
    public int i = 7;
    public boolean j = false;
    public boolean k = false;
    public boolean v = false;
    public Animation w = null;
    public Animation x = null;
    public Animation y = null;
    public Animation z = null;
    public boolean A = false;

    public static String Z3(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 5 ? i != 6 ? "" : "auditing" : "revoked_list" : "notpassed_list" : "published_list" : "all_list";
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    public final String getUserId() {
        try {
            return C1345780l13.LIZ().LIZJ(this);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.v) {
            this.v = false;
            this.c.notifyDataSetChanged();
        }
    }

    @Override // X.C0L1O, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onEnterPageEvent() {
        /*
            r4 = this;
            r0 = 6
            java.lang.String[] r2 = new java.lang.String[r0]
            r1 = 0
            java.lang.String r0 = "user_id"
            r2[r1] = r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r4.getUserId()
            r1.append(r0)
            java.lang.String r3 = ""
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 1
            r2[r0] = r1
            r0 = 2
            java.lang.String r1 = "enter_from"
            r2[r0] = r1
            android.content.Intent r0 = r4.getIntent()
            if (r0 == 0) goto L46
            android.content.Intent r0 = r4.getIntent()
            android.os.Bundle r0 = r0.getExtras()
            if (r0 == 0) goto L46
            android.content.Intent r0 = r4.getIntent()
            android.os.Bundle r0 = r0.getExtras()
            java.lang.String r1 = r0.getString(r1, r3)
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r1)
            if (r0 == 0) goto L48
        L46:
            java.lang.String r1 = "unknown"
        L48:
            r0 = 3
            r2[r0] = r1
            r1 = 4
            java.lang.String r0 = "incentive_user"
            r2[r1] = r0
            X.0Atx r0 = r4.c
            int r0 = r0.h
            java.lang.String r1 = java.lang.String.valueOf(r0)
            r0 = 5
            r2[r0] = r1
            java.lang.String r0 = "enter_content_management"
            X.C492601pB.onEvent(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ActivityC2353011Gwy.onEnterPageEvent():void");
    }

    public final void X3() {
        boolean z = this.k;
        if (!z) {
            this.k = true;
            ObjectAnimator.ofFloat(this.q, "rotation", 0.0f, -180.0f).setDuration(100L).start();
            UIUtils.setViewVisibility(this.r, 8);
            UIUtils.setViewVisibility(this.s, 0);
            UIUtils.setViewVisibility(this.f4940t, 0);
            UIUtils.setViewVisibility(this.u, 0);
            this.s.clearAnimation();
            this.s.startAnimation(this.w);
            if (!this.j) {
                this.f4940t.clearAnimation();
                this.f4940t.startAnimation(this.y);
            }
        } else {
            this.k = !z;
            ObjectAnimator.ofFloat(this.q, "rotation", -180.0f, -360.0f).setDuration(100L).start();
            this.x.setAnimationListener(new AnimationAnimationListenerC2353151GxC() { // from class: X.1Gx0
                @Override // X.AnimationAnimationListenerC2353151GxC, android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    UIUtils.setViewVisibility(this.a.r, 8);
                    UIUtils.setViewVisibility(this.a.s, 8);
                    UIUtils.setViewVisibility(this.a.u, 8);
                }
            });
            this.z.setAnimationListener(new AnimationAnimationListenerC2353151GxC() { // from class: X.1Gx4
                @Override // X.AnimationAnimationListenerC2353151GxC, android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    UIUtils.setViewVisibility(this.a.f4940t, 8);
                }
            });
            this.f4940t.clearAnimation();
            this.f4940t.startAnimation(this.z);
            this.s.clearAnimation();
            this.s.startAnimation(this.x);
        }
        boolean z2 = this.j;
        if (z2) {
            this.j = !z2;
            ObjectAnimator.ofFloat(this.p, "rotation", -180.0f, -360.0f).setDuration(100L).start();
        }
    }

    public final void Y3() {
        boolean z = this.j;
        if (!z) {
            this.j = true;
            ObjectAnimator.ofFloat(this.p, "rotation", 0.0f, -180.0f).setDuration(100L).start();
            UIUtils.setViewVisibility(this.f4940t, 0);
            UIUtils.setViewVisibility(this.r, 0);
            UIUtils.setViewVisibility(this.s, 8);
            UIUtils.setViewVisibility(this.u, 0);
            this.r.clearAnimation();
            this.r.startAnimation(this.w);
            if (!this.k) {
                this.f4940t.clearAnimation();
                this.f4940t.startAnimation(this.y);
            }
        } else {
            this.j = !z;
            ObjectAnimator.ofFloat(this.p, "rotation", -180.0f, -360.0f).setDuration(100L).start();
            this.x.setAnimationListener(new AnimationAnimationListenerC2353151GxC() { // from class: X.1Gx1
                @Override // X.AnimationAnimationListenerC2353151GxC, android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    UIUtils.setViewVisibility(this.a.r, 8);
                    UIUtils.setViewVisibility(this.a.s, 8);
                    UIUtils.setViewVisibility(this.a.u, 8);
                }
            });
            this.z.setAnimationListener(new AnimationAnimationListenerC2353151GxC() { // from class: X.1Gx3
                @Override // X.AnimationAnimationListenerC2353151GxC, android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    UIUtils.setViewVisibility(this.a.f4940t, 8);
                }
            });
            this.f4940t.clearAnimation();
            this.f4940t.startAnimation(this.z);
            this.r.clearAnimation();
            this.r.startAnimation(this.x);
        }
        boolean z2 = this.k;
        if (z2) {
            this.k = !z2;
            ObjectAnimator.ofFloat(this.q, "rotation", -180.0f, -360.0f).setDuration(100L).start();
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.1GxB] */
    @Override // X.C0L1O, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d4436);
        ((ArrayList) this.f).add("全部视频");
        ((ArrayList) this.g).add(1);
        ((ArrayList) this.f).add("已发布");
        ((ArrayList) this.g).add(2);
        ((ArrayList) this.f).add("审核中");
        ((ArrayList) this.g).add(6);
        ((ArrayList) this.f).add("未通过");
        ((ArrayList) this.g).add(3);
        ((ArrayList) this.f).add("仅我可见");
        ((ArrayList) this.g).add(5);
        ((ArrayList) this.d).add("按发布时间");
        ((ArrayList) this.e).add(7);
        ((ArrayList) this.d).add("按播放量");
        ((ArrayList) this.e).add(6);
        this.a = (XGTitleBar) findViewById(R.id.q___res_0x7f0a725c);
        SSViewPager sSViewPager = (SSViewPager) findViewById(R.id.q_a_res_0x7f0a725d);
        this.b = sSViewPager;
        sSViewPager.setCanSlide(false);
        this.l = (RelativeLayout) findViewById(R.id.di4);
        this.f4939m = (RelativeLayout) findViewById(R.id.yph);
        this.n = (TextView) findViewById(R.id.di6);
        this.o = (TextView) findViewById(R.id.ypj);
        this.p = (ImageView) findViewById(R.id.di5);
        this.q = (ImageView) findViewById(R.id.ypi);
        this.f4940t = findViewById(R.id.xgi);
        this.r = (RecyclerView) findViewById(R.id._0p1_res_0x7f0aade9);
        this.s = (RecyclerView) findViewById(R.id.ypd);
        this.u = findViewById(R.id.q___res_0x7f0a725b);
        this.r.setLayoutManager(new LinearLayoutManager(this));
        this.s.setLayoutManager(new LinearLayoutManager(this));
        this.w = AnimationUtils.loadAnimation(this, R.anim.__res_0x7f0100f1);
        this.x = AnimationUtils.loadAnimation(this, R.anim.__res_0x7f0100f3);
        this.y = AnimationUtils.loadAnimation(this, R.anim.__res_0x7f0100ef);
        this.z = AnimationUtils.loadAnimation(this, R.anim.__res_0x7f0100f0);
        final C851570XMa c851570XMa = new C851570XMa(this.f);
        final C851570XMa c851570XMa2 = new C851570XMa(this.d);
        c851570XMa.e = new C0XMV<RecyclerView.ViewHolder>() { // from class: X.1Gww
            @Override // X.C0XMV
            public final boolean onItemClick(int i) throws Resources.NotFoundException {
                this.LIZIZ.Y3();
                if (i == c851570XMa.h) {
                    return true;
                }
                ActivityC2353011Gwy activityC2353011Gwy = this.LIZIZ;
                activityC2353011Gwy.n.setText((CharSequence) ((ArrayList) activityC2353011Gwy.f).get(i));
                if (i == 0) {
                    this.LIZIZ.n.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C1345780l13.LIZ().getApplication().getResources(), R.color.__res_0x7f060900));
                } else {
                    this.LIZIZ.n.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C1345780l13.LIZ().getApplication().getResources(), R.color.__res_0x7f0608ff));
                }
                C851570XMa c851570XMa3 = c851570XMa;
                c851570XMa3.h = i;
                c851570XMa3.notifyDataSetChanged();
                ActivityC2353011Gwy activityC2353011Gwy2 = this.LIZIZ;
                activityC2353011Gwy2.h = ((Integer) ((ArrayList) activityC2353011Gwy2.g).get(i)).intValue();
                this.LIZIZ.b.setCurrentItem(i, false);
                if (!TextUtils.isEmpty(ActivityC2353011Gwy.Z3(this.LIZIZ.h))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LIZIZ.getUserId());
                    sb.append("");
                    C492601pB.onEvent("enter_list", "category_name", "creation_center_video_management", "user_id", StringBuilderCache.release(sb), "list_name", ActivityC2353011Gwy.Z3(this.LIZIZ.h), "incentive_user", String.valueOf(this.LIZIZ.c.h));
                }
                return true;
            }
        };
        c851570XMa.d = true;
        c851570XMa2.e = new C0XMV<RecyclerView.ViewHolder>() { // from class: X.1Gwx
            @Override // X.C0XMV
            public final boolean onItemClick(int i) {
                CharSequence charSequence;
                this.LIZIZ.X3();
                if (i == c851570XMa2.h) {
                    return true;
                }
                ActivityC2353011Gwy activityC2353011Gwy = this.LIZIZ;
                activityC2353011Gwy.o.setText((CharSequence) ((ArrayList) activityC2353011Gwy.d).get(i));
                if (i == 0) {
                    this.LIZIZ.o.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C1345780l13.LIZ().getApplication().getResources(), R.color.__res_0x7f060900));
                } else {
                    this.LIZIZ.o.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C1345780l13.LIZ().getApplication().getResources(), R.color.__res_0x7f0608ff));
                }
                C851570XMa c851570XMa3 = c851570XMa2;
                c851570XMa3.h = i;
                c851570XMa3.notifyDataSetChanged();
                ActivityC2353011Gwy activityC2353011Gwy2 = this.LIZIZ;
                activityC2353011Gwy2.i = ((Integer) ((ArrayList) activityC2353011Gwy2.e).get(i)).intValue();
                ActivityC2353011Gwy activityC2353011Gwy3 = this.LIZIZ;
                C2352711GwU.LIZ = activityC2353011Gwy3.i;
                activityC2353011Gwy3.b.getAdapter().notifyDataSetChanged();
                int i2 = this.LIZIZ.i;
                String str = "publish_time";
                if (i2 == 6) {
                    charSequence = "video_play_cnt";
                } else if (i2 == 7) {
                    charSequence = "publish_time";
                } else {
                    charSequence = "";
                }
                if (!TextUtils.isEmpty(charSequence)) {
                    String[] strArr = new String[8];
                    strArr[0] = "category_name";
                    strArr[1] = "creation_center_video_management";
                    strArr[2] = "user_id";
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LIZIZ.getUserId());
                    sb.append("");
                    strArr[3] = StringBuilderCache.release(sb);
                    strArr[4] = "filter_name";
                    ActivityC2353011Gwy activityC2353011Gwy4 = this.LIZIZ;
                    int i3 = activityC2353011Gwy4.i;
                    if (i3 == 6) {
                        str = "video_play_cnt";
                    } else if (i3 != 7) {
                        str = "";
                    }
                    strArr[5] = str;
                    strArr[6] = "incentive_user";
                    strArr[7] = String.valueOf(activityC2353011Gwy4.c.h);
                    C492601pB.onEvent("enter_list", strArr);
                }
                return true;
            }
        };
        c851570XMa2.d = true;
        this.r.setAdapter(c851570XMa);
        this.s.setAdapter(c851570XMa2);
        C2352711GwU.LIZ = this.i;
        if (ImmersedStatusBarUtils.isLayoutFullscreen(this)) {
            XGTitleBar xGTitleBar = this.a;
            int dimensionPixelSize = xGTitleBar.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07031d);
            if (dimensionPixelSize <= 0) {
                dimensionPixelSize = xGTitleBar.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07031d);
            }
            if (ImmersedStatusBarUtils.canUseTransparentStateBar()) {
                if (!xGTitleBar.B) {
                    int statusBarHeight = UIUtils.getStatusBarHeight(xGTitleBar.D);
                    UIUtils.updateLayout(xGTitleBar, -3, dimensionPixelSize + statusBarHeight);
                    xGTitleBar.setGravity(80);
                    XGUIUtils.updatePadding(xGTitleBar, -3, statusBarHeight, -3, -3);
                    xGTitleBar.B = true;
                }
            } else {
                UIUtils.updateLayout(xGTitleBar, -3, dimensionPixelSize);
            }
        }
        this.a.setDividerVisibility(false);
        final ?? r3 = new AbstractViewOnClickListenerC2353101Gx7() { // from class: X.1GxB
            @Override // X.AbstractViewOnClickListenerC2353101Gx7
            public final void LIZ(View view) {
                this.d.getClass();
            }
        };
        this.a.setListener(new C1899540zQD() { // from class: X.1Gx6
            @Override // X.C1899540zQD, X.InterfaceC1899530zQC
            public final void LIZ() {
                this.LIZIZ.finish();
            }

            @Override // X.C1899540zQD, X.InterfaceC1899530zQC
            public final void LIZIZ() {
                r3.onClick(this.LIZIZ.a);
            }
        });
        this.a.getRightText().setTypeface(Typeface.defaultFromStyle(1));
        XGTitleBar xGTitleBar2 = this.a;
        AbstractViewOnClickListenerC2353101Gx7 abstractViewOnClickListenerC2353101Gx7 = new AbstractViewOnClickListenerC2353101Gx7() { // from class: X.1Gwv
            @Override // X.AbstractViewOnClickListenerC2353101Gx7
            public final void LIZ(View view) throws NumberFormatException {
                long j;
                ActivityC2353011Gwy activityC2353011Gwy = this.d;
                activityC2353011Gwy.v = true;
                int i = activityC2353011Gwy.c.h;
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activityC2353011Gwy, new Intent(activityC2353011Gwy, (Class<?>) CreateVideoManageSearchActivity.class));
                String[] strArr = new String[4];
                strArr[0] = "user_id";
                StringBuilder sb = StringBuilderCache.get();
                try {
                    j = Long.parseLong(C1345780l13.LIZ().LIZJ(activityC2353011Gwy));
                } catch (Exception e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    j = 0;
                }
                sb.append(j);
                sb.append("");
                strArr[1] = StringBuilderCache.release(sb);
                strArr[2] = "incentive_user";
                strArr[3] = String.valueOf(i);
                C492601pB.onEvent("content_manage_click_search", strArr);
            }
        };
        if (!(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(xGTitleBar2.i, R.id._4gn_res_0x7f0ac5b6) instanceof TextView)) {
            xGTitleBar2.LIZIZ(R.id._4gn_res_0x7f0ac5b6, R.drawable.__res_0x7f0844ef, null, XGTitleBar.BUTTON_STYLE.PRIMARY, abstractViewOnClickListenerC2353101Gx7);
        }
        C281540Atx c281540Atx = new C281540Atx(getSupportFragmentManager(), this.f);
        this.c = c281540Atx;
        c281540Atx.g = 0;
        c281540Atx.notifyDataSetChanged();
        this.b.setAdapter(this.c);
        this.b.setCurrentItem(0, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, new AbstractViewOnClickListenerC2353101Gx7() { // from class: X.1Gx8
            @Override // X.AbstractViewOnClickListenerC2353101Gx7
            public final void LIZ(View view) {
                this.d.Y3();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f4939m, new AbstractViewOnClickListenerC2353101Gx7() { // from class: X.1Gx9
            @Override // X.AbstractViewOnClickListenerC2353101Gx7
            public final void LIZ(View view) {
                this.d.X3();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f4940t, new AbstractViewOnClickListenerC2353101Gx7() { // from class: X.1Gwz
            @Override // X.AbstractViewOnClickListenerC2353101Gx7
            public final void LIZ(View view) {
                final ActivityC2353011Gwy activityC2353011Gwy = this.d;
                activityC2353011Gwy.x.setAnimationListener(new AnimationAnimationListenerC2353151GxC() { // from class: X.1Gx2
                    @Override // X.AnimationAnimationListenerC2353151GxC, android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        UIUtils.setViewVisibility(activityC2353011Gwy.r, 8);
                        UIUtils.setViewVisibility(activityC2353011Gwy.s, 8);
                        UIUtils.setViewVisibility(activityC2353011Gwy.u, 8);
                    }
                });
                activityC2353011Gwy.z.setAnimationListener(new AnimationAnimationListenerC2353151GxC() { // from class: X.1Gx5
                    @Override // X.AnimationAnimationListenerC2353151GxC, android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        UIUtils.setViewVisibility(activityC2353011Gwy.f4940t, 8);
                    }
                });
                if (activityC2353011Gwy.j || activityC2353011Gwy.k) {
                    activityC2353011Gwy.f4940t.clearAnimation();
                    activityC2353011Gwy.f4940t.startAnimation(activityC2353011Gwy.z);
                }
                boolean z = activityC2353011Gwy.j;
                if (z) {
                    activityC2353011Gwy.j = !z;
                    ObjectAnimator.ofFloat(activityC2353011Gwy.p, "rotation", -180.0f, -360.0f).setDuration(100L).start();
                    activityC2353011Gwy.r.clearAnimation();
                    activityC2353011Gwy.r.startAnimation(activityC2353011Gwy.x);
                }
                boolean z2 = activityC2353011Gwy.k;
                if (z2) {
                    activityC2353011Gwy.k = !z2;
                    ObjectAnimator.ofFloat(activityC2353011Gwy.q, "rotation", -180.0f, -360.0f).setDuration(100L).start();
                    activityC2353011Gwy.s.clearAnimation();
                    activityC2353011Gwy.s.startAnimation(activityC2353011Gwy.x);
                }
            }
        });
        ImmersedStatusBarUtils.setStatusBarColorAdjustTextColor(getWindow(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060919));
    }
}
