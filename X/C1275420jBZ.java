package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;

@ABKey("protocol_interceptor_feedback")
/* renamed from: X.0jBZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275420jBZ {
    public static final boolean LIZ = Keva.getRepo("ab_repo_cold_boot").getBoolean("network_protocol_interceptor_enable", false);
}
