package X;

import com.ss.android.ugc.aweme.homepage.touch.MsgReachHandlerRecord;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachBottomBarCompatibleAB;
import com.ss.android.ugc.aweme.homepage.touch.utils.CommonKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01YM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01YM {
    public final Map<String, MsgReachHandlerRecord> LIZ = new LinkedHashMap();
    public final Map<String, MsgReachHandlerRecord> LIZIZ = new LinkedHashMap();

    public final void LIZ(Function2<? super String, ? super MsgReachHandlerRecord, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        for (Map.Entry entry : ((LinkedHashMap) this.LIZ).entrySet()) {
            action.invoke(entry.getKey(), entry.getValue());
        }
        for (Map.Entry entry2 : ((LinkedHashMap) this.LIZIZ).entrySet()) {
            action.invoke(entry2.getKey(), entry2.getValue());
        }
    }

    public final MsgReachHandlerRecord LIZJ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (!MsgReachBottomBarCompatibleAB.LIZ()) {
            return (MsgReachHandlerRecord) ((LinkedHashMap) this.LIZ).get(tabId);
        }
        int i = C01SO.LIZ[CommonKt.LJ(tabId).ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return (MsgReachHandlerRecord) ((LinkedHashMap) this.LIZ).get(tabId);
        }
        return (MsgReachHandlerRecord) ((LinkedHashMap) this.LIZIZ).get(tabId);
    }

    public final MsgReachHandlerRecord LIZIZ(String tabId, Function1<? super Boolean, MsgReachHandlerRecord> createAction) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(createAction, "createAction");
        if (!MsgReachBottomBarCompatibleAB.LIZ()) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZ;
            Object obj = linkedHashMap.get(tabId);
            if (obj == null) {
                obj = (MsgReachHandlerRecord) createAction.invoke(Boolean.TRUE);
                linkedHashMap.put(tabId, obj);
            }
            return (MsgReachHandlerRecord) obj;
        }
        int i = C01SO.LIZ[CommonKt.LJ(tabId).ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.LIZ;
            Object obj2 = linkedHashMap2.get(tabId);
            if (obj2 == null) {
                obj2 = (MsgReachHandlerRecord) createAction.invoke(Boolean.TRUE);
                linkedHashMap2.put(tabId, obj2);
            }
            return (MsgReachHandlerRecord) obj2;
        }
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) this.LIZIZ;
        Object obj3 = linkedHashMap3.get(tabId);
        if (obj3 == null) {
            obj3 = (MsgReachHandlerRecord) createAction.invoke(Boolean.FALSE);
            linkedHashMap3.put(tabId, obj3);
        }
        return (MsgReachHandlerRecord) obj3;
    }
}
