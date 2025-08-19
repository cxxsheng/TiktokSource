package X;

import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.impl.services.gamepush.GamePushResultStrategy;

/* renamed from: X.0Zhf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910920Zhf extends InferResponse {
    public final String LJFF;
    public final GamePushResultStrategy LJI;

    public C910920Zhf() {
        this(false, false, "", null);
    }

    public C910920Zhf(boolean z, boolean z2, String str, GamePushResultStrategy gamePushResultStrategy) {
        super(z, z2, 28);
        this.LJFF = str;
        this.LJI = gamePushResultStrategy;
    }
}
