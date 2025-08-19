package com.bytedance.android.gamecp.business.orderdownload.order.cache;

import X.C11LO;
import X.C19533811Nt;
import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

/* loaded from: classes35.dex */
public final class GameOrderTriggerDownloadRecordCacheImpl {
    public static final GameOrderTriggerDownloadRecordCacheImpl LIZ = new GameOrderTriggerDownloadRecordCacheImpl();
    public static final Lazy LIZIZ;
    public static final Set<String> LIZJ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(136));
        LIZIZ = lazy;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LIZJ = linkedHashSet;
        if (C19533811Nt.LJI()) {
            String string = ((SharedPreferences) lazy.getValue()).getString("game_ids", "");
            C11LO.LIZ("TriggerDownloadCache", "gameIdString:" + string);
            if (string != null && string.length() != 0) {
                try {
                    Set set = (Set) new Gson().fromJson(string, Set.class);
                    C11LO.LIZ("TriggerDownloadCache", "gameSetFromSp:" + set);
                    if (set != null && !set.isEmpty()) {
                        linkedHashSet.addAll(set);
                        C11LO.LIZ("TriggerDownloadCache", "合并后SP:" + linkedHashSet);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.ca.GameOrderTriggerDownloadRecordCacheImpl", "pre", "java/lang/Exception", ProfileManager.VERSION);
                    C11LO.LIZIZ("TriggerDownloadCache", "preload from sp:", e);
                }
            }
        }
    }

    public final synchronized boolean LIZ(String str) {
        if (str != null) {
            if (str.length() != 0) {
                if (!LIZJ.contains(str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
