package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;

@ABKey("main_thread_async_execute")
/* renamed from: X.0iER, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238760iER {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        Keva.getRepo("main_thread_async_execute").storeInt("is_async", ABManager.getInstance().getIntValue(true, "main_thread_async_execute", 31744, 0));
    }
}
