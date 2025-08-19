package X;

import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybGuestLinkGetAction;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybLinkCallScene;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybMainLinkGetAction;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybMediaGetAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PCF, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PCF {
    public static final /* synthetic */ C0PCF LIZ = new C0PCF();

    public static C0PCI LIZ(MultiLinkHybLinkCallScene callScene, String actionTypeStr) {
        Intrinsics.checkNotNullParameter(callScene, "callScene");
        Intrinsics.checkNotNullParameter(actionTypeStr, "actionTypeStr");
        int i = C0PCA.LIZ[callScene.ordinal()];
        int i2 = 0;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return new C0PCM();
                }
                MultiLinkHybGuestLinkGetAction.Companion.getClass();
                MultiLinkHybGuestLinkGetAction[] multiLinkHybGuestLinkGetActionArrValues = MultiLinkHybGuestLinkGetAction.values();
                int length = multiLinkHybGuestLinkGetActionArrValues.length;
                while (i2 < length) {
                    MultiLinkHybGuestLinkGetAction multiLinkHybGuestLinkGetAction = multiLinkHybGuestLinkGetActionArrValues[i2];
                    if (Intrinsics.areEqual(multiLinkHybGuestLinkGetAction.getActionType(), actionTypeStr)) {
                        return multiLinkHybGuestLinkGetAction;
                    }
                    i2++;
                }
                return new C0PCM();
            }
            MultiLinkHybMainLinkGetAction.Companion.getClass();
            MultiLinkHybMainLinkGetAction[] multiLinkHybMainLinkGetActionArrValues = MultiLinkHybMainLinkGetAction.values();
            int length2 = multiLinkHybMainLinkGetActionArrValues.length;
            while (i2 < length2) {
                MultiLinkHybMainLinkGetAction multiLinkHybMainLinkGetAction = multiLinkHybMainLinkGetActionArrValues[i2];
                if (Intrinsics.areEqual(multiLinkHybMainLinkGetAction.getActionType(), actionTypeStr)) {
                    return multiLinkHybMainLinkGetAction;
                }
                i2++;
            }
            return new C0PCM();
        }
        MultiLinkHybMediaGetAction.Companion.getClass();
        MultiLinkHybMediaGetAction[] multiLinkHybMediaGetActionArrValues = MultiLinkHybMediaGetAction.values();
        int length3 = multiLinkHybMediaGetActionArrValues.length;
        while (i2 < length3) {
            MultiLinkHybMediaGetAction multiLinkHybMediaGetAction = multiLinkHybMediaGetActionArrValues[i2];
            if (Intrinsics.areEqual(multiLinkHybMediaGetAction.getActionType(), actionTypeStr)) {
                return multiLinkHybMediaGetAction;
            }
            i2++;
        }
        return new C0PCM();
    }
}
