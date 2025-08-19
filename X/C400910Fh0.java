package X;

import com.ss.ugc.aweme.images.Image;
import com.ss.ugc.aweme.images.ImageAlbum;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fh0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400910Fh0 {
    public static final List<String> LIZ(ImageAlbum imageAlbum) {
        Intrinsics.checkNotNullParameter(imageAlbum, "<this>");
        List<Image> contents = imageAlbum.getContents();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(contents, 10));
        Iterator<T> it = contents.iterator();
        while (it.hasNext()) {
            arrayList.add(((Image) it.next()).getPath());
        }
        return arrayList;
    }
}
