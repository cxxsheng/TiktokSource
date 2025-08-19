package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SH0, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SH0 {
    public static volatile C0SH0 LJI = new C0SH0();
    public static final HashMap<String, AVMusicWaveBean> LJII = new HashMap<>();
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;

    static {
        new HashMap();
    }

    public static AVMusicWaveBean LIZIZ(AVMusicWaveBean aVMusicWaveBean) {
        if (aVMusicWaveBean != null && C0SH1.LIZJ(aVMusicWaveBean.getMusicWavePointArray())) {
            AVMusicWaveBean aVMusicWaveBean2 = new AVMusicWaveBean();
            aVMusicWaveBean2.setMusicId(aVMusicWaveBean.getMusicId());
            float[] musicWavePointArray = aVMusicWaveBean.getMusicWavePointArray();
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

    public final int LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = this.LJFF;
        if (i != 0) {
            return i / (this.LIZJ + this.LIZIZ);
        }
        int screenWidth = UIUtils.getScreenWidth(context) - ((int) UIUtils.dip2Px(context, 20.0f));
        int i2 = this.LIZJ;
        return (screenWidth + i2) / (i2 + this.LIZIZ);
    }

    public final void LJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = (int) UIUtils.dip2Px(context, 3.0f);
        this.LIZIZ = (int) UIUtils.dip2Px(context, 2.0f);
        UIUtils.dip2Px(context, 90.0f);
        this.LIZJ = (int) UIUtils.dip2Px(context, 2.0f);
        this.LJ = UIUtils.getScreenWidth(context);
    }

    public static AVMusicWaveBean LIZ(AVMusic aVMusic) {
        if (aVMusic != null && C0SH1.LIZJ(aVMusic.getMusicWaveData())) {
            AVMusicWaveBean aVMusicWaveBean = new AVMusicWaveBean();
            String musicId = aVMusic.getMusicId();
            if (musicId == null) {
                musicId = "";
            }
            aVMusicWaveBean.setMusicId(musicId);
            float[] musicWaveData = aVMusic.getMusicWaveData();
            Intrinsics.checkNotNullExpressionValue(musicWaveData, "getMusicWaveData(...)");
            float[] fArrCopyOf = Arrays.copyOf(musicWaveData, musicWaveData.length);
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
            aVMusicWaveBean.setMusicWavePointArray(fArrCopyOf);
            aVMusicWaveBean.setMusicPath(C2268221DjV.LIZ().LJLJLLL().LJIJJLI(aVMusic));
            return aVMusicWaveBean;
        }
        return null;
    }

    public static AVMusicWaveBean LIZJ(VEMusicWaveBean vEMusicWaveBean) {
        if (vEMusicWaveBean != null && C0SH1.LIZJ(vEMusicWaveBean.getWaveBean())) {
            float[] waveBean = vEMusicWaveBean.getWaveBean();
            if (waveBean != null) {
                if (waveBean.length != 0) {
                    int length = waveBean.length;
                    for (int i = 0; i < length; i++) {
                        if (Float.isNaN(waveBean[i])) {
                            waveBean[i] = 0.0f;
                        }
                    }
                }
            }
            AVMusicWaveBean aVMusicWaveBean = new AVMusicWaveBean();
            float[] waveBean2 = vEMusicWaveBean.getWaveBean();
            Intrinsics.checkNotNullExpressionValue(waveBean2, "getWaveBean(...)");
            float[] fArrCopyOf = Arrays.copyOf(waveBean2, waveBean2.length);
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
            aVMusicWaveBean.setMusicWavePointArray(fArrCopyOf);
            return aVMusicWaveBean;
        }
        return null;
    }

    public static void LIZLLL(String str, final C0SH3 c0sh3) {
        if (TextUtils.isEmpty(str)) {
            c0sh3.LIZ(null);
        } else {
            C0SH1.LIZ(str, false, new C0SH4() { // from class: X.0SH2
                @Override // X.C0SH4
                public final void LIZ(Object obj) {
                    boolean z;
                    C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("OLD_DRAFT AudioWaveDataIsNull:");
                    if (obj == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    C1G59.LIZJ(c432510Gqs, StringBuilderCache.release(sb));
                    C0SH3 c0sh32 = c0sh3;
                    if (c0sh32 != null) {
                        if (obj != null && (obj instanceof AVMusicWaveBean)) {
                            c0sh32.LIZ((AVMusicWaveBean) obj);
                        } else {
                            c0sh32.LIZ(null);
                        }
                    }
                }
            });
        }
    }

    public final void LJFF(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = (int) UIUtils.dip2Px(context, 1.0f);
        this.LIZIZ = (int) UIUtils.dip2Px(context, 2.0f);
        UIUtils.dip2Px(context, 40);
        this.LIZJ = (int) UIUtils.dip2Px(context, 2.0f);
        this.LJ = UIUtils.getScreenWidth(context) - i;
    }
}
