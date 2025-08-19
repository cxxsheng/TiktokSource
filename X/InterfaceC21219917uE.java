package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17uE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21219917uE extends InterfaceC21248317yo<InterfaceC21219917uE> {
    public static final C21219817uD LLLLLL = C21219817uD.LIZ;

    void setCenterLabel(InterfaceC21220117uG interfaceC21220117uG);

    void setGiftIcon(IImageModel iImageModel);

    void setGiftName(String str);

    void setGiftPriceText(String str);

    void setLockStatus(String str);

    void setTopLeftLabel(IImageModel iImageModel);
}
