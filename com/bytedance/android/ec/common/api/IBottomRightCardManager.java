package com.bytedance.android.ec.common.api;

import X.C601790NcE;
import android.view.View;
import com.bytedance.android.ec.common.api.card.IExternalCardControllerProvider;
import java.util.Map;

/* loaded from: classes7.dex */
public interface IBottomRightCardManager {
    public static final C601790NcE Companion = new Object() { // from class: X.0NcE
    };

    void asyncInflate();

    View getView();

    void onDestroy();

    void registerExternalCardControllerProvider(IExternalCardControllerProvider iExternalCardControllerProvider);

    void setEventPassthroughParams(Map<String, ? extends Map<String, String>> map);

    void setupOpenSchemaProxy(IOpenSchemaProxy iOpenSchemaProxy);
}
