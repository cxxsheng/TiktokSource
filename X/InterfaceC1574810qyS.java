package X;

import android.content.Context;
import com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: X.0qyS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1574810qyS {
    InterfaceC21510018zv createComponent(C1574800qyR c1574800qyR);

    ILokiBus createLokiBus();

    void dispatchEvent(String str, JSONObject jSONObject);

    InterfaceC1575050qyq getLocator(InterfaceC1575040qyp interfaceC1575040qyp);

    void init(Function1<? super InterfaceC1564370qhc, Unit> function1);

    C191Z instance(C1574840qyV c1574840qyV);

    C191Z instanceSimply(Context context, String str, C1525440pgp c1525440pgp, String str2, boolean z, C1565490qjQ c1565490qjQ, Map<String, Object> map, List<? extends Object> list, ILokiComponentLifeCycle iLokiComponentLifeCycle, C1574080qxH c1574080qxH);

    boolean preloadTemplateResource(List<String> list, IHostResourceLoadDepend iHostResourceLoadDepend, C1575190qz4 c1575190qz4);
}
