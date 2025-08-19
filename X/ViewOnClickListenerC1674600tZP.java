package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.api.FeedTopViewLiveApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.model.TopLiveRoomRank;
import com.ss.android.ugc.aweme.feed.model.TopViewLiveInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0tZP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class ViewOnClickListenerC1674600tZP extends AbstractC2202808dL implements View.OnClickListener {
    public DmtTextView A;
    public DmtTextView B;
    public DmtTextView C;
    public DmtTextView D;
    public DmtTextView E;
    public DmtTextView F;
    public DmtTextView G;
    public DmtTextView H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f3622J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f3623O;
    public View P;
    public RunnableC1674620tZR Q;
    public final ViewOnLayoutChangeListenerC1674630tZS R;
    public final TransmitHandler S;
    public final RunnableC1973807hV T;
    public View k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final View f3624m;
    public View n;
    public LinearLayout o;
    public LinearLayout p;
    public LinearLayout q;
    public LinearLayout r;
    public ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public SmartImageView f3625t;
    public SmartImageView u;
    public DmtTextView v;
    public DmtTextView w;
    public DmtTextView x;
    public DmtTextView y;
    public DmtTextView z;

    @Override // X.AbstractC550510Lbi
    public final void LJIIL() {
        this.f3623O = true;
    }

    static {
        new Object() { // from class: X.0tZT
        };
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIJ() {
        this.c.dl1(this);
    }

    @Override // X.AbstractC2202808dL
    public final void LJIILLIIL() {
        QmiHandler.removeCallbacks2(this.S, this.T);
    }

    @Override // X.AbstractC2202808dL
    public final void LJIILL() {
        QmiHandler.removeCallbacks2(this.S, this.T);
        this.l.removeOnLayoutChangeListener(this.R);
        this.k = null;
    }

    @Override // X.AbstractC2202808dL
    public final void LJIJ() {
        if (LJJIFFI(false)) {
            View mRootView = this.e;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            LJJIIZI(8, mRootView);
        } else {
            View mRootView2 = this.e;
            Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
            LJJIIZI(0, mRootView2);
        }
    }

    @Override // X.AbstractC2202808dL
    public final void LJIIZILJ() {
        if (!CommonAdDataBaseUtils.LJJJI(this.a)) {
            View mRootView = this.e;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            LJJIIZI(4, mRootView);
            return;
        }
        if (LJJIFFI(false)) {
            View mRootView2 = this.e;
            Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
            LJJIIZI(8, mRootView2);
        } else {
            View mRootView3 = this.e;
            Intrinsics.checkNotNullExpressionValue(mRootView3, "mRootView");
            LJJIIZI(0, mRootView3);
        }
        this.l.addOnLayoutChangeListener(this.R);
    }

    @Override // X.AbstractC2202808dL
    public final boolean LJIJJ() {
        AwemeSplashInfo awemeSplashInfoLJIILLIIL;
        Aweme aweme = this.a;
        AwemeSplashInfo awemeSplashInfoLJIILLIIL2 = CommonAdDataBaseUtils.LJIILLIIL(aweme);
        if (awemeSplashInfoLJIILLIIL2 != null && CommonAdDataBaseUtils.LJJLJ(aweme) && awemeSplashInfoLJIILLIIL2.getTopLiveStyleType() == 1 && (awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(this.a)) != null && awemeSplashInfoLJIILLIIL.topViewLiveInfo != null) {
            return true;
        }
        return false;
    }

    public final void LJJII() {
        Aweme aweme = this.a;
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme);
        if (awemeSplashInfoLJIILLIIL != null && CommonAdDataBaseUtils.LJJLJ(aweme) && awemeSplashInfoLJIILLIIL.getTopLiveStyleType() == 1) {
            FeedRawAdLogServiceImpl.LJLLI().LJJLI(this.d, this.a, "othershow", "live_component", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x019c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL() {
        /*
            Method dump skipped, instructions count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1674600tZP.LJIL():void");
    }

    public final void LJJ() {
        AwemeSplashInfo awemeSplashInfoLJIILLIIL;
        long jLongValue;
        DmtTextView dmtTextView;
        Long followerCount;
        Long liveWatchCount;
        AwemeSplashInfo awemeSplashInfoLJIILLIIL2;
        TopViewLiveInfo topViewLiveInfo;
        long jLongValue2;
        Long giftCount;
        TopLiveRoomRank topLiveRoomRank;
        Long rank;
        AwemeSplashInfo awemeSplashInfoLJIILLIIL3;
        TopLiveRoomRank topLiveRoomRank2;
        Long rank2;
        int i;
        TopLiveRoomRank topLiveRoomRank3;
        Aweme aweme = this.a;
        String name = null;
        if (aweme != null && (awemeSplashInfoLJIILLIIL3 = CommonAdDataBaseUtils.LJIILLIIL(aweme)) != null) {
            TopViewLiveInfo topViewLiveInfo2 = awemeSplashInfoLJIILLIIL3.topViewLiveInfo;
            if (topViewLiveInfo2 == null || (topLiveRoomRank2 = topViewLiveInfo2.getTopLiveRoomRank()) == null || (rank2 = topLiveRoomRank2.getRank()) == null || rank2.longValue() > 10) {
                this.L = false;
            } else {
                this.L = true;
                ImageView imageView = this.s;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                DmtTextView dmtTextView2 = this.H;
                if (dmtTextView2 != null) {
                    dmtTextView2.setVisibility(8);
                }
                TopViewLiveInfo topViewLiveInfo3 = awemeSplashInfoLJIILLIIL3.topViewLiveInfo;
                if (topViewLiveInfo3 != null && (topLiveRoomRank3 = topViewLiveInfo3.getTopLiveRoomRank()) != null) {
                    name = topLiveRoomRank3.getName();
                }
                DmtTextView dmtTextView3 = this.y;
                if (dmtTextView3 != null) {
                    dmtTextView3.setText(name);
                }
                DmtTextView dmtTextView4 = this.y;
                if (dmtTextView4 != null) {
                    dmtTextView4.setVisibility(0);
                }
                if (rank2.longValue() >= 10) {
                    i = 4;
                } else {
                    i = 3;
                }
                SpannableString spannableString = new SpannableString(this.d.getString(R.string.__res_0x7f111bdb, rank2));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#A0E0F7")), 2, i, 33);
                DmtTextView dmtTextView5 = this.x;
                if (dmtTextView5 != null) {
                    dmtTextView5.setText(spannableString);
                }
                DmtTextView dmtTextView6 = this.x;
                if (dmtTextView6 != null) {
                    dmtTextView6.setVisibility(0);
                }
                DmtTextView dmtTextView7 = this.z;
                if (dmtTextView7 != null) {
                    dmtTextView7.setText(this.d.getString(R.string.__res_0x7f111bda));
                }
                int iDip2Px = (int) UIUtils.dip2Px(this.d, 8.0f);
                int iDip2Px2 = (int) UIUtils.dip2Px(this.d, 8.0f);
                LinearLayout linearLayout = this.o;
                if (linearLayout != null) {
                    linearLayout.setPadding(iDip2Px, 0, iDip2Px2, 0);
                }
            }
        }
        Aweme aweme2 = this.a;
        long jLongValue3 = 0;
        if (aweme2 != null && (awemeSplashInfoLJIILLIIL2 = CommonAdDataBaseUtils.LJIILLIIL(aweme2)) != null && ((topViewLiveInfo = awemeSplashInfoLJIILLIIL2.topViewLiveInfo) == null || (topLiveRoomRank = topViewLiveInfo.getTopLiveRoomRank()) == null || (((rank = topLiveRoomRank.getRank()) != null && rank.longValue() > 10) || topLiveRoomRank == null || rank == null))) {
            this.L = false;
            DmtTextView dmtTextView8 = this.x;
            if (dmtTextView8 != null) {
                dmtTextView8.setVisibility(8);
            }
            DmtTextView dmtTextView9 = this.y;
            if (dmtTextView9 != null) {
                dmtTextView9.setVisibility(8);
            }
            ImageView imageView2 = this.s;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            DmtTextView dmtTextView10 = this.z;
            if (dmtTextView10 != null) {
                dmtTextView10.setText(this.d.getString(R.string.__res_0x7f118d02));
            }
            DmtTextView dmtTextView11 = this.H;
            if (dmtTextView11 != null) {
                dmtTextView11.setVisibility(0);
            }
            TopViewLiveInfo topViewLiveInfo4 = awemeSplashInfoLJIILLIIL2.topViewLiveInfo;
            if (topViewLiveInfo4 != null && (giftCount = topViewLiveInfo4.getGiftCount()) != null) {
                jLongValue2 = giftCount.longValue();
            } else {
                jLongValue2 = 0;
            }
            DmtTextView dmtTextView12 = this.H;
            if (dmtTextView12 != null) {
                dmtTextView12.setText(C06AR.LIZ(jLongValue2));
            }
            int iDip2Px3 = (int) UIUtils.dip2Px(this.d, 8.0f);
            int iDip2Px4 = (int) UIUtils.dip2Px(this.d, 44.0f);
            LinearLayout linearLayout2 = this.o;
            if (linearLayout2 != null) {
                linearLayout2.setPadding(iDip2Px3, 0, iDip2Px4, 0);
            }
        }
        Aweme aweme3 = this.a;
        if (aweme3 != null && (awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme3)) != null) {
            TopViewLiveInfo topViewLiveInfo5 = awemeSplashInfoLJIILLIIL.topViewLiveInfo;
            if (topViewLiveInfo5 != null && (liveWatchCount = topViewLiveInfo5.getLiveWatchCount()) != null) {
                jLongValue = liveWatchCount.longValue();
            } else {
                jLongValue = 0;
            }
            TopViewLiveInfo topViewLiveInfo6 = awemeSplashInfoLJIILLIIL.topViewLiveInfo;
            if (topViewLiveInfo6 != null && (followerCount = topViewLiveInfo6.getFollowerCount()) != null) {
                jLongValue3 = followerCount.longValue();
            }
            LinearLayout linearLayout3 = this.p;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(4);
            }
            LinearLayout linearLayout4 = this.p;
            if (linearLayout4 != null) {
                linearLayout4.setAlpha(0.0f);
            }
            float fDip2Px = UIUtils.dip2Px(this.d, 6.0f);
            LinearLayout linearLayout5 = this.p;
            if (linearLayout5 != null) {
                linearLayout5.setTranslationX(fDip2Px);
            }
            if (this.f3622J) {
                DmtTextView dmtTextView13 = this.G;
                if (dmtTextView13 != null) {
                    dmtTextView13.setText(C06AR.LIZ(jLongValue));
                }
                DmtTextView dmtTextView14 = this.E;
                if (dmtTextView14 != null) {
                    dmtTextView14.setText(this.d.getString(R.string.__res_0x7f111c8b));
                }
                if (!this.L && (dmtTextView = this.E) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.d.getString(R.string.__res_0x7f111c8b));
                    sb.append(' ');
                    sb.append(this.d.getString(R.string.__res_0x7f111bda));
                    dmtTextView.setText(StringBuilderCache.release(sb));
                }
                this.K = true;
            } else {
                DmtTextView dmtTextView15 = this.G;
                if (dmtTextView15 != null) {
                    dmtTextView15.setText(C06AR.LIZ(jLongValue3));
                }
                DmtTextView dmtTextView16 = this.F;
                if (dmtTextView16 != null) {
                    dmtTextView16.setText(this.d.getString(R.string.__res_0x7f111b98));
                }
                this.K = false;
            }
            LinearLayout linearLayout6 = this.p;
            if (linearLayout6 != null) {
                linearLayout6.setVisibility(0);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.p, "alpha", 0.0f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.p, "translationX", fDip2Px, 0.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                animatorSet.setDuration(300L);
                animatorSet.setInterpolator(new InterpolatorC699100RNp(0.0f, 0.4f, 0.2f, 1.0f));
                animatorSet.start();
            }
            this.f3622J = !this.f3622J;
        }
    }

    @Override // X.AbstractC2202808dL, X.AbstractC550510Lbi
    public final void LJFF(VideoItemParams videoItemParams) {
        super.LJFF(videoItemParams);
    }

    @Override // X.AbstractC2202808dL, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((C09BC) obj);
    }

    @Override // X.AbstractC2202808dL, X.AbstractC550510Lbi
    public final void LJIIIIZZ(C1318760kJT c1318760kJT) {
        super.LJIIIIZZ(c1318760kJT);
        this.c.al1("lynx_button_layout_change", this, false);
        this.c.al1("top_live_data_refresh", this, false);
        this.c.al1("ON_AD_COMMON_MASK_HIDE", this, false);
        this.c.al1("ON_AD_COMMON_MASK_HIDE", this, false);
    }

    public final void LJJIIJ(boolean z) {
        if (z) {
            QmiHandler.removeCallbacks2(this.S, this.T);
        }
        if (CommonAdDataBaseUtils.LJJLJ(this.a)) {
            this.S.postDelayed(this.T, 0L);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJI(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1674600tZP.class.getName());
            LJJI(this, view);
        }
    }

    public final void LJJIII(String str) throws JSONException {
        HashMap map = new HashMap();
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("fail_reason", str);
        map.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        FeedRawAdLogServiceImpl.LJLLI().LJJLI(this.d, this.a, "othershow_fail", "live_component", map);
    }

    public final void LJJIIJZLJL(boolean z) {
        if (!CommonAdDataBaseUtils.LJJJI(this.a)) {
            View mRootView = this.e;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            LJJIIZI(8, mRootView);
        } else {
            if (LJJIFFI(this.M)) {
                this.N = true;
                this.M = false;
                return;
            }
            if (this.N) {
                LJJII();
            }
            this.N = false;
            this.M = true;
            if (z) {
                View mRootView2 = this.e;
                Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
                LJJIIZI(0, mRootView2);
            }
            LJJ();
        }
    }

    @Override // X.AbstractC2202808dL
    public final void LJIJI(C21337418Vl c21337418Vl) {
        if (c21337418Vl != null && c21337418Vl.LIZ) {
            LJJIIJ(false);
            AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(this.a);
            if (awemeSplashInfoLJIILLIIL != null) {
                awemeSplashInfoLJIILLIIL.setEnd(false);
            }
        }
        TimonTransmit.android_view_View_post(this.l, new RunnableC1674610tZQ(this));
        View view = this.P;
        if (view != null) {
            view.setVisibility(8);
        }
        C1975807hp.LIZ(c21337418Vl, this.P);
        if (c21337418Vl != null && !c21337418Vl.LIZ && this.f3623O) {
            AwemeSplashInfo awemeSplashInfoLJIILLIIL2 = CommonAdDataBaseUtils.LJIILLIIL(this.a);
            if (awemeSplashInfoLJIILLIIL2 != null) {
                awemeSplashInfoLJIILLIIL2.setEnd(true);
            }
            if (!LJJIFFI(false)) {
                LJJII();
            }
            this.f3623O = false;
            LinearLayout linearLayout = this.q;
            if (linearLayout != null) {
                TimonTransmit.android_view_View_postDelayed(linearLayout, this.Q, 0L);
            }
            LJJIIJZLJL(false);
        }
    }

    public final boolean LJJIFFI(boolean z) throws JSONException {
        long jLongValue;
        Long viewerCount;
        Long giftCount;
        Aweme aweme = this.a;
        if (aweme == null) {
            return false;
        }
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme);
        if (awemeSplashInfoLJIILLIIL == null) {
            return true;
        }
        if (awemeSplashInfoLJIILLIIL.topViewLiveInfo != null && awemeSplashInfoLJIILLIIL.getShowLiveInfo() == 1) {
            TopViewLiveInfo topViewLiveInfo = awemeSplashInfoLJIILLIIL.topViewLiveInfo;
            long jLongValue2 = 0;
            if (topViewLiveInfo != null && (giftCount = topViewLiveInfo.getGiftCount()) != null) {
                jLongValue = giftCount.longValue();
            } else {
                jLongValue = 0;
            }
            TopViewLiveInfo topViewLiveInfo2 = awemeSplashInfoLJIILLIIL.topViewLiveInfo;
            if (topViewLiveInfo2 != null && (viewerCount = topViewLiveInfo2.getViewerCount()) != null) {
                jLongValue2 = viewerCount.longValue();
            }
            if (jLongValue >= 100 && jLongValue2 >= 100) {
                if (CommonAdDataBaseUtils.LJJZ(this.a)) {
                    return false;
                }
                View mRootView = this.e;
                Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
                LJJIIZI(8, mRootView);
                if (z) {
                    LJJIII("3");
                }
                return true;
            }
            View mRootView2 = this.e;
            Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
            LJJIIZI(8, mRootView2);
            if (z) {
                LJJIII("2");
            }
            return true;
        }
        View mRootView3 = this.e;
        Intrinsics.checkNotNullExpressionValue(mRootView3, "mRootView");
        LJJIIZI(8, mRootView3);
        if (z) {
            LJJIII(ProfileManager.VERSION);
        }
        return true;
    }

    @Override // X.AbstractC2202808dL
    /* renamed from: LJIILIIL */
    public final void onChanged(C09BC c09bc) {
        super.onChanged(c09bc);
        if (c09bc == null) {
            return;
        }
        String str = c09bc.LIZ;
        boolean zIsEnd = false;
        switch (str.hashCode()) {
            case -1066576049:
                if (!str.equals("top_live_data_refresh")) {
                    return;
                }
                Object obj = c09bc.LIZIZ;
                if (obj == null) {
                    obj = null;
                }
                VideoItemParams videoItemParams = (VideoItemParams) obj;
                if (this.i) {
                    AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(this.a);
                    if (awemeSplashInfoLJIILLIIL != null) {
                        zIsEnd = awemeSplashInfoLJIILLIIL.isEnd();
                    }
                    LJJIIJZLJL(zIsEnd);
                    return;
                }
                super.LJFF(videoItemParams);
                return;
            case -895459340:
                if (!str.equals("ad_on_fragment_pager_resume")) {
                    return;
                }
                break;
            case -23234504:
                if (!str.equals("ad_on_fragment_resume")) {
                    return;
                }
                break;
            case -21561536:
                if (!str.equals("lynx_button_layout_change")) {
                    return;
                }
                TimonTransmit.android_view_View_post(this.l, new RunnableC1674610tZQ(this));
                return;
            case 350216171:
                if (!str.equals("on_page_selected")) {
                    return;
                }
                if (CommonAdDataBaseUtils.LJJJI(this.a) && !LJJIFFI(true)) {
                    LJJII();
                }
                if (CommonAdDataBaseUtils.LJJLIIJ(this.a)) {
                    TimonTransmit.android_view_View_post(this.l, new RunnableC1674610tZQ(this));
                }
                LJJIIJ(true);
                return;
            case 662448029:
                if (!str.equals("ON_AD_COMMON_MASK_HIDE") || LJJIFFI(false)) {
                    return;
                }
                View mRootView = this.e;
                Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
                LJJIIZI(0, mRootView);
                return;
            case 662775128:
                if (!str.equals("ON_AD_COMMON_MASK_SHOW")) {
                    return;
                }
                View mRootView2 = this.e;
                Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
                LJJIIZI(8, mRootView2);
                return;
            case 1628582276:
                if (!str.equals("on_page_unselected")) {
                    return;
                }
                QmiHandler.removeCallbacks2(this.S, this.T);
                return;
            default:
                return;
        }
        LJJIIJ(true);
    }

    /* JADX WARN: Type inference failed for: r0v65, types: [X.0tZR] */
    @Override // X.AbstractC2202808dL
    public final void LJIILJJIL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.P = view;
        this.n = view;
        this.o = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._016_res_0x7f0aafe6);
        this.q = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._012_res_0x7f0aafe2);
        this.r = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._013_res_0x7f0aafe3);
        this.p = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._018_res_0x7f0aafe8);
        this.s = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._011_res_0x7f0aafe1);
        this.f3625t = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j0g);
        this.u = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j0k);
        this.v = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jy__res_0x7f0a43c5);
        this.w = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jza);
        this.y = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vd3);
        this.x = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vd6);
        this.z = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vd2);
        this.A = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ea6);
        this.B = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ea7);
        this.C = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r___res_0x7f0a787f);
        this.D = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r___res_0x7f0a7880);
        this.E = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._49f_res_0x7f0aca42);
        this.F = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._49f_res_0x7f0aca42);
        this.G = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._019_res_0x7f0aafe9);
        this.H = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._014_res_0x7f0aafe4);
        LinearLayout linearLayout = this.o;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, this);
        }
        LinearLayout linearLayout2 = this.p;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, this);
        }
        LinearLayout linearLayout3 = this.q;
        if (linearLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, this);
        }
        LinearLayout linearLayout4 = this.r;
        if (linearLayout4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout4, this);
        }
        View mRootView = this.e;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        LJJIIZI(8, mRootView);
        this.Q = new Runnable() { // from class: X.0tZR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIL();
                ViewOnClickListenerC1674600tZP viewOnClickListenerC1674600tZP = this.a;
                LinearLayout linearLayout5 = viewOnClickListenerC1674600tZP.q;
                if (linearLayout5 != null) {
                    TimonTransmit.android_view_View_postDelayed(linearLayout5, viewOnClickListenerC1674600tZP.Q, 2000L);
                }
            }
        };
        if (!LJJIFFI(false)) {
            LJIL();
            LJJ();
        }
    }

    public final void LJJIIZI(int i, View view) {
        if (i != 0 && i != 4) {
            view.setVisibility(i);
        } else {
            if (!this.i) {
                return;
            }
            view.setVisibility(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJI(X.ViewOnClickListenerC1674600tZP r8, android.view.View r9) throws org.json.JSONException {
        /*
            r8.getClass()
            r5 = 0
            if (r9 == 0) goto L85
            int r0 = r9.getId()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L85
            int r1 = r2.intValue()
            r0 = 2131406822(0x7f0aafe6, float:1.8434678E38)
            if (r1 != r0) goto L5d
            boolean r0 = r8.L
            if (r0 == 0) goto L5a
            java.lang.String r1 = "rank"
        L1f:
            com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService r2 = com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService.LIZ()
            android.content.Context r3 = r8.d
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r8.a
            r6 = 41
            X.0tZU r7 = new X.InterfaceC1564960qiZ() { // from class: X.0tZU
                static {
                    /*
                        X.0tZU r0 = new X.0tZU
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0tZU) X.0tZU.LIZ X.0tZU
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1674650tZU.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1674650tZU.<init>():void");
                }

                @Override // X.InterfaceC1564960qiZ
                public final void LIZ(int r1) {
                    /*
                        r0 = this;
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1674650tZU.LIZ(int):void");
                }

                @Override // X.InterfaceC1564960qiZ
                public final /* synthetic */ void LIZIZ() {
                    /*
                        r0 = this;
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1674650tZU.LIZIZ():void");
                }
            }
            r2.LIZLLL(r3, r4, r5, r6, r7)
            int r0 = r1.length()
            if (r0 <= 0) goto L88
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r0 = "element"
            r2.putOpt(r0, r1)
            java.lang.String r1 = "ad_extra_data"
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)
            r4.put(r1, r0)
            com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService r3 = com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl.LJLLI()
            android.content.Context r2 = r8.d
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r8.a
            java.lang.String r0 = "live_component"
            r3.LJJLIIIJLJLI(r2, r1, r0, r4)
            goto L88
        L5a:
            java.lang.String r1 = "gift"
            goto L1f
        L5d:
            int r1 = r2.intValue()
            r0 = 2131406824(0x7f0aafe8, float:1.8434682E38)
            if (r1 != r0) goto L70
            boolean r0 = r8.K
            if (r0 == 0) goto L6d
            java.lang.String r1 = "live_watch"
            goto L1f
        L6d:
            java.lang.String r1 = "follow"
            goto L1f
        L70:
            int r1 = r2.intValue()
            r0 = 2131406818(0x7f0aafe2, float:1.843467E38)
            if (r1 == r0) goto L82
            int r1 = r2.intValue()
            r0 = 2131406819(0x7f0aafe3, float:1.8434672E38)
            if (r1 != r0) goto L85
        L82:
            java.lang.String r1 = "comment"
            goto L1f
        L85:
            java.lang.String r1 = ""
            goto L1f
        L88:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Ld4
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Ld4
            if (r0 == 0) goto Le0
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Ld4
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Ld4
            if (r0 == 0) goto Le0
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Ld4
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ld4
            r2.<init>()     // Catch: java.lang.Exception -> Ld4
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Ld4
            r2.append(r0)     // Catch: java.lang.Exception -> Ld4
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Ld4
            java.lang.String r0 = r8.toString()     // Catch: java.lang.Exception -> Ld4
            r2.append(r0)     // Catch: java.lang.Exception -> Ld4
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Ld4
            if (r9 == 0) goto Lc1
            java.lang.Class r0 = r9.getClass()     // Catch: java.lang.Exception -> Ld4
            java.lang.String r5 = r0.getSimpleName()     // Catch: java.lang.Exception -> Ld4
        Lc1:
            r2.append(r5)     // Catch: java.lang.Exception -> Ld4
            r2.append(r1)     // Catch: java.lang.Exception -> Ld4
            r2.append(r3)     // Catch: java.lang.Exception -> Ld4
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Ld4
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Ld4
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Ld4
            return
        Ld4:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com1.vie3.TopViewLiveAdTrayViewNewStyle"
            java.lang.String r2 = "com_ss_android_ugc_aweme_commercialize_views_TopViewLiveAdTrayViewNewStyle_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Le0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1674600tZP.LJJI(X.0tZP, android.view.View):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0tZS] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.07hV] */
    public ViewOnClickListenerC1674600tZP(View view, View view2, View introView, View lynxTopLabelFrame) {
        super(view);
        Intrinsics.checkNotNullParameter(introView, "introView");
        Intrinsics.checkNotNullParameter(lynxTopLabelFrame, "lynxTopLabelFrame");
        this.k = view2;
        this.l = introView;
        this.f3624m = lynxTopLabelFrame;
        this.f3622J = true;
        this.K = true;
        this.L = true;
        this.M = true;
        this.f3623O = true;
        this.R = new View.OnLayoutChangeListener() { // from class: X.0tZS
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view3, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                ViewOnClickListenerC1674600tZP viewOnClickListenerC1674600tZP = this.a;
                TimonTransmit.android_view_View_post(viewOnClickListenerC1674600tZP.l, new RunnableC1674610tZQ(viewOnClickListenerC1674600tZP));
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TopViewLiveAdTrayViewNewStyle_<init>_mainHandler");
        this.S = transmitHandler;
        this.T = new Runnable() { // from class: X.07hV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                User author;
                AwemeSplashInfo awemeSplashInfoLJIILLIIL;
                if (CommonAdDataBaseUtils.LJJLJ(this.a.a)) {
                    final ViewOnClickListenerC1674600tZP viewOnClickListenerC1674600tZP = this.a;
                    Aweme aweme = viewOnClickListenerC1674600tZP.a;
                    if (aweme != null && (author = aweme.getAuthor()) != null) {
                        String secUid = author.getSecUid();
                        if (!TextUtils.isEmpty(secUid) && CommonAdDataBaseUtils.LJJLJ(aweme) && (awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme)) != null && awemeSplashInfoLJIILLIIL.getShowLiveInfo() == 1) {
                            FeedTopViewLiveApi.LIZ.getClass();
                            FeedTopViewLiveApi feedTopViewLiveApiLIZ = C2318308vy.LIZ();
                            if (secUid == null) {
                                secUid = "";
                            }
                            Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.commercialize.views.TopViewLiveAdTrayViewNewStyle$updateTopViewLiveInfo$1
                                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                                public final int triggerType() {
                                    return 0;
                                }
                            }).second;
                            Intrinsics.checkNotNullExpressionValue(second, "second");
                            feedTopViewLiveApiLIZ.getTopViewLiveInfo(secUid, (String) second).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<TopViewLiveInfo>() { // from class: X.08Cq
                                @Override // io.reactivex.Observer
                                public final void onComplete() {
                                }

                                @Override // io.reactivex.Observer
                                public final void onError(Throwable e) {
                                    Intrinsics.checkNotNullParameter(e, "e");
                                }

                                @Override // io.reactivex.Observer
                                public final void onSubscribe(Disposable d) {
                                    Intrinsics.checkNotNullParameter(d, "d");
                                }

                                @Override // io.reactivex.Observer
                                public final void onNext(TopViewLiveInfo topViewLiveInfo) {
                                    TopViewLiveInfo topViewLiveInfo2 = topViewLiveInfo;
                                    Intrinsics.checkNotNullParameter(topViewLiveInfo2, "topViewLiveInfo");
                                    AwemeSplashInfo awemeSplashInfoLJIILLIIL2 = CommonAdDataBaseUtils.LJIILLIIL(viewOnClickListenerC1674600tZP.a);
                                    if (awemeSplashInfoLJIILLIIL2 != null) {
                                        awemeSplashInfoLJIILLIIL2.topViewLiveInfo = topViewLiveInfo2;
                                        VideoItemParams videoItemParams = new VideoItemParams();
                                        videoItemParams.LJJLIIIJJI(viewOnClickListenerC1674600tZP.a);
                                        viewOnClickListenerC1674600tZP.c.bl1(videoItemParams, "top_live_data_refresh");
                                    }
                                }
                            });
                        }
                    }
                    this.a.S.postDelayed(this, 4000L);
                }
            }
        };
    }

    public final void LJJIIZ(LinearLayout linearLayout, float f, float f2, final boolean z, final boolean z2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, "translationY", f, f2);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat.setInterpolator(new InterpolatorC699100RNp(0.46f, 0.0f, 0.18f, 1.0f));
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.07iO
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                DmtTextView dmtTextView;
                DmtTextView dmtTextView2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z2 && (dmtTextView2 = this.D) != null) {
                    dmtTextView2.setText("");
                }
                if (z && (dmtTextView = this.C) != null) {
                    dmtTextView.setText("");
                }
            }
        });
    }

    public final void LJIJJLI(boolean z, SpannableString spannableString, String str, boolean z2, UrlModel urlModel) {
        if (z) {
            DmtTextView dmtTextView = this.D;
            if (dmtTextView != null) {
                dmtTextView.setText(spannableString);
            }
            DmtTextView dmtTextView2 = this.B;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(str);
            }
            if (z2) {
                SmartImageView smartImageView = this.u;
                if (smartImageView != null) {
                    smartImageView.setVisibility(0);
                }
                DmtTextView dmtTextView3 = this.w;
                if (dmtTextView3 != null) {
                    dmtTextView3.setVisibility(0);
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                lightenImageRequestBuilderLoad.with(this.d);
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.into(this.u);
                lightenImageRequestBuilderLoad.display();
                return;
            }
            SmartImageView smartImageView2 = this.u;
            if (smartImageView2 != null) {
                smartImageView2.setVisibility(8);
            }
            DmtTextView dmtTextView4 = this.w;
            if (dmtTextView4 == null) {
                return;
            }
            dmtTextView4.setVisibility(8);
            return;
        }
        DmtTextView dmtTextView5 = this.C;
        if (dmtTextView5 != null) {
            dmtTextView5.setText(spannableString);
        }
        DmtTextView dmtTextView6 = this.A;
        if (dmtTextView6 != null) {
            dmtTextView6.setText(str);
        }
        if (z2) {
            SmartImageView smartImageView3 = this.f3625t;
            if (smartImageView3 != null) {
                smartImageView3.setVisibility(0);
            }
            DmtTextView dmtTextView7 = this.v;
            if (dmtTextView7 != null) {
                dmtTextView7.setVisibility(0);
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(urlModel));
            lightenImageRequestBuilderLoad2.with(this.d);
            lightenImageRequestBuilderLoad2.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad2.into(this.f3625t);
            lightenImageRequestBuilderLoad2.display();
            return;
        }
        SmartImageView smartImageView4 = this.f3625t;
        if (smartImageView4 != null) {
            smartImageView4.setVisibility(8);
        }
        DmtTextView dmtTextView8 = this.v;
        if (dmtTextView8 == null) {
            return;
        }
        dmtTextView8.setVisibility(8);
    }
}
