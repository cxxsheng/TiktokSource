package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17lU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21165717lU extends InterfaceC647250PKe<AbstractC21156117jw>, InterfaceC21248317yo<InterfaceC21165717lU> {
    public static final C21182117o8 LJJJLZIJ = C21182117o8.LIZ;

    void setDealId(long j);

    void setDescription(String str);

    void setDiamondCount(int i);

    void setDiscountPrice(int i);

    void setExchangePrice(int i);

    void setGivingCount(int i);

    void setPrice(int i);
}
