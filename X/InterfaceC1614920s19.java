package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.LynxThreadStrategy;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import java.util.Map;

/* renamed from: X.0s19, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1614920s19 {
    View LIZ();

    boolean LIZIZ();

    void LIZJ(Activity activity, String str, LynxThreadStrategy lynxThreadStrategy, C1486500og1 c1486500og1);

    View LIZLLL();

    void LJ(String str, Map map, C1626990sKc c1626990sKc);

    void LJFF(C1626990sKc c1626990sKc, String str);

    void LJI(String str, Map<String, ? extends Object> map);

    void LJII(Activity activity, String str, IBaseBrowserService.PageFinishedListener pageFinishedListener, IBaseBrowserService.PageErrorListener pageErrorListener, String str2);

    void loadUrl(String str);

    void registerMethod(String str, BaseStatefulMethod.Provider provider);

    void release();

    <T> void sendJsEvent(String str, T t2);
}
