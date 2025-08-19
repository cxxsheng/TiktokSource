package X;

import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioDataProvider;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentNotesAudioPublishMaxDurationExperiment;
import com.ss.android.ugc.aweme.closefriends.feed.utils.MomentResizeUtil;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0mRn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1400800mRn implements IAudioDataProvider {
    public final Context LIZ;
    public final InterfaceC1400810mRo LIZIZ;

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioDataProvider
    public final List<Float> getOriginWaveList() {
        return this.LIZIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioDataProvider
    public final int getWaveSize() {
        InterfaceC1400690mRc interfaceC1400690mRc;
        int screenWidth2 = ScreenUtils.getScreenWidth2(this.LIZ);
        int screenHeight = ScreenUtils.getScreenHeight(this.LIZ);
        InterfaceC1400810mRo interfaceC1400810mRo = this.LIZIZ;
        if (interfaceC1400810mRo instanceof InterfaceC1400690mRc) {
            interfaceC1400690mRc = (InterfaceC1400690mRc) interfaceC1400810mRo;
        } else {
            interfaceC1400690mRc = null;
        }
        Pair pairLIZJ = MomentResizeUtil.LIZJ(interfaceC1400690mRc, this.LIZ, screenWidth2, screenHeight);
        int iMaxDuration = MomentNotesAudioPublishMaxDurationExperiment.INSTANCE.maxDuration();
        return (int) ((((((RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast((int) (this.LIZIZ.getDuration() / 1000), 1), iMaxDuration) - 1) * (45.129997f / (iMaxDuration - 1))) + 23.33f) * 0.01f) * ((Number) pairLIZJ.getFirst()).floatValue()) / MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public C1400800mRn(Context context, InterfaceC1400810mRo momentAweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(momentAweme, "momentAweme");
        this.LIZ = context;
        this.LIZIZ = momentAweme;
    }
}
