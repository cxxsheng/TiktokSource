package X;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioUIProvider;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.AudioDurationTvConfig;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.AudioWaveConfig;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.AudioWaveIndicatorConfig;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.AudioWaveViewConfig;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0mb1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406520mb1 implements IAudioUIProvider {
    public final Context LIZ;
    public final InterfaceC1400810mRo LIZIZ;

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioUIProvider
    public final AudioDurationTvConfig getDurationTvConfig() {
        float f;
        DisplayMetrics displayMetrics;
        long duration = this.LIZIZ.getDuration();
        float fApplyDimension = TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (this.LIZIZ.getDuration() > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            f = 49;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f = 33;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        return new AudioDurationTvConfig(duration, -1, fApplyDimension, iRoundToInt, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics))));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioUIProvider
    public final AudioWaveViewConfig getAudioWaveViewConfig() {
        float f = 8;
        float f2 = 3;
        return new AudioWaveViewConfig(new AudioWaveConfig(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.__res_0x7f06013b), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), new AudioWaveIndicatorConfig(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, -1, 0}), CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.0f), Float.valueOf(0.5f), Float.valueOf(1.0f)})), new int[]{MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0}, 8);
    }

    public C1406520mb1(Context context, InterfaceC1400810mRo momentAweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(momentAweme, "momentAweme");
        this.LIZ = context;
        this.LIZIZ = momentAweme;
    }
}
