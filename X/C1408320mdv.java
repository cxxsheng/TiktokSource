package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0mdv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1408320mdv extends SSettingKey<Boolean> {
    public static final C1408320mdv LIZ = new C1408320mdv();

    /* JADX WARN: Illegal instructions before constructor call */
    public C1408320mdv() {
        Boolean bool = Boolean.TRUE;
        super("live_fix_msgwin_anim_after_setting", "修复右下角widget类型的卡片动画结束时发生的crash，不再执行后续逻辑", bool, bool);
    }
}
