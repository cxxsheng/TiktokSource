package X;

import com.bytedance.android.ec.model.playback.ECReplayVideo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackVideoInfo;
import com.bytedance.android.ec.model.playback.ExplainReplaySubTitle;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OGo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C620830OGo implements QModel {
    public final ECUIPromotion a;
    public final long b;
    public final long c;
    public final boolean d;
    public boolean e;
    public boolean f;
    public int g;
    public ExplainPlaybackVideoInfo h;
    public ECReplayVideo i;
    public String j;
    public Integer k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public List<ExplainReplaySubTitle> f1914m;

    public C620830OGo() {
        this(false, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C620830OGo)) {
            return false;
        }
        C620830OGo c620830OGo = (C620830OGo) obj;
        return Intrinsics.areEqual(this.a, c620830OGo.a) && this.b == c620830OGo.b && this.c == c620830OGo.c && this.d == c620830OGo.d;
    }

    public final int hashCode() {
        ECUIPromotion eCUIPromotion = this.a;
        int iHashCode = eCUIPromotion == null ? 0 : eCUIPromotion.hashCode();
        long j = this.b;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.c;
        return ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.d ? 1231 : 1237);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECProductCardModel(promotion=");
        sb.append(this.a);
        sb.append(", explainStartTime=");
        sb.append(this.b);
        sb.append(", explainEndTime=");
        sb.append(this.c);
        sb.append(", isGenera=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C620830OGo(boolean z, int i) {
        this(null, 0L, 0L, (i & 8) != 0 ? false : z);
    }

    public C620830OGo(ECUIPromotion eCUIPromotion, long j, long j2, boolean z) {
        this.a = eCUIPromotion;
        this.b = j;
        this.c = j2;
        this.d = z;
        this.l = true;
    }
}
