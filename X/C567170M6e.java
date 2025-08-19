package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.QueryMediaType;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M6e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567170M6e {
    public C567150M6c LIZ = new C567150M6c();
    public C567150M6c LIZIZ = new C567150M6c();

    public final C567150M6c LIZIZ(QueryMediaType queryType, MediaAlbum2 menuAlbum2) {
        boolean z;
        C567150M6c c567150M6c;
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        Intrinsics.checkNotNullParameter(menuAlbum2, "menuAlbum2");
        boolean zLJIIIIZZ = false;
        if (this.LIZIZ.LJ(queryType, menuAlbum2).size() >= this.LIZ.LJ(queryType, menuAlbum2).size()) {
            z = true;
            c567150M6c = this.LIZIZ;
        } else {
            z = false;
            c567150M6c = this.LIZ;
        }
        C567150M6c c567150M6cLIZ = C567160M6d.LIZ(c567150M6c, queryType, menuAlbum2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCacheData name:");
        sb.append(menuAlbum2.e);
        sb.append(" queryType ");
        sb.append(queryType);
        sb.append(" useFullData ");
        sb.append(z);
        C566920M5f.LIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getCacheData origin size ");
        sb2.append(c567150M6c.LJ(queryType, menuAlbum2).size());
        sb2.append(", filter size ");
        sb2.append(c567150M6cLIZ.LJ(queryType, menuAlbum2).size());
        sb2.append(' ');
        C566920M5f.LIZ(StringBuilderCache.release(sb2));
        if (z) {
            zLJIIIIZZ = this.LIZIZ.LJIIIIZZ();
        }
        c567150M6cLIZ.LIZJ = zLJIIIIZZ;
        return c567150M6cLIZ;
    }

    public final void LIZ(C567150M6c imAlbumModel, QueryMediaType queryType, boolean z) {
        Intrinsics.checkNotNullParameter(imAlbumModel, "imAlbumModel");
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        if (queryType == QueryMediaType.All) {
            this.LIZ.LIZJ();
            this.LIZ = imAlbumModel;
            imAlbumModel.LIZJ = z;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cacheFastAlbumData start, queryType ");
            sb.append(queryType);
            sb.append("，cache size ");
            sb.append(imAlbumModel.LJFF(QueryMediaType.All).size());
            C566920M5f.LIZ(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cacheFastAlbumData no need cache, queryType ");
        sb2.append(queryType);
        C566920M5f.LIZ(StringBuilderCache.release(sb2));
    }
}
