package X;

import com.bytedance.android.live.core.setting.SettingKey;

/* renamed from: X.083B, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C083B extends SettingKey<Integer> {
    public static final C083B LIZ = new C083B();

    public C083B() {
        super("live_toolbar_sync_type", "toolbar动画加载方式，0 线上，1 评论框和toolbar一起出现，2 toolbar占位蒙层", 0, 0);
    }
}
