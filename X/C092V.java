package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.092V, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C092V extends C092U {
    public final boolean c;
    public final DuxTextView d;
    public final DuxTextView e;
    public final View f;
    public final LottieAnimationView g;
    public final DuxTextView h;
    public final View i;

    @Override // X.C092U
    public final void onUnbind() {
        this.a = null;
        this.g.cancelAnimation();
    }

    @Override // X.C092U
    public final void i2(final boolean z) {
        if (z) {
            ViewExtensionsKt.makeGone(this.d);
            ViewExtensionsKt.LJIIIIZZ(this.f);
            this.h.setText(this.d.getText());
            this.itemView.setBackgroundResource(R.drawable.__res_0x7f085275);
            this.g.setImageAssetsFolder("player_anim");
            if (this.c) {
                this.g.setAnimation("player_anim/long_video_sequences_playing_white.json");
            } else {
                this.g.setAnimation("player_anim/long_video_sequences_playing_pink.json");
            }
            this.g.playAnimation();
            ViewExtensionsKt.LJIIIIZZ(this.i);
        } else {
            ViewExtensionsKt.LJIIIIZZ(this.d);
            ViewExtensionsKt.makeGone(this.f);
            this.g.pauseAnimation();
            this.itemView.setBackgroundResource(R.drawable.__res_0x7f085274);
            ViewExtensionsKt.makeGone(this.i);
        }
        ViewCompat.setAccessibilityDelegate(this.itemView, new AccessibilityDelegateCompat() { // from class: X.093W
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                String strValueOf;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setTooltipText("按钮");
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((Object) this.d.getText());
                    sb.append("，已选中");
                    strValueOf = StringBuilderCache.release(sb);
                } else {
                    strValueOf = String.valueOf(this.d.getText());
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
            this.d.setText(String.valueOf(episodeInfoStructNew.seq));
            C23613096y.LJ(episodeInfoStructNew.cornerMarkV2, this.e);
            i2(this.b);
        }
        if (!NoDoubleClickUtils.isDoubleClick(this.itemView)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, onClickListener);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C092V(LayoutInflater inflater, int i, ViewGroup parent, boolean z) {
        super(i, inflater, parent);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.c = z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xt1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.e8_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tln);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tlw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tl__res_0x7f0a8107);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3_7_res_0x7f0ac436);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
    }
}
