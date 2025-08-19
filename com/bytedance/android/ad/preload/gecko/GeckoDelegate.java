package com.bytedance.android.ad.preload.gecko;

import X.C1561050qcG;
import X.C1561140qcP;
import X.C1561240qcZ;
import X.C1561370qcm;
import X.C1561420qcr;
import X.InterfaceC1561150qcQ;
import Y.ARunnableS367S0100000_31;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class GeckoDelegate {
    public static final ConcurrentHashMap<InterfaceC1561150qcQ, C1561140qcP<Pair<String, C1561370qcm>>> LIZIZ = new ConcurrentHashMap<>();
    public final InterfaceC1561150qcQ LIZ;

    public GeckoDelegate(InterfaceC1561150qcQ configService) {
        Intrinsics.checkNotNullParameter(configService, "configService");
        this.LIZ = configService;
    }

    public final String LIZIZ(String channelName) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        if (TextUtils.isEmpty(channelName)) {
            return null;
        }
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.LIZ.getContext()), "offlineX");
        if (StringsKt__StringsKt.indexOf$default((CharSequence) channelName, "/", 0, false, 6, (Object) null) == 0) {
            strSubstring = channelName.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
        } else {
            strSubstring = channelName;
        }
        if (StringsKt__StringsKt.lastIndexOf$default((CharSequence) channelName, "/", 0, false, 6, (Object) null) == channelName.length() - 1) {
            strSubstring = channelName.substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) channelName, "/", 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        return ResLoadUtils.getChannelPath(file, C1561050qcG.LIZ(), strSubstring);
    }

    public final void LIZ(String str, C1561370qcm geckoXListener) {
        long j;
        C1561140qcP<Pair<String, C1561370qcm>> c1561140qcPPutIfAbsent;
        Intrinsics.checkNotNullParameter(geckoXListener, "geckoXListener");
        if (str == null) {
            return;
        }
        C1561420qcr config = this.LIZ.getConfig();
        if (config == null) {
            j = -1;
        } else {
            j = config.LIZLLL;
        }
        C1561240qcZ.LIZ("Gecko", Intrinsics.stringPlus("checkUpdate delay: ", Long.valueOf(j)));
        long j2 = 0;
        if (j >= 0) {
            ConcurrentHashMap<InterfaceC1561150qcQ, C1561140qcP<Pair<String, C1561370qcm>>> concurrentHashMap = LIZIZ;
            InterfaceC1561150qcQ interfaceC1561150qcQ = this.LIZ;
            C1561140qcP<Pair<String, C1561370qcm>> c1561140qcP = concurrentHashMap.get(interfaceC1561150qcQ);
            if (c1561140qcP == null && (c1561140qcPPutIfAbsent = concurrentHashMap.putIfAbsent(interfaceC1561150qcQ, (c1561140qcP = new C1561140qcP<>(this.LIZ, new ALambdaS915S0100000_31(this, 0))))) != null) {
                c1561140qcP = c1561140qcPPutIfAbsent;
            }
            C1561140qcP<Pair<String, C1561370qcm>> c1561140qcP2 = c1561140qcP;
            Pair<String, C1561370qcm> pair = TuplesKt.to(str, geckoXListener);
            synchronized (c1561140qcP2) {
                if (c1561140qcP2.LIZLLL.isEmpty()) {
                    TransmitHandler transmitHandler = c1561140qcP2.LIZJ;
                    ARunnableS367S0100000_31 aRunnableS367S0100000_31 = new ARunnableS367S0100000_31(c1561140qcP2, 8);
                    C1561420qcr config2 = c1561140qcP2.LIZ.getConfig();
                    if (config2 != null) {
                        j2 = config2.LIZLLL;
                    }
                    transmitHandler.postDelayed(aRunnableS367S0100000_31, j2);
                }
                c1561140qcP2.LIZLLL.add(pair);
            }
            return;
        }
        GeckoClient geckoClientLIZLLL = C1561050qcG.LIZLLL(this.LIZ);
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        CheckRequestBodyModel.TargetChannel targetChannel = new CheckRequestBodyModel.TargetChannel();
        targetChannel.channelName = str;
        arrayList.add(targetChannel);
        map.put(C1561050qcG.LIZ(), arrayList);
        geckoClientLIZLLL.checkUpdateMulti(map, geckoXListener);
    }
}
