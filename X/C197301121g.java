package X;

import X.C197301121g;
import X.C444930HQa;
import Y.AConsumerS126S0100000_39;
import android.util.Pair;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.common.UnslidableTaskExecutor;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.resource.UnslidableGeckoHelper;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS262S0300000_39;
import kotlin.jvm.internal.ALambdaS29S2200000_39;
import kotlin.jvm.internal.ALambdaS313S0300000_39;
import kotlin.jvm.internal.ALambdaS82S1000000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.121g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197301121g {
    public static int LIZ;
    public static Function0<Unit> LIZIZ;
    public static Function1<? super String, Unit> LIZJ;

    public static boolean LIZIZ(List list, Function1 predicate) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((Boolean) predicate.invoke(it.next())).booleanValue()) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0Rs5, java.lang.Runnable] */
    public static void LIZ(String resChannel, String cdnUrl, Function0 onSuccess, final Function1 onFailure) {
        Intrinsics.checkNotNullParameter(resChannel, "resChannel");
        Intrinsics.checkNotNullParameter(cdnUrl, "cdnUrl");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ?? r2 = new Runnable() { // from class: X.0Rs5
            public CallbackRunnable _d_p;
            public final /* synthetic */ long c = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

            @Override // java.lang.Runnable
            public final void run() {
                if (!booleanRef.element) {
                    Function1<String, Unit> function1 = onFailure;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("download timeout ");
                    sb.append(this.c);
                    function1.invoke(StringBuilderCache.release(sb));
                    booleanRef.element = true;
                    C197301121g.LIZ = 1;
                }
            }
        };
        UnslidableTaskExecutor.LIZ(r2);
        LIZIZ = new ALambdaS313S0300000_39(booleanRef, (Ref.BooleanRef) r2, (Runnable) onSuccess, (Function0<Unit>) 32);
        final ALambdaS262S0300000_39 aLambdaS262S0300000_39 = new ALambdaS262S0300000_39(booleanRef, (Ref.BooleanRef) r2, (Runnable) onFailure, (Function1<? super String, Unit>) 26);
        LIZJ = aLambdaS262S0300000_39;
        int i = LIZ;
        if (i != 0) {
            if (i == 1) {
                Function0<Unit> function0 = LIZIZ;
                Lazy lazy = UnslidableGeckoHelper.LIZ;
                if (GeckoUtils.checkExist(UnslidableGeckoHelper.LIZ(), resChannel)) {
                    C444930HQa.LIZ("UnscrollResDownloader", "res exist, needn't waste time to download");
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    return;
                }
                Observable.just("io").subscribeOn(Schedulers.io()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS29S2200000_39(resChannel, cdnUrl, function0, aLambdaS262S0300000_39, 2), 130), new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(213), 130));
                return;
            }
            return;
        }
        final Function0<Unit> function02 = LIZIZ;
        Lazy lazy2 = UnslidableGeckoHelper.LIZ;
        GeckoClient geckoClientInitGeckoXMultiClient = GeckoUtils.initGeckoXMultiClient();
        if (geckoClientInitGeckoXMultiClient != null) {
            HashMap map = new HashMap();
            final ArrayList arrayList = new ArrayList();
            if (!GeckoUtils.checkExist(UnslidableGeckoHelper.LIZ(), resChannel)) {
                arrayList.add(new CheckRequestBodyModel.TargetChannel(resChannel));
            }
            map.put(UnslidableGeckoHelper.LIZ(), arrayList);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("download res by gecko, ");
            sb.append(System.currentTimeMillis());
            sb.append(", channel [");
            sb.append(arrayList);
            sb.append(']');
            C444930HQa.LIZ("UnscrollResDownloader", StringBuilderCache.release(sb));
            if (arrayList.isEmpty()) {
                if (function02 == null) {
                    return;
                }
                function02.invoke();
                return;
            } else {
                GeckoUpdateListener geckoUpdateListener = new GeckoUpdateListener() { // from class: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.resource.UnslidableResDownloader$downloadByGecko$geckoUpdateListener$1
                    public String LIZ = "";
                    public boolean LIZIZ;

                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onUpdateFinish() {
                        C444930HQa.LIZ("UnscrollResDownloader", "some channel update finish, ignore");
                    }

                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onUpdating(String str) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("some channel updating: ");
                        sb2.append(str);
                        C444930HQa.LIZ("UnscrollResDownloader", StringBuilderCache.release(sb2));
                    }

                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onLocalNewestVersion(LocalPackageModel localPackageModel) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onLocalNewestVersion ");
                        sb2.append(localPackageModel);
                        C444930HQa.LIZ("UnscrollResDownloader", StringBuilderCache.release(sb2));
                        C197301121g.LIZIZ(arrayList, new ALambdaS915S0100000_31(localPackageModel, 175));
                        if (arrayList.isEmpty() && !this.LIZIZ) {
                            C444930HQa.LIZ("UnscrollResDownloader", "update success, real update channels empty ");
                            Function0<Unit> function03 = function02;
                            if (function03 != null) {
                                function03.invoke();
                            }
                        }
                    }

                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onActivateFail(UpdatePackage updatePackage, Throwable th) {
                        String message;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onActivateFail, ");
                        sb2.append(updatePackage);
                        sb2.append(", ");
                        String message2 = null;
                        if (th != null) {
                            message = th.getMessage();
                        } else {
                            message = null;
                        }
                        sb2.append(message);
                        C444930HQa.LIZJ("UnscrollResDownloader", StringBuilderCache.release(sb2), th);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(this.LIZ);
                        sb3.append("|onActivateFail, ");
                        sb3.append(updatePackage);
                        sb3.append(", ");
                        if (th != null) {
                            message2 = th.getMessage();
                        }
                        sb3.append(message2);
                        this.LIZ = StringBuilderCache.release(sb3);
                    }

                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map2, Throwable th) {
                        String message;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onCheckServerVersionFail, ");
                        sb2.append(map2);
                        sb2.append(", ");
                        String message2 = null;
                        if (th != null) {
                            message = th.getMessage();
                        } else {
                            message = null;
                        }
                        sb2.append(message);
                        C444930HQa.LIZJ("UnscrollResDownloader", StringBuilderCache.release(sb2), th);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(this.LIZ);
                        sb3.append("|onCheckServerVersionFail, ");
                        sb3.append(map2);
                        sb3.append(", ");
                        if (th != null) {
                            message2 = th.getMessage();
                        }
                        sb3.append(message2);
                        this.LIZ = StringBuilderCache.release(sb3);
                        if (!this.LIZIZ) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("check server version failed, msg: ");
                            sb4.append(this.LIZ);
                            C444930HQa.LIZJ("UnscrollResDownloader", StringBuilderCache.release(sb4), th);
                            Function1<String, Unit> function1 = aLambdaS262S0300000_39;
                            if (function1 != null) {
                                function1.invoke(this.LIZ);
                            }
                            this.LIZIZ = true;
                        }
                    }

                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onDownloadFail(UpdatePackage updatePackage, Throwable th) {
                        String message;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onDownloadFail, ");
                        sb2.append(updatePackage);
                        sb2.append(", ");
                        String message2 = null;
                        if (th != null) {
                            message = th.getMessage();
                        } else {
                            message = null;
                        }
                        sb2.append(message);
                        C444930HQa.LIZJ("UnscrollResDownloader", StringBuilderCache.release(sb2), th);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(this.LIZ);
                        sb3.append("|onDownloadFail, ");
                        sb3.append(updatePackage);
                        sb3.append(", ");
                        if (th != null) {
                            message2 = th.getMessage();
                        }
                        sb3.append(message2);
                        this.LIZ = StringBuilderCache.release(sb3);
                    }

                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onUpdateFailed(String str, Throwable th) {
                        String message;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onUpdateFailed, ");
                        sb2.append(str);
                        sb2.append(", e: ");
                        String message2 = null;
                        if (th != null) {
                            message = th.getMessage();
                        } else {
                            message = null;
                        }
                        sb2.append(message);
                        C444930HQa.LIZJ("UnscrollResDownloader", StringBuilderCache.release(sb2), th);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(this.LIZ);
                        sb3.append("|onUpdateFailed, ");
                        sb3.append(str);
                        sb3.append(", e: ");
                        if (th != null) {
                            message2 = th.getMessage();
                        }
                        sb3.append(message2);
                        this.LIZ = StringBuilderCache.release(sb3);
                        if (!this.LIZIZ) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("finish failed, realUpdateChannels not empty ");
                            sb4.append(arrayList);
                            sb4.append(", msg: ");
                            sb4.append(this.LIZ);
                            C444930HQa.LIZIZ("UnscrollResDownloader", StringBuilderCache.release(sb4));
                            Function1<String, Unit> function1 = aLambdaS262S0300000_39;
                            if (function1 != null) {
                                function1.invoke(this.LIZ);
                            }
                            this.LIZIZ = true;
                        }
                    }

                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onUpdateSuccess(String str, long j) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onUpdateSuccess, ");
                        sb2.append(str);
                        sb2.append(", ");
                        sb2.append(j);
                        C444930HQa.LIZ("UnscrollResDownloader", StringBuilderCache.release(sb2));
                        C197301121g.LIZIZ(arrayList, new ALambdaS82S1000000_31(str, 9));
                        if (arrayList.isEmpty() && !this.LIZIZ) {
                            C444930HQa.LIZ("UnscrollResDownloader", "update success, real update channels empty ");
                            Function0<Unit> function03 = function02;
                            if (function03 != null) {
                                function03.invoke();
                            }
                        }
                    }

                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onCheckRequestIntercept(int i2, Map<String, List<Pair<String, Long>>> map2, Throwable th) {
                        String message;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onCheckRequestIntercept, ");
                        sb2.append(i2);
                        sb2.append(", ");
                        sb2.append(map2);
                        sb2.append(", ");
                        String message2 = null;
                        if (th != null) {
                            message = th.getMessage();
                        } else {
                            message = null;
                        }
                        sb2.append(message);
                        C444930HQa.LIZJ("UnscrollResDownloader", StringBuilderCache.release(sb2), th);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(this.LIZ);
                        sb3.append("|onCheckRequestIntercept, ");
                        sb3.append(i2);
                        sb3.append(", ");
                        sb3.append(map2);
                        sb3.append(", ");
                        if (th != null) {
                            message2 = th.getMessage();
                        }
                        sb3.append(message2);
                        this.LIZ = StringBuilderCache.release(sb3);
                    }
                };
                OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
                optionCheckUpdateParams.setEnableThrottle(false);
                optionCheckUpdateParams.setListener(geckoUpdateListener);
                geckoClientInitGeckoXMultiClient.checkUpdateMulti("default", map, optionCheckUpdateParams);
                return;
            }
        }
        aLambdaS262S0300000_39.invoke("failed to create gecko client");
    }
}
