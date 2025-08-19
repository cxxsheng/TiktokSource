package X;

import com.ss.android.ugc.aweme.im.abtest.QueryMediaType;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M6d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567160M6d {
    public static final C567150M6c LIZ(C567150M6c c567150M6c, QueryMediaType queryType, MediaAlbum2 menuAlbum2) {
        Intrinsics.checkNotNullParameter(c567150M6c, "<this>");
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        Intrinsics.checkNotNullParameter(menuAlbum2, "menuAlbum2");
        List<MediaModel> listLJ = c567150M6c.LJ(queryType, menuAlbum2);
        C567150M6c c567150M6c2 = new C567150M6c();
        c567150M6c2.LIZ(queryType, menuAlbum2, listLJ);
        return c567150M6c2;
    }
}
