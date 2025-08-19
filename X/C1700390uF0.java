package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.playlet.model.PlayletCinemaCardFeedStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uF0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1700390uF0 implements C2Model, C13KR, InterfaceC942300aWH {
    public final PlayletCinemaCardFeedStruct a;
    public final Aweme b;
    public boolean c;

    @Override // X.C13KR
    public final UrlModel LIZ() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1700390uF0)) {
            return false;
        }
        C1700390uF0 c1700390uF0 = (C1700390uF0) obj;
        return Intrinsics.areEqual(this.a, c1700390uF0.a) && Intrinsics.areEqual(this.b, c1700390uF0.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Aweme aweme = this.b;
        return iHashCode + (aweme == null ? 0 : aweme.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TripleColumnPlayletCoverCardModel(seriesCardFeedStruct=");
        sb.append(this.a);
        sb.append(", aweme=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC942300aWH
    public final Aweme getAweme() {
        return this.b;
    }

    @Override // X.C13KP
    public final String LJ() {
        String aid;
        Aweme aweme = this.b;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    @Override // X.C13KR
    public final UrlModel LJIILIIL() {
        SeriesStructV2 seriesStructV2 = this.a.seriesInfo;
        if (seriesStructV2 != null) {
            return seriesStructV2.coverUrl;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final C2FeedPayloads changePayload(C2Model c2Model) {
        return C2Model.DefaultImpls.changePayload(this, c2Model);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final boolean areContentsTheSame(C2Model c2Model, C2Model c2Model2) {
        return C2Model.DefaultImpls.areContentsTheSame(this, c2Model, c2Model2);
    }

    public C1700390uF0(PlayletCinemaCardFeedStruct seriesCardFeedStruct, Aweme aweme) {
        Intrinsics.checkNotNullParameter(seriesCardFeedStruct, "seriesCardFeedStruct");
        this.a = seriesCardFeedStruct;
        this.b = aweme;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final boolean areItemsTheSame(C2Model c2Model, C2Model c2Model2) {
        String str;
        SeriesStructV2 seriesStructV2;
        SeriesStructV2 seriesStructV22;
        if ((c2Model instanceof C1700390uF0) && (c2Model2 instanceof C1700390uF0)) {
            PlayletCinemaCardFeedStruct playletCinemaCardFeedStruct = ((C1700390uF0) c2Model).a;
            String str2 = null;
            if (playletCinemaCardFeedStruct != null && (seriesStructV22 = playletCinemaCardFeedStruct.seriesInfo) != null) {
                str = seriesStructV22.seriesId;
            } else {
                str = null;
            }
            PlayletCinemaCardFeedStruct playletCinemaCardFeedStruct2 = ((C1700390uF0) c2Model2).a;
            if (playletCinemaCardFeedStruct2 != null && (seriesStructV2 = playletCinemaCardFeedStruct2.seriesInfo) != null) {
                str2 = seriesStructV2.seriesId;
            }
            return TextUtils.equals(str, str2);
        }
        return false;
    }
}
