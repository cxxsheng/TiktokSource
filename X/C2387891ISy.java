package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ISy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387891ISy {

    @SerializedName("agreement")
    public final C1IT0 LIZ;

    @SerializedName("oneKeyAuth")
    public final C2387881ISx LIZIZ;

    @SerializedName("passive")
    public final C2387901ISz LIZJ;

    public C2387891ISy() {
        this(new C1IT0("同意并继续", "授权协议"), new C2387881ISx("立即关联", "关联当前手机号*所登录的抖音，或以此号注册抖音并关联", new C2387871ISw("关联抖音后开启互动", "关联抖音后解锁更多功能体验", "关联抖音后解锁更多功能体验", "关联抖音领优惠券", "关联抖音后开启互动", "关联抖音后开启互动", "关联抖音后开启互动", "关联抖音后开启互动", "关联抖音后开启互动", "关联抖音后开启互动", "关联抖音后开启互动", "关联抖音后开启互动", "关联抖音后开始购物", "关联抖音后开始购物", "关联抖音后解锁更多功能体验", "关联抖音后解锁更多功能体验", "关联抖音后解锁更多功能体验"), "#FFFE2C55", "0"), new C2387901ISz("立即关联", "关联抖音，使用更多直播功能"));
    }

    public C2387891ISy(C1IT0 agreement, C2387881ISx oneKeyAuth, C2387901ISz passive) {
        Intrinsics.checkNotNullParameter(agreement, "agreement");
        Intrinsics.checkNotNullParameter(oneKeyAuth, "oneKeyAuth");
        Intrinsics.checkNotNullParameter(passive, "passive");
        this.LIZ = agreement;
        this.LIZIZ = oneKeyAuth;
        this.LIZJ = passive;
    }
}
