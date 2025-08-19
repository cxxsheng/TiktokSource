package X;

import Y.ACListenerS1S0201000_2;
import Y.ACListenerS35S0200000_22;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.19V0, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19V0 extends AbstractC21590819Ux<C19UQ> {
    public final C19V1 e;
    public final SmartImageView f;
    public final DuxTextView g;
    public final DuxTextView h;
    public final ViewGroup i;
    public final LottieAnimationView j;
    public final View k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final String f4512m;
    public final long n;

    public final void o2(boolean z, C19UQ c19uq) {
        DuxTextView duxTextView;
        Context context;
        if (z) {
            DuxTextView duxTextView2 = this.g;
            if (duxTextView2 != null && (context = duxTextView2.getContext()) != null) {
                int iDip2Px = (int) UIUtils.dip2Px(context, 10.0f);
                Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f08108b);
                if (drawable != null) {
                    drawable.setBounds(0, 0, iDip2Px, iDip2Px);
                } else {
                    drawable = null;
                }
                DuxTextView duxTextView3 = this.g;
                if (duxTextView3 != null) {
                    duxTextView3.setCompoundDrawables(null, null, drawable, null);
                }
            }
            View view = this.k;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.k;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS35S0200000_22(c19uq, this, 24));
                return;
            }
            return;
        }
        DuxTextView duxTextView4 = this.g;
        if (duxTextView4 != null && duxTextView4.getContext() != null && (duxTextView = this.g) != null) {
            duxTextView.setCompoundDrawables(null, null, null, null);
        }
        View view3 = this.k;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(8);
    }

    public final void p2(int i, String str, boolean z) {
        if (!this.e.j && i == 0 && this.n != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.n;
            this.e.j = true;
            C21588019Tv c21588019Tv = C21588019Tv.LIZ;
            String str2 = this.l;
            String str3 = this.f4512m;
            c21588019Tv.getClass();
            C21588019Tv.LJI(jCurrentTimeMillis, str2, str3, str, z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19V0(View itemView, String str, String str2, long j, C19V1 chapterListAdapter) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(chapterListAdapter, "chapterListAdapter");
        this.e = chapterListAdapter;
        this.f = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.eoi);
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ers);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.err);
        this.i = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.elh);
        this.j = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.epj);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.eq2);
        this.l = str;
        this.f4512m = str2;
        this.n = j;
    }

    @Override // X.AbstractC21590819Ux
    public final void h2(C19UR c19ur, C21590619Uv c21590619Uv, int i, C05GK c05gk, boolean z) {
        String str;
        Uri uri;
        Context context;
        DuxTextView duxTextView;
        Context context2;
        DuxTextView duxTextView2;
        int i2;
        float f;
        DisplayMetrics displayMetrics;
        Video video;
        C19UQ chapterItemBean = (C19UQ) c19ur;
        Intrinsics.checkNotNullParameter(chapterItemBean, "chapterItemBean");
        super.h2(chapterItemBean, c21590619Uv, i, c05gk, z);
        if (chapterItemBean.LIZJ != null && (!r0.isRecycled())) {
            SmartImageView smartImageView = this.f;
            if (smartImageView != null) {
                smartImageView.setImageBitmap(chapterItemBean.LIZJ);
            }
            p2(getAdapterPosition(), "by_client", true);
        } else {
            try {
                SmartImageView smartImageView2 = this.f;
                if (smartImageView2 != null && (str = chapterItemBean.LJII) != null && str.length() != 0 && (uri = Uri.parse(chapterItemBean.LJII)) != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(uri);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("chapter_dialog_cover_");
                    sb.append(this.l);
                    lightenImageRequestBuilderLIZJ.callerId(StringBuilderCache.release(sb));
                    lightenImageRequestBuilderLIZJ.resize(smartImageView2.getWidth(), smartImageView2.getHeight());
                    lightenImageRequestBuilderLIZJ.LJJIJ = CacheChoice.DEFAULT;
                    CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                    builderNewBuilder.cornersRadius(UnitUtils.dp2px(4.0d));
                    lightenImageRequestBuilderLIZJ.circle(builderNewBuilder.build());
                    lightenImageRequestBuilderLIZJ.into(smartImageView2);
                    lightenImageRequestBuilderLIZJ.display(new C19V9() { // from class: X.19V2
                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onStart(Uri uri2, View view) {
                            String string;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("start load cover: ");
                            if (uri2 != null) {
                                string = uri2.toString();
                            } else {
                                string = null;
                            }
                            sb2.append(string);
                            Logger.d("ChapterViewHolder", StringBuilderCache.release(sb2));
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onFailed(Uri uri2, View view, Throwable th) {
                            String message;
                            C19V0 c19v0 = this.LIZIZ;
                            c19v0.p2(c19v0.getAdapterPosition(), "by_server", false);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("load cover fail: ");
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            sb2.append(message);
                            Logger.d("ChapterViewHolder", StringBuilderCache.release(sb2));
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onComplete(Uri uri2, View view, ImageInfo imageInfo, Animatable animatable) {
                            C19V0 c19v0 = this.LIZIZ;
                            c19v0.p2(c19v0.getAdapterPosition(), "by_server", true);
                        }
                    });
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.ChapterViewHolder", "bi", "java/lang/Exception", ProfileManager.VERSION);
                p2(getAdapterPosition(), "by_server", false);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("load cover fail: ");
                sb2.append(e.getMessage());
                Logger.e("ChapterViewHolder", StringBuilderCache.release(sb2));
            }
        }
        DuxTextView duxTextView3 = this.g;
        if (duxTextView3 != null) {
            duxTextView3.setText(chapterItemBean.LJ);
        }
        DuxTextView duxTextView4 = this.h;
        if (duxTextView4 != null) {
            duxTextView4.setText(C568660MBx.LIZ(C568660MBx.LJ(chapterItemBean.LJFF)));
        }
        DuxTextView duxTextView5 = this.h;
        if (duxTextView5 != null) {
            Aweme aweme = chapterItemBean.LIZ;
            if (aweme != null && (video = aweme.getVideo()) != null && video.getDuration() >= 6000000) {
                f = 44;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = 36;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            duxTextView5.setMinWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, displayMetrics)));
        }
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS1S0201000_2(i, c05gk, chapterItemBean, 25));
        }
        if (!z && !chapterItemBean.LIZIZ(this.e.hashCode())) {
            ViewGroup viewGroup2 = this.i;
            if (viewGroup2 != null) {
                viewGroup2.setSelected(false);
            }
            DuxTextView duxTextView6 = this.g;
            if (duxTextView6 != null && (context2 = duxTextView6.getContext()) != null && (duxTextView2 = this.g) != null) {
                AhaUtil.Companion.getClass();
                if (j2()) {
                    i2 = R.color.__res_0x7f0601ad;
                } else {
                    i2 = R.color.TextPrimary;
                }
                duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, i2));
            }
            o2(false, chapterItemBean);
            LottieAnimationView lottieAnimationView = this.j;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            LottieAnimationView lottieAnimationView2 = this.j;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.cancelAnimation();
            }
            LottieAnimationView lottieAnimationView3 = this.j;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setProgress(0.0f);
                return;
            }
            return;
        }
        ViewGroup viewGroup3 = this.i;
        if (viewGroup3 != null) {
            viewGroup3.setSelected(true);
        }
        DuxTextView duxTextView7 = this.g;
        if (duxTextView7 != null && (context = duxTextView7.getContext()) != null && (duxTextView = this.g) != null) {
            AhaUtil.Companion.getClass();
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156));
        }
        if (ABManager.getInstance().getIntValue(true, "chapter_video_ecom_words", 31744, 0) == 1 && chapterItemBean.LIZLLL == 1) {
            o2(true, chapterItemBean);
        } else {
            o2(false, chapterItemBean);
        }
        LottieAnimationView lottieAnimationView4 = this.j;
        if (lottieAnimationView4 != null) {
            lottieAnimationView4.setVisibility(0);
        }
        if (!this.e.i) {
            LottieAnimationView lottieAnimationView5 = this.j;
            if (lottieAnimationView5 != null) {
                lottieAnimationView5.setRepeatCount(-1);
            }
            LottieAnimationView lottieAnimationView6 = this.j;
            if (lottieAnimationView6 == null) {
                return;
            }
            lottieAnimationView6.playAnimation();
            return;
        }
        LottieAnimationView lottieAnimationView7 = this.j;
        if (lottieAnimationView7 != null) {
            lottieAnimationView7.cancelAnimation();
        }
        LottieAnimationView lottieAnimationView8 = this.j;
        if (lottieAnimationView8 == null) {
            return;
        }
        lottieAnimationView8.setProgress(0.0f);
    }
}
