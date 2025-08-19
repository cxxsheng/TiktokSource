package Y;

import X.AbstractC1867680yap;
import X.AbstractC1867800yb1;
import X.C1776050wD2;
import X.C1867690yaq;
import X.C1875330ynA;
import X.C1900570zRs;
import X.C1900580zRt;
import X.C1914680zod;
import X.InterfaceC1875320yn9;
import X.InterfaceC1875460ynN;
import X.InterfaceC1878920ysx;
import Y.ACallableS130S0200000_37;
import bolts.Task;
import cn.everphoto.core.cvinfo.logic.EffectPlatformModelConfig;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.AssetVector;
import com.bytedance.ilasdk.jni.ExtraFrameDelegate;
import com.bytedance.ilasdk.jni.FaceVector;
import com.bytedance.ilasdk.jni.LongVector;
import com.bytedance.ilasdk.jni.ModelType;
import com.bytedance.ilasdk.jni.ScanPriority;
import com.bytedance.ilasdk.jni.ScanResult;
import com.bytedance.ilasdk.jni.ScanScene;
import com.bytedance.ilasdk.jni.StringIntMap;
import com.bytedance.ilasdk.jni.StringVector;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.collect.opt.PreReqSubTabHelper;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.IFetchModelListener;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class AOSubscribeS778S0100000_37 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<String> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS778S0100000_37(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$3(AOSubscribeS778S0100000_37 aOSubscribeS778S0100000_37, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        PreReqSubTabHelper preReqSubTabHelper = (PreReqSubTabHelper) aOSubscribeS778S0100000_37.l0;
        preReqSubTabHelper.getClass();
        C1914680zod c1914680zod = preReqSubTabHelper.LIZLLL;
        if (c1914680zod != null) {
            emitter.onNext(c1914680zod);
            return;
        }
        Throwable th = preReqSubTabHelper.LJ;
        if (th != null) {
            emitter.onError(th);
        } else {
            preReqSubTabHelper.LIZJ = emitter;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0ynM] */
    public static final void subscribe$0(AOSubscribeS778S0100000_37 aOSubscribeS778S0100000_37, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EffectPlatformModelConfig effectPlatformModelConfig = (EffectPlatformModelConfig) aOSubscribeS778S0100000_37.l0;
        InterfaceC1875460ynN interfaceC1875460ynN = effectPlatformModelConfig.LIZIZ;
        String[] strArr = (String[]) effectPlatformModelConfig.LIZ.toArray(new String[0]);
        final EffectPlatformModelConfig effectPlatformModelConfig2 = (EffectPlatformModelConfig) aOSubscribeS778S0100000_37.l0;
        interfaceC1875460ynN.LJI(strArr, new IFetchModelListener() { // from class: X.0ynM
            @Override // com.ss.android.ugc.effectmanager.IFetchModelListener
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("config ");
                sb.append(effectPlatformModelConfig2.LIZJ);
                sb.append(" fail");
                C1876530yp6.LIZ("MomentSDK", StringBuilderCache.release(sb));
                it.onError(e);
            }

            @Override // com.ss.android.ugc.effectmanager.IFetchModelListener
            public final void onSuccess(String[] requirements) {
                Intrinsics.checkNotNullParameter(requirements, "requirements");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("config ");
                sb.append(ArraysKt___ArraysKt.toList(requirements));
                sb.append(" success");
                C1876530yp6.LIZ("MomentSDK", StringBuilderCache.release(sb));
                it.onNext("");
                it.onComplete();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0yn8] */
    public static final void subscribe$1(AOSubscribeS778S0100000_37 aOSubscribeS778S0100000_37, final ObservableEmitter it) {
        C1875330ynA this$0 = (C1875330ynA) aOSubscribeS778S0100000_37.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1875320yn9 interfaceC1875320yn9 = this$0.LIZ;
        Object[] array = this$0.LIZIZ.toArray(new String[0]);
        if (array != null) {
            interfaceC1875320yn9.LJFF((String[]) array, new IFetchModelListener() { // from class: X.0yn8
                @Override // com.ss.android.ugc.effectmanager.IFetchModelListener
                public final void onFailed(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    C1874860ymP.LIZIZ("algorithm_model_manager ", Intrinsics.stringPlus("fetch algorithm model config failed, error msg: ", e.getMessage()));
                    it.onError(e);
                }

                @Override // com.ss.android.ugc.effectmanager.IFetchModelListener
                public final void onSuccess(String[] requirements) {
                    Intrinsics.checkNotNullParameter(requirements, "requirements");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetch algorithm model config ");
                    sb.append(ArraysKt___ArraysKt.toList(requirements));
                    sb.append(" success");
                    C1874860ymP.LIZJ("algorithm_model_manager ", StringBuilderCache.release(sb));
                    it.onNext("");
                    it.onComplete();
                }
            });
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0ynh] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0ysv] */
    public static final void subscribe$2(AOSubscribeS778S0100000_37 aOSubscribeS778S0100000_37, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C1900570zRs c1900570zRs = ((C1900580zRt) aOSubscribeS778S0100000_37.l0).LIZLLL;
        final ?? r1 = new InterfaceC1878920ysx() { // from class: X.0ynh
            @Override // X.InterfaceC1878920ysx
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                emitter.onError(new IllegalStateException("algorithm download failed"));
            }

            @Override // X.InterfaceC1878920ysx
            public final void onSuccess(String[] requirements) {
                Intrinsics.checkNotNullParameter(requirements, "requirements");
                emitter.onNext(Boolean.TRUE);
                emitter.onComplete();
            }
        };
        c1900570zRs.getClass();
        final ?? r2 = new InterfaceC1878920ysx() { // from class: X.0ysv
            @Override // X.InterfaceC1878920ysx
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Task.call(new ACallableS130S0200000_37(e, r1, 0), Task.UI_THREAD_EXECUTOR);
            }

            @Override // X.InterfaceC1878920ysx
            public final void onSuccess(String[] requirements) {
                Intrinsics.checkNotNullParameter(requirements, "requirements");
                Task.call(new ACallableS130S0200000_37(requirements, r1, 1), Task.UI_THREAD_EXECUTOR);
            }
        };
        DownloadableModelSupport.getInstance().fetchResourcesNeededByRequirements(new String[]{"VideoMontage"}, new IFetchModelListener() { // from class: X.0ysw
            @Override // com.ss.android.ugc.effectmanager.IFetchModelListener
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                InterfaceC1878920ysx interfaceC1878920ysx = r2;
                if (interfaceC1878920ysx != null) {
                    interfaceC1878920ysx.onFailed(e);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.IFetchModelListener
            public final void onSuccess(String[] requirements) {
                Intrinsics.checkNotNullParameter(requirements, "requirements");
                InterfaceC1878920ysx interfaceC1878920ysx = r2;
                if (interfaceC1878920ysx != null) {
                    interfaceC1878920ysx.onSuccess(requirements);
                }
            }
        });
    }

    public static final void subscribe$4(AOSubscribeS778S0100000_37 aOSubscribeS778S0100000_37, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final ArrayList arrayList = new ArrayList();
        ILASDKImpl iLASDKImpl = C1776050wD2.LIZ;
        iLASDKImpl.getClass();
        AssetVector assetVector = (AssetVector) aOSubscribeS778S0100000_37.l0;
        C1867690yaq c1867690yaq = new C1867690yaq(ScanScene.ScanSceneBeautify);
        c1867690yaq.LIZ(ModelType.kTTFace);
        ScanPriority scanPriority = ScanPriority.kScanPriHeight;
        Intrinsics.checkNotNullParameter(scanPriority, "scanPriority");
        c1867690yaq.setPriority_(scanPriority);
        c1867690yaq.setStrategy_(false);
        c1867690yaq.LIZIZ(false);
        c1867690yaq.setSync_asset_(false);
        c1867690yaq.setExtra_frame_(new ExtraFrameDelegate() { // from class: X.0yam
            @Override // com.bytedance.ilasdk.jni.ExtraFrameDelegate
            public final LongVector ExtraFrame(long j) {
                long j2;
                long j3;
                if (j <= 0) {
                    LongVector longVectorExtraFrame = super.ExtraFrame(j);
                    Intrinsics.checkNotNullExpressionValue(longVectorExtraFrame, "ExtraFrame(...)");
                    return longVectorExtraFrame;
                }
                LongVector longVector = new LongVector();
                longVector.add((Long) 0L);
                if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                    j2 = 1000;
                } else {
                    j2 = j / 9;
                }
                if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                    j3 = (j / 1000) + 1;
                } else {
                    j3 = 10;
                }
                for (long j4 = 1; j4 < j3; j4++) {
                    longVector.add(Long.valueOf(j4 * j2));
                }
                return longVector;
            }
        });
        iLASDKImpl.LIZJ(assetVector, c1867690yaq, new AbstractC1867680yap() { // from class: X.0yat
            @Override // X.AbstractC1867680yap
            public final void LIZ(int i, int i2, int i3, Asset asset, ScanResult scanResult, boolean z, boolean z2) {
                FaceVector faces_;
                if (scanResult != null && (faces_ = scanResult.getFaces_()) != null) {
                    arrayList.add(faces_);
                }
            }
        }, new AbstractC1867800yb1() { // from class: X.0Qd2
            @Override // X.AbstractC1867800yb1
            public final void LIZ(int i, StringVector result, StringIntMap failed) {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(failed, "failed");
                it.onNext(new Pair<>(arrayList, result));
                it.onComplete();
            }
        });
    }
}
