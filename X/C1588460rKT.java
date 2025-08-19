package X;

import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.message.IPublicScreenMessageKt;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.TextMessageTracer;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommonKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rKT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588460rKT {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZJ(IMessage iMessage) {
        IBaseLiveMessage iBaseLiveMessage;
        Map<String, String> messageExtra;
        String str = null;
        if ((iMessage instanceof IBaseLiveMessage) && (iBaseLiveMessage = (IBaseLiveMessage) iMessage) != null && (messageExtra = iBaseLiveMessage.getMessageExtra()) != null) {
            str = messageExtra.get("top_message");
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    @JvmStatic
    public static final PSMessageAction LIZ(IPublicAreaCommon data) {
        Intrinsics.checkNotNullParameter(data, "data");
        int actionType = data.getActionType();
        if (actionType != 1) {
            if (actionType != 2) {
                if (actionType != 3) {
                    if (actionType != 4) {
                        return PSMessageAction.UNKNOW;
                    }
                    return PSMessageAction.SYSTEM;
                }
                return PSMessageAction.BUSINESS;
            }
            return PSMessageAction.BASIC;
        }
        return PSMessageAction.CHAT;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final boolean LIZIZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        IPublicAreaCommon publicAreaCommon;
        if (!C2498109js.LIZ().LIZ) {
            return false;
        }
        if (abstractC1587520rIx instanceof InterfaceC1588450rKS) {
            IPublicAreaCommon iPublicAreaCommonLIZJ = ((InterfaceC1588450rKS) abstractC1587520rIx).getMessageModel().LIZJ();
            if (iPublicAreaCommonLIZJ == null || !IPublicAreaCommonKt.getNeedFilterDisplay(iPublicAreaCommonLIZJ)) {
                return false;
            }
        } else {
            T t2 = abstractC1587520rIx.LIZIZ;
            if (t2 == 0 || (publicAreaCommon = IPublicScreenMessageKt.getPublicAreaCommon(t2)) == null || !IPublicAreaCommonKt.getNeedFilterDisplay(publicAreaCommon)) {
                return false;
            }
        }
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        return true;
    }

    @JvmStatic
    public static final void LIZLLL(IBaseLiveMessage message, PSMessageAction action) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(action, "action");
        if (message instanceof IPublicScreenMessage) {
            ((IPublicScreenMessage) message).getOrInitPublicAreaCommon().setActionType(action.getServerValue());
        }
    }
}
