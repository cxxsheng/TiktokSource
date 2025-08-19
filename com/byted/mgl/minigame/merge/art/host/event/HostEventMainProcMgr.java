package com.byted.mgl.minigame.merge.art.host.event;

import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfo;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.process.manager.base.LaunchBindInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class HostEventMainProcMgr {
    public static final HostEventMainProcMgr INSTANCE = new HostEventMainProcMgr();
    public static final ConcurrentHashMap<String, List<String>> mHostEventNameMap = new ConcurrentHashMap<>();

    public final void hostProcessRemoveHostEventListener(String appUniqueId, String str) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        ConcurrentHashMap<String, List<String>> concurrentHashMap = mHostEventNameMap;
        synchronized (concurrentHashMap) {
            if (str == null) {
                concurrentHashMap.remove(appUniqueId);
                return;
            }
            String strCheckAndModifyEventNName = HostEventUtils.checkAndModifyEventNName(str);
            List<String> list = concurrentHashMap.get(appUniqueId);
            if (list == null) {
                return;
            }
            list.remove(strCheckAndModifyEventNName);
            if (list.isEmpty()) {
                concurrentHashMap.remove(appUniqueId);
            }
        }
    }

    public final void hostProcessAddHostEventListener(String appUniqueId, String eventName) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (TextUtils.isEmpty(eventName)) {
            return;
        }
        String finalEventName = HostEventUtils.checkAndModifyEventNName(eventName);
        ConcurrentHashMap<String, List<String>> concurrentHashMap = mHostEventNameMap;
        synchronized (concurrentHashMap) {
            List<String> listSynchronizedList = concurrentHashMap.get(appUniqueId);
            if (listSynchronizedList == null) {
                listSynchronizedList = Collections.synchronizedList(new ArrayList());
                Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "this");
                concurrentHashMap.put(appUniqueId, listSynchronizedList);
            }
            if (listSynchronizedList.contains(finalEventName)) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(finalEventName, "finalEventName");
            listSynchronizedList.add(finalEventName);
        }
    }

    public final void dispatchHostEvent(String eventName, JSONObject jSONObject) {
        final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (TextUtils.isEmpty(eventName)) {
            return;
        }
        final String strCheckAndModifyEventNName = HostEventUtils.checkAndModifyEventNName(eventName);
        ArrayList arrayList = new ArrayList();
        ConcurrentHashMap<String, List<String>> concurrentHashMap = mHostEventNameMap;
        synchronized (concurrentHashMap) {
            for (Map.Entry<String, List<String>> entry : concurrentHashMap.entrySet()) {
                Intrinsics.checkNotNullExpressionValue(entry, "mHostEventNameMap.entries");
                String key = entry.getKey();
                for (String str : entry.getValue()) {
                    if (TextUtils.equals(str, strCheckAndModifyEventNName)) {
                        arrayList.add(new Pair(key, str));
                    }
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            if (!TextUtils.isEmpty((CharSequence) pair.first)) {
                Object obj = pair.first;
                Intrinsics.checkNotNullExpressionValue(obj, "pair.first");
                Object obj2 = MiniGameLaunchInfoPool.LIZ;
                MiniGameLaunchInfo[] miniGameLaunchInfoArr = MiniGameLaunchInfoPool.LJIIIZ;
                int length = miniGameLaunchInfoArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    MiniGameLaunchInfo miniGameLaunchInfo = miniGameLaunchInfoArr[i];
                    LaunchBindInfo curBindInfo = miniGameLaunchInfo.getCurBindInfo();
                    if (curBindInfo != null && Intrinsics.areEqual(curBindInfo.uniqueId, obj)) {
                        String str2 = miniGameLaunchInfo.LIZ().processIdentity;
                        final String str3 = (String) pair.first;
                        BdpLogger.d("InnerMiniAppProcessBridge", "in main process dispatchHostEventToMiniApp to child process");
                        final MiniGameLaunchInfo miniGameLaunchInfoLJIIJ = MiniGameLaunchInfoPool.LJIIJ(str2);
                        if (miniGameLaunchInfoLJIIJ == null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("processInfo is null! ");
                            sb.append(str2);
                            DebugUtil.logOrThrow("InnerMiniAppProcessBridge", StringBuilderCache.release(sb));
                        } else {
                            if (jSONObject == null) {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject());
                            } else {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            }
                            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0IqR
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    ((MiniAppInnerIpcProvider) miniGameLaunchInfoLJIIJ.getProcessMonitor().getBdpIpc().create(MiniAppInnerIpcProvider.class)).dispatchHostEventToMiniApp(strCheckAndModifyEventNName, str3, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                }
                            });
                        }
                    } else {
                        i++;
                    }
                }
            }
        }
    }
}
