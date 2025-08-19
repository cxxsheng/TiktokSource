package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0mep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1408880mep extends SSettingKey<Integer> {
    public static final C1408880mep LIZ = new C1408880mep();

    /* JADX WARN: Illegal instructions before constructor call */
    public C1408880mep() {
        Integer numValueOf = Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        super("live_preview_visibility_max_limited_num", "开播页可见性范围限制数量", numValueOf, numValueOf);
    }
}
