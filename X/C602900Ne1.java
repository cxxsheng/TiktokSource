package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.window.base.common.bubble.WindowBubbleShowStrategy;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.0Ne1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C602900Ne1 {
    public final WindowBubbleShowStrategy LIZ = WindowBubbleShowStrategy.ONLY_ONE_ONCE;
    public final List<Pair<Object, Object>> LIZIZ = new ArrayList();

    public C602900Ne1() {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "ECWindowBubbleController_<init>_handler");
    }
}
