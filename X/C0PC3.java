package X;

import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybGuestLinkChangeAction;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybLinkCallScene;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybMainLinkChangeAction;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybMediaChangeAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PC3, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PC3 {
    public static final /* synthetic */ C0PC3 LIZ = new C0PC3();

    public static C0PC6 LIZ(MultiLinkHybLinkCallScene callScene, String actionTypeStr) {
        Intrinsics.checkNotNullParameter(callScene, "callScene");
        Intrinsics.checkNotNullParameter(actionTypeStr, "actionTypeStr");
        int i = C0PC4.LIZ[callScene.ordinal()];
        int i2 = 0;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return new C0PCC();
                }
                MultiLinkHybGuestLinkChangeAction.Companion.getClass();
                MultiLinkHybGuestLinkChangeAction[] multiLinkHybGuestLinkChangeActionArrValues = MultiLinkHybGuestLinkChangeAction.values();
                int length = multiLinkHybGuestLinkChangeActionArrValues.length;
                while (i2 < length) {
                    MultiLinkHybGuestLinkChangeAction multiLinkHybGuestLinkChangeAction = multiLinkHybGuestLinkChangeActionArrValues[i2];
                    if (Intrinsics.areEqual(multiLinkHybGuestLinkChangeAction.getActionType(), actionTypeStr)) {
                        return multiLinkHybGuestLinkChangeAction;
                    }
                    i2++;
                }
                return new C0PCC();
            }
            MultiLinkHybMainLinkChangeAction.Companion.getClass();
            MultiLinkHybMainLinkChangeAction[] multiLinkHybMainLinkChangeActionArrValues = MultiLinkHybMainLinkChangeAction.values();
            int length2 = multiLinkHybMainLinkChangeActionArrValues.length;
            while (i2 < length2) {
                MultiLinkHybMainLinkChangeAction multiLinkHybMainLinkChangeAction = multiLinkHybMainLinkChangeActionArrValues[i2];
                if (Intrinsics.areEqual(multiLinkHybMainLinkChangeAction.getActionType(), actionTypeStr)) {
                    return multiLinkHybMainLinkChangeAction;
                }
                i2++;
            }
            return new C0PCC();
        }
        MultiLinkHybMediaChangeAction.Companion.getClass();
        MultiLinkHybMediaChangeAction[] multiLinkHybMediaChangeActionArrValues = MultiLinkHybMediaChangeAction.values();
        int length3 = multiLinkHybMediaChangeActionArrValues.length;
        while (i2 < length3) {
            MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction = multiLinkHybMediaChangeActionArrValues[i2];
            if (Intrinsics.areEqual(multiLinkHybMediaChangeAction.getActionType(), actionTypeStr)) {
                return multiLinkHybMediaChangeAction;
            }
            i2++;
        }
        return new C0PCC();
    }
}
