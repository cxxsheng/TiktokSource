package X;

import com.bytedance.revenue.platform.api.core.JsonOrBytesJvm;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.0skY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1643070skY extends InterfaceC21248317yo<InterfaceC1643070skY> {
    public static final C1643080skZ LJLJLLL = C1643080skZ.LIZ;

    JsonOrBytesJvm getCategory();

    JsonOrBytesJvm getExtra();

    InterfaceC1643050skW getMeta();

    JsonOrBytesJvm getMetric();

    void setCategory(JsonOrBytesJvm jsonOrBytesJvm);

    void setExtra(JsonOrBytesJvm jsonOrBytesJvm);

    void setMeta(InterfaceC1643050skW interfaceC1643050skW);

    void setMetric(JsonOrBytesJvm jsonOrBytesJvm);
}
