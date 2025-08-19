package X;

import Y.ACListenerS65S0100000_28;
import Y.ACListenerS82S0100000_46;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Trace;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ReplacementSpan;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.adapter.OriginMusicViewHolder_ViewBinding;
import com.ss.android.ugc.aweme.music.model.MusicChartRankInfo;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.profile.model.BlueVBrandInfo;
import com.ss.android.ugc.aweme.profile.model.RankingInfo;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1Aw6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2199591Aw6 extends RecyclerView.ViewHolder {
    public static int y = -1;
    public TextView a;
    public TextView b;
    public RemoteImageView c;
    public ConstraintLayout d;
    public ImageView e;
    public ViewGroup f;
    public TextView g;
    public LinearLayout h;
    public CheckableImageView i;
    public ProgressBar j;
    public LinearLayout k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f4595m;
    public ViewGroup n;
    public TextView o;
    public LottieAnimationView p;
    public final Context q;
    public MusicModel r;
    public MDMediaStruct s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC1350070l7y f4596t;
    public boolean u;
    public Integer v;
    public ViewTreeObserverOnPreDrawListenerC2199601Aw7 w;
    public Boolean x;

    public final void o2() {
        int i;
        Context context;
        int i2;
        CheckableImageView checkableImageView = this.i;
        if (this.u) {
            i = R.drawable.__res_0x7f084fc6;
        } else {
            i = R.drawable.__res_0x7f08509f;
        }
        checkableImageView.setImageResource(i);
        CheckableImageView checkableImageView2 = this.i;
        if (this.u) {
            context = this.q;
            i2 = R.string.__res_0x7f116d50;
        } else {
            context = this.q;
            i2 = R.string.__res_0x7f116dba;
        }
        checkableImageView2.setContentDescription(context.getString(i2));
    }

    public final MusicChartRankInfo k2() {
        MusicChartRankInfo musicChartRankInfo;
        MusicModel musicModel = this.r;
        if (musicModel == null || musicModel.getMusic() == null || this.r.getMusic().getMusicChartRanks() == null || this.r.getMusic().getMusicChartRanks().isEmpty() || (musicChartRankInfo = this.r.getMusic().getMusicChartRanks().get(0)) == null || !musicChartRankInfo.checkInfo()) {
            return null;
        }
        return musicChartRankInfo;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
    
        if (r3 >= com.ss.ugc.aweme.large_font_mode_api.enums.FontMode.LargeFont130.getFontScale()) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean l2() {
        /*
            r4 = this;
            java.lang.Boolean r0 = r4.x
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil r0 = com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil.LIZ
            r0.getClass()
            float r3 = com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil.LJIILJJIL()
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            r2 = 1
            if (r0 != 0) goto L1e
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r4.x = r0
            return r2
        L1e:
            android.widget.TextView r0 = r4.a
            android.content.Context r1 = r0.getContext()
            int r0 = com.ss.android.ugc.aweme.base.utils.ScreenUtils.getScreenWidth(r1)
            float r0 = (float) r0
            int r1 = com.bytedance.dux.tools.DuxUnitExtensionKt.LIZLLL(r1, r0)
            r0 = 360(0x168, float:5.04E-43)
            if (r1 >= r0) goto L4b
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r0 = com.ss.ugc.aweme.large_font_mode_api.enums.FontMode.LargeFont115
            float r0 = r0.getFontScale()
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L45
        L3b:
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r0 = com.ss.ugc.aweme.large_font_mode_api.enums.FontMode.LargeFont130
            float r0 = r0.getFontScale()
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 < 0) goto L50
        L45:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r4.x = r0
            r0 = 0
            return r0
        L4b:
            r0 = 390(0x186, float:5.47E-43)
            if (r1 >= r0) goto L50
            goto L3b
        L50:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r4.x = r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2199591Aw6.l2():boolean");
    }

    public String j2(long j, MusicModel musicModel) {
        return MusicServiceV2Impl.LIZJ().LJJI(j);
    }

    public final void m2(boolean z, boolean z2) {
        int i;
        Context context;
        int i2;
        this.j.setVisibility(8);
        this.f4596t.Ta();
        this.p.setVisibility(8);
        this.e.setVisibility(0);
        ImageView imageView = this.e;
        if (z) {
            i = R.drawable.__res_0x7f085069;
        } else {
            i = R.drawable.__res_0x7f08506a;
        }
        imageView.setImageResource(i);
        RemoteImageView remoteImageView = this.c;
        if (z) {
            context = this.q;
            i2 = R.string.__res_0x7f116ff5;
        } else {
            context = this.q;
            i2 = R.string.__res_0x7f116ffe;
        }
        remoteImageView.setContentDescription(context.getString(i2));
    }

    public C2199591Aw6(View view, InterfaceC1350070l7y interfaceC1350070l7y) {
        super(view);
        this.v = -1;
        this.x = null;
        this.q = view.getContext();
        this.f4596t = interfaceC1350070l7y;
        new OriginMusicViewHolder_ViewBinding(this, this.itemView);
        if (y <= 0) {
            this.g.measure(View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.g.getLayoutParams();
            y = this.g.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new ACListenerS82S0100000_46(this, 48));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, new ACListenerS65S0100000_28(this, 91));
        this.i.setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.1AwA
            @Override // X.InterfaceC1334110kiE
            public final void onAnimationEnd() {
            }

            @Override // X.InterfaceC1334110kiE
            public final void onStateChange(int i) {
                if (i == 1) {
                    this.LIZ.o2();
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, new ACListenerS65S0100000_28(this, 92));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, new ACListenerS65S0100000_28(this, 93));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.n, new ACListenerS65S0100000_28(this, 94));
        interfaceC1350070l7y.Ta();
        ProfileLargeFontModeUtil profileLargeFontModeUtil = ProfileLargeFontModeUtil.LIZ;
        profileLargeFontModeUtil.getClass();
        float fLJIILJJIL = ProfileLargeFontModeUtil.LJIILJJIL();
        RemoteImageView remoteImageView = this.c;
        if (remoteImageView != null) {
            ProfileLargeFontModeUtil.LJJ(fLJIILJJIL, remoteImageView);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            ProfileLargeFontModeUtil.LJJ(fLJIILJJIL, imageView);
            profileLargeFontModeUtil.LJII(this.e);
        }
        ProgressBar progressBar = this.j;
        if (progressBar != null) {
            ProfileLargeFontModeUtil.LJJ(fLJIILJJIL, progressBar);
            profileLargeFontModeUtil.LJII(this.j);
        }
        LottieAnimationView lottieAnimationView = this.p;
        if (lottieAnimationView != null) {
            ProfileLargeFontModeUtil.LJJ(fLJIILJJIL, lottieAnimationView);
            profileLargeFontModeUtil.LJII(this.p);
        }
        CheckableImageView checkableImageView = this.i;
        if (checkableImageView != null) {
            ProfileLargeFontModeUtil.LJJ(fLJIILJJIL, checkableImageView);
        }
        ImageView imageView2 = this.l;
        if (imageView2 != null) {
            ProfileLargeFontModeUtil.LJJ(fLJIILJJIL, imageView2);
        }
        if (this.f != null) {
            final C564240Lxr c564240Lxr = new C564240Lxr(this.f, new Rect());
            this.f.setTouchDelegate(c564240Lxr);
            TimonTransmit.android_view_View_post(this.f, new Runnable() { // from class: X.1Aw8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.b.i != null) {
                        int iLIZJ = C817760Vvn.LIZJ(R.dimen.__res_0x7f070977);
                        ProfileLargeFontModeUtil profileLargeFontModeUtil2 = ProfileLargeFontModeUtil.LIZ;
                        CheckableImageView checkableImageView2 = this.b.i;
                        profileLargeFontModeUtil2.getClass();
                        TouchDelegate delegate = ProfileLargeFontModeUtil.LJIIJ(iLIZJ, iLIZJ, checkableImageView2);
                        C564240Lxr c564240Lxr2 = c564240Lxr;
                        c564240Lxr2.getClass();
                        Intrinsics.checkNotNullParameter(delegate, "delegate");
                        ((ArrayList) c564240Lxr2.LIZ).add(delegate);
                    }
                    if (this.b.l != null) {
                        int iLIZJ2 = C817760Vvn.LIZJ(R.dimen.__res_0x7f070978);
                        ProfileLargeFontModeUtil profileLargeFontModeUtil3 = ProfileLargeFontModeUtil.LIZ;
                        ImageView imageView3 = this.b.l;
                        profileLargeFontModeUtil3.getClass();
                        TouchDelegate delegate2 = ProfileLargeFontModeUtil.LJIIJ(iLIZJ2, iLIZJ2, imageView3);
                        C564240Lxr c564240Lxr3 = c564240Lxr;
                        c564240Lxr3.getClass();
                        Intrinsics.checkNotNullParameter(delegate2, "delegate");
                        ((ArrayList) c564240Lxr3.LIZ).add(delegate2);
                    }
                }
            });
        }
    }

    public final void i2(String str, boolean z) throws Resources.NotFoundException {
        String name;
        if (!TextUtils.isEmpty(this.r.getName())) {
            name = this.r.getName();
        } else {
            name = "";
        }
        this.a.setText(name);
        this.a.setContentDescription(name);
        MDMediaStruct mDMediaStruct = this.s;
        if (mDMediaStruct != null && mDMediaStruct.getFoldMusicInfo() != null && !this.s.getFoldMusicInfo().isMainData()) {
            this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.q.getResources(), R.color.TextSecondary));
        } else {
            this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.q.getResources(), R.color.TextPrimary));
        }
        int i = 0;
        if (this.r.getMusic().isOriginMusic()) {
            this.f4596t.Ta();
            Drawable drawable = this.itemView.getContext().getResources().getDrawable(R.drawable.__res_0x7f08495f);
            float fDp2px = DuxUnitExtensionKt.dp2px(16);
            ProfileLargeFontModeUtil.LIZ.getClass();
            int iLJIILJJIL = (int) (fDp2px * ProfileLargeFontModeUtil.LJIILJJIL());
            drawable.setBounds(0, 0, iLJIILJJIL, iLJIILJJIL);
            this.a.setCompoundDrawables(drawable, null, null, null);
            this.a.setCompoundDrawablePadding((int) UIUtils.dip2Px(this.itemView.getContext(), 2.0f));
        } else {
            this.a.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
        this.f4595m.setText(str);
        long jLIZIZ = C2199621Aw9.LIZIZ(this.r);
        this.b.setText(j2(jLIZIZ, this.r));
        TextView textView = this.b;
        if (jLIZIZ <= 0) {
            i = 4;
        }
        textView.setVisibility(i);
        this.f4596t.Ta();
        this.o.setVisibility(8);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this.d);
        constraintSet.connect(R.id.yxz, 6, R.id.wzp, 7, (int) UIUtils.dip2Px(this.q, 10.0f));
        constraintSet.applyTo(this.d);
        if (!TextUtils.isEmpty(this.r.getPicPremium())) {
            FrescoHelper.bindImage(this.c, this.r.getPicPremium());
        } else if (!TextUtils.isEmpty(this.r.getPicBig())) {
            FrescoHelper.bindImage(this.c, this.r.getPicBig());
        } else {
            FrescoHelper.bindDrawableResource(this.c, R.drawable.__res_0x7f085000);
        }
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [X.1Aw7] */
    public void h2(MusicModel musicModel, boolean z, boolean z2, MDMediaStruct mDMediaStruct) {
        String authorName;
        if (musicModel == null) {
            return;
        }
        this.r = musicModel;
        this.s = mDMediaStruct;
        if (this.k != null) {
            if (mDMediaStruct.getFoldMusicInfo() != null && !mDMediaStruct.getFoldMusicInfo().isMainData()) {
                LinearLayout linearLayout = this.k;
                linearLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(linearLayout.getContext(), R.color.__res_0x7f060007));
            } else {
                LinearLayout linearLayout2 = this.k;
                linearLayout2.setBackground(ContextCompat.getDrawable(linearLayout2.getContext(), R.drawable.__res_0x7f084eb5));
            }
        }
        if (mDMediaStruct.getFoldMusicInfo() != null && mDMediaStruct.getFoldMusicInfo().getFoldMusicType().equals("合作")) {
            if (!TextUtils.isEmpty(this.r.getMusic().getAuthorName())) {
                authorName = this.r.getMusic().getAuthorName();
            } else {
                authorName = "";
            }
            i2(authorName, z2);
        } else {
            i2(this.q.getString(R.string.__res_0x7f1165c4, Integer.valueOf(this.r.getUserCount())), z2);
        }
        m2(z, false);
        if (this.r.getCollectionType() != null) {
            this.u = MusicModel.CollectionType.COLLECTED.equals(this.r.getCollectionType());
        }
        o2();
        this.v = -1;
        TextView textView = this.a;
        if (textView != null && this.w != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(textView.getViewTreeObserver(), this.w);
            this.w = null;
        }
        ViewGroup viewGroup = this.n;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        MusicChartRankInfo musicChartRankInfoK2 = k2();
        if (l2() && musicChartRankInfoK2 != null && musicChartRankInfoK2.checkInfo() && musicChartRankInfoK2.getRankNum() > 0) {
            BlueVBrandInfo blueVBrandInfo = new BlueVBrandInfo();
            blueVBrandInfo.setTagName(musicChartRankInfoK2.getRankDesc());
            blueVBrandInfo.setRank(musicChartRankInfoK2.getRankNum());
            blueVBrandInfo.setDisplayMaxCount(100);
            final SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("T");
            final ReplacementSpan replacementSpanLJIILIIL = C2263821DcP.LIZIZ.LJIILIIL(new RankingInfo(blueVBrandInfo.getRank(), blueVBrandInfo.getDisplayMaxCount(), 1.0f, blueVBrandInfo.getTagName()));
            spannableStringBuilder.setSpan(replacementSpanLJIILIIL, 0, 1, 33);
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0l7x
                @Override // android.text.style.ClickableSpan
                public final void onClick(View view) {
                    MusicChartRankInfo musicChartRankInfoK22;
                    C2199591Aw6 c2199591Aw6 = this.a;
                    if (c2199591Aw6.r != null && (musicChartRankInfoK22 = c2199591Aw6.k2()) != null) {
                        C1349360l6p.LIZ();
                        C1349350l6o.LJ(musicChartRankInfoK22, this.a.r);
                        C2199591Aw6 c2199591Aw62 = this.a;
                        c2199591Aw62.f4596t.Js(c2199591Aw62, c2199591Aw62.r, musicChartRankInfoK22);
                    }
                }
            }, 0, 1, 33);
            TextView textView2 = this.a;
            if (textView2 != null) {
                textView2.setMovementMethod(LinkMovementMethod.getInstance());
                this.w = new ViewTreeObserver.OnPreDrawListener() { // from class: X.1Aw7
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        String name;
                        StringBuilder sb;
                        TextView textView3 = this.c.a;
                        if (textView3 != null && textView3.getMeasuredWidth() != 0 && this.c.a.getMeasuredWidth() != this.c.v.intValue()) {
                            MusicModel musicModel2 = this.c.r;
                            if (musicModel2 != null && !TextUtils.isEmpty(musicModel2.getName())) {
                                name = this.c.r.getName();
                            } else {
                                name = "";
                            }
                            MusicChartRankInfo musicChartRankInfoK22 = this.c.k2();
                            if (musicChartRankInfoK22 != null && musicChartRankInfoK22.checkInfo() && musicChartRankInfoK22.getRankNum() >= 0) {
                                C2199591Aw6 c2199591Aw6 = this.c;
                                c2199591Aw6.v = Integer.valueOf(c2199591Aw6.a.getMeasuredWidth());
                                int textSize = (int) this.c.a.getTextSize();
                                TextPaint paint = this.c.a.getPaint();
                                ReplacementSpan replacementSpan = replacementSpanLJIILIIL;
                                SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
                                int size = replacementSpan.getSize(paint, spannableStringBuilder2, 0, spannableStringBuilder2.length(), paint.getFontMetricsInt());
                                paint.setTextSize(textSize);
                                int length = name.length();
                                float fDp2px = DuxUnitExtensionKt.dp2px(18);
                                ProfileLargeFontModeUtil.LIZ.getClass();
                                int iIntValue = (this.c.v.intValue() - size) - ((int) (fDp2px * ProfileLargeFontModeUtil.LJIILJJIL()));
                                do {
                                    sb = new StringBuilder(name.substring(0, length));
                                    if (length < name.length()) {
                                        sb.append("... ");
                                    }
                                    length--;
                                    if (paint.measureText(sb.toString()) <= iIntValue) {
                                        break;
                                    }
                                } while (length >= 0);
                                this.c.a.setText(sb);
                                if (musicChartRankInfoK22.getRankDesc() != null) {
                                    TextView textView4 = this.c.a;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(name);
                                    sb2.append(musicChartRankInfoK22.getRankDesc());
                                    textView4.setContentDescription(StringBuilderCache.release(sb2));
                                }
                                this.c.a.append(spannableStringBuilder);
                                String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC2199601Aw7.class.getName());
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("predraw false ");
                                sb3.append(strCheckClassName);
                                Trace.beginSection(StringBuilderCache.release(sb3));
                                OnPreDrawLancet.cancelCount++;
                                C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("predraw false ");
                                sb4.append(strCheckClassName);
                                ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb4));
                                if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                                    OnPreDrawLancet.cancelCount = 0;
                                    int i = OnPreDrawLancet.reportCount;
                                    OnPreDrawLancet.reportCount = i + 1;
                                    if (i % ReportExperiment.MASK_REPORT == 0) {
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("OnPreDrawLancet ");
                                        sb5.append(strCheckClassName);
                                        Ensure.ensureNotReachHere(StringBuilderCache.release(sb5));
                                        FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                                    }
                                }
                                Trace.endSection();
                                return false;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.c.a.getViewTreeObserver(), this);
                            this.c.a.setText(name);
                        }
                        OnPreDrawLancet.cancelCount = 0;
                        return true;
                    }
                };
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(this.a.getViewTreeObserver(), this.w);
            }
        }
    }
}
