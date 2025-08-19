package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0hGz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1201900hGz {

    @SerializedName("enable_ai_search_deep_mode")
    public final boolean LIZ;

    @SerializedName("icon_dark")
    public final String LIZIZ = "https://p1-tt.byteimg.com/img/tos-cn-i-tt/c7d6f3bb4a9d4faa8f5984c970af5c7d~tplv-shrink:0:0.png";

    @SerializedName("icon_light")
    public final String LIZJ = "https://p1-tt.byteimg.com/img/tos-cn-i-tt/c7d6f3bb4a9d4faa8f5984c970af5c7d~tplv-shrink:0:0.png";

    @SerializedName("icon_dark_unselected")
    public final String LIZLLL = "https://p1-tt.byteimg.com/img/tos-cn-i-tt/587c6750401c4e049ee45e87897736f9~tplv-shrink:0:0.png";

    @SerializedName("icon_light_unselected")
    public final String LJ = "https://p1-tt.byteimg.com/img/tos-cn-i-tt/d1f28a3cfbfd479abde4d356dce84806~tplv-shrink:0:0.png";

    @SerializedName("search_aigc_model_name")
    public final String LJFF = "douyin_ai_think";

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJI = "深度思考";

    @SerializedName("network_mode_list")
    public final List<C1201910hH0> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new C1201910hH0[]{new C1201910hH0(0, "智能模式", "模型智能判断", "在需要时访问网络，帮你搜寻答案"), new C1201910hH0(1, "始终联网", "所有问题使用联网解答", "始终访问网络，帮你搜寻答案"), new C1201910hH0(2, "非联网", "所有问题不使用联网", "使用本地知识库为您解答")});

    @SerializedName("network_mode_default_type")
    public final int LJIIIIZZ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LJIIIIZZ;
    }

    public final List<C1201910hH0> LJFF() {
        return this.LJII;
    }

    public final String LJI() {
        return this.LJFF;
    }
}
