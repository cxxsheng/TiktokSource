package X;

import com.bytedance.android.live.messagewindow.framework.context.CardContext;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sFX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1623840sFX {
    @JvmStatic
    public static InterfaceC1626060sJ7 LIZIZ(DataCenter dataCenter) {
        InterfaceC1623900sFd interfaceC1623900sFdLIZ;
        InterfaceC1702406ep<InterfaceC1626060sJ7> interfaceC1702406epWa;
        InterfaceC1626060sJ7 interfaceC1626060sJ7;
        Object objLJFF = C183P.LJFF(LIZ(dataCenter, "CommonCardContext"));
        InterfaceC1626060sJ7 value = null;
        if ((objLJFF instanceof InterfaceC1626060sJ7) && (interfaceC1626060sJ7 = (InterfaceC1626060sJ7) objLJFF) != null) {
            return interfaceC1626060sJ7;
        }
        CardContext.o.getClass();
        InterfaceC1623860sFZ interfaceC1623860sFZLIZ = C1623850sFY.LIZ(dataCenter);
        if ((interfaceC1623860sFZLIZ == null || (interfaceC1702406epWa = interfaceC1623860sFZLIZ.wa()) == null || (value = interfaceC1702406epWa.getValue()) == null) && (interfaceC1623900sFdLIZ = C1623960sFj.LIZ()) != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("CommonCardContext");
            cardAlogParamsBuilder.LIZJ("CommonCardContext is null");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
            return value;
        }
        return value;
    }

    public static String LIZ(DataCenter dataCenter, String tag) {
        int iHashCode;
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append('_');
        if (dataCenter != null) {
            iHashCode = dataCenter.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        return StringBuilderCache.release(sb);
    }
}
