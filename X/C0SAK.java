package X;

import Y.ACallableS52S0300000_17;
import bolts.Task;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SAK, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SAK {
    public static final C1894850zIe LIZ(String dirPath, VideoPublishEditModel publishEditModel, int i, Function1<? super List<C719950S5u>, Unit> afterUploadSuccess) {
        C0SFS c0sfs;
        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(afterUploadSuccess, "afterUploadSuccess");
        C1894850zIe c1894850zIe = new C1894850zIe();
        if (publishEditModel.isImageEditMode() && i != 0) {
            List<ImageEditBean> imageAlbumItems = publishEditModel.getImageAlbumData().getImageAlbumItems();
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(imageAlbumItems.get(i2).getOriginalImageInfo().getOriginFilePathBeforeCheck());
            }
            c0sfs = new C0SFS(arrayList, dirPath);
        } else {
            c0sfs = null;
        }
        Task.callInBackground(new ACallableS52S0300000_17(c1894850zIe, c0sfs, afterUploadSuccess, 2));
        return c1894850zIe;
    }
}
