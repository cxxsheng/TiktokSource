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
import com.ss.android.ugc.aweme.closefriends.notes.NotesInfo;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0mb0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406510mb0 implements IAudioUIProvider {
    public final Context LIZ;
    public NotesInfo LIZIZ;
    public InterfaceC1400810mRo LIZJ;

    public final long LIZ() {
        long jDoubleValue;
        Double duration;
        InterfaceC1400810mRo interfaceC1400810mRo = this.LIZJ;
        if (interfaceC1400810mRo != null) {
            return interfaceC1400810mRo.getDuration();
        }
        NotesInfo notesInfo = this.LIZIZ;
        if (notesInfo != null && (duration = notesInfo.getDuration()) != null) {
            jDoubleValue = (long) duration.doubleValue();
        } else {
            jDoubleValue = 0;
        }
        return jDoubleValue * 1000;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioUIProvider
    public final AudioDurationTvConfig getDurationTvConfig() {
        float f;
        DisplayMetrics displayMetrics;
        long jLIZ = LIZ();
        float fApplyDimension = TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.TextPrimary);
        if (LIZ() > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            f = 30;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f = 20;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        return new AudioDurationTvConfig(jLIZ, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, fApplyDimension, 0, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics))));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioUIProvider
    public final AudioWaveViewConfig getAudioWaveViewConfig() {
        return new AudioWaveViewConfig(new AudioWaveConfig(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 25, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.TextPrimary), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.__res_0x7f060187), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), new AudioWaveIndicatorConfig(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.TextPrimary)), 0}), CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.0f), Float.valueOf(0.5f), Float.valueOf(1.0f)})), new int[]{MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0}, 8);
    }

    public C1406510mb0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }
}
