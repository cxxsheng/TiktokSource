package com.bytedance.android.gamecp.business.floatwindow.installguide;

import X.C0WPJ;
import X.C0XNL;
import X.C19547111Sw;
import X.C19605611gR;
import X.C826900WPd;
import X.InterfaceC13430057h;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.floatwindow.installguide.banner.DotsView;
import com.bytedance.android.gamecp.business.floatwindow.installguide.banner.GuideViewPager;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class InstallGuideView extends ConstraintLayout {
    public final InterfaceC13430057h a;
    public GuideViewPager b;
    public C0WPJ c;
    public DotsView d;
    public Disposable e;

    public final void D1() {
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e = Observable.timer(C19547111Sw.LIZ.getValue().LIZ(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 50), 26));
    }

    @Override // android.view.ViewGroup
    public final void detachViewFromParent(int i) {
        super.detachViewFromParent(i);
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.fl.ins36.InstallGuideView", "com_bytedance_android_gamecp_business_floatwindow_installguide_InstallGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0WPJ, androidx.viewpager.widget.PagerAdapter] */
    public InstallGuideView(Context context, C19605611gR c19605611gR) throws Resources.NotFoundException {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = c19605611gR;
        View.inflate(context, R.layout.__res_0x7f0d142a, this);
        setBackgroundResource(R.drawable.__res_0x7f08225d);
        InstallGuideFloatWindowManager.LIZ.getClass();
        List listLIZJ = InstallGuideFloatWindowManager.LIZJ();
        if (listLIZJ != null && (!listLIZJ.isEmpty())) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._410_res_0x7f0ac90f);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.bytedance.android.gamecp.business.floatwindow.installguide.banner.GuideViewPager");
            GuideViewPager guideViewPager = (GuideViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.b = guideViewPager;
            if (guideViewPager != null) {
                guideViewPager.setPageMargin(C826900WPd.LIZIZ(12.0f));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gaz);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type com.bytedance.android.gamecp.business.floatwindow.installguide.banner.DotsView");
            DotsView dotsView = (DotsView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            this.d = dotsView;
            if (dotsView != null) {
                dotsView.c = R.drawable.__res_0x7f08225b;
                dotsView.d = R.drawable.__res_0x7f08225c;
                dotsView.setNumberOfPage(listLIZJ.size());
            }
            ?? r1 = new PagerAdapter(listLIZJ) { // from class: X.0WPJ
                public final List<C2510909lw> a;

                @Override // androidx.viewpager.widget.PagerAdapter
                public final int getItemPosition(Object obj) {
                    return -1;
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final boolean isViewFromObject(View view, Object obj) {
                    return obj == view;
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final int getCount() {
                    return this.a.size();
                }

                {
                    this.a = listLIZJ;
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final Object instantiateItem(ViewGroup viewGroup, int i) throws Throwable {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1429, viewGroup, false);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title);
                    GenericDraweeView genericDraweeView = (GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j7v);
                    C2510909lw c2510909lw = this.a.get(i);
                    textView.setText(c2510909lw.a);
                    ImageModel imageModel = new ImageModel();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(c2510909lw.b);
                    imageModel.setUrls(arrayList);
                    C1618880s7X.LIZIZ(genericDraweeView, imageModel);
                    viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
                    if (obj instanceof View) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (View) obj);
                    }
                }
            };
            this.c = r1;
            GuideViewPager guideViewPager2 = this.b;
            if (guideViewPager2 != 0) {
                guideViewPager2.setAdapter(r1);
            }
            GuideViewPager guideViewPager3 = this.b;
            if (guideViewPager3 != null) {
                guideViewPager3.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.11i2
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i, float f, int i2) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i) {
                        DotsView dotsView2 = this.a.d;
                        if (dotsView2 != null) {
                            dotsView2.LIZ(i);
                        }
                        this.a.D1();
                    }
                });
            }
            D1();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_close), new ACListenerS40S0100000_2(this, 86));
    }
}
