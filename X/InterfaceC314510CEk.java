package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0CEk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public interface InterfaceC314510CEk {
    Object Be(String str);

    Object Hc();

    JsonObject LJLZ(C668090Q2i c668090Q2i);

    void LLIIIL(C668030Q2c c668030Q2c, C0C3W c0c3w, boolean z);

    int N0();

    void Na(InterfaceC668390Q3m interfaceC668390Q3m);

    Map<Integer, List<Integer>> Re();

    void X3(String str, JsonObject jsonObject, String str2, boolean z);

    JsonObject X5();

    void Z0(String str, InterfaceC668180Q2r interfaceC668180Q2r);

    void h4(InterfaceC668390Q3m interfaceC668390Q3m);

    void i2(String str);

    InterfaceC668390Q3m i9();

    boolean isDynamicAnimating();

    boolean n5(String str);

    Map<String, LayoutConfigModel> pf();

    void setDynamicAnimatorListener(Function0<Unit> function0);

    void updateViewInLiveBg(String str, JsonObject jsonObject, C0C3W c0c3w);

    C1486630ogE v6(Context context, Uri uri, CommonLifecycle commonLifecycle, long j, DataCenter dataCenter);

    void x5(InterfaceC668390Q3m interfaceC668390Q3m);
}
