package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonParseException;
import com.im.platform.PlatformAbility;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.158A, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C158A implements C158B {
    @Override // X.C158B
    public final Object LIZ(C155W c155w) {
        if (c155w == null) {
            return null;
        }
        try {
            byte[] payload = c155w.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            return PlatformAbility.LIZIZ.getGold().LJI(new String(payload, Charsets.UTF_8));
        } catch (JsonParseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not.ws.par.lon40", "pa", "com/google/gson/JsonParseException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
