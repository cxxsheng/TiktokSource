package Y;

import X.C0GU1;
import X.C0RPQ;
import X.C0RUV;
import X.C0RVK;
import X.C0SZ4;
import X.C675500QUv;
import X.C699370ROq;
import X.C699530RPg;
import X.C708550Rk2;
import X.C733480Sj9;
import X.InterfaceC730710Seg;
import X.ViewOnClickListenerC702000RYt;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.ecommerce.edit.ShootingPhotoPreviewActivity;
import com.ss.android.ugc.aweme.ecommerce.im.edit.ECommerceIMPhotoPreviewActivity;
import com.ss.android.ugc.aweme.experiment.CommentSupportShootLiveExp;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvNetFileBean;
import com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.CommentAlbumFlowResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.EditorCompileFlowResult;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import com.ss.android.ugc.aweme.tools.mvtemplate.integration.CreativeMvTemplateServiceBaseImpl;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class ACallableS112S0200000_16 implements Callable {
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
            default:
                return null;
        }
    }

    public static final Object call$10(ACallableS112S0200000_16 aCallableS112S0200000_16) {
        ((C699370ROq) aCallableS112S0200000_16.l0).LIZ((C0RPQ) aCallableS112S0200000_16.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS112S0200000_16 aCallableS112S0200000_16) {
        ((C699530RPg) aCallableS112S0200000_16.l0).LIZJ.invoke((C0RVK) aCallableS112S0200000_16.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS112S0200000_16 aCallableS112S0200000_16) {
        ((C699530RPg) aCallableS112S0200000_16.l0).LIZJ.invoke((C0RVK) aCallableS112S0200000_16.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS112S0200000_16 aCallableS112S0200000_16) {
        String designerId = ((Effect) aCallableS112S0200000_16.l0).getDesignerId();
        if (designerId == null) {
            designerId = "";
        }
        return ((ViewOnClickListenerC702000RYt) aCallableS112S0200000_16.l1).c.invoke(designerId, ((Effect) aCallableS112S0200000_16.l0).getDesignerEncryptedId());
    }

    public static final Object call$2(ACallableS112S0200000_16 aCallableS112S0200000_16) {
        Object obj = (Context) aCallableS112S0200000_16.l0;
        C0GU1 c0gu1 = (C0GU1) aCallableS112S0200000_16.l1;
        if (obj instanceof LifecycleOwner) {
            c0gu1.LJI((LifecycleOwner) obj);
            return null;
        }
        return null;
    }

    public static final Object call$3(ACallableS112S0200000_16 aCallableS112S0200000_16) {
        Object obj = (Context) aCallableS112S0200000_16.l0;
        C0GU1 c0gu1 = (C0GU1) aCallableS112S0200000_16.l1;
        if (obj instanceof LifecycleOwner) {
            c0gu1.LJI((LifecycleOwner) obj);
            return null;
        }
        return null;
    }

    public static final Object call$6(ACallableS112S0200000_16 aCallableS112S0200000_16) {
        BackgroundVideo backgroundVideo;
        ShortVideoSegments shortVideoSegments = (ShortVideoSegments) aCallableS112S0200000_16.l0;
        BackgroundVideo backgroundVideo2 = (BackgroundVideo) aCallableS112S0200000_16.l1;
        Iterator<TimeSpeedModelExtension> it = shortVideoSegments.iterator();
        while (it.hasNext()) {
            TimeSpeedModelExtension next = it.next();
            if (next != null && (backgroundVideo = next.getBackgroundVideo()) != null && !Intrinsics.areEqual(backgroundVideo, backgroundVideo2)) {
                C0RUV.LIZJ(backgroundVideo.getVideoPath(), backgroundVideo.getAudioPath());
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS112S0200000_16 aCallableS112S0200000_16) {
        ((ImageView) ((ShootingPhotoPreviewActivity) aCallableS112S0200000_16.l0)._$_findCachedViewById(R.id.s___res_0x7f0a7f2a)).setImageBitmap((Bitmap) aCallableS112S0200000_16.l1);
        ((ShootingPhotoPreviewActivity) aCallableS112S0200000_16.l0).k = ((Bitmap) aCallableS112S0200000_16.l1).getWidth();
        ((ShootingPhotoPreviewActivity) aCallableS112S0200000_16.l0).l = ((Bitmap) aCallableS112S0200000_16.l1).getHeight();
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        aVScreenAdaptPresenter.LJIILLIIL(((Bitmap) aCallableS112S0200000_16.l1).getWidth(), ((Bitmap) aCallableS112S0200000_16.l1).getHeight(), aVScreenAdaptPresenter.LJIILJJIL(null), ((ShootingPhotoPreviewActivity) aCallableS112S0200000_16.l0)._$_findCachedViewById(R.id.s___res_0x7f0a7f2a));
        return null;
    }

    public static final Object call$1(ACallableS112S0200000_16 aCallableS112S0200000_16) {
        ((ImageView) ((ECommerceIMPhotoPreviewActivity) aCallableS112S0200000_16.l0)._$_findCachedViewById(R.id.s___res_0x7f0a7f2a)).setImageBitmap((Bitmap) aCallableS112S0200000_16.l1);
        ((ECommerceIMPhotoPreviewActivity) aCallableS112S0200000_16.l0).k = ((Bitmap) aCallableS112S0200000_16.l1).getWidth();
        ((ECommerceIMPhotoPreviewActivity) aCallableS112S0200000_16.l0).l = ((Bitmap) aCallableS112S0200000_16.l1).getHeight();
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        aVScreenAdaptPresenter.LJIILLIIL(((Bitmap) aCallableS112S0200000_16.l1).getWidth(), ((Bitmap) aCallableS112S0200000_16.l1).getHeight(), aVScreenAdaptPresenter.LJIILJJIL(null), ((ECommerceIMPhotoPreviewActivity) aCallableS112S0200000_16.l0)._$_findCachedViewById(R.id.s___res_0x7f0a7f2a));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$7(Y.ACallableS112S0200000_16 r18) throws org.json.JSONException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS112S0200000_16.call$7(Y.ACallableS112S0200000_16):java.lang.Object");
    }

    public static final Object call$8(ACallableS112S0200000_16 aCallableS112S0200000_16) {
        EditorCompileFlowResult editorCompileFlowResult;
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        CreationData creationData;
        String strJoinToString$default;
        EditorCompileFlowResult editorCompileFlowResult2;
        Pair<List<String>, List<String>> result;
        List<String> second;
        List<C733480Sj9> listB60;
        Pair<List<String>, List<String>> result2;
        List<String> first;
        MediaModel mediaModel = new MediaModel(0L);
        IFlowResult iFlowResult = (IFlowResult) aCallableS112S0200000_16.l0;
        String strJoinToString$default2 = null;
        if (iFlowResult instanceof EditorCompileFlowResult) {
            editorCompileFlowResult = (EditorCompileFlowResult) iFlowResult;
        } else {
            editorCompileFlowResult = null;
        }
        if (editorCompileFlowResult != null && (result2 = editorCompileFlowResult.getResult()) != null && (first = result2.getFirst()) != null) {
            str = first.get(0);
        } else {
            str = null;
        }
        mediaModel.setFileLocalUriPath(str);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str);
        mediaModel.setHeight(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight());
        mediaModel.setWidth(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth());
        ArrayList arrayList = new ArrayList();
        Boolean hasUsedCameraSwitch = ((C675500QUv) aCallableS112S0200000_16.l1).c.getCreationData().getEditReportModel().getHasUsedCameraSwitch();
        Boolean bool = Boolean.TRUE;
        C675500QUv.LIZ("flip", arrayList, Intrinsics.areEqual(hasUsedCameraSwitch, bool));
        C675500QUv.LIZ("light", arrayList, Intrinsics.areEqual(((C675500QUv) aCallableS112S0200000_16.l1).c.getCreationData().getEditReportModel().getHasUsedFlash(), bool));
        BeautifySegmentInfo beautySegmentInfo = ((C675500QUv) aCallableS112S0200000_16.l1).c.getCreationData().getRecordBeautyModel().getBeautySegmentInfo();
        if (beautySegmentInfo != null && beautySegmentInfo.isBeautify()) {
            z = true;
        } else {
            z = false;
        }
        C675500QUv.LIZ("beauty", arrayList, z);
        String first2 = CreationReviewerExtKt.LJIJ(((C675500QUv) aCallableS112S0200000_16.l1).c.getCreationData()).getFirst();
        if (first2 != null && first2.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        C675500QUv.LIZ("filter", arrayList, z2);
        C675500QUv.LIZ("save", arrayList, Intrinsics.areEqual(((C675500QUv) aCallableS112S0200000_16.l1).c.getCreationData().getEditReportModel().getHasUsedQuickSave(), bool));
        C675500QUv.LIZ("text_sticker", arrayList, CreationReviewerExtKt.LLIILZL(((C675500QUv) aCallableS112S0200000_16.l1).c.getCreationData()));
        C675500QUv c675500QUv = (C675500QUv) aCallableS112S0200000_16.l1;
        C0SZ4 infoStickerApi = ((InterfaceC730710Seg) c675500QUv.e.getValue(c675500QUv, C675500QUv.f[0])).hf0().getInfoStickerApi();
        if (infoStickerApi != null && (listB60 = infoStickerApi.b60()) != null && (!listB60.isEmpty())) {
            z3 = true;
        } else {
            z3 = false;
        }
        C675500QUv.LIZ("sticker", arrayList, z3);
        C675500QUv.LIZ("enhance", arrayList, !TextUtils.isEmpty(((C675500QUv) aCallableS112S0200000_16.l1).c.getCreationData().getEditorData().getAutoEnhanceInfo().getLensModelPath()));
        if (CommentSupportShootLiveExp.LIZ() && (creationData = ((C675500QUv) aCallableS112S0200000_16.l1).d) != null && CreationReviewerExtKt.LLLLILI(creationData)) {
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(mediaModel);
            if (arrayList.isEmpty()) {
                strJoinToString$default = null;
            } else {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            }
            IFlowResult iFlowResult2 = (IFlowResult) aCallableS112S0200000_16.l0;
            if ((iFlowResult2 instanceof EditorCompileFlowResult) && (editorCompileFlowResult2 = (EditorCompileFlowResult) iFlowResult2) != null && (result = editorCompileFlowResult2.getResult()) != null && (second = result.getSecond()) != null) {
                strJoinToString$default2 = second.get(0);
            }
            return new CommentAlbumFlowResult(listMutableListOf, strJoinToString$default, ProfileManager.VERSION, strJoinToString$default2);
        }
        List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(mediaModel);
        if (!arrayList.isEmpty()) {
            strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        return new CommentAlbumFlowResult(listMutableListOf2, strJoinToString$default2, ProfileManager.VERSION, null);
    }

    public static final Object call$9(ACallableS112S0200000_16 aCallableS112S0200000_16) {
        List<AwemeDraft> listLIZLLL = AVServiceImpl.LIZIZ().draftService().LIZLLL();
        Set set = (Set) aCallableS112S0200000_16.l1;
        Iterator<T> it = listLIZLLL.iterator();
        while (it.hasNext()) {
            MvCreateVideoData mvCreateVideoDataLJLI = ((AwemeDraft) it.next()).LJLI();
            if (mvCreateVideoDataLJLI != null) {
                String mvResUnzipPath = mvCreateVideoDataLJLI.mvResUnzipPath;
                Intrinsics.checkNotNullExpressionValue(mvResUnzipPath, "mvResUnzipPath");
                set.add(mvResUnzipPath);
                String videoCoverImgPath = mvCreateVideoDataLJLI.videoCoverImgPath;
                Intrinsics.checkNotNullExpressionValue(videoCoverImgPath, "videoCoverImgPath");
                set.add(videoCoverImgPath);
                ArrayList<String> selectMediaList = mvCreateVideoDataLJLI.selectMediaList;
                Intrinsics.checkNotNullExpressionValue(selectMediaList, "selectMediaList");
                set.addAll(selectMediaList);
                ArrayList<String> localAlgorithmMaterials = mvCreateVideoDataLJLI.localAlgorithmMaterials;
                Intrinsics.checkNotNullExpressionValue(localAlgorithmMaterials, "localAlgorithmMaterials");
                set.addAll(localAlgorithmMaterials);
                ArrayList<MvNetFileBean> newMaskFileData = mvCreateVideoDataLJLI.newMaskFileData;
                Intrinsics.checkNotNullExpressionValue(newMaskFileData, "newMaskFileData");
                Iterator<MvNetFileBean> it2 = newMaskFileData.iterator();
                while (it2.hasNext()) {
                    set.add(it2.next().getFilePath());
                }
                ArrayList<MvSourceItemInfo> sourceItemList = mvCreateVideoDataLJLI.sourceItemList;
                Intrinsics.checkNotNullExpressionValue(sourceItemList, "sourceItemList");
                Iterator<MvSourceItemInfo> it3 = sourceItemList.iterator();
                while (it3.hasNext()) {
                    set.add(it3.next().getSource());
                }
            }
        }
        File file = new File(C708550Rk2.LIZJ("resize_bitmap_tmp"));
        File file2 = new File(C708550Rk2.LIZJ("cover_tmp"));
        File file3 = new File(C708550Rk2.LIZJ("mvres"));
        File file4 = new File(C708550Rk2.LIZJ("origin_resize_file"));
        CreativeMvTemplateServiceBaseImpl creativeMvTemplateServiceBaseImpl = (CreativeMvTemplateServiceBaseImpl) aCallableS112S0200000_16.l0;
        File[] fileArrListFiles = file3.listFiles();
        Set set2 = (Set) aCallableS112S0200000_16.l1;
        creativeMvTemplateServiceBaseImpl.getClass();
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            Iterator it4 = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it4.hasNext()) {
                File file5 = (File) it4.next();
                if (file5.exists()) {
                    String absolutePath = file5.getAbsolutePath();
                    Intrinsics.checkNotNull(absolutePath);
                    if (absolutePath.length() == 0) {
                        break;
                    }
                    if (file5.isDirectory() && !set2.contains(absolutePath)) {
                        FileHelper.LJIJI(absolutePath);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file5);
                    }
                }
            }
        }
        CreativeMvTemplateServiceBaseImpl creativeMvTemplateServiceBaseImpl2 = (CreativeMvTemplateServiceBaseImpl) aCallableS112S0200000_16.l0;
        File[] fileArrListFiles2 = file.listFiles();
        Set set3 = (Set) aCallableS112S0200000_16.l1;
        creativeMvTemplateServiceBaseImpl2.getClass();
        CreativeMvTemplateServiceBaseImpl.LIZLLL(fileArrListFiles2, set3);
        CreativeMvTemplateServiceBaseImpl creativeMvTemplateServiceBaseImpl3 = (CreativeMvTemplateServiceBaseImpl) aCallableS112S0200000_16.l0;
        File[] fileArrListFiles3 = file2.listFiles();
        Set set4 = (Set) aCallableS112S0200000_16.l1;
        creativeMvTemplateServiceBaseImpl3.getClass();
        CreativeMvTemplateServiceBaseImpl.LIZLLL(fileArrListFiles3, set4);
        CreativeMvTemplateServiceBaseImpl creativeMvTemplateServiceBaseImpl4 = (CreativeMvTemplateServiceBaseImpl) aCallableS112S0200000_16.l0;
        File[] fileArrListFiles4 = file4.listFiles();
        Set set5 = (Set) aCallableS112S0200000_16.l1;
        creativeMvTemplateServiceBaseImpl4.getClass();
        CreativeMvTemplateServiceBaseImpl.LIZLLL(fileArrListFiles4, set5);
        return Unit.INSTANCE;
    }

    public ACallableS112S0200000_16(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
