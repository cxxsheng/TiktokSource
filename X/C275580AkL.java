package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0AkL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C275580AkL extends SSettingKey<Boolean> {
    public static final C275580AkL LIZ = new C275580AkL();

    /* JADX WARN: Illegal instructions before constructor call */
    public C275580AkL() {
        Boolean bool = Boolean.FALSE;
        super("live_enable_enterunsuccess_eventtrack", "进入房间失败或者首帧读取失败时是否停止发送duration埋点信息", bool, bool);
    }
}
