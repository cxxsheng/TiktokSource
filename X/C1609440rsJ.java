package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0rsJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609440rsJ extends SSettingKey<Float> {
    public static final C1609440rsJ LIZ = new C1609440rsJ();

    /* JADX WARN: Illegal instructions before constructor call */
    public C1609440rsJ() {
        Float fValueOf = Float.valueOf(0.4f);
        super("live_digg_frequence_all", "点赞动画丢弃概率，用来控制密度（全局），0～1.0", fValueOf, fValueOf);
    }
}
