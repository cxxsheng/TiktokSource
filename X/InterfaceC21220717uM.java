package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.PageInfo;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17uM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21220717uM extends InterfaceC21248317yo<InterfaceC21220717uM> {
    public static final C21220817uN LLLLLLLLL = C21220817uN.LIZ;

    List<InterfaceC21220617uL> getGiftList();

    int getPageType();

    String getTabName();

    void setBackgroundImage(IImageModel iImageModel);

    void setGiftList(List<? extends InterfaceC21220617uL> list);

    void setPageInfo(PageInfo pageInfo);

    void setPageType(int i);

    void setTabName(String str);
}
