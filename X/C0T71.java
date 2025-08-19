package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.xbiz.XBizEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T71, reason: invalid class name */
/* loaded from: classes11.dex */
public abstract class C0T71 extends XBizEvent {

    @SerializedName("type")
    public final String LIZJ;

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C0T71(String str, String str2) {
        super(str);
        this.LIZJ = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0T71(String creationId, String pageType, String subType) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(subType, "subType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(pageType);
        sb.append('.');
        sb.append(subType);
        this(creationId, StringBuilderCache.release(sb));
    }
}
