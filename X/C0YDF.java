package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YDF, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YDF {
    public final Aweme LIZ;
    public final List<Aweme> LIZIZ;
    public final View LIZJ;
    public final Context LIZLLL;
    public final String LJ;
    public Bundle LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0YDF)) {
            return false;
        }
        C0YDF c0ydf = (C0YDF) obj;
        return Intrinsics.areEqual(this.LIZ, c0ydf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ydf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ydf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0ydf.LIZLLL) && Intrinsics.areEqual(this.LJ, c0ydf.LJ) && Intrinsics.areEqual(this.LJFF, c0ydf.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        View view = this.LIZJ;
        int iHashCode2 = (((((iHashCode + (view == null ? 0 : view.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        Bundle bundle = this.LJFF;
        return iHashCode2 + (bundle != null ? bundle.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FixedPlatformVideoDetailData(aweme=");
        sb.append(this.LIZ);
        sb.append(", awemeList=");
        sb.append(this.LIZIZ);
        sb.append(", locationView=");
        sb.append(this.LIZJ);
        sb.append(", context=");
        sb.append(this.LIZLLL);
        sb.append(", enterFrom=");
        sb.append(this.LJ);
        sb.append(", bundle=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0YDF(Aweme aweme, List awemeList, View view, Context context) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = aweme;
        this.LIZIZ = awemeList;
        this.LIZJ = view;
        this.LIZLLL = context;
        this.LJ = "homepage_search_result";
        this.LJFF = null;
    }
}
