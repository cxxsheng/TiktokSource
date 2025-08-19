package com.bytedance.android.live.broadcast.service;

import X.AbstractC1459490nyS;
import X.C0PDT;
import X.C1425110n50;
import X.InterfaceC1424590n4A;
import X.InterfaceC1459570nya;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import java.util.List;
import java.util.Map;
import java.util.Set;

@ServiceLookup("com.bytedance.android.live.broadcast.service.InteractPluginService")
/* loaded from: classes25.dex */
public interface IInteractPluginService extends IService {
    boolean closeAllPlugin(boolean z);

    boolean closePlugin(C0PDT c0pdt);

    boolean closePlugin(String str, boolean z);

    Rect getCardViewMaxRect();

    C1425110n50 getInteractToolsMobInfo(String str);

    AbstractC1459490nyS getInteractToolsWidget(Fragment fragment, FragmentManager fragmentManager);

    void getLiveCardView(Context context, String str, int i, int i2, InterfaceC1459570nya interfaceC1459570nya);

    Set<String> getRunningInteractPlugins();

    List<String> getRunningPluginIds();

    boolean hidePlugin(String str);

    boolean isPluginRunning(String str);

    boolean openInteractivePluginMiniApp(String str, String str2, Map<String, String> map, String str3);

    void putInteractToolsMobInfo(String str, C1425110n50 c1425110n50);

    void registPluginStateListener(InterfaceC1424590n4A interfaceC1424590n4A);

    void releaseInteractPluginWidget();

    void removeInteractToolsMobInfo(String str);

    void removePluginStateListener(InterfaceC1424590n4A interfaceC1424590n4A);

    boolean showPlugin(String str);

    boolean startPlugin(C0PDT c0pdt);

    boolean startPlugin(String str, View view, Map<String, ? extends Object> map);

    boolean updateCardView(String str, int i, int i2);

    boolean updatePlugin(C0PDT c0pdt);
}
