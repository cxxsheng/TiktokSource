package X;

import X.C1375850lnY;
import X.C1375870lna;
import X.C1375920lnf;
import X.C1376040lnr;
import X.C1376340loL;
import X.C1376350loM;
import X.C1376360loN;
import X.C1376500lob;
import X.C1376520lod;
import X.C1376530loe;
import X.C1376540lof;
import X.C1377720lqZ;
import X.C1G59;
import X.C1ITR;
import X.C2268221DjV;
import X.C438850H2q;
import X.C540660L2f;
import X.C745600T6l;
import X.C760700Tlx;
import X.C969960bEt;
import X.C970010bEy;
import X.InterfaceC1375820lnV;
import X.InterfaceC755700Tdt;
import X.InterfaceC970000bEx;
import Y.AConsumerS116S0100000_29;
import android.app.Application;
import android.graphics.Bitmap;
import android.util.Size;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.shortvideo.aigc.exception.AigcException;
import com.ss.android.ugc.aweme.shortvideo.aigc.manager.AigcEcgMonitor;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.task.AigcTaskType;
import com.ss.android.ugc.aweme.tools.infini.erase.EditEraseComponent$performErase$4;
import com.ss.android.ugc.aweme.tools.infini.erase.utils.EditEraseSwitch;
import com.ss.android.ugc.effectmanager.common.utils.FileUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS11S1200100_29;
import kotlin.jvm.internal.ALambdaS173S0101000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lnW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375830lnW {
    public final String LIZ;
    public Disposable LIZIZ;

    public C1375830lnW(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ = creationId;
    }

    public final void LIZ(final int i, final Function1 mask, final C1375920lnf c1375920lnf, HashMap perf, final EditEraseComponent$performErase$4 onEraseListener) {
        Intrinsics.checkNotNullParameter(mask, "mask");
        Intrinsics.checkNotNullParameter(perf, "perf");
        Intrinsics.checkNotNullParameter(onEraseListener, "onEraseListener");
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        final String strLIZJ = AigcEcgMonitor.LIZJ("tool_performance_erase_result", false, null, 10);
        final HashMap map = new HashMap();
        map.putAll(perf);
        this.LIZIZ = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.logic.EraseResultManager$reqEraseResult$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<C1375870lna> emitter) {
                Size size;
                String str;
                boolean z;
                String autoReqJson;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                Application applicationLIZIZ = C2268221DjV.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
                if (!C438850H2q.LIZ(applicationLIZIZ)) {
                    emitter.onError(new AigcException(-2, "当前网络不可用"));
                    return;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Function1<Size, Bitmap> function1 = mask;
                C1375920lnf c1375920lnf2 = c1375920lnf;
                if (c1375920lnf2 != null) {
                    size = c1375920lnf2.LJIIIIZZ;
                } else {
                    size = null;
                }
                Bitmap bitmapInvoke = function1.invoke(size);
                if (bitmapInvoke == null) {
                    emitter.onError(new Throwable("Invalid Param maskBitmap is null"));
                    return;
                }
                String strLIZ = C1375850lnY.LIZ(this.LIZ, String.valueOf(System.currentTimeMillis()));
                boolean zLJII = C540660L2f.LJII(100, Bitmap.CompressFormat.JPEG, bitmapInvoke, new File(strLIZ));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("saveMask: ");
                sb.append(zLJII);
                sb.append(", maskPath: ");
                sb.append(strLIZ);
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
                C1376040lnr c1376040lnr = C1376040lnr.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("EraseResultManager");
                sb2.append(": ");
                sb2.append(msg);
                C1G59.LJIILIIL(c1376040lnr, StringBuilderCache.release(sb2));
                if (zLJII) {
                    FileUtils fileUtils = FileUtils.INSTANCE;
                    if (fileUtils.checkFileExists(strLIZ)) {
                        HashMap<String, Object> perfInfo = map;
                        Intrinsics.checkNotNullParameter(perfInfo, "perfInfo");
                        perfInfo.put("create_mask_cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
                        C1375920lnf c1375920lnf3 = c1375920lnf;
                        if (c1375920lnf3 != null) {
                            str = c1375920lnf3.LIZJ;
                        } else {
                            str = null;
                        }
                        int dilateSize = 0;
                        if (str != null && str.length() != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!z && fileUtils.checkFileExists(str)) {
                            Size size2 = c1375920lnf.LJII;
                            int width = size2.getWidth();
                            int height = size2.getHeight();
                            if (width > 0 && height > 0) {
                                C1376340loL c1376340loL = new C1376340loL(null);
                                AigcTaskType aigcTaskType = AigcTaskType.ERASE_RESULT;
                                Intrinsics.checkNotNullParameter(aigcTaskType, "aigcTaskType");
                                c1376340loL.LIZ = aigcTaskType;
                                ArrayList materials = CollectionsKt__CollectionsKt.arrayListOf(new C1377720lqZ(str), new C1377720lqZ(strLIZ));
                                Intrinsics.checkNotNullParameter(materials, "materials");
                                c1376340loL.LIZIZ = materials;
                                c1376340loL.LIZLLL = new C1376520lod(new C1376530loe("ai_erase"), new C1376540lof(C760700Tlx.LIZ(this.LIZ), c1375920lnf.LJIIIIZZ), new C1376500lob(C760700Tlx.LIZ(this.LIZ)));
                                if (i != 1) {
                                    if (EditEraseSwitch.LIZ().getDilateSize() >= 0) {
                                        dilateSize = EditEraseSwitch.LIZ().getDilateSize();
                                    } else {
                                        dilateSize = 3;
                                    }
                                }
                                int iLIZIZ = EditEraseSwitch.LIZIZ();
                                int iLIZIZ2 = EditEraseSwitch.LIZIZ();
                                String quality = EditEraseSwitch.LIZ().getQuality();
                                boolean uploadMaskInBinary = EditEraseSwitch.LIZ().getUploadMaskInBinary();
                                if (i != 1 ? (autoReqJson = EditEraseSwitch.LIZ().getAutoReqJson()) == null : (autoReqJson = EditEraseSwitch.LIZ().getManualReqJson()) == null) {
                                    autoReqJson = "";
                                }
                                c1376340loL.LIZJ = new C1376350loM(dilateSize, iLIZIZ, iLIZIZ2, quality, size2, uploadMaskInBinary, autoReqJson, 32);
                                c1376340loL.LJ = new C745600T6l("tool_performance_erase_result", strLIZJ, map);
                                C1376360loN c1376360loNLIZ = c1376340loL.LIZ();
                                InterfaceC755700Tdt interfaceC755700TdtLJIIL = C2268221DjV.LIZ().LJIIL();
                                final InterfaceC1375820lnV<C1375870lna> interfaceC1375820lnV = onEraseListener;
                                interfaceC755700TdtLJIIL.LIZJ(c1376360loNLIZ, new C1ITR<C969960bEt>() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.logic.EraseResultManager$reqEraseResult$1.1
                                    @Override // X.C1ITR
                                    public final void onProgress(int i2) {
                                        if (!emitter.isDisposed() && i2 <= 100) {
                                            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS173S0101000_29(interfaceC1375820lnV, (InterfaceC1375820lnV<C1375870lna>) i2, 9));
                                        }
                                    }

                                    @Override // X.C1ITR
                                    public final void LIZ(C969960bEt data) {
                                        Intrinsics.checkNotNullParameter(data, "data");
                                        InterfaceC970000bEx interfaceC970000bEx = data.LIZJ;
                                        if (interfaceC970000bEx != null) {
                                            C1375870lna c1375870lna = ((C970010bEy) interfaceC970000bEx).LIZ;
                                            if (!emitter.isDisposed()) {
                                                emitter.onNext(c1375870lna);
                                                emitter.onComplete();
                                                return;
                                            }
                                            return;
                                        }
                                        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.IAigcCoreRet.EraseRet");
                                    }

                                    @Override // X.C1ITR
                                    public final void onFail(int i2, String errorMsg) {
                                        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                                        if (emitter.isDisposed()) {
                                            return;
                                        }
                                        emitter.onError(new AigcException(i2, errorMsg));
                                    }
                                });
                                return;
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("Invalid Param: outputWidth: ");
                            sb3.append(width);
                            sb3.append(", outputHeight: ");
                            sb3.append(height);
                            emitter.onError(new AigcException(-3, StringBuilderCache.release(sb3)));
                            return;
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("Invalid Param: sourcePath: ");
                        sb4.append(str);
                        emitter.onError(new AigcException(-3, StringBuilderCache.release(sb4)));
                        return;
                    }
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("Invalid Param, maskPath: ");
                sb5.append(strLIZ);
                emitter.onError(new Throwable(StringBuilderCache.release(sb5)));
            }
        }).timeout(10L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS11S1200100_29(jCurrentTimeMillis, (long) map, (HashMap<String, Object>) onEraseListener, (InterfaceC1375820lnV<C1375870lna>) strLIZJ, (String) 1), 131), new AConsumerS116S0100000_29((Function1) new ALambdaS11S1200100_29(jCurrentTimeMillis, (long) map, (HashMap<String, Object>) onEraseListener, (InterfaceC1375820lnV<C1375870lna>) strLIZJ, (String) 2), 131));
    }
}
