package X;

import com.bytedance.android.livesdk.gift.model.GiftGroupInfo;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17uL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21220617uL extends InterfaceC21248317yo<InterfaceC21220617uL> {
    public static final C21219117u6 LLLLLLIL = C21219117u6.LIZ;

    long getGiftId();

    void setAssetIds(List<Long> list);

    void setBannerSchemeUrl(String str);

    void setDefaultDialogIconModel(InterfaceC21219917uE interfaceC21219917uE);

    void setDiamondCount(int i);

    void setGiftGroupList(List<? extends GiftGroupInfo> list);

    void setGiftId(long j);

    void setGiftType(int i);

    void setPrimaryEffectId(long j);

    void setProp(boolean z);

    void setPropInfo(InterfaceC21220517uK interfaceC21220517uK);

    void setSelectedDialogIconModel(InterfaceC21220317uI interfaceC21220317uI);

    void setSelectedDynamicEffect(long j);
}
