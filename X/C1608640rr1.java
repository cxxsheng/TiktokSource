package X;

import Y.AActionS415S0200000_32;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.net.Uri;
import com.bytedance.android.livesdk.config.PerformanceTestSettings;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.gecko.offline.OfflineFactory;
import com.bytedance.android.livesdk.interactivity.api.base.utils.InteractivityOpt;
import com.bytedance.android.livesdk.interactivity.like.DiggWidget;
import com.bytedance.android.livesdk.interactivity.like.utils.DoubleLikeUtils;
import com.bytedance.android.livesdk.utils.AbiHelper;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* renamed from: X.0rr1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1608640rr1 extends AbstractC1608940rrV {
    public Bitmap LIZ;
    public boolean LIZIZ;
    public Disposable LIZJ;
    public Disposable LIZLLL;
    public int LJ;
    public int LJFF;
    public final /* synthetic */ DiggWidget LJI;

    public final C1608970rrY LIZ() {
        C1608970rrY c1608970rrY = this.LJI.d;
        if (!(c1608970rrY instanceof InterfaceC1608730rrA)) {
            return null;
        }
        return c1608970rrY;
    }

    public final boolean LIZIZ() {
        boolean zBooleanValue;
        DataCenter dataCenter;
        Boolean bool;
        if (C1609240rrz.LIZ.getValue().LIZ() && (dataCenter = this.LJI.dataCenter) != null && (bool = (Boolean) dataCenter.get("cmd_notify_web_dialog_status", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (((Boolean) this.LJI.U.getValue()).booleanValue() && AbiHelper.inst().isHostAbi32()) {
            zBooleanValue = true;
        }
        if (!this.LJI.L.LIZLLL() || !this.LJI.L.LIZ() || this.LJI.V0.LIZ || zBooleanValue) {
            return false;
        }
        return true;
    }

    public C1608640rr1(DiggWidget diggWidget) {
        this.LJI = diggWidget;
        new ArrayList();
    }

    public final void LJ(Bitmap avatarBitmap, Bitmap normalBitmap) {
        Intrinsics.checkNotNullParameter(avatarBitmap, "avatarBitmap");
        Intrinsics.checkNotNullParameter(normalBitmap, "normalBitmap");
        if (!LIZIZ() || PerformanceTestSettings.TEST_DISABLE_DIGG.getValue().booleanValue() || this.LJI.V0.LIZIZ) {
            return;
        }
        float fLIZJ = C1621630sBy.LIZJ(34.0f) + (Random.Default.nextInt(-32, 32) / 2);
        PointF pointF = new PointF(fLIZJ, C1621630sBy.LIZJ(192.0f));
        PointF pointF2 = new PointF(fLIZJ, C1621630sBy.LIZJ(112.0f));
        C1608970rrY c1608970rrYLIZ = LIZ();
        if (c1608970rrYLIZ != null) {
            c1608970rrYLIZ.LIZJ(avatarBitmap, normalBitmap, pointF, pointF2, 3);
        }
    }

    public final void LIZJ(int i, boolean z) {
        this.LIZIZ = z;
        if (z) {
            if (LIZIZ() && !PerformanceTestSettings.TEST_DISABLE_DIGG.getValue().booleanValue()) {
                Disposable disposable = this.LIZJ;
                if (disposable != null) {
                    disposable.dispose();
                }
                int i2 = DoubleLikeUtils.LIZ;
                Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0ZpJ
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<Pair<Uri, Uri>> emitter) {
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        OfflineFactory offlineFactory = OfflineFactory.INSTANCE;
                        String str = DoubleLikeUtils.LJIIL;
                        File bigFile = offlineFactory.getBigFile(str);
                        String str2 = DoubleLikeUtils.LJIIJJI;
                        File bigFile2 = offlineFactory.getBigFile(str2);
                        if (bigFile != null && bigFile2 != null) {
                            emitter.onNext(new Pair<>(Uri.fromFile(bigFile), Uri.fromFile(bigFile2)));
                        } else {
                            emitter.onNext(new Pair<>(Uri.parse(str), Uri.parse(str2)));
                        }
                        emitter.onComplete();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                this.LIZJ = Disposables.LIZ(new AActionS415S0200000_32(observableCreate.subscribeOn(Schedulers.io()).onErrorReturn(new AFunctionS464S0100000_32(new Function1<Throwable, Pair<? extends Uri, ? extends Uri>>() { // from class: com.bytedance.android.livesdk.interactivity.like.DiggWidget$FlowController$showDoubleLikeAtmosphere$loadFileDisposable$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Pair<? extends Uri, ? extends Uri> invoke(Throwable th) {
                        Throwable it = th;
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new Pair<>(null, null);
                    }
                }, 31)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this.LJI, 754), 351)), this.LJI, 18));
            }
            if (LIZIZ()) {
                Disposable disposable2 = this.LIZLLL;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                this.LJ = i;
                this.LIZLLL = Observable.interval(300L, TimeUnit.MILLISECONDS).filter(new C1608810rrI(new ALambdaS916S0100000_32(this, 755))).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, this.LJI, 215), 351));
                return;
            }
            return;
        }
        Disposable disposable3 = this.LIZJ;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        Disposable disposable4 = this.LIZLLL;
        if (disposable4 == null) {
            return;
        }
        disposable4.dispose();
    }

    public final void LJFF(Bitmap avatarBitmap, Bitmap normalBitmap) {
        PointF pointF;
        PointF pointF2;
        Intrinsics.checkNotNullParameter(avatarBitmap, "avatarBitmap");
        Intrinsics.checkNotNullParameter(normalBitmap, "normalBitmap");
        if (!LIZIZ() || PerformanceTestSettings.TEST_DISABLE_DIGG.getValue().booleanValue()) {
            return;
        }
        if (this.LIZIZ) {
            this.LJ++;
            return;
        }
        Random.Default r4 = Random.Default;
        if (r4.nextInt(1, 100) < ((Number) InteractivityOpt.LIZJ(new SSettingKey<Float>() { // from class: X.0rrC
            {
                Float.valueOf(0.3f);
            }
        })).floatValue() * 100) {
            return;
        }
        float fLIZ = InteractivityOpt.LIZ(34.0f) + (r4.nextInt(-32, 32) / 2);
        if (!this.LJI.isRunOnLivePreview()) {
            pointF = new PointF(fLIZ, InteractivityOpt.LIZ(192.0f));
        } else {
            pointF = new PointF(fLIZ, InteractivityOpt.LIZ(218.0f) - (C1608980rrZ.LIZ(2).LIZIZ * 0.5f));
        }
        if (!this.LJI.isRunOnLivePreview()) {
            pointF2 = new PointF(fLIZ, InteractivityOpt.LIZ(112.0f));
        } else {
            pointF2 = new PointF(fLIZ, InteractivityOpt.LIZ(98.0f) - (C1608980rrZ.LIZ(2).LIZIZ * 0.5f));
        }
        if (!this.LJI.isRunOnLivePreview()) {
            DiggWidget diggWidget = this.LJI;
            if (!diggWidget.V0.LIZIZ && !this.LIZIZ) {
                if (diggWidget.x == 1) {
                    this.LJFF = r4.nextInt(2, 5);
                }
                if (Math.abs(this.LJI.x - this.LJFF) < 2) {
                    this.LJFF += r4.nextInt(2, 5);
                    C1608970rrY c1608970rrYLIZ = LIZ();
                    if (c1608970rrYLIZ != null) {
                        c1608970rrYLIZ.LIZJ(avatarBitmap, normalBitmap, pointF, pointF2, 1);
                        return;
                    }
                    return;
                }
            }
        }
        C1608970rrY c1608970rrYLIZ2 = LIZ();
        if (c1608970rrYLIZ2 == null) {
            return;
        }
        c1608970rrYLIZ2.LIZLLL(normalBitmap, pointF, pointF2, 2, 0L);
    }

    public final void LIZLLL(int i, long j, Bitmap bitmap) {
        int i2;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (PerformanceTestSettings.TEST_DISABLE_DIGG.getValue().booleanValue()) {
            return;
        }
        float fLIZJ = C1621630sBy.LIZJ(34.0f) + (Random.Default.nextInt(-32, 32) / 2);
        PointF pointF = new PointF(fLIZJ, C1621630sBy.LIZJ(192.0f));
        PointF pointF2 = new PointF(fLIZJ + i, C1621630sBy.LIZJ(112.0f));
        if (this.LJI.f6626Y) {
            i2 = 5;
        } else {
            i2 = 4;
        }
        C1608970rrY c1608970rrYLIZ = LIZ();
        if (c1608970rrYLIZ != null) {
            c1608970rrYLIZ.LIZLLL(bitmap, pointF, pointF2, i2, j);
        }
    }
}
