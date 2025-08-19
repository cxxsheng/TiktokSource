package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ttX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687080ttX implements C2Model, InterfaceC942300aWH {
    public final Aweme a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1687080ttX) && Intrinsics.areEqual(this.a, ((C1687080ttX) obj).a);
    }

    public final int hashCode() {
        Aweme aweme = this.a;
        if (aweme == null) {
            return 0;
        }
        return aweme.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MLChannelBannerCardBigModel(aweme=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC942300aWH
    public final Aweme getAweme() {
        return this.a;
    }

    public C1687080ttX(Aweme aweme) {
        this.a = aweme;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final C2FeedPayloads changePayload(C2Model c2Model) {
        return C2Model.DefaultImpls.changePayload(this, c2Model);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final boolean areContentsTheSame(C2Model c2Model, C2Model c2Model2) {
        if ((c2Model instanceof C1687080ttX) && (c2Model2 instanceof C1687080ttX)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final boolean areItemsTheSame(C2Model c2Model, C2Model c2Model2) {
        if ((c2Model instanceof C1687080ttX) && (c2Model2 instanceof C1687080ttX)) {
            return true;
        }
        return false;
    }
}
