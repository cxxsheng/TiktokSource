package com.baichuan.nb_trade.trade;

import X.C1241030iI6;
import X.C1278940jHF;
import X.C21689719no;
import X.C21690019nr;
import X.C21690519nw;
import X.C21691019o1;
import X.C21691219o3;
import X.C21691819o9;
import X.C21691919oA;
import android.app.Application;
import android.text.TextUtils;
import com.baichuan.nb_trade.core.AlibcTradeInitCallback;
import com.baichuan.nb_trade.core.GlobalStatusEnum;
import com.baichuan.nb_trade.model.ConfigDO;
import com.baichuan.nb_trade.trade.AlibcMiniTradeSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTHitBuilders;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes41.dex */
public class AlibcMiniTradeSDK {
    public static C21691819o9 initResult;
    public static List<AlibcTradeInitCallback> pendingInitCallbacks = Collections.synchronizedList(new ArrayList());
    public static C21691919oA initState = new C21691919oA();

    public static void b(final AlibcTradeInitCallback alibcTradeInitCallback) {
        int i = C1278940jHF.LIZ;
        C21691219o3.LIZIZ = GlobalStatusEnum.INIT_SDK_STATUS.getStatus();
        initState.LIZ = 2;
        C1241030iI6 c1241030iI6LIZ = C1241030iI6.LIZ();
        c1241030iI6LIZ.LIZ.post(new Runnable() { // from class: X.19nz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IOException {
                alibcTradeInitCallback.onSuccess();
                Iterator<AlibcTradeInitCallback> it = AlibcMiniTradeSDK.pendingInitCallbacks.iterator();
                while (it.hasNext()) {
                    it.next().onSuccess();
                }
                AlibcMiniTradeSDK.pendingInitCallbacks.clear();
                AlibcMiniTradeSDK.b(true, 0);
            }
        });
    }

    public static boolean a(final AlibcTradeInitCallback alibcTradeInitCallback) {
        int i = initState.LIZ;
        if (i == 1) {
            pendingInitCallbacks.add(alibcTradeInitCallback);
            return false;
        }
        if (i != 2) {
            return true;
        }
        C1241030iI6 c1241030iI6LIZ = C1241030iI6.LIZ();
        c1241030iI6LIZ.LIZ.post(new Runnable() { // from class: X.19o5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                alibcTradeInitCallback.onSuccess();
            }
        });
        return false;
    }

    public static void a(final AlibcTradeInitCallback alibcTradeInitCallback, final C21691819o9 c21691819o9) {
        int i = C1278940jHF.LIZ;
        initState.LIZ = 3;
        C21691219o3.LIZIZ = GlobalStatusEnum.INIT_SDK_FAIL.getStatus();
        C1241030iI6 c1241030iI6LIZ = C1241030iI6.LIZ();
        c1241030iI6LIZ.LIZ.post(new Runnable() { // from class: X.19ny
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IOException {
                C21691819o9 c21691819o92 = c21691819o9;
                if (c21691819o92 == null) {
                    c21691819o92 = new C21691819o9();
                    c21691819o92.LIZ = 0;
                    c21691819o92.LIZIZ = "未知错误";
                }
                alibcTradeInitCallback.onFailure(c21691819o92.LIZ, c21691819o92.LIZIZ);
                Iterator<AlibcTradeInitCallback> it = AlibcMiniTradeSDK.pendingInitCallbacks.iterator();
                while (it.hasNext()) {
                    it.next().onFailure(c21691819o92.LIZ, c21691819o92.LIZIZ);
                }
                AlibcMiniTradeSDK.pendingInitCallbacks.clear();
                AlibcMiniTradeSDK.b(false, c21691819o92.LIZ);
            }
        });
    }

    public static synchronized void asyncInit(final Application application, final AlibcTradeInitCallback alibcTradeInitCallback) {
        if (!a(alibcTradeInitCallback)) {
            return;
        }
        initState.LIZ = 1;
        C1241030iI6 c1241030iI6LIZ = C1241030iI6.LIZ();
        c1241030iI6LIZ.LIZJ.post(new Runnable() { // from class: X.19o2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AlibcMiniTradeSDK.b(application, alibcTradeInitCallback);
            }
        });
    }

    public static void b(boolean z, int i) throws IOException {
        int i2 = C1278940jHF.LIZ;
        HashMap map = new HashMap();
        String str = C21690519nw.LIZ;
        if (!TextUtils.isEmpty(str)) {
            map.put("appkey", str);
        }
        String str2 = "0";
        String str3 = C21690519nw.LJFF;
        map.put("ttid", String.format("2014_%s_%s@baichuan_android_%s", "0", C21690519nw.LIZ, str3));
        map.put("sdkType", "lite");
        if (z) {
            str2 = ProfileManager.VERSION;
        }
        map.put("isSuccess", str2);
        map.put("errorCode", String.valueOf(i));
        C21689719no c21689719noLIZIZ = C21689719no.LIZIZ();
        String str4 = C21691219o3.LIZ;
        c21689719noLIZIZ.getClass();
        C21689719no.LIZ(str4, map);
        C21689719no c21689719noLIZIZ2 = C21689719no.LIZIZ();
        c21689719noLIZIZ2.getClass();
        ConfigDO configDOLIZ = C21690019nr.LIZIZ().LIZ();
        if (configDOLIZ == null) {
            C21691019o1.LIZ().getClass();
            configDOLIZ = (ConfigDO) C21691019o1.LIZIZ();
            if (configDOLIZ == null) {
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config ul: ");
        sb.append(configDOLIZ.getUtUpload());
        StringBuilderCache.release(sb);
        if (configDOLIZ.getUtUpload() > 0 && c21689719noLIZIZ2.LIZ) {
            UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder("80001");
            HashMap map2 = new HashMap();
            map2.put("model", "lite_trade");
            map2.put("version", str3);
            uTCustomHitBuilder.setProperties(map2);
            UTAnalytics.getInstance().getTracker("19").send(uTCustomHitBuilder.build());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(android.app.Application r9, com.baichuan.nb_trade.core.AlibcTradeInitCallback r10) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baichuan.nb_trade.trade.AlibcMiniTradeSDK.b(android.app.Application, com.baichuan.nb_trade.core.AlibcTradeInitCallback):void");
    }
}
