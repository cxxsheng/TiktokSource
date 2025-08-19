package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import kotlin.text.Charsets;

/* renamed from: X.155X, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C155X implements C158B {
    @Override // X.C158B
    public final Object LIZ(C155W c155w) {
        byte[] payload;
        Object objOnReceiveMessage = null;
        if (c155w != null) {
            try {
                payload = c155w.getPayload();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.not.ws.par.ord36", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            payload = null;
        }
        if (payload != null) {
            objOnReceiveMessage = PlatformAbility.LIZIZ.getShopping().onReceiveMessage(new String(payload, Charsets.UTF_8));
            return objOnReceiveMessage;
        }
        return objOnReceiveMessage;
    }
}
