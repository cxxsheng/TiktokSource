package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FZW, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FZW {

    @SerializedName("mango_invite_fake_notice_config")
    public final C1855450yH6 LIZ;

    @SerializedName("mango_tip_fake_notice_config")
    public final C1855450yH6 LIZIZ;

    @SerializedName("mango_entrance_anim_config")
    public final C779580UbJ LIZJ;

    @SerializedName("mango_mget_popup_config")
    public final C1FZT LIZLLL;

    public final C1855450yH6 LIZ() {
        return this.LIZ;
    }

    public final C1FZT LIZIZ() {
        return this.LIZLLL;
    }

    public final C1855450yH6 LIZJ() {
        return this.LIZIZ;
    }

    public C1FZW() {
        C1855450yH6 c1855450yH6 = new C1855450yH6(true, 5, "和朋友春节聊天开红包，最高得 88 元 ", "邀请对方", "education_panel_schema", "education_panel_schema", "mango25_guide_notice", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", "mango25_guide_notice")));
        C1855450yH6 c1855450yH62 = new C1855450yH6(false, -1, "聊天开红包活动春节版已开启 ", "去查看", "task_panel_schema", "education_panel_schema", "mango25_daily_to_spring_notice", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", "mango25_daily_to_spring_notice")));
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{1736784000L, 1737475200L, 1737993600L, 1738080000L, 1738252800L, 1738425600L});
        DefaultFlavorService.LIZIZ().LJJIIZ();
        this(c1855450yH6, c1855450yH62, new C779580UbJ(listListOf, 0L), new C1FZT(4, 3, 10, true));
    }

    public C1FZW(C1855450yH6 c1855450yH6, C1855450yH6 c1855450yH62, C779580UbJ entranceAnimConfig, C1FZT popupConfig) {
        Intrinsics.checkNotNullParameter(entranceAnimConfig, "entranceAnimConfig");
        Intrinsics.checkNotNullParameter(popupConfig, "popupConfig");
        this.LIZ = c1855450yH6;
        this.LIZIZ = c1855450yH62;
        this.LIZJ = entranceAnimConfig;
        this.LIZLLL = popupConfig;
    }
}
