package com.bytedance.android.live.ktv.common.speech;

import X.C1E4A;
import X.C2577209wd;
import Y.AConsumerS136S0100000_49;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.speech.speechengine.SpeechEngine;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class CoverSpeechRecognizer extends SpeechRecognizer {
    public final Lazy LJJII = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 110));
    public final Lazy LJJIII = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(64));
    public Disposable LJJIIJ;

    @Override // com.bytedance.android.live.ktv.common.speech.SpeechRecognizer, X.InterfaceC644870PBa
    public final void destroyEngine() {
        super.destroyEngine();
        LJJIII();
    }

    @Override // com.bytedance.android.live.ktv.common.speech.SpeechRecognizer
    public final int LJIIJ() {
        return (KtvSettingHelper.LJIL().LJ() * 102400) / 5000;
    }

    @Override // com.bytedance.android.live.ktv.common.speech.SpeechRecognizer
    public final void LJIJJ() {
        ALogger.i("CoverSpeechRecognizer", "onStop");
        LJJIII();
        this.LJIILL = null;
    }

    public final void LJJIII() {
        Disposable disposable;
        Disposable disposable2 = this.LJJIIJ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LJJIIJ) != null) {
            disposable.dispose();
        }
        this.LJJIIJ = null;
    }

    @Override // com.bytedance.android.live.ktv.common.speech.SpeechRecognizer
    public final void LJIJI() {
        ALogger.i("CoverSpeechRecognizer", "onStart");
        LJJIII();
        this.LJJIIJ = Observable.interval(KtvSettingHelper.LJIL().LJIILL(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 87), 37), new AConsumerS136S0100000_49((Function1) AFLambdaS377S0000000_19.get$arr$(46), 37));
    }

    @Override // com.bytedance.android.live.ktv.common.speech.SpeechRecognizer
    public final void LJJII(C1E4A recognitionResult) {
        Intrinsics.checkNotNullParameter(recognitionResult, "recognitionResult");
        this.LJIILL = recognitionResult;
    }

    @Override // com.bytedance.android.live.ktv.common.speech.SpeechRecognizer
    public final void LJIIIZ(ByteBuffer byteBuffer) {
        SpeechEngine speechEngine;
        Integer numValueOf;
        SpeechEngine speechEngine2 = this.LJ;
        SpeechEngine speechEngine3 = this.LJI;
        if (speechEngine2 != null && speechEngine3 != null && byteBuffer != null) {
            if (this.LJIJ.length < LJIIJ()) {
                ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                byteBufferDuplicate.position(0);
                byte[] bArr = new byte[byteBuffer.capacity()];
                byteBufferDuplicate.get(bArr);
                byte[] bArrPlus = ArraysKt___ArraysJvmKt.plus(this.LJIJ, bArr);
                Intrinsics.checkNotNullParameter(bArrPlus, "<set-?>");
                this.LJIJ = bArrPlus;
            }
            if (this.LJIJI && this.LJIJ.length >= ((Number) this.LJJII.getValue()).floatValue()) {
                this.LJIJI = false;
                long jCurrentTimeMillis = System.currentTimeMillis();
                byte[] bArr2 = this.LJIJ;
                byte[] bArrCopyOf = Arrays.copyOf(bArr2, bArr2.length);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                LJIIJJI(jCurrentTimeMillis, speechEngine3, false, bArrCopyOf);
                return;
            }
            if (this.LJIJI || !this.LJIJJ || !((Boolean) this.LJJIII.getValue()).booleanValue() || this.LJIJ.length < LJIIJ()) {
                return;
            }
            this.LJIJJ = false;
            byte[] bArr3 = this.LJIJ;
            byte[] bArrCopyOf2 = Arrays.copyOf(bArr3, bArr3.length);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf2, "copyOf(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("verifySongInfo, displayRecognitionResult : ");
            sb.append(this.LJIILL);
            ALogger.i("CoverSpeechRecognizer", StringBuilderCache.release(sb));
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            C1E4A c1e4a = this.LJIILL;
            if (c1e4a == null) {
                SpeechEngine speechEngine4 = this.LJI;
                if (speechEngine4 == null) {
                    return;
                }
                LJIIJJI(jCurrentTimeMillis2, speechEngine4, false, bArrCopyOf2);
                return;
            }
            if (c1e4a.LJFF > KtvSettingHelper.LJIL().LJIILJJIL()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("has recognize result, similarity: ");
                C1E4A c1e4a2 = this.LJIILL;
                if (c1e4a2 != null) {
                    numValueOf = Integer.valueOf(c1e4a2.LJFF);
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                ALogger.i("CoverSpeechRecognizer", StringBuilderCache.release(sb2));
                return;
            }
            C1E4A c1e4a3 = this.LJIILL;
            if (c1e4a3 == null) {
                return;
            }
            int i = c1e4a3.LIZ;
            if (i != 0) {
                if (i != 1 || (speechEngine = this.LJI) == null) {
                    return;
                }
                LJIIJJI(jCurrentTimeMillis2, speechEngine, true, bArrCopyOf2);
                return;
            }
            SpeechEngine speechEngine5 = this.LJ;
            if (speechEngine5 == null) {
                return;
            }
            LJIIL(jCurrentTimeMillis2, speechEngine5, true, bArrCopyOf2);
        }
    }

    @Override // com.bytedance.android.live.ktv.common.speech.SpeechRecognizer
    public final boolean LJIIIIZZ(C1E4A oldResult, C1E4A newResult) {
        Intrinsics.checkNotNullParameter(oldResult, "oldResult");
        Intrinsics.checkNotNullParameter(newResult, "newResult");
        if (oldResult.LJFF < newResult.LJFF) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.ktv.common.speech.SpeechRecognizer
    public final void LJIILJJIL(byte[] audioByteArray, long j, boolean z) {
        Intrinsics.checkNotNullParameter(audioByteArray, "audioByteArray");
        if (!z) {
            SpeechEngine speechEngine = this.LJ;
            if (speechEngine != null) {
                LJIIL(j, speechEngine, false, audioByteArray);
                return;
            }
            return;
        }
        LJIJ(1, null, false);
    }

    @Override // com.bytedance.android.live.ktv.common.speech.SpeechRecognizer
    public final void LJIILL(byte[] audioByteArray, long j, boolean z) {
        Intrinsics.checkNotNullParameter(audioByteArray, "audioByteArray");
        if (!z) {
            SpeechEngine speechEngine = this.LJ;
            if (speechEngine != null) {
                LJIIL(j, speechEngine, false, audioByteArray);
                return;
            }
            return;
        }
        LJIJ(1, null, false);
    }

    @Override // com.bytedance.android.live.ktv.common.speech.SpeechRecognizer
    public final void LJIILLIIL(byte[] resultByteArray, long j, boolean z) {
        C1E4A c1e4a;
        Intrinsics.checkNotNullParameter(resultByteArray, "resultByteArray");
        if (!z && (c1e4a = this.LJIILJJIL) != null) {
            Intrinsics.checkNotNull(c1e4a);
            LJJI(c1e4a);
        } else {
            LJIJ(0, null, false);
        }
    }

    @Override // com.bytedance.android.live.ktv.common.speech.SpeechRecognizer
    public final boolean LJII(C1E4A recResult, long j, byte[] resultByteArray) {
        C1E4A c1e4a;
        Intrinsics.checkNotNullParameter(recResult, "recResult");
        Intrinsics.checkNotNullParameter(resultByteArray, "resultByteArray");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applyRecognizeResult, songName: ");
        sb.append(recResult.LJII);
        sb.append(", similarity: ");
        sb.append(recResult.LJFF);
        ALogger.i("CoverSpeechRecognizer", StringBuilderCache.release(sb));
        C1E4A c1e4a2 = this.LJIILL;
        if (c1e4a2 != null) {
            Intrinsics.checkNotNull(c1e4a2);
            if (LJIIIIZZ(c1e4a2, recResult)) {
                LJJI(recResult);
            }
            return true;
        }
        int iLJIIJJI = KtvSettingHelper.LJIL().LJIIJJI();
        int i = recResult.LIZ;
        if (i == 1) {
            if (recResult.LJFF < iLJIIJJI) {
                this.LJIILJJIL = recResult;
                SpeechEngine speechEngine = this.LJ;
                if (speechEngine != null) {
                    LJIIL(j, speechEngine, false, resultByteArray);
                }
                return true;
            }
        } else if (i == 0 && (c1e4a = this.LJIILJJIL) != null) {
            int i2 = recResult.LJFF;
            Intrinsics.checkNotNull(c1e4a);
            if (i2 < c1e4a.LJFF) {
                C1E4A c1e4a3 = this.LJIILJJIL;
                Intrinsics.checkNotNull(c1e4a3);
                LJJI(c1e4a3);
                return true;
            }
        }
        LJJI(recResult);
        return true;
    }

    @Override // com.bytedance.android.live.ktv.common.speech.SpeechRecognizer
    public final void LJIJJLI(List<C2577209wd> list, long j, byte[] resultByteArray, boolean z) {
        boolean zLJJ;
        String str;
        Intrinsics.checkNotNullParameter(resultByteArray, "resultByteArray");
        if (list != null) {
            zLJJ = LJJ(list, j, 1, resultByteArray);
            if (zLJJ) {
                return;
            }
        } else {
            zLJJ = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cover response is null, invoke getSongInfoByFp, checkSuccess: ");
        sb.append(zLJJ);
        sb.append(", isVerity: ");
        sb.append(z);
        ALogger.i("CoverSpeechRecognizer", StringBuilderCache.release(sb));
        Map<String, String> map = this.LJJI;
        if (list == null) {
            str = "1003";
        } else {
            str = "1002";
        }
        map.put("cover_error_code", str);
        if (!z) {
            SpeechEngine speechEngine = this.LJ;
            if (speechEngine != null) {
                LJIIL(j, speechEngine, false, resultByteArray);
                return;
            }
            return;
        }
        LJIJ(1, null, false);
    }

    @Override // com.bytedance.android.live.ktv.common.speech.SpeechRecognizer
    public final void LJIL(List<C2577209wd> list, long j, byte[] resultByteArray, boolean z) {
        boolean zLJJ;
        String str;
        C1E4A c1e4a;
        Intrinsics.checkNotNullParameter(resultByteArray, "resultByteArray");
        if (list != null) {
            zLJJ = LJJ(list, j, 0, resultByteArray);
            if (zLJJ) {
                return;
            }
        } else {
            zLJJ = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fp response is null, checkSuccess: ");
        sb.append(zLJJ);
        sb.append(", isVerify: ");
        sb.append(z);
        ALogger.i("CoverSpeechRecognizer", StringBuilderCache.release(sb));
        Map<String, String> map = this.LJJI;
        if (list == null) {
            str = "2003";
        } else {
            str = "2002";
        }
        map.put("fp_error_code", str);
        if (!z && (c1e4a = this.LJIILJJIL) != null) {
            Intrinsics.checkNotNull(c1e4a);
            LJJI(c1e4a);
        } else {
            LJIJ(0, null, false);
        }
    }
}
