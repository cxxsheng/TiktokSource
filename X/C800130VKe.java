package X;

import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0VKe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800130VKe {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Object obj) {
        EventBus.getDefault().post(obj);
    }

    public static void LIZIZ(Object obj) {
        if (!EventBus.getDefault().isRegistered(obj)) {
            EventBus.getDefault().register(obj);
        }
    }
}
