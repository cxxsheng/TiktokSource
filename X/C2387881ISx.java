package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ISx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387881ISx {

    @SerializedName("button")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final C2387871ISw LIZJ;

    @SerializedName("douyin_auth_text_color")
    public final String LIZLLL;

    @SerializedName("test_num")
    public final String LJ;

    public C2387881ISx() {
        this("立即关联", "关联当前手机号*所登录的抖音，或以此号注册抖音并关联", new C2387871ISw("关联抖音后开启互动", "关联抖音后解锁更多功能体验", "关联抖音后解锁更多功能体验", "关联抖音领优惠券", "关联抖音后开启互动", "关联抖音后开启互动", "关联抖音后开启互动", "关联抖音后开启互动", "关联抖音后开启互动", "关联抖音后开启互动", "关联抖音后开启互动", "关联抖音后开启互动", "关联抖音后开始购物", "关联抖音后开始购物", "关联抖音后解锁更多功能体验", "关联抖音后解锁更多功能体验", "关联抖音后解锁更多功能体验"), "#FFFE2C55", "0");
    }

    public C2387881ISx(String button, String content, C2387871ISw title, String douYinAuthColor, String testNum) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(douYinAuthColor, "douYinAuthColor");
        Intrinsics.checkNotNullParameter(testNum, "testNum");
        this.LIZ = button;
        this.LIZIZ = content;
        this.LIZJ = title;
        this.LIZLLL = douYinAuthColor;
        this.LJ = testNum;
    }
}
