package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.countdown.CountdownScene;
import com.ss.android.ugc.aweme.shortvideo.countdown.CountdownState;
import com.ss.android.ugc.aweme.tools.countdown.CountdownShootMode;
import java.text.DecimalFormat;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FSy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2311451FSy {
    public static String LIZIZ(float f) {
        String str = new DecimalFormat("0.0").format(Float.valueOf(f));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @JvmStatic
    public static CountdownScene LIZ(String str, AVMusicWaveBean aVMusicWaveBean, UrlModel urlModel, long j, long j2, long j3, long j4, boolean z, CountdownShootMode defaultShootMode) {
        Intrinsics.checkNotNullParameter(defaultShootMode, "defaultShootMode");
        return new CountdownScene(new CountdownState(str, urlModel, j, j3, j2, j4, new MutableLiveData(aVMusicWaveBean), z, defaultShootMode));
    }
}
