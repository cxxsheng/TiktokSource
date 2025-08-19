package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.1EDt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public interface InterfaceC2282021EDt extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "awemeList", nestedClassType = InterfaceC2282011EDs.class, required = false)
    List<InterfaceC2282011EDs> getAwemeList();

    @XBridgeParamField(isGetter = true, keyPath = "hasMore", required = false)
    Boolean getHasMore();

    @XBridgeParamField(isGetter = true, keyPath = "music", nestedClassType = InterfaceC2282001EDr.class, required = false)
    InterfaceC2282001EDr getMusic();

    @XBridgeParamField(isGetter = true, keyPath = "version", required = true)
    String getVersion();

    @XBridgeParamField(isGetter = false, keyPath = "awemeList", nestedClassType = InterfaceC2282011EDs.class, required = false)
    void setAwemeList(List<? extends InterfaceC2282011EDs> list);

    @XBridgeParamField(isGetter = false, keyPath = "hasMore", required = false)
    void setHasMore(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "music", nestedClassType = InterfaceC2282001EDr.class, required = false)
    void setMusic(InterfaceC2282001EDr interfaceC2282001EDr);

    @XBridgeParamField(isGetter = false, keyPath = "version", required = true)
    void setVersion(String str);
}
