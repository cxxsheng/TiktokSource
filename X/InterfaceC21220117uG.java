package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17uG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21220117uG extends InterfaceC21248317yo<InterfaceC21220117uG> {
    public static final C21220017uF LLLLLLLLLL = C21220017uF.LIZ;

    void setBackgroundColor(String str);

    void setDisplayText(IText iText);

    void setPrefixImage(IImageModel iImageModel);
}
