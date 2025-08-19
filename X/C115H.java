package X;

import Y.ACallableS59S0101000_38;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.framework.storage.util.SceneType;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.storage.model.LocalUserBasicStruct;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.115H, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C115H {
    public static boolean LIZ;
    public static final ConcurrentHashMap<SceneType, Integer> LIZIZ = new ConcurrentHashMap<>();
    public static final Map<SceneType, List<Observer<Integer>>> LIZJ = new LinkedHashMap();
    public static final C115J LIZLLL;
    public static final PsmIdentifier LJ;
    public static final C115K LJFF;

    static {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.115J
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    if (msg.what == 100) {
                        C115M c115m = SceneType.Companion;
                        int i = msg.getData().getInt("scene_type");
                        c115m.getClass();
                        SceneType sceneTypeLIZ = C115M.LIZ(i);
                        int i2 = msg.getData().getInt("status");
                        if (sceneTypeLIZ != null) {
                            C115H.LJFF(sceneTypeLIZ, i2);
                        }
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "FetchBasicUserManager_<clinit>_handler");
        LIZLLL = (C115J) transmitHandler;
        LJ = new PsmIdentifier(20229, 1);
        LJFF = C115K.a;
    }

    public static boolean LJ(String str) {
        return TextUtils.equals(str, AccountProxyService.userService().getCurSecUserId());
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000d, code lost:
    
        r1 = 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZJ(com.ss.android.ugc.aweme.framework.storage.util.SceneType r3) {
        /*
            java.lang.String r0 = "sceneType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.util.concurrent.ConcurrentHashMap<com.ss.android.ugc.aweme.framework.storage.util.SceneType, java.lang.Integer> r2 = X.C115H.LIZIZ
            java.lang.Object r1 = r2.get(r3)
            if (r1 != 0) goto L19
            r0 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r2.putIfAbsent(r3, r1)
            if (r0 == 0) goto L19
            r1 = r0
        L19:
            java.lang.String r0 = "getOrPut(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Number r1 = (java.lang.Number) r1
            int r0 = r1.intValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C115H.LIZJ(com.ss.android.ugc.aweme.framework.storage.util.SceneType):int");
    }

    public static void LIZ(SceneType sceneType, int i) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        if (!C19353510gs.LIZIZ(sceneType)) {
            return;
        }
        if (LIZJ(sceneType) == 3) {
            ALog.w("FetchBasicUserManager", "another task is fetching data.");
        } else {
            LJFF(sceneType, 3);
            Task.callInBackground(new ACallableS59S0101000_38(sceneType, i, 1));
        }
    }

    public static Pair LIZLLL(SceneType sceneType, List list) throws Exception {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LocalUserBasicStruct localUserBasicStruct = (LocalUserBasicStruct) it.next();
            if (Integer.valueOf(localUserBasicStruct.getOperationType()) != null && localUserBasicStruct.getUser() != null) {
                String uid = localUserBasicStruct.getUser().getUid();
                if (uid != null && uid.length() != 0 && localUserBasicStruct.getUser().getSecUid().length() != 0) {
                    int operationType = localUserBasicStruct.getOperationType();
                    if (operationType != 1) {
                        if (operationType == 2) {
                            arrayList2.add(localUserBasicStruct.getUser());
                        }
                    } else {
                        arrayList.add(localUserBasicStruct.getUser());
                    }
                } else {
                    C1678780tg9.LIZIZ(sceneType.getValue(), 51, "basic user's uid or secuid is NullOrEmpty while fetch basic user.", null);
                    throw new Exception("basic user's uid or secuid is NullOrEmpty while fetch basic user.");
                }
            }
        }
        return new Pair(arrayList, arrayList2);
    }

    public static void LJFF(SceneType sceneType, int i) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        ConcurrentHashMap<SceneType, Integer> concurrentHashMap = LIZIZ;
        Integer num = concurrentHashMap.get(sceneType);
        if (num != null && num.intValue() == i) {
            return;
        }
        concurrentHashMap.put(sceneType, Integer.valueOf(i));
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZJ;
        Object arrayList = linkedHashMap.get(sceneType);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(sceneType, arrayList);
        }
        Iterator it = ((List) arrayList).iterator();
        while (it.hasNext()) {
            ((androidx.lifecycle.Observer) it.next()).onChanged(Integer.valueOf(i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01fb A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x023a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0260  */
    /* JADX WARN: Type inference failed for: r2v42, types: [T, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.framework.storage.util.SceneType r34, int r35) {
        /*
            Method dump skipped, instructions count: 790
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C115H.LIZIZ(com.ss.android.ugc.aweme.framework.storage.util.SceneType, int):void");
    }
}
