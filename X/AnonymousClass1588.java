package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.model.NoticePushMessage;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.1588, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1588 implements C158B {
    @Override // X.C158B
    public final Object LIZ(C155W c155w) {
        try {
            Intrinsics.checkNotNull(c155w);
            byte[] payload = c155w.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            return (NoticePushMessage) JsonParseUtils.LIZJ(new String(payload, Charsets.UTF_8), NoticePushMessage.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.not.ws.par.not66", "genotpusms", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}
