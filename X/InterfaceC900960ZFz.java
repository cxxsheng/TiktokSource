package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0ZFz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC900960ZFz extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "anti_result_click_press_duration", required = false)
    Number getAnti_result_click_press_duration();

    @XBridgeParamField(isGetter = true, keyPath = "anti_result_click_time_diff", required = false)
    Number getAnti_result_click_time_diff();

    @XBridgeParamField(isGetter = true, keyPath = "anti_result_click_viewport_x", required = false)
    Number getAnti_result_click_viewport_x();

    @XBridgeParamField(isGetter = true, keyPath = "anti_result_click_viewport_y", required = false)
    Number getAnti_result_click_viewport_y();

    @XBridgeParamField(isGetter = true, keyPath = "anti_result_scroll_duration", required = false)
    Number getAnti_result_scroll_duration();

    @XBridgeParamField(isGetter = false, keyPath = "anti_result_click_press_duration", required = false)
    void setAnti_result_click_press_duration(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "anti_result_click_time_diff", required = false)
    void setAnti_result_click_time_diff(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "anti_result_click_viewport_x", required = false)
    void setAnti_result_click_viewport_x(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "anti_result_click_viewport_y", required = false)
    void setAnti_result_click_viewport_y(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "anti_result_scroll_duration", required = false)
    void setAnti_result_scroll_duration(Number number);
}
