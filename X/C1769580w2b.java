package X;

import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0w2b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1769580w2b {
    public static IllegalAccessException LIZ(BPEAException e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return new IllegalAccessException(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put(MiPushCommandMessage.KEY_REASON, "BPEA Exception").put("errCode", e.getErrorCode()).put(BgAudioManagerClient.API_CALLBACK_ERRMSG, e.getErrorMsg())));
    }
}
