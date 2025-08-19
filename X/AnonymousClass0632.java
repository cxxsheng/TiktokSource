package X;

import com.bytedance.android.livesdk.chatroom.model.StreamHeapOptConfig;
import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0632, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0632 extends SSettingKey<StreamHeapOptConfig> {
    public static final AnonymousClass0632 LIZ = new AnonymousClass0632();

    public AnonymousClass0632() {
        super("live_stream_heap_opt", "开播heap优化", new StreamHeapOptConfig(), new StreamHeapOptConfig(), true);
    }
}
