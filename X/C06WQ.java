package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.06WQ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06WQ extends SSettingKey<Boolean> {
    public static final C06WQ LIZ = new C06WQ();

    /* JADX WARN: Illegal instructions before constructor call */
    public C06WQ() {
        Boolean bool = Boolean.TRUE;
        super("live_enable_merge_drawer_view_visiable", "聚合直播抽屉切换房间是否隐藏某些view，以达到无感知的清屏", bool, bool);
    }
}
