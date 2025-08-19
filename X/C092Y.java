package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.ml.video.performance.image.LVImageScene;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.092Y, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C092Y extends C092U {
    public final String c;
    public final boolean d;
    public final SmartImageView e;
    public final DuxTextView f;
    public final DuxTextView g;
    public final DuxTextView h;
    public final View i;
    public final LottieAnimationView j;
    public final Lazy k;

    @Override // X.C092U
    public final void onUnbind() {
        this.a = null;
        this.j.cancelAnimation();
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [T, kotlin.Unit] */
    @Override // X.C092U
    public final void i2(final boolean z) {
        if (this.a == null) {
            return;
        }
        if (z) {
            ViewExtensionsKt.LJIIIIZZ(this.i);
            ViewExtensionsKt.makeGone(this.g);
            this.j.setImageAssetsFolder("player_anim");
            this.j.setAnimation("player_anim/long_video_sequences_playing_white.json");
            this.j.playAnimation();
            if (this.d) {
                this.f.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.ConstTextInverse));
            } else {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    this.f.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f060013));
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            }
            Context context = this.f.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SpannableStringBuilder spannableStringBuilderLJI = C2314008vH.LJI(context, this.c, this.a, true);
            if (spannableStringBuilderLJI != null) {
                this.f.setText(spannableStringBuilderLJI);
            }
        } else {
            this.j.pauseAnimation();
            ViewExtensionsKt.LJIIIIZZ(this.g);
            ViewExtensionsKt.makeGone(this.i);
            if (this.d) {
                this.f.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f060096));
            } else {
                this.f.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.TextPrimary));
            }
            Context context2 = this.f.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            SpannableStringBuilder spannableStringBuilderLJI2 = C2314008vH.LJI(context2, this.c, this.a, false);
            if (spannableStringBuilderLJI2 != null) {
                this.f.setText(spannableStringBuilderLJI2);
            }
        }
        ViewCompat.setAccessibilityDelegate(this.itemView, new AccessibilityDelegateCompat() { // from class: X.093V
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                String strValueOf;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setTooltipText("按钮");
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((Object) this.f.getText());
                    sb.append("，已选中");
                    strValueOf = StringBuilderCache.release(sb);
                } else {
                    strValueOf = String.valueOf(this.f.getText());
                }
                host.setContentDescription(strValueOf);
            }
        });
    }

    @Override // X.C092U
    public final void h2(AnonymousClass0929 data, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(data, "data");
        EpisodeInfoStructNew episodeInfoStructNew = data.LIZIZ;
        this.a = episodeInfoStructNew;
        if (episodeInfoStructNew != null) {
            C23613096y.LIZLLL(this.h, episodeInfoStructNew);
            C2398109Lc c2398109Lc = new C2398109Lc(LVImageScene.RELATED_EPISODE_LIST);
            c2398109Lc.LIZLLL = true;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(episodeInfoStructNew.cover));
            lightenImageRequestBuilderLoad.resize(this.e.getWidth(), this.e.getHeight());
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(UnitUtils.dp2px(4.0d));
            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
            lightenImageRequestBuilderLoad.into(this.e);
            C2398209Ld.LIZ(lightenImageRequestBuilderLoad, c2398109Lc);
            if (episodeInfoStructNew.cornerMarkV2 == 2) {
                this.g.setText(C2314008vH.LIZIZ((int) episodeInfoStructNew.duration));
            } else {
                DuxTextView duxTextView = this.g;
                long j = episodeInfoStructNew.updateTime;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                String str = new SimpleDateFormat("MM-dd", Locale.getDefault()).format(calendar.getTime());
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                duxTextView.setText(str);
            }
            i2(this.b);
        }
        if (!NoDoubleClickUtils.isDoubleClick(this.itemView)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, onClickListener);
        }
    }

    public /* synthetic */ C092Y(String str, LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        this(str, layoutInflater, viewGroup, i, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C092Y(String episodeType, LayoutInflater inflater, ViewGroup parent, int i, boolean z) {
        super(i, inflater, parent);
        Intrinsics.checkNotNullParameter(episodeType, "episodeType");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.c = episodeType;
        this.d = z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zd_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zkr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.b_m_res_0x7f0a1305);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.e8_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.h = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tlz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tlw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.j = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C092D.LIZIZ((FragmentActivity) context);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 586));
    }
}
