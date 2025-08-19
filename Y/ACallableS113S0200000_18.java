package Y;

import X.C0TJ6;
import X.C0TJ9;
import X.C0TUA;
import X.C0TUQ;
import X.C0TUR;
import X.C0TYD;
import X.C0TYN;
import X.C1339120kqJ;
import X.C1G59;
import X.C2317371Fga;
import X.C373801Qn;
import X.C540660L2f;
import X.C676810QZw;
import X.C719710S4w;
import X.C751610TTo;
import X.C755990TeM;
import X.C769600U0t;
import X.InterfaceC744940T3x;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.VideoImageExtractBean;
import com.ss.android.ugc.aweme.services.effect.IEffectService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewPinchView;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishActivity;
import com.ss.android.ugc.aweme.tools.extract.CustomStickerExtractor;
import com.ss.android.ugc.aweme.tools.extract.ExtractFrameConfig;
import com.ss.android.ugc.aweme.tools.extract.InfiniCustomStickerExtractor;
import com.ss.android.ugc.aweme.tools.extract.NewCoverEditExtractor;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* loaded from: classes11.dex */
public class ACallableS113S0200000_18 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS113S0200000_18 aCallableS113S0200000_18) {
        ((IEffectService.OnVideoCoverCallback) aCallableS113S0200000_18.l0).onGetVideoCoverSuccess((Bitmap) aCallableS113S0200000_18.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$12(ACallableS113S0200000_18 aCallableS113S0200000_18) {
        return C719710S4w.LIZLLL((VideoPublishEditModel) aCallableS113S0200000_18.l1, ((C0TYN) aCallableS113S0200000_18.l0).l, 6);
    }

    public static final Object call$13(ACallableS113S0200000_18 aCallableS113S0200000_18) {
        return C719710S4w.LIZLLL((VideoPublishEditModel) aCallableS113S0200000_18.l1, ((C0TYD) aCallableS113S0200000_18.l0).o, 1);
    }

    public static final Object call$11(ACallableS113S0200000_18 aCallableS113S0200000_18) {
        return ((Function1) aCallableS113S0200000_18.l0).invoke(((C0TJ9) aCallableS113S0200000_18.l1).LIZLLL.get());
    }

    public static final Object call$2(ACallableS113S0200000_18 aCallableS113S0200000_18) {
        Application application = C2317371Fga.LIZ;
        Intrinsics.checkNotNullExpressionValue(application, "application");
        InfiniCustomStickerExtractor infiniCustomStickerExtractor = new InfiniCustomStickerExtractor(application, (CreationData) aCallableS113S0200000_18.l0);
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aCallableS113S0200000_18.l1;
        infiniCustomStickerExtractor.LJI(new C0TUA() { // from class: X.0TUV
            @Override // X.C0TUA
            public final void LIZ(boolean z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("slides_upload_task_tag sticker get frames result ");
                sb.append(z);
                UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb), false);
                taskCompletionSource.LIZJ(Boolean.valueOf(z));
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS113S0200000_18 aCallableS113S0200000_18) {
        Application application = C2317371Fga.LIZ;
        Intrinsics.checkNotNullExpressionValue(application, "application");
        C0TUR c0tur = new C0TUR(application, (CreationData) aCallableS113S0200000_18.l0);
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aCallableS113S0200000_18.l1;
        c0tur.LJI(new C0TUA() { // from class: X.0TUW
            @Override // X.C0TUA
            public final void LIZ(boolean z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("slides_upload_task_tag brush get frames result ");
                sb.append(z);
                UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb), false);
                taskCompletionSource.LIZJ(Boolean.valueOf(z));
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS113S0200000_18 aCallableS113S0200000_18) {
        if (((InterfaceC744940T3x) aCallableS113S0200000_18.l0).isImageEditMode()) {
            ((InterfaceC744940T3x) aCallableS113S0200000_18.l0).jm((EventMapBuilder) aCallableS113S0200000_18.l1);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS113S0200000_18 aCallableS113S0200000_18) {
        Object obj = aCallableS113S0200000_18.l0;
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aCallableS113S0200000_18.l1;
        if (obj instanceof VideoPublishEditModel) {
            new CustomStickerExtractor(C2317371Fga.LIZ, (VideoPublishEditModel) obj).LJI(new C0TUA() { // from class: X.0TUJ
                @Override // X.C0TUA
                public final void LIZ(boolean z) {
                    taskCompletionSource.LIZJ(null);
                }
            });
            return null;
        }
        if (obj instanceof CreationData) {
            new InfiniCustomStickerExtractor(C2317371Fga.LIZ, (CreationData) obj).LJI(new C0TUA() { // from class: X.0TUK
                @Override // X.C0TUA
                public final void LIZ(boolean z) {
                    taskCompletionSource.LIZJ(null);
                }
            });
            return null;
        }
        taskCompletionSource.LIZJ(null);
        return null;
    }

    public static final Object call$7(ACallableS113S0200000_18 aCallableS113S0200000_18) {
        if (((ImagesPublishActivity) aCallableS113S0200000_18.l0).getModel().isImageEditMode() && ((ImagesPublishActivity) aCallableS113S0200000_18.l0).getModel().getImageAlbumData().getImageAlbumItems().size() > 1) {
            VideoPublishEditModel model = ((ImagesPublishActivity) aCallableS113S0200000_18.l0).getModel();
            EventMapBuilder eventMapBuilder = (EventMapBuilder) aCallableS113S0200000_18.l1;
            Intrinsics.checkNotNull(eventMapBuilder);
            C755990TeM.LIZ(model, eventMapBuilder);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS113S0200000_18 aCallableS113S0200000_18) {
        Object obj = aCallableS113S0200000_18.l0;
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aCallableS113S0200000_18.l1;
        if (obj instanceof VideoPublishEditModel) {
            new C0TUQ(C2317371Fga.LIZ, (VideoPublishEditModel) obj).LJI(new C0TUA() { // from class: X.0TUS
                @Override // X.C0TUA
                public final void LIZ(boolean z) {
                    taskCompletionSource.LIZJ(null);
                }
            });
            return null;
        }
        if (obj instanceof CreationData) {
            new C0TUR(C2317371Fga.LIZ, (CreationData) obj).LJI(new C0TUA() { // from class: X.0TUT
                @Override // X.C0TUA
                public final void LIZ(boolean z) {
                    taskCompletionSource.LIZJ(null);
                }
            });
            return null;
        }
        taskCompletionSource.LIZJ(null);
        return null;
    }

    public static final Object call$1(ACallableS113S0200000_18 aCallableS113S0200000_18) {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        Drawable drawable = ((C769600U0t) aCallableS113S0200000_18.l0).a.getDrawable();
        if ((drawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable) != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
            Matrix matrix = new Matrix();
            PreviewPinchView previewPinchView = ((C769600U0t) aCallableS113S0200000_18.l0).a;
            previewPinchView.LJIIJ(matrix).postConcat(previewPinchView.f12466m);
            Matrix matrix2 = new Matrix();
            matrix2.preConcat(matrix);
            Rect visibleRect = ((C769600U0t) aCallableS113S0200000_18.l0).b.getVisibleRect();
            matrix2.postTranslate(-visibleRect.left, -visibleRect.top);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(visibleRect.width(), visibleRect.height(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap).drawBitmap(bitmap, matrix2, null);
            ((Function1) aCallableS113S0200000_18.l1).invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        } else {
            ((Function1) aCallableS113S0200000_18.l1).invoke(null);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$10(ACallableS113S0200000_18 aCallableS113S0200000_18) throws Exception {
        C0TJ9<?> c0tj9 = (C0TJ9) aCallableS113S0200000_18.l0;
        C0TJ6 c0tj6 = c0tj9.LJII;
        if (c0tj6 != null) {
            c0tj6.LIZ(c0tj9);
        }
        ((C0TJ9) aCallableS113S0200000_18.l0).LJFF = System.currentTimeMillis();
        C0TJ9 c0tj92 = (C0TJ9) aCallableS113S0200000_18.l0;
        ThreadMethodProxy.currentThread().getId();
        c0tj92.getClass();
        Object objCall = ((Callable) aCallableS113S0200000_18.l1).call();
        ((C0TJ9) aCallableS113S0200000_18.l0).LJI = System.currentTimeMillis();
        C0TJ9<?> c0tj93 = (C0TJ9) aCallableS113S0200000_18.l0;
        long j = c0tj93.LJI - c0tj93.LJFF;
        C0TJ6 c0tj62 = c0tj93.LJII;
        if (c0tj62 != null) {
            c0tj62.LIZJ(c0tj93, j);
        }
        return objCall;
    }

    public static final Object call$5(ACallableS113S0200000_18 aCallableS113S0200000_18) {
        Object obj = aCallableS113S0200000_18.l0;
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aCallableS113S0200000_18.l1;
        if (obj instanceof VideoPublishEditModel) {
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) obj;
            new NewCoverEditExtractor(C2317371Fga.LIZ, videoPublishEditModel.getNleCoverEditDraftModel(), videoPublishEditModel.extractFramesModel).LJI(new C0TUA() { // from class: X.0TUN
                @Override // X.C0TUA
                public final void LIZ(boolean z) {
                    taskCompletionSource.LIZJ(null);
                }
            });
            return null;
        }
        if (obj instanceof CreationData) {
            CreationData creationData = (CreationData) obj;
            new NewCoverEditExtractor(C2317371Fga.LIZ, creationData.getPublishModel().getNleCoverEditDraftModel(), creationData.getSafeData().getExtractFramesModel()).LJI(new C0TUA() { // from class: X.0TUO
                @Override // X.C0TUA
                public final void LIZ(boolean z) {
                    taskCompletionSource.LIZJ(null);
                }
            });
            return null;
        }
        taskCompletionSource.LIZJ(null);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r22v2 */
    public static final Object call$9(ACallableS113S0200000_18 aCallableS113S0200000_18) throws JSONException {
        int[] iArr;
        ?? r22;
        int[] intArray;
        if (!C676810QZw.LIZ(((C751610TTo) aCallableS113S0200000_18.l0).LJFF)) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            List<VideoImageExtractBean> list = ((C751610TTo) aCallableS113S0200000_18.l0).LJFF;
            Intrinsics.checkNotNull(list);
            for (VideoImageExtractBean videoImageExtractBean : list) {
                C751610TTo c751610TTo = (C751610TTo) aCallableS113S0200000_18.l0;
                String sourcePath = videoImageExtractBean.getSourcePath();
                c751610TTo.getClass();
                if (FileAdapterUtils.LJIJ(sourcePath, true)) {
                    arrayList.add(videoImageExtractBean);
                } else {
                    arrayList2.add(videoImageExtractBean);
                }
            }
            HashSet hashSet = new HashSet();
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                iArr = ExtractFrameConfig.LIZ;
                if (!zHasNext) {
                    break;
                }
                Bitmap bitmapLIZ = C540660L2f.LIZ(((VideoImageExtractBean) it.next()).getSourcePath(), iArr);
                if (bitmapLIZ != null) {
                    String strLIZIZ = ((C751610TTo) aCallableS113S0200000_18.l0).LIZIZ.LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(strLIZIZ, "generatePhotoPath(...)");
                    C540660L2f.LJII(70, Bitmap.CompressFormat.JPEG, bitmapLIZ, new File(strLIZIZ));
                    hashSet.add(strLIZIZ);
                }
            }
            String strRelease = ((C751610TTo) aCallableS113S0200000_18.l0).LIZIZ.LIZIZ;
            Intrinsics.checkNotNull(strRelease);
            String separator = File.separator;
            Intrinsics.checkNotNullExpressionValue(separator, "separator");
            int i = 0;
            if (!StringsKt__StringsJVMKt.endsWith$default(strRelease, separator, false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(separator);
                strRelease = StringBuilderCache.release(sb);
            }
            Iterator it2 = arrayList2.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                int i3 = i2 + 1;
                VideoImageExtractBean videoImageExtractBean2 = (VideoImageExtractBean) it2.next();
                String sourcePath2 = videoImageExtractBean2.getSourcePath();
                ((C751610TTo) aCallableS113S0200000_18.l0).getClass();
                if (videoImageExtractBean2.getCutDuration() != 0) {
                    int cutDuration = ((int) videoImageExtractBean2.getCutDuration()) / ExtractFrameConfig.LIZIZ;
                    if (C373801Qn.LIZ() > 0) {
                        cutDuration = (((int) videoImageExtractBean2.getCutDuration()) / ExtractFrameConfig.LIZIZ) + 1;
                    }
                    intArray = new int[cutDuration];
                    for (int i4 = 0; i4 < cutDuration; i4++) {
                        intArray[i4] = (int) ((ExtractFrameConfig.LIZIZ * i4) + videoImageExtractBean2.getStartPosition());
                    }
                    r22 = 0;
                } else {
                    r22 = 0;
                    intArray = ArraysKt___ArraysKt.toIntArray(new Integer[i]);
                }
                int i5 = iArr[r22];
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(i2);
                sb2.append("extract_frame");
                int iSaveVideoFrames = VEUtils.saveVideoFrames(sourcePath2, intArray, i5, -1, r22, strRelease, StringBuilderCache.release(sb2), 1);
                if (iSaveVideoFrames != 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("NewMvMediaExtractor-");
                    sb3.append("error_code:");
                    sb3.append(iSaveVideoFrames);
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb3.append("extractorType:");
                    sb3.append(((C751610TTo) aCallableS113S0200000_18.l0).LIZ());
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb3.append("path:");
                    sb3.append(videoImageExtractBean2.getSourcePath());
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb3.append("file exist:");
                    sb3.append(FileUtils.LIZJ(videoImageExtractBean2.getSourcePath()));
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb3.append("video_cnt:");
                    sb3.append(arrayList2.size());
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb3.append("pic_cnt:");
                    sb3.append(arrayList.size());
                    String strRelease2 = StringBuilderCache.release(sb3);
                    Intrinsics.checkNotNullExpressionValue(strRelease2, "toString(...)");
                    C1G59.LIZLLL(C1339120kqJ.LIZIZ, "saveVideoFrames", strRelease2);
                    ((C751610TTo) aCallableS113S0200000_18.l0).LJ(iSaveVideoFrames, strRelease2);
                } else {
                    ((C751610TTo) aCallableS113S0200000_18.l0).LJ(iSaveVideoFrames, "");
                }
                i = 0;
                i2 = i3;
            }
            File[] fileArrListFiles = new File(strRelease).listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                Iterator it3 = ArrayIteratorKt.iterator(fileArrListFiles);
                while (it3.hasNext()) {
                    hashSet.add(((File) it3.next()).getAbsolutePath());
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it4 = hashSet.iterator();
            Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
            while (it4.hasNext()) {
                Object next = it4.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                arrayList3.add(next);
            }
            ExtractFramesModel extractFramesModel = (ExtractFramesModel) ((Ref.ObjectRef) aCallableS113S0200000_18.l1).element;
            if (extractFramesModel != null) {
                ArrayList<FrameItem> arrayList4 = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                Iterator it5 = arrayList3.iterator();
                while (it5.hasNext()) {
                    arrayList4.add(new FrameItem((String) it5.next(), 1, -1, false, null, null));
                }
                extractFramesModel.addFrameSegment(arrayList4);
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS113S0200000_18(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
