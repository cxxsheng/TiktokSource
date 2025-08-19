package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0MF2, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MF2 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ = "群聊创建成功";

    @SerializedName("sub_title")
    public String LIZIZ = "修改群信息，吸引更多人加入";

    @SerializedName("hint")
    public String LIZJ = "群聊创建成功";

    @SerializedName("contains_group_types")
    public List<Integer> LIZLLL = CollectionsKt__CollectionsJVMKt.listOf(1000);

    @SerializedName("items")
    public List<C569420MEv> LJ = CollectionsKt__CollectionsKt.listOf((Object[]) new C569420MEv[]{new C569420MEv("设置群头像", 3, null, CollectionsKt__CollectionsJVMKt.listOf(1000), null, null), new C569420MEv("设置群公告", 2, null, CollectionsKt__CollectionsJVMKt.listOf(1000), null, null), new C569420MEv("分享群聊", 1, null, CollectionsKt__CollectionsJVMKt.listOf(1000), null, null), new C569420MEv("设置群简介", 4, null, CollectionsKt__CollectionsJVMKt.listOf(1000), null, null)});

    public final List<C569420MEv> LIZ() {
        return this.LJ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final void LJFF() {
        this.LIZJ = "群聊创建成功";
    }

    public final void LJI() {
        this.LIZIZ = "现在就和朋友们聊起来吧";
    }

    public final void LJII() {
        this.LIZ = "群聊创建成功";
    }

    public final void LJ(List<C569420MEv> list) {
        this.LJ = list;
    }
}
