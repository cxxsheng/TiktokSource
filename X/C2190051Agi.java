package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Agi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190051Agi extends C286360B4d {

    /* renamed from: m, reason: collision with root package name */
    public static final String f4582m;
    public final SmartImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final LottieAnimationView h;
    public final LottieAnimationView i;
    public PlaybackState j;
    public CollectStatus k;
    public C2194521Anv l;

    static {
        String str;
        if (TiktokSkinHelper.isNightMode()) {
            str = "ic_music_collect.json";
        } else {
            str = "ic_music_black_collect.json";
        }
        f4582m = str;
    }

    public final void h2(CollectStatus status) {
        float f;
        int i;
        Intrinsics.checkNotNullParameter(status, "status");
        if (this.k == status) {
            return;
        }
        float f2 = 0.65f;
        if (status == CollectStatus.COLLECTED) {
            i = R.string.__res_0x7f1156ed;
            f2 = 0.0f;
            f = 0.65f;
        } else {
            f = 1.0f;
            i = R.string.__res_0x7f11573f;
        }
        LottieAnimationView lottieAnimationView = this.i;
        if (lottieAnimationView != null) {
            lottieAnimationView.setMinAndMaxProgress(f2, f);
            lottieAnimationView.playAnimation();
            lottieAnimationView.setContentDescription(lottieAnimationView.getResources().getString(i));
        }
        this.k = status;
    }

    public final void i2(PlaybackState playStatus) {
        Intrinsics.checkNotNullParameter(playStatus, "playStatus");
        if (this.j == playStatus) {
            return;
        }
        int i = C1216630hek.LIZ[playStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.h.setVisibility(8);
                    this.h.cancelAnimation();
                }
            } else {
                this.h.setVisibility(0);
                this.h.pauseAnimation();
            }
        } else {
            this.h.setVisibility(0);
            if (this.j == PlaybackState.PLAYBACK_STATE_PAUSED) {
                this.h.resumeAnimation();
            } else {
                this.h.playAnimation();
            }
        }
        this.j = playStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2190051Agi(ViewGroup viewGroup) {
        Context context;
        int i;
        super(R.layout.__res_0x7f0d23db, viewGroup);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.c = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.cover);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ob2);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.a0e);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vmw);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            C2189431Afi.LIZLLL(R.color.__res_0x7f060040, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.jnx);
        if (textView != null) {
            C2189431Afi.LIZLLL(R.color.__res_0x7f060040, textView);
        } else {
            textView = null;
        }
        this.f = textView;
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.time);
        this.h = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ti__res_0x7f0a8092);
        this.i = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d5k);
        if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            context = this.itemView.getContext();
            i = R.string.__res_0x7f115747;
        } else {
            context = this.itemView.getContext();
            i = R.string.__res_0x7f115711;
        }
        Intrinsics.checkNotNull(context.getString(i));
    }
}
