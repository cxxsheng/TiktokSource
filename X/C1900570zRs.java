package X;

import Y.ACallableS4S2000000_17;
import Y.AConsumerS124S0100000_37;
import Y.AContinuationS317S0200000_37;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.creativex.stickpoint.core.CXStickPointMusic;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS118S1200000_37;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zRs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900570zRs {
    public final InterfaceC1900510zRm LIZ;

    public C1900570zRs() {
        C1900820zSH musicService = C1900820zSH.LIZ;
        Intrinsics.checkNotNullParameter(musicService, "musicService");
        this.LIZ = musicService;
    }

    public final Disposable LIZ(InterfaceC1900680zS3 interfaceC1900680zS3, CXStickPointMusic musicModel) {
        boolean z;
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        String musicId = musicModel.getMusicId();
        if (musicId != null && musicId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            interfaceC1900680zS3.LIZ(musicModel, false);
            return null;
        }
        String strLIZIZ = C1900550zRq.LIZIZ(musicModel, this.LIZ);
        if (strLIZIZ != null && FileUtils.LIZJ(strLIZIZ) && VEUtils.getAudioFileInfo(strLIZIZ) != null) {
            musicModel.setPath(strLIZIZ);
            interfaceC1900680zS3.LIZ(musicModel, true);
            return null;
        }
        FileUtils.LJIJI(strLIZIZ);
        InterfaceC1900510zRm interfaceC1900510zRm = this.LIZ;
        String musicId2 = musicModel.getMusicId();
        Intrinsics.checkNotNullExpressionValue(musicId2, "getMusicId(...)");
        return interfaceC1900510zRm.LIZJ(musicId2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS118S1200000_37(strLIZIZ, interfaceC1900680zS3, musicModel, 3), 24), new AConsumerS124S0100000_37((Function1) new ALambdaS510S0200000_37(interfaceC1900680zS3, musicModel, 15), 24));
    }

    public final void LIZIZ(CXStickPointMusic cXStickPointMusic, C1900660zS1 c1900660zS1) {
        String defaultLocalPath;
        String strLIZIZ = C1900550zRq.LIZIZ(cXStickPointMusic, this.LIZ);
        if (cXStickPointMusic != null && cXStickPointMusic.getStickPointMusicAlg() != null) {
            defaultLocalPath = cXStickPointMusic.getStickPointMusicAlg().getDefaultLocalPath();
        } else {
            defaultLocalPath = "";
        }
        if (!FileUtils.LIZJ(strLIZIZ)) {
            c1900660zS1.LIZIZ(cXStickPointMusic, false);
        } else if (TextUtils.isEmpty(defaultLocalPath)) {
            c1900660zS1.LIZIZ(cXStickPointMusic, false);
        } else {
            Task.callInBackground(new ACallableS4S2000000_17(strLIZIZ, defaultLocalPath, 0)).continueWith(new AContinuationS317S0200000_37(cXStickPointMusic, c1900660zS1, 3), Task.UI_THREAD_EXECUTOR);
        }
    }
}
