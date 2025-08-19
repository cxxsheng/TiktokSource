package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.1GRw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public interface InterfaceC2336651GRw extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "font", nestedClassType = C1GS0.class, required = true)
    List<C1GS0> getFont();

    @XBridgeParamField(isGetter = true, keyPath = "gecko_channel", nestedClassType = C1GS2.class, required = true)
    List<C1GS2> getGecko_channel();

    @XBridgeParamField(isGetter = true, keyPath = "image", nestedClassType = C1GS1.class, required = true)
    List<C1GS1> getImage();

    @XBridgeParamField(isGetter = true, keyPath = "js", nestedClassType = InterfaceC2336681GRz.class, required = true)
    List<InterfaceC2336681GRz> getJs();

    @XBridgeParamField(isGetter = true, keyPath = UGCMonitor.TYPE_VIDEO, nestedClassType = InterfaceC2336671GRy.class, required = true)
    List<InterfaceC2336671GRy> getVideo();
}
