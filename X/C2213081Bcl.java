package X;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.cast.common.api.IAppStateListener;
import com.byted.cast.common.api.ISendResultListener;
import com.byted.cast.common.sink.CastInfo;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.liveprocast.ByteCastSinkWrapper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import io.reactivex.Completable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bcl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2213081Bcl implements C0PLW, C07VH {
    public final C2213131Bcq a;
    public final ByteCastSinkWrapper b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C0PLW
    public final C647710PLy LJJLJ() {
        return this.b.LJIIIIZZ;
    }

    @Override // X.C0PLW
    public final String f0() {
        return this.b.LJ;
    }

    @Override // X.C0PLW
    public final String getCurrentScene() {
        return this.b.LIZIZ;
    }

    @Override // X.C0PLW
    public final boolean isConnected() {
        return this.b.LJIIJJI;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1Bcq] */
    public C2213081Bcl() {
        BroadcastService.Companion.getClass();
        ((C1454900nr3) BroadcastService.diComponent).LIZJ();
        this.a = new IAppStateListener() { // from class: X.1Bcq
            @Override // com.byted.cast.common.api.IAppStateListener
            public final boolean disableGetHostAddress() {
                ALogger.d("LiveExternalByteSinkManager", "disableGetHostAddress: true");
                return true;
            }
        };
        this.b = new ByteCastSinkWrapper();
    }

    @Override // X.C0PLW
    public final void G(Function2<? super String, ? super String, Unit> function2) {
        this.b.LIZLLL = function2;
    }

    @Override // X.C0PLW
    public final void LJJIJLIJ(Function0<Unit> function0) {
        this.b.LIZJ = function0;
    }

    @Override // X.C0PLW
    public final void disconnect(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.b.LIZ();
    }

    @Override // X.C0PLW
    public final void LJLLLL(final String msg) {
        boolean z;
        Intrinsics.checkNotNullParameter(msg, "msg");
        ByteCastSinkWrapper byteCastSinkWrapper = this.b;
        byteCastSinkWrapper.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendMessage: ");
        sb.append(msg);
        sb.append(", previousCastInfo == null :  ");
        if (byteCastSinkWrapper.LJIILJJIL == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALogger.d("ByteCastSinkSetup", StringBuilderCache.release(sb));
        CastInfo castInfo = byteCastSinkWrapper.LJIILJJIL;
        if (castInfo != null) {
            byteCastSinkWrapper.LIZJ().LIZ(castInfo, msg, new ISendResultListener() { // from class: X.1Bcj
                @Override // com.byted.cast.common.api.ISendResultListener
                public final /* synthetic */ void onReceive(String str) {
                    ISendResultListener.CC.$default$onReceive(this, str);
                }

                @Override // com.byted.cast.common.api.ISendResultListener
                public final void onSuccess() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("sendMessage success: ");
                    sb2.append(msg);
                    ALogger.i("ByteCastSinkSetup", StringBuilderCache.release(sb2));
                }

                @Override // com.byted.cast.common.api.ISendResultListener
                public final void onFailure(int i, String str) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("sendMessage failed: ");
                    sb2.append(msg);
                    sb2.append(", code: ");
                    sb2.append(i);
                    sb2.append(", message: ");
                    sb2.append(str);
                    ALogger.e("ByteCastSinkSetup", StringBuilderCache.release(sb2));
                }
            });
        }
    }

    @Override // X.C0PLW
    public final Bitmap LLZZZZ(String qrCode) {
        String str;
        Intrinsics.checkNotNullParameter(qrCode, "qrCode");
        ByteCastSinkWrapper byteCastSinkWrapper = this.b;
        byteCastSinkWrapper.getClass();
        if (!TextUtils.isEmpty(qrCode)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(qrCode);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("&scene=");
            if (!TextUtils.isEmpty(byteCastSinkWrapper.LIZIZ)) {
                str = byteCastSinkWrapper.LIZIZ;
            } else {
                str = "douyin_camera";
            }
            sb2.append(str);
            sb2.append("&sourceAPP=aweme&system=android&sys=android");
            sb.append(StringBuilderCache.release(sb2));
            String strRelease = StringBuilderCache.release(sb);
            int iLIZJ = C1621630sBy.LIZJ(165.0f);
            int iLIZJ2 = C1621630sBy.LIZJ(165.0f);
            if (!TextUtils.isEmpty(strRelease)) {
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put(EncodeHintType.CHARACTER_SET, "UTF-8");
                    linkedHashMap.put(EncodeHintType.ERROR_CORRECTION, "L");
                    linkedHashMap.put(EncodeHintType.MARGIN, "0");
                    BitMatrix bitMatrixEncode = new QRCodeWriter().encode(strRelease, BarcodeFormat.QR_CODE, iLIZJ, iLIZJ2, linkedHashMap);
                    int[] iArr = new int[iLIZJ * iLIZJ2];
                    for (int i = 0; i < iLIZJ2; i++) {
                        for (int i2 = 0; i2 < iLIZJ; i2++) {
                            if (bitMatrixEncode.get(i2, i)) {
                                iArr[(i * iLIZJ) + i2] = -16777216;
                            } else {
                                iArr[(i * iLIZJ) + i2] = -1;
                            }
                        }
                    }
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iLIZJ, iLIZJ2, Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.setPixels(iArr, 0, iLIZJ, 0, 0, iLIZJ, iLIZJ2);
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.bro.liveprocast.ut.QRCodeUtils", "createQRCodeBitmap", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                        ALogger.e("QRCodeUtils", "createQRCodeBitmap error");
                    }
                }
            }
        }
        return null;
    }

    @Override // X.C0PLW
    public final void LJJJJJ(String liveMode, InterfaceC2213151Bcs listener) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ByteCastSinkWrapper byteCastSinkWrapper = this.b;
        byteCastSinkWrapper.getClass();
        CopyOnWriteArraySet<InterfaceC2213151Bcs> copyOnWriteArraySet = byteCastSinkWrapper.LJFF.get(liveMode);
        if (copyOnWriteArraySet != null) {
            copyOnWriteArraySet.remove(listener);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unregisterFrameAvailableListener ");
        sb.append(liveMode);
        ALogger.d("ByteCastSinkSetup", StringBuilderCache.release(sb));
    }

    @Override // X.C0PLW
    public final void LJJJLZIJ(String liveMode, InterfaceC646430PHa listener) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ByteCastSinkWrapper byteCastSinkWrapper = this.b;
        byteCastSinkWrapper.getClass();
        CopyOnWriteArraySet<InterfaceC646430PHa> copyOnWriteArraySet = byteCastSinkWrapper.LJII.get(liveMode);
        if (copyOnWriteArraySet != null) {
            copyOnWriteArraySet.remove(listener);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unregisterSinkDataListener ");
        sb.append(liveMode);
        ALogger.d("ByteCastSinkSetup", StringBuilderCache.release(sb));
    }

    @Override // X.C0PLW
    public final void LJLIIIL(String liveMode, InterfaceC2213031Bcg listener) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unregisterSinkConnectionListener: ");
        sb.append(listener);
        ALogger.i("ByteCastService", StringBuilderCache.release(sb));
        CopyOnWriteArraySet<InterfaceC2213031Bcg> copyOnWriteArraySet = this.b.LJI.get(liveMode);
        if (copyOnWriteArraySet != null) {
            copyOnWriteArraySet.remove(listener);
        }
    }

    @Override // X.C0PLW
    public final void LJJJJIZL(String liveMode, InterfaceC646430PHa listener) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ByteCastSinkWrapper byteCastSinkWrapper = this.b;
        byteCastSinkWrapper.getClass();
        if (!byteCastSinkWrapper.LJII.containsKey(liveMode)) {
            byteCastSinkWrapper.LJII.put(liveMode, new CopyOnWriteArraySet<>());
        }
        CopyOnWriteArraySet<InterfaceC646430PHa> copyOnWriteArraySet = byteCastSinkWrapper.LJII.get(liveMode);
        if (copyOnWriteArraySet != null) {
            copyOnWriteArraySet.add(listener);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerSinkDataListener ");
        sb.append(liveMode);
        ALogger.d("ByteCastSinkSetup", StringBuilderCache.release(sb));
    }

    @Override // X.C0PLW
    public final void LJJLIL(String liveMode, InterfaceC2213031Bcg listener) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.b.LJI.containsKey(liveMode)) {
            this.b.LJI.put(liveMode, new CopyOnWriteArraySet<>());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerSinkConnectionListener: ");
        CopyOnWriteArraySet<InterfaceC2213031Bcg> copyOnWriteArraySet = this.b.LJI.get(liveMode);
        if (copyOnWriteArraySet != null) {
            boolValueOf = Boolean.valueOf(copyOnWriteArraySet.contains(listener));
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        ALogger.i("ByteCastService", StringBuilderCache.release(sb));
        CopyOnWriteArraySet<InterfaceC2213031Bcg> copyOnWriteArraySet2 = this.b.LJI.get(liveMode);
        if (copyOnWriteArraySet2 != null) {
            copyOnWriteArraySet2.add(listener);
        }
    }

    @Override // X.C0PLW
    public final void f1(String liveMode, InterfaceC2213151Bcs listener) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ByteCastSinkWrapper byteCastSinkWrapper = this.b;
        byteCastSinkWrapper.getClass();
        if (!byteCastSinkWrapper.LJFF.containsKey(liveMode)) {
            byteCastSinkWrapper.LJFF.put(liveMode, new CopyOnWriteArraySet<>());
        }
        CopyOnWriteArraySet<InterfaceC2213151Bcs> copyOnWriteArraySet = byteCastSinkWrapper.LJFF.get(liveMode);
        if (copyOnWriteArraySet != null) {
            copyOnWriteArraySet.add(listener);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerFrameAvailableListener ");
        sb.append(liveMode);
        ALogger.d("ByteCastSinkSetup", StringBuilderCache.release(sb));
    }

    public final void LIZIZ(String str, String str2, boolean z) {
        if (z) {
            this.b.LIZLLL(str, this.a, str2);
        } else {
            if (this.b.LJIIJJI) {
                return;
            }
            if (Intrinsics.areEqual(str, "external_camera")) {
                this.b.LIZ();
            }
            this.b.LIZLLL(str, this.a, str2);
        }
    }

    @Override // X.C0PLW
    public final void LLJZ(final String scene, final String str, final boolean z) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (Intrinsics.areEqual(new SSettingKey<Boolean>() { // from class: X.0Op3
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue(), Boolean.TRUE)) {
            Completable.fromAction(new Action() { // from class: X.1Bcp
                @Override // io.reactivex.functions.Action
                public final void run() {
                    ALogger.i("ByteCastService", "initSink async");
                    this.a.LIZIZ(scene, str, z);
                }
            }).subscribeOn(Schedulers.io()).subscribe();
        } else {
            LIZIZ(scene, str, z);
        }
    }
}
