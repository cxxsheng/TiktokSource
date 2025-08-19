package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U5q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C770870U5q {

    @SerializedName("actorInfo")
    public final Map<String, C770760U5f> LIZ;

    @SerializedName("isShowPromptGuide")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C770870U5q)) {
            return false;
        }
        C770870U5q c770870U5q = (C770870U5q) obj;
        return Intrinsics.areEqual(this.LIZ, c770870U5q.LIZ) && this.LIZIZ == c770870U5q.LIZIZ;
    }

    public final int hashCode() {
        Map<String, C770760U5f> map = this.LIZ;
        return ((map == null ? 0 : map.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageTemplateSettingData(actorInfo=");
        sb.append(this.LIZ);
        sb.append(", isShowPromptGuide=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, C770760U5f> LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C770870U5q() {
        this(MapsKt__MapsKt.hashMapOf(TuplesKt.to("default", new C770760U5f("如果模板侵犯了您的任何权益，可以通过抖音App-意见反馈与我们取得联系。", null, null, null, null)), TuplesKt.to("xingtu", new C770760U5f("模板来自醒图创作者投稿，如果模板侵犯了您的任何权益，可以通过醒图App-意见反馈、或发送邮件到醒图客服邮箱support@retouchpics.com与我们取得联系。", "https://lf3-static.bytednsdoc.com/obj/eden-cn/fjnupreh7pebfnuhd/ic_xingtu_black_2x.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/fjnupreh7pebfnuhd/ic_xingtu_black_3x.png", "tmplListUIIcon2x\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/fjnupreh7pebfnuhd/ic_xingtu_white_2x.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/fjnupreh7pebfnuhd/ic_xingtu_white_3x.png"))), true);
    }

    public C770870U5q(Map<String, C770760U5f> map, boolean z) {
        this.LIZ = map;
        this.LIZIZ = z;
    }
}
