package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.06XA, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06XA extends SSettingKey<Boolean> {
    public static final C06XA LIZ = new C06XA();

    /* JADX WARN: Illegal instructions before constructor call */
    public C06XA() {
        Boolean bool = Boolean.TRUE;
        super("live_enable_guide_view_only_for_qa", "端上是否支持引导页展示，该开关不会关闭，只有在QA自动化测试时临时关闭", bool, bool, true);
    }
}
