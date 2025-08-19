package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.0sie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1641890sie extends InterfaceC21248317yo<InterfaceC1641890sie> {
    public static final C1642760sk3 LLJJL = C1642760sk3.LIZ;

    int getAssetCdnCallbackCount();

    boolean getAssetCdnOpt();

    int getGiftImageCallbackCount();

    String getGiftImageFormat();

    boolean getGiftImageOpt();

    String getGiftImageTpl();

    boolean getGiftMessageGiftOpt();

    boolean getImgDomainThreadOpt();
}
