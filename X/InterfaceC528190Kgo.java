package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0Kgo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC528190Kgo extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "lyrics", required = true)
    List<Object> getLyrics();

    @XBridgeParamField(isGetter = false, keyPath = "lyrics", required = true)
    void setLyrics(List<? extends Object> list);
}
