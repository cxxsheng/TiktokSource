package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xJr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1818720xJr {
    public boolean LIZ;
    public int LIZIZ;
    public SearchStickerAdapter LIZJ;

    public C1818720xJr() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1818720xJr)) {
            return false;
        }
        C1818720xJr c1818720xJr = (C1818720xJr) obj;
        return this.LIZ == c1818720xJr.LIZ && this.LIZIZ == c1818720xJr.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1818720xJr.LIZJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        SearchStickerAdapter searchStickerAdapter = this.LIZJ;
        return i + (searchStickerAdapter == null ? 0 : searchStickerAdapter.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerViewConfigueUseByXr(judgeIsFromXrAvCall=");
        sb.append(this.LIZ);
        sb.append(", keyBoardHeightUseByXr=");
        sb.append(this.LIZIZ);
        sb.append(", xrSearchStickerAdapter=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1818720xJr(int i) {
        this.LIZ = false;
        this.LIZIZ = 0;
        this.LIZJ = null;
    }
}
