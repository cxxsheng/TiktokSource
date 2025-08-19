package X;

import X.C0KG9;
import X.C2186281Aad;
import android.graphics.Bitmap;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.ies.ui_for_d.api.ProfileNaviService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.services.clonex.IGeckoLoader;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KG9, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KG9 {
    public static Boolean LIZ;

    public static void LIZ(Function1 function1, Function2 function2) {
        final String[] channels = C502940JhB.LIZ;
        final ALambdaS896S0100000_12 aLambdaS896S0100000_12 = new ALambdaS896S0100000_12(function2, (Function2<? super String, ? super String, Unit>) 75);
        final ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(function1, (Function1<? super Bitmap, Unit>) BalanceExecutionNormalLow.ID);
        Intrinsics.checkNotNullParameter(channels, "channels");
        ThreadPoolHelper.getBackgroundExecutor().submit(new Runnable() { // from class: com.bytedance.ies.ui_for_d.downlaod.GeckoMutilDownloader$onDownload$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String[] channels2 = channels;
                final ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(aLambdaS896S0100000_12, (Function1<? super String, Unit>) 75);
                final ALambdaS886S0100000_2 aLambdaS886S0100000_22 = new ALambdaS886S0100000_2(aLambdaS886S0100000_2, (Function1<? super Bitmap, Unit>) 161);
                Intrinsics.checkNotNullParameter(channels2, "channels");
                C2186281Aad.LIZ("loadMutilResFromGecko -- start----");
                IGeckoLoader iGeckoLoader = ProfileNaviService.LJIIL;
                if (iGeckoLoader != null) {
                    ArrayList arrayList = new ArrayList();
                    for (String str : channels2) {
                        if (!iGeckoLoader.checkChannel(str)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("loadMutilResFromGecko: the ");
                            sb.append(str);
                            sb.append(" need to download");
                            C2186281Aad.LIZ(StringBuilderCache.release(sb));
                            arrayList.add(new CheckRequestBodyModel.TargetChannel(str));
                        }
                    }
                    final AtomicInteger atomicInteger = new AtomicInteger(arrayList.size());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("loadMutiGecko channelReqCnt = ");
                    sb2.append(atomicInteger.get());
                    C2186281Aad.LIZ(StringBuilderCache.release(sb2));
                    if (!arrayList.isEmpty()) {
                        C0KG9.LIZ = Boolean.TRUE;
                        String accessKey = iGeckoLoader.getAccessKey();
                        GeckoClient geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(accessKey);
                        HashMap map = new HashMap();
                        OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
                        optionCheckUpdateParams.setEnableRetry(true);
                        optionCheckUpdateParams.setEnableDownloadAutoRetry(true);
                        optionCheckUpdateParams.setEnableThrottle(false);
                        optionCheckUpdateParams.setChannelUpdatePriority(3);
                        optionCheckUpdateParams.setListener(new GeckoUpdateListener() { // from class: X.0cMR
                            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                            public final void onDownloadFail(UpdatePackage updatePackage, Throwable th) {
                                String channel;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("loadMutiGecko onDownloadFail = ");
                                if (updatePackage != null) {
                                    channel = updatePackage.getChannel();
                                } else {
                                    channel = null;
                                }
                                sb3.append(channel);
                                C2186281Aad.LIZ(StringBuilderCache.release(sb3));
                                aLambdaS886S0100000_22.invoke(th);
                            }

                            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                            public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
                                String channel;
                                super.onUpdateSuccess(updatePackage, j);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("loadMutiGecko success = ");
                                if (updatePackage != null) {
                                    channel = updatePackage.getChannel();
                                } else {
                                    channel = null;
                                }
                                sb3.append(channel);
                                C2186281Aad.LIZ(StringBuilderCache.release(sb3));
                                if (atomicInteger.decrementAndGet() <= 0) {
                                    aLambdaS847S0100000_16.invoke();
                                }
                            }
                        });
                        map.put(accessKey, arrayList);
                        C2186281Aad.LIZ("loadMutiGecko checkUpdateMulti ");
                        if (geckoClientFromRegister != null) {
                            geckoClientFromRegister.checkUpdateMulti((String) null, map, optionCheckUpdateParams);
                            return;
                        }
                        return;
                    }
                    C0KG9.LIZ = Boolean.FALSE;
                    aLambdaS847S0100000_16.invoke();
                }
            }
        });
    }
}
