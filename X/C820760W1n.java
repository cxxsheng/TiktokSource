package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0W1n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C820760W1n {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ = "谁可以看我的{social_brand}";

    @SerializedName("options")
    public final List<C820770W1o> LIZIZ;

    public final List<C820770W1o> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return BrandService.INSTANCE.getString(this.LIZ);
    }

    public C820760W1n() {
        C820770W1o c820770W1o = new C820770W1o();
        c820770W1o.LJ("默认");
        c820770W1o.LIZLLL("非朋友可以看最近 3 条{social_brand}，朋友可以看全部{social_brand}");
        c820770W1o.LJFF(1);
        C820770W1o c820770W1o2 = new C820770W1o();
        c820770W1o2.LJ("朋友可见");
        c820770W1o2.LIZLLL("只有朋友可以看你的{social_brand}");
        c820770W1o2.LJFF(0);
        this.LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new C820770W1o[]{c820770W1o, c820770W1o2});
    }
}
