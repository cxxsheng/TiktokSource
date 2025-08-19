package com.bytedance.android.annie.api.card;

import X.InterfaceC1418980mv7;
import X.InterfaceC1486820ogX;
import android.view.View;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import java.util.Map;

/* loaded from: classes25.dex */
public interface IHybridComponent extends InterfaceC1486820ogX {

    /* loaded from: classes26.dex */
    public interface IOnScrollChangeListener {
        void onScrollChange(IHybridComponent iHybridComponent, int i, int i2, int i3, int i4);
    }

    void addOnPreDrawListener();

    boolean canGoBack();

    void close();

    String containerId();

    String getBizKey();

    Map<String, Long> getExtraPerfInfo();

    View getHybridView();

    void goBack();

    void hide();

    HybridType hybridType();

    boolean isPopup();

    void load(String str, Map<String, ? extends Object> map);

    void registerMethod(String str, BaseStatefulMethod.Provider provider);

    <P, R> void registerMethod(String str, BaseStatelessMethod<P, R> baseStatelessMethod);

    void release();

    void reloadTemplate(Map<String, ? extends Object> map);

    <T> void sendJsEvent(String str, T t2);

    void setJSBridgeListener(InterfaceC1418980mv7 interfaceC1418980mv7);

    void setOnScrollChangeListener(IOnScrollChangeListener iOnScrollChangeListener);

    void show();

    void updateData(Map<String, ? extends Object> map);

    void updateGlobalProps(Map<String, ? extends Object> map);

    /* loaded from: classes26.dex */
    public enum HybridType {
        H5("H5"),
        LYNX("Lynx");

        public final String hybridName;

        public final String getHybridName() {
            return this.hybridName;
        }

        public final String toMonitorString() {
            if (this == LYNX) {
                return "lynx";
            }
            return "web";
        }

        HybridType(String str) {
            this.hybridName = str;
        }
    }
}
