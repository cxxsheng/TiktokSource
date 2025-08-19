package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEAudioWavePointInfo;
import com.ss.android.ttve.nativePort.TEAudioWavePointReceivedListener;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.android.editor.track.utils.VEUtils$getWaveArray$2;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* renamed from: X.0KVr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C522840KVr {
    public static final HashMap<String, float[]> LIZ = new HashMap<>();

    public static List LIZ(int i) {
        float[] fArr = {0.15f, 0.3f, 0.5f, 0.8f, 0.4f, 0.65f, 0.25f, 0.4f, 0.5f, 0.25f};
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(new Pair(Long.valueOf(i2 * 33), Float.valueOf(fArr[i2 % 10])));
        }
        return arrayList;
    }

    public static Object LIZIZ(int i, String str, Continuation continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new VEUtils$getWaveArray$2(str, i, null), continuation);
    }

    public static Observable LIZJ(final int i, final VEUtils.VEAudioFileInfo audioInfo, final String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(audioInfo, "audioInfo");
        Observable observableObserveOn = Observable.create(new ObservableOnSubscribe() { // from class: X.0KdR
            public final /* synthetic */ boolean LIZLLL = false;

            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<C0LW8> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(path);
                sb.append(i);
                final String strRelease = StringBuilderCache.release(sb);
                HashMap<String, float[]> map = C522840KVr.LIZ;
                if (map.get(strRelease) != null) {
                    float[] fArr = map.get(strRelease);
                    Intrinsics.checkNotNull(fArr);
                    float[] fArr2 = map.get(strRelease);
                    Intrinsics.checkNotNull(fArr2);
                    it.onNext(new C0LW8(0, fArr2.length - 1, true, fArr));
                    it.onComplete();
                    return;
                }
                int i2 = i;
                final float[] fArr3 = new float[i2];
                final boolean z = this.LIZLLL;
                TEAudioWavePointReceivedListener tEAudioWavePointReceivedListener = new TEAudioWavePointReceivedListener() { // from class: X.0KdS
                    @Override // com.ss.android.ttve.nativePort.TEAudioWavePointReceivedListener
                    public final boolean onAudioWavePointReceived(VEAudioWavePointInfo vEAudioWavePointInfo) {
                        float[] fArr4;
                        if (vEAudioWavePointInfo == null || (fArr4 = vEAudioWavePointInfo.waveDataL) == null) {
                            return false;
                        }
                        float[] fArr5 = fArr3;
                        long j = vEAudioWavePointInfo.startPoint;
                        System.arraycopy(fArr4, 0, fArr5, (int) j, (((int) vEAudioWavePointInfo.endPoint) - ((int) j)) + 1);
                        if (z) {
                            it.onNext(new C0LW8((int) vEAudioWavePointInfo.startPoint, (int) vEAudioWavePointInfo.endPoint, vEAudioWavePointInfo.isFinished, fArr3));
                        } else {
                            boolean z2 = vEAudioWavePointInfo.isFinished;
                            if (z2) {
                                it.onNext(new C0LW8(0, r1.length - 1, z2, fArr3));
                            }
                        }
                        if (vEAudioWavePointInfo.isFinished) {
                            C522840KVr.LIZ.put(strRelease, fArr3);
                        }
                        return !vEAudioWavePointInfo.isFinished;
                    }
                };
                String str = path;
                VEUtils.VEAudioFileInfo vEAudioFileInfo = audioInfo;
                if (VEUtils.getMusicWaveDataAsync(str, i2, tEAudioWavePointReceivedListener, "", 0, vEAudioFileInfo.duration * 1000, Math.min(vEAudioFileInfo.channelSize, 2), 0) != 0) {
                    it.onError(new Exception("getWaveArrayStream failed"));
                } else {
                    it.onComplete();
                }
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
