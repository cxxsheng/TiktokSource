package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IXn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2389081IXn {

    @SerializedName("seclink_white_list")
    public final List<String> LIZ;

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SecLinkLocalConfig:%s", this.LIZ);
    }

    public C2389081IXn() {
        this(CollectionsKt__CollectionsKt.mutableListOf("s3.bytecdn.cn", "aweme.snssdk.com", "f-moneyloan.snssdk.com", "haohuo.jinritemai.com", "m.zjbyte.net", "im.jinritemai.com", "fxg.jinritemai.com", "t.zijieimg.com", "d.toutiao.com", "www.iesdouyin.com", "lf3-sourcecdn-tos.idouyinstatic.com", "reading.snssdk.com", "ad.oceanengine.com", "i.snssdk.com", "hotsoon.snssdk.com", "e.snssdk.com", "v.douyin.com", "tp-pay.snssdk.com", "www.douyin.com", "ngcc.bytedance.com", "webcast.amemv.com", "open.douyin.com", "zjsms.com", "ffh.jinritemai.com", "isub.snssdk.com", "renzheng-doc.douyin.com", "renzheng.douyin.com", "mp.toutiao.com", "school.jinritemai.com"));
    }

    public C2389081IXn(List<String> whiteList) {
        Intrinsics.checkNotNullParameter(whiteList, "whiteList");
        this.LIZ = whiteList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2389081IXn)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2389081IXn) obj).LIZ}, new Object[]{this.LIZ});
    }
}
