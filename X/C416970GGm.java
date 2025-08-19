package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GGm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416970GGm {
    public static final UrlModel LIZ(UrlStruct urlStruct) {
        Intrinsics.checkNotNullParameter(urlStruct, "<this>");
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(urlStruct.getUrlListImpl());
        urlModel.setUri(urlStruct.getUriImpl());
        return urlModel;
    }

    public static final UrlStruct LIZJ(UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "<this>");
        return new UrlStruct(urlModel.getUri(), urlModel.getUrlList());
    }

    public static final List<UrlModel> LIZIZ(List<UrlStruct> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(LIZ((UrlStruct) it.next()));
        }
        return arrayList;
    }

    public static final List<UrlStruct> LIZLLL(List<? extends UrlModel> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(LIZJ((UrlModel) it.next()));
        }
        return arrayList;
    }
}
