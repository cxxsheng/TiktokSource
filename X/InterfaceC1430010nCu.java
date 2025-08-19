package X;

import android.content.Context;
import com.bytedance.android.annie.card.AnnieCard;
import com.bytedance.android.annie.service.debug.DebugTatPosition;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;

/* renamed from: X.0nCu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1430010nCu extends InterfaceC646602Xl {
    void LJJIJIIJIL(Context context, AnnieCard annieCard);

    void LJLLLLLL(DebugTatPosition debugTatPosition, C1430040nCx c1430040nCx);

    void registerMethod(String str, BaseStatefulMethod.Provider provider);

    <P, R> void registerMethod(String str, BaseStatelessMethod<P, R> baseStatelessMethod);
}
