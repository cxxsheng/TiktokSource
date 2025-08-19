package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.browser.LynxThreadStrategy;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.lynx.open.OpenLynxComponent;
import com.lynx.tasm.LynxGroup;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.Behavior;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0oYC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1481650oYC {
    void LIZ(LynxViewBuilder lynxViewBuilder);

    void LIZIZ(LynxViewBuilder lynxViewBuilder, String str);

    TemplateData LJ(String str, Map map);

    void LJIIIIZZ(View view, Object obj, boolean z);

    <T extends LiveRecyclableWidget> Class<T> LJIIIZ();

    C1540380q4v LJIIJ();

    void LJIIJJI();

    void LJIIL(int i, String str, String str2);

    void LJIILIIL(Activity activity, String str, LynxThreadStrategy lynxThreadStrategy, String str2);

    C1548940qIj LJIILJJIL();

    C1548910qIg LJIILL();

    void LJIILLIIL(String str, JSONObject jSONObject);

    long LJIIZILJ(LynxView lynxView, String str, Surface surface, int i, int i2);

    void LJIJ(ViewGroup viewGroup, String str);

    void LJIJI(LynxView lynxView, String str, String str2, double d, boolean z);

    void LJIJJ(String str, long j, LynxView lynxView);

    LynxGroup LJIJJLI(String str, boolean z, boolean z2, int i);

    OpenLynxComponent LJIL(Context context, Integer num, LynxThreadStrategy lynxThreadStrategy, C1486500og1 c1486500og1, String str);

    Fragment createLynxFragment(Context context, Bundle bundle);

    List<Behavior> getBehaviorList();

    List<Behavior> getLiveExportedXElements();

    List<Behavior> provideLynxLiveBehaviors();

    void reportLynxFetchJsbError(View view, String str, String str2, int i, String str3);

    void tryInitEnvIfNeeded(Context context);
}
