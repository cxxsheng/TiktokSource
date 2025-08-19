package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.base.api.internal.BaseInvCallerUtil;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.origin.OriginHelper;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.0IrR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C483820IrR {
    public static final Map<Class<? extends IpcInterface>, WeakReference<? extends IpcInterface>> LIZ = new ConcurrentHashMap();

    public static LinkedHashSet<String> LIZ() {
        List<String> favoriteSetList;
        try {
            favoriteSetList = LIZIZ().getFavoriteSetList();
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.br.inn2", "gfavse", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("InnerHostProcessBridge", "getFavoriteSetList ipc fail", e);
            favoriteSetList = null;
        }
        if (favoriteSetList != null && !favoriteSetList.isEmpty()) {
            return new LinkedHashSet<>(favoriteSetList);
        }
        return new LinkedHashSet<>();
    }

    public static MainInnerIpcProvider LIZIZ() {
        IpcInterface ipcInterfaceCreate;
        Map<Class<? extends IpcInterface>, WeakReference<? extends IpcInterface>> map = LIZ;
        synchronized (map) {
            WeakReference weakReference = (WeakReference) ((ConcurrentHashMap) map).get(MainInnerIpcProvider.class);
            if (weakReference != null && weakReference.get() != null) {
                ipcInterfaceCreate = (IpcInterface) weakReference.get();
            } else {
                ipcInterfaceCreate = BaseInvCallerUtil.getIpcDelegate().getMainBdpIPC().create(MainInnerIpcProvider.class);
                ((ConcurrentHashMap) map).put(MainInnerIpcProvider.class, new WeakReference(ipcInterfaceCreate));
            }
        }
        return (MainInnerIpcProvider) ipcInterfaceCreate;
    }

    public static String LIZJ(String str) {
        String platformSession = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            platformSession = LIZIZ().getPlatformSession(str);
            return platformSession;
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.br.inn2", "gpla1ses", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("InnerHostProcessBridge", "getPlatformSession ipc fail", e);
            return platformSession;
        }
    }

    public static String LIZLLL(String str, String str2) {
        try {
            return LIZIZ().getSpData("MiniAppSpData", str, str2);
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.br.inn2", "gspd", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("InnerHostProcessBridge", "getSpData ipc fail", e);
            return null;
        }
    }

    public static void LJFF(String str, final boolean z, BdpAppContext bdpAppContext) {
        final String strAddOriginIfNeeded;
        final String appId = null;
        if (bdpAppContext == null) {
            strAddOriginIfNeeded = null;
        } else {
            strAddOriginIfNeeded = ((OriginHelper) bdpAppContext.getService(OriginHelper.class)).addOriginIfNeeded(str);
            appId = bdpAppContext.getAppInfo().getAppId();
        }
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0IrP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C483820IrR.LIZIZ().jumpToAppFromOpenSchema(strAddOriginIfNeeded, appId, z);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0118 A[EDGE_INSN: B:39:0x0118->B:28:0x0118 BREAK  A[LOOP:0: B:15:0x00a4->B:40:0x00a4], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(final android.content.Context r19, final java.lang.String r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C483820IrR.LJI(android.content.Context, java.lang.String, java.lang.String):void");
    }

    public static void LJII(final String str, final String str2, final boolean z, final boolean z2, final boolean z3) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0IrQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C483820IrR.LIZIZ().updateJumpList(str, str2, z, z2, z3);
            }
        });
    }

    public static void LJ(final String str, final BdpAppContext bdpAppContext, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final boolean z, final boolean z2, final boolean z3) {
        JSONObject originJson;
        if (BdpPool.isOnMain()) {
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0IrS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C483820IrR.LJ(str, bdpAppContext, str2, str3, str4, str5, str6, str7, z, z2, z3);
                }
            });
            return;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (bdpAppContext != null && (originJson = ((OriginHelper) bdpAppContext.getService(OriginHelper.class)).getOriginJson()) != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(originJson);
        }
        LIZIZ().jumpTpApp(str, str2, str3, str4, str5, str6, z ? 1 : 0, z2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str7, z3);
    }
}
