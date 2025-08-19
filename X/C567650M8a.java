package X;

import Y.AComparatorS67S0000000_13;
import Y.AFunctionS446S0100000_13;
import android.net.Uri;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.repository.api.MediaSubType;
import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.repo.compat.CompatMediaItem;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS83S0110000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M8a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567650M8a {
    public static final List<InterfaceC568000M9j> LIZJ(List<MyMediaModel> list) {
        MediaType mediaType;
        BuiltInMaterialType builtInMaterialType;
        ArrayList arrayList = new ArrayList();
        for (MyMediaModel myMediaModel : list) {
            long id = myMediaModel.getId();
            String fileLocalUriPath = myMediaModel.getFileLocalUriPath();
            long date = myMediaModel.getDate();
            int height = myMediaModel.getHeight();
            int width = myMediaModel.getWidth();
            long fileSize = myMediaModel.getFileSize();
            if (myMediaModel.isVideoType()) {
                mediaType = MediaType.VIDEO;
            } else {
                mediaType = MediaType.IMAGE;
            }
            long duration = myMediaModel.getDuration();
            String fileName = myMediaModel.getFileName();
            String mimeType = myMediaModel.getMimeType();
            String relativePath = myMediaModel.getRelativePath();
            String str = myMediaModel.o;
            if (myMediaModel.isVideoType()) {
                builtInMaterialType = BuiltInMaterialType.VIDEO;
            } else {
                builtInMaterialType = BuiltInMaterialType.IMAGE;
            }
            arrayList.add(new CompatMediaItem(Uri.EMPTY, builtInMaterialType, date, 0L, duration, height, width, fileLocalUriPath, fileSize, mimeType, myMediaModel.getRotateDegree(), mediaType, 0, "", id, "", str, relativePath, fileName, new ArrayList(), MediaSubType.NONE));
        }
        return arrayList;
    }

    public static Observable LIZ(Observable observable, Function1 converter) {
        AComparatorS67S0000000_13 comparator = C567580M7t.LIZ;
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Intrinsics.checkNotNullParameter(converter, "converter");
        Observable map = observable.map(new AFunctionS446S0100000_13(new ALambdaS486S0200000_13(converter, (Function1<? super List<? extends C099G>, ? extends List<MyMediaModel>>) comparator, (Comparator<MyMediaModel>) 20), 12));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static Single LIZIZ(Single single, Function1 converter) {
        Intrinsics.checkNotNullParameter(single, "<this>");
        Intrinsics.checkNotNullParameter(converter, "converter");
        Single map = single.map(new AFunctionS446S0100000_13(new ALambdaS83S0110000_13(false, (boolean) converter, (Function1<? super List<? extends C099G>, ? extends List<MyMediaModel>>) 0), 12));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
