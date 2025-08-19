package X;

import kotlin.jvm.JvmStatic;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0GkC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C428370GkC {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(Object obj) {
        EventBus.getDefault().post(obj);
    }

    @JvmStatic
    public static final void LIZIZ(Object obj) {
        if (!EventBus.getDefault().isRegistered(obj)) {
            EventBus.getDefault().register(obj);
        }
    }

    @JvmStatic
    public static final void LIZJ(Object obj) {
        if (EventBus.getDefault().isRegistered(obj)) {
            EventBus.getDefault().unregister(obj);
        }
    }
}
