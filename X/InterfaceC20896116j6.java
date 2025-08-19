package X;

import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleDataContext;
import org.json.JSONObject;

/* renamed from: X.16j6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20896116j6 extends InterfaceC926170a6G {
    void Av(InterfaceC1641440shv interfaceC1641440shv);

    void S31();

    void addGiftSendResultListener(InterfaceC1644990sne interfaceC1644990sne);

    void clearBattlePropCardMessageQueue();

    void eG(PkDoubleDataContext pkDoubleDataContext);

    boolean hasPKPropCard();

    void removeGiftSendResultListener(InterfaceC1644990sne interfaceC1644990sne);

    void setNeedShowGiftEffectSwitch(boolean z);

    void syncMultiAnchorList();

    void triggerGiftAsyncSort(JSONObject jSONObject);

    void updateGiftTrayPosition(C1647850ssG c1647850ssG);
}
