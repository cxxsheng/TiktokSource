package X;

import com.ss.android.ugc.aweme.compliance.api.model.TimingCloseType;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0kX4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327190kX4 {
    public static final ArrayList<C1327210kX6> LIZ;

    static {
        TimingCloseType timingCloseType = TimingCloseType.STABLE_TIME;
        LIZ = CollectionsKt__CollectionsKt.arrayListOf(new C1327210kX6(TimingCloseType.NOT_OPEN, "不开启"), new C1327210kX6(TimingCloseType.PLAY_OVER, "播完当前"), new C1327210kX6(900L, timingCloseType, "15 分钟"), new C1327210kX6(1800L, timingCloseType, "30 分钟"), new C1327210kX6(3600L, timingCloseType, "60 分钟"), new C1327210kX6(0L, TimingCloseType.CUSTOM_TIME, "自定义"));
    }
}
