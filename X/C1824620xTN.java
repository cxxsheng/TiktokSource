package X;

import android.app.Activity;
import com.bytedance.android.xr.utils.ICalleeBusyChecker;
import com.bytedance.android.xr.utils.ICallerBusyChecker;
import com.bytedance.android.xrsdk.api.model.XrMediaType;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xTN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1824620xTN {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String callId, Function0 onContinue, Function0 onCancel) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(onContinue, "onContinue");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Activity currentActivity = XQContextImpl.LJIIIIZZ().getCurrentActivity();
        if (currentActivity != null) {
            ICalleeBusyChecker.LIZ.getClass();
            Iterator<T> it = C1824640xTP.LIZIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((ICalleeBusyChecker) next).LIZ(currentActivity, callId, onContinue, onCancel)) {
                    if (next != null) {
                        return;
                    }
                }
            }
        }
        onContinue.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(String str, List list, String chatType, XrMediaType xrMediaType, Function0 function0, Function0 function02, int i) {
        AFLambdaS334S0000000_36 onCancel = function02;
        AFLambdaS334S0000000_36 onContinue = function0;
        List uids = list;
        String str2 = null;
        if ((i & 1) == 0) {
            str2 = str;
        }
        if ((i & 2) != 0) {
            uids = CollectionsKt__CollectionsKt.emptyList();
        }
        if ((i & 16) != 0) {
            onContinue = AFLambdaS334S0000000_36.get$arr$(193);
        }
        if ((i & 32) != 0) {
            onCancel = AFLambdaS334S0000000_36.get$arr$(194);
        }
        Intrinsics.checkNotNullParameter(uids, "uids");
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        Intrinsics.checkNotNullParameter(onContinue, "onContinue");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Activity currentActivity = XQContextImpl.LJIIIIZZ().getCurrentActivity();
        if (currentActivity != null) {
            ICallerBusyChecker.LIZ.getClass();
            Iterator<T> it = C1824610xTM.LIZIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((ICallerBusyChecker) next).LIZ(currentActivity, str2, uids, chatType, xrMediaType, onContinue, onCancel)) {
                    if (next != null) {
                        return;
                    }
                }
            }
        }
        onContinue.invoke();
    }
}
