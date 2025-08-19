package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.AudioDurationTvConfig;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.AudioWaveProgressView;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioViewContext;
import com.ss.android.ugc.aweme.closefriends.audio.wave.util.AudioWaveHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0maw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406470maw implements IAudioViewContext {
    public final ViewGroup LIZ;
    public final AudioWaveProgressView LIZIZ;
    public final DuxTextView LIZJ;
    public AudioDurationTvConfig LIZLLL;
    public boolean LJ;

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioViewContext
    public final AudioWaveProgressView LIZ() {
        return this.LIZIZ;
    }

    public C1406470maw(ViewGroup container) throws Throwable {
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = container;
        this.LJ = true;
        Context context = container.getContext();
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1ef4, container, true);
        }
        this.LIZIZ = (AudioWaveProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id._49n_res_0x7f0aca4a);
        this.LIZJ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.a97);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioViewContext
    public final void setPlayProgress(float f) {
        Integer numValueOf;
        DuxTextView duxTextView;
        long j;
        float fMax = Math.max(0.0f, Math.min(1.0f, f));
        AudioWaveProgressView audioWaveProgressView = this.LIZIZ;
        if (audioWaveProgressView != null) {
            audioWaveProgressView.setProgress((int) (10000 * fMax));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPlayProgress: ");
        sb.append(f);
        sb.append("  ");
        AudioWaveProgressView audioWaveProgressView2 = this.LIZIZ;
        if (audioWaveProgressView2 != null) {
            numValueOf = Integer.valueOf(audioWaveProgressView2.getProgress());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        if (this.LJ && (duxTextView = this.LIZJ) != null) {
            List<Float> list = AudioWaveHelper.LIZ;
            AudioDurationTvConfig audioDurationTvConfig = this.LIZLLL;
            if (audioDurationTvConfig != null) {
                j = audioDurationTvConfig.LIZ;
            } else {
                j = 0;
            }
            duxTextView.setText(AudioWaveHelper.LIZ(f, j));
        }
    }
}
