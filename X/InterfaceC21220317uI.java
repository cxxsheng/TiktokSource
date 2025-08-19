package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17uI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21220317uI extends InterfaceC21248317yo<InterfaceC21220317uI> {
    public static final C21220217uH LLLLLLZZ = C21220217uH.LIZ;

    void setBottomSendText(IText iText);

    void setGiftIcon(IImageModel iImageModel);

    void setGiftPriceText(String str);

    void setGray(boolean z);
}
