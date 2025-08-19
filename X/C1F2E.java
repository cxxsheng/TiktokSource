package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.android.bst.api.BaseBstModel;
import com.bytedance.android.bst.api.BstBindItem;
import com.bytedance.android.bst.api.BstItem;
import com.bytedance.android.bst.api.config.IBstConfigProvider;
import com.bytedance.android.bst.api.config.PageConfig;
import com.bytedance.android.bst.api.lynx.JsBridgeExposureData;
import com.bytedance.android.bst.api.lynx.LynxInjectData;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import java.util.Map;

/* renamed from: X.1F2E, reason: invalid class name */
/* loaded from: classes47.dex */
public interface C1F2E {
    void autoShowTrack(BstItem bstItem);

    void bindView(View view, String str, BaseBstModel baseBstModel, BstBindItem bstBindItem, Object obj);

    void clearViewStatusCache(View view, int i);

    void clickTrack(BstItem bstItem);

    void configPage(Activity activity, PageConfig pageConfig);

    LynxInjectData createLynxInjectRawData(Object obj);

    void forbidBubble(View view);

    String getBstTag(String str);

    InterfaceC823740WCz getClickCatchGlue();

    void init(C1257660iiv c1257660iiv);

    void initOpt(IBstConfigProvider iBstConfigProvider);

    void initOptBySpi();

    void sendBstExposureByJsBridge(View view, JsBridgeExposureData jsBridgeExposureData);

    void sendEvent(View view, String str, Map<String, ? extends Object> map, boolean z, String str2, BaseBstModel baseBstModel);

    void trackClick(BtmItemBuilder btmItemBuilder, BaseBstModel baseBstModel);

    void updateSettings();
}
