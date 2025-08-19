package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.model.StreamAutoAdapterConfig;

/* renamed from: X.0ZNN, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZNN extends SSettingKey<StreamAutoAdapterConfig> {
    public static final C0ZNN LIZ = new C0ZNN();

    public C0ZNN() {
        super("live_stream_auto_adapter_config", "流画面自适应配置", new StreamAutoAdapterConfig(), new StreamAutoAdapterConfig());
    }
}
