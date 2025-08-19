package X;

import com.ss.android.ugc.aweme.music.new_model.AVMusicWaveBean;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DQj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2259821DQj {
    public static final HashMap<String, AVMusicWaveBean> LIZ = new HashMap<>();

    public static AVMusicWaveBean LIZ(AVMusicWaveBean aVMusicWaveBean) {
        if (aVMusicWaveBean != null && C21293018Ej.LIZ(aVMusicWaveBean.getMusicWavePointArray())) {
            AVMusicWaveBean aVMusicWaveBean2 = new AVMusicWaveBean();
            float[] musicWavePointArray = aVMusicWaveBean.getMusicWavePointArray();
            if (musicWavePointArray == null) {
                musicWavePointArray = new float[0];
            }
            float[] fArrCopyOf = Arrays.copyOf(musicWavePointArray, musicWavePointArray.length);
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
            aVMusicWaveBean2.setMusicWavePointArray(fArrCopyOf);
            aVMusicWaveBean2.setMusicPath(aVMusicWaveBean.getMusicPath());
            aVMusicWaveBean2.setMusicLength(aVMusicWaveBean.getMusicLength());
            aVMusicWaveBean2.setVideoLenght(aVMusicWaveBean.getVideoLenght());
            return aVMusicWaveBean2;
        }
        return aVMusicWaveBean;
    }
}
