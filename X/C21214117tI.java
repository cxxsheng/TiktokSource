package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.serialize.Json;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17tI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21214117tI extends C21128817fX {
    public final String LJIILJJIL;

    @Override // X.C21215217tT
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TTMD5ResourceRequest{mId=");
        sb.append(this.LIZ);
        sb.append(", mUrls='");
        String json = GsonProtectorUtils.toJson(Json.getGson(), this.LIZIZ);
        Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
        sb.append(json);
        sb.append("', mMd5='");
        sb.append(this.LIZJ);
        sb.append("', mSourceFrom='");
        sb.append(this.LIZLLL);
        sb.append("', mNeedToUnzip=");
        sb.append(this.LJ);
        sb.append(", mTTMD5=");
        String str = this.LJIILJJIL;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21214117tI(long j, String[] urls, String md5, String str, long j2, C21128117fQ fileCacheService) {
        super(j, urls, md5, j2, fileCacheService);
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(fileCacheService, "fileCacheService");
        this.LJIILJJIL = str;
    }
}
