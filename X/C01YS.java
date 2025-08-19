package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

@ABKey("alog_install_enable_time_by_day")
/* renamed from: X.01YS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01YS extends AbstractC392601Xt {
    public static final C01YS LIZ = new C01YS();

    @Group(isDefault = true, value = "一直有效")
    public static final int LIZIZ = UserPublishActiveness.INVALID_VALUE;
    public static final long LIZJ = System.currentTimeMillis();

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final String kevaKey() {
        return "alog_install_enable_time_by_day";
    }

    @Override // X.AbstractC392601Xt, com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final /* bridge */ /* synthetic */ Integer getDefValue() {
        return getDefValue();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC392601Xt, com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final Integer getDefValue() {
        return Integer.valueOf(LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final Integer abValue() {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "alog_install_enable_time_by_day", 31744, UserPublishActiveness.INVALID_VALUE));
    }
}
