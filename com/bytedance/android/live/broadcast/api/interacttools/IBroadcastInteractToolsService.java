package com.bytedance.android.live.broadcast.api.interacttools;

import X.AbstractC1459490nyS;
import X.C1425110n50;
import X.C1447980nft;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes25.dex */
public interface IBroadcastInteractToolsService {
    public static final C1447980nft Companion = new Object() { // from class: X.0nft
    };

    boolean closeAllInteractPlugin(boolean z);

    boolean closeInteractPluginCard(String str, boolean z);

    void createInteractPluginCard(String str, View view);

    AbstractC1459490nyS getInteractPluginWidget(Fragment fragment, FragmentManager fragmentManager);

    Class<? extends Widget> getInteractToolPerformanceWidgetClass();

    C1425110n50 getInteractToolsMobInfo(String str);

    LiveWidget getInteractToolsServiceWidget();

    Set<String> getRunningInteractPlugins();

    List<String> getRunningInteractToolsIds();

    void hideInteractPluginCard(String str);

    boolean openPluginMiniApp(String str, String str2, String str3, Map<String, String> map);

    void putInteractToolsMobInfo(String str, C1425110n50 c1425110n50);

    void removeInteractToolsMobInfo(String str);

    boolean showInteractPluginCard(String str);
}
