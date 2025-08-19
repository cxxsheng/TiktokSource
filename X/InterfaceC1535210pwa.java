package X;

import android.view.View;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.lynx.tasm.TemplateData;
import java.util.Map;

/* renamed from: X.0pwa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1535210pwa {
    void LIZ();

    View LIZIZ();

    void LIZJ(TemplateData templateData);

    void LIZLLL(String str, Map map, ContextProviderFactory contextProviderFactory, C1535150pwU c1535150pwU);

    boolean canGoBack();

    void enterBackground();

    void enterForeground();

    void goBack();

    void release();

    boolean reload();

    void sendEvent(IEvent iEvent);

    void updateData(String str);

    void updateData(Map<String, ? extends Object> map);

    void updateGlobalProps(Map<String, ? extends Object> map);
}
