package X;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.images.HDRInfo;
import com.ss.android.ugc.aweme.images.ImageAdjustInfo;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageFilterInfo;
import com.ss.android.ugc.aweme.images.ImageStickerInfo;
import com.ss.android.ugc.aweme.images.OriginalImageInfo;
import com.ss.android.ugc.aweme.images.PreviewImageInfo;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0SZV, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SZV {
    public static final void LIZIZ(VideoPublishEditModel model, List<Triple<String, String, String>> list) {
        boolean enableHDRNet;
        Intrinsics.checkNotNullParameter(model, "model");
        ArrayList arrayList = new ArrayList();
        List<ImageEditBean> imageAlbumItems = model.getImageAlbumData().getImageAlbumItems();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageAlbumItems, 10));
        Iterator<T> it = imageAlbumItems.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ImageEditBean) it.next()).getOriginalImageInfo().getOriginPath());
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) model.getImageAlbumData().getImageAlbumItems());
        if (!model.getImageAlbumData().getImageAlbumItems().isEmpty()) {
            enableHDRNet = model.getImageAlbumData().getImageAlbumItems().get(0).getHdrInfo().getEnableHDRNet();
        } else {
            enableHDRNet = false;
        }
        SparseIntArray sparseIntArray = new SparseIntArray();
        Intrinsics.checkNotNull(list);
        String videoCoverPath = null;
        int size = 0;
        for (Triple<String, String, String> triple : list) {
            if (mutableList.contains(triple.getSecond())) {
                int iIndexOf = mutableList.indexOf(triple.getSecond());
                arrayList.add(mutableList2.get(iIndexOf));
                if (iIndexOf == model.getCoverPublishModel().getImageCurrentIndex()) {
                    size = arrayList.size() - 1;
                    videoCoverPath = model.getVideoCoverPath();
                }
                sparseIntArray.put(iIndexOf, arrayList.size() - 1);
            } else {
                arrayList.add(new ImageEditBean(new OriginalImageInfo(triple.getThird(), 0, 0, 1.0f, triple.getSecond(), triple.getFirst()), new ImageFilterInfo("", "", "", 0.0f, null, ""), new HDRInfo(enableHDRNet), new ImageStickerInfo(new ArrayList()), 0, 0, new ImageAdjustInfo(1.0f, 0.0f, 0.0f, 0, false, 0.0f, 0.0f), "", new PreviewImageInfo(null, false, null, false, null), null, null, null, null));
            }
        }
        model.setImageAlbumData(new ImageAlbumData(arrayList, null, null, null));
        model.setVideoCoverPath(videoCoverPath);
        model.getCoverPublishModel().setImageCurrentIndex(size);
        List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI(model.getMainBusinessContext(), 19, InteractTrackPage.TRACK_PAGE_EDIT);
        Intrinsics.checkNotNullExpressionValue(listLJIIJJI, "getTrackByType(...)");
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : listLJIIJJI) {
            if (sparseIntArray.get(C0G0D.LJI(((InteractStickerStruct) obj).imageIndex), -1) != -1) {
                arrayList3.add(obj);
            }
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            InteractStickerStruct interactStickerStruct = (InteractStickerStruct) it2.next();
            interactStickerStruct.imageIndex = Integer.valueOf(sparseIntArray.get(C0G0D.LJI(interactStickerStruct.imageIndex)));
        }
        model.setMainBusinessData(C0TMS.LJIJI(model.getMainBusinessContext(), arrayList3, InteractTrackPage.TRACK_PAGE_EDIT));
    }

    public static final ArrayList<String> LIZ(List<String> srcSelectMediaList, final String creationId, ArrayList<Triple<String, String, String>> pathList, final List<? extends MediaModel> list, VideoPublishEditModel publishEditModel) {
        Intrinsics.checkNotNullParameter(srcSelectMediaList, "srcSelectMediaList");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(pathList, "pathList");
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(2, RangesKt___RangesKt.coerceAtMost(Runtime.getRuntime().availableProcessors() - 1, 6)) * 2;
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.nThread(iCoerceAtLeast);
        ExecutorService executorServiceCreateExecutor = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        ArrayList arrayList = new ArrayList();
        final SparseArray sparseArray = new SparseArray();
        List<ImageEditBean> imageAlbumItems = publishEditModel.getImageAlbumData().getImageAlbumItems();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageAlbumItems, 10));
        Iterator<T> it = imageAlbumItems.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ImageEditBean) it.next()).getOriginalImageInfo().getOriginPath());
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        final DraftPathService draftPathServiceLJ = C2268221DjV.LIZ().LJLL().LJ(creationId);
        ArrayList<String> arrayList3 = new ArrayList<>();
        final int i = 0;
        for (String str : srcSelectMediaList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final String str2 = str;
            if (mutableList.contains(str2)) {
                sparseArray.put(i, new Triple("", str2, str2));
            } else {
                arrayList.add(new Callable(str2, draftPathServiceLJ, sparseArray, list, i, creationId) { // from class: X.0GiA
                    public final /* synthetic */ String a;
                    public final /* synthetic */ InterfaceC429180GlV b;
                    public final /* synthetic */ SparseArray<Triple<String, String, String>> c;
                    public final /* synthetic */ List<MediaModel> d;
                    public final /* synthetic */ int e;

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        String strLJIILIIL = FileAdapterUtils.LJIILIIL(this.a, false);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(UUID.randomUUID());
                        sb.append('.');
                        sb.append(strLJIILIIL);
                        File fileLIZJ = this.b.LIZJ(this.a, StringBuilderCache.release(sb), DraftResourceType.MULTI_IMAGE);
                        if (fileLIZJ != null) {
                            SparseArray<Triple<String, String, String>> sparseArray2 = this.c;
                            List<MediaModel> list2 = this.d;
                            int i3 = this.e;
                            String str3 = this.a;
                            synchronized (sparseArray2) {
                                if (list2 != null) {
                                    if (((MediaModel) CollectionsKt___CollectionsKt.getOrNull(list2, i3)) == null) {
                                    }
                                    sparseArray2.put(i3, new Triple<>(fileLIZJ.getAbsolutePath(), str3, fileLIZJ.getAbsolutePath()));
                                }
                                C429360Gln.LIZJ(str3);
                                sparseArray2.put(i3, new Triple<>(fileLIZJ.getAbsolutePath(), str3, fileLIZJ.getAbsolutePath()));
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
            i = i2;
        }
        executorServiceCreateExecutor.invokeAll(arrayList);
        int size = sparseArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            int iKeyAt = sparseArray.keyAt(i3);
            Triple<String, String, String> triple = (Triple) sparseArray.valueAt(i3);
            arrayList3.add(iKeyAt, triple.getThird());
            pathList.add(iKeyAt, triple);
        }
        executorServiceCreateExecutor.shutdown();
        return arrayList3;
    }
}
