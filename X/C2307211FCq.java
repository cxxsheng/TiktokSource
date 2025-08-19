package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.presenter.handler.mob.ClickContent;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.EffectSdkInfo;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.UploadPicStickerARPresenter;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.data.UploadPicData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FCq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307211FCq implements C1FCJ {
    public final /* synthetic */ UploadPicStickerARPresenter LIZ;

    @Override // X.C1FCJ
    public final void LJFF() {
    }

    @Override // X.C1FCJ
    public final void LJJLIIIJLLLLLLLZ() {
    }

    @Override // X.C1FCJ
    public final void LIZ() {
        this.LIZ.getClass();
        UploadPicStickerARPresenter uploadPicStickerARPresenter = this.LIZ;
        ClickContent clickContent = ClickContent.GIPHY;
        uploadPicStickerARPresenter.x1 = clickContent;
        uploadPicStickerARPresenter.LJJ(10004, null);
        this.LIZ.LJJIFFI(true);
        this.LIZ.x1 = clickContent;
    }

    @Override // X.C1FCJ
    public final void LIZLLL() {
        this.LIZ.LJIILL(false, false);
        Function1<Boolean, Unit> function1 = this.LIZ.D;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        Function3<List<MediaData>, Boolean, String, Unit> function3 = this.LIZ.E;
        if (function3 != null) {
            function3.invoke(null, Boolean.FALSE, "fast_album");
        }
    }

    public C2307211FCq(UploadPicStickerARPresenter uploadPicStickerARPresenter) {
        this.LIZ = uploadPicStickerARPresenter;
    }

    @Override // X.C1FCJ
    public final void LIZIZ(boolean z) {
        this.LIZ.getClass();
        UploadPicStickerARPresenter uploadPicStickerARPresenter = this.LIZ;
        ClickContent clickContent = ClickContent.ALBUM;
        uploadPicStickerARPresenter.x1 = clickContent;
        uploadPicStickerARPresenter.LJJ(10001, Boolean.valueOf(z));
        UploadPicStickerARPresenter uploadPicStickerARPresenter2 = this.LIZ;
        InterfaceC2307201FCp interfaceC2307201FCp = uploadPicStickerARPresenter2.f12855t;
        if (interfaceC2307201FCp != null) {
            interfaceC2307201FCp.LJII(uploadPicStickerARPresenter2.T);
        }
        this.LIZ.LJJIFFI(true);
        UploadPicStickerARPresenter uploadPicStickerARPresenter3 = this.LIZ;
        uploadPicStickerARPresenter3.x1 = clickContent;
        uploadPicStickerARPresenter3.T1 = z;
    }

    @Override // X.C1FCJ
    public final void LJI(List<MediaData> imageList) {
        String str;
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        this.LIZ.getClass();
        UploadPicStickerARPresenter uploadPicStickerARPresenter = this.LIZ;
        if (C0RQX.LJIL(uploadPicStickerARPresenter.T)) {
            str = "pitaya_select_done";
        } else {
            str = null;
        }
        uploadPicStickerARPresenter.LJIIJJI(str, imageList);
        UploadPicStickerARPresenter uploadPicStickerARPresenter2 = this.LIZ;
        uploadPicStickerARPresenter2.x1 = ClickContent.PHOTO;
        uploadPicStickerARPresenter2.y1 = imageList.size();
        UploadPicStickerARPresenter uploadPicStickerARPresenter3 = this.LIZ;
        uploadPicStickerARPresenter3.C1 = 0;
        uploadPicStickerARPresenter3.LJJIFFI(false);
        Function3<List<MediaData>, Boolean, String, Unit> function3 = this.LIZ.E;
        if (function3 != null) {
            function3.invoke(imageList, Boolean.TRUE, "fast_album");
        }
    }

    @Override // X.C1FCJ
    public final void LJ(UploadPicData uploadPicData, C1FCK c1fck) {
        UploadPicData uploadPicData2;
        String id;
        boolean z;
        List<MediaData> listEmptyList;
        c1fck.onSuccess();
        UploadPicStickerARPresenter uploadPicStickerARPresenter = this.LIZ;
        String stickerId = null;
        if (uploadPicData != null) {
            uploadPicData.setMediaSource("media_tray");
            Effect effect = uploadPicStickerARPresenter.T;
            if (effect != null) {
                uploadPicStickerARPresenter.LJIIZILJ(effect, uploadPicData, null);
            }
            uploadPicData2 = uploadPicData;
        } else {
            uploadPicData2 = null;
        }
        uploadPicStickerARPresenter.U = uploadPicData2;
        Function1<Boolean, Unit> function1 = this.LIZ.D;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        MediaData mediaDataLJIJI = this.LIZ.LJIJI(uploadPicData);
        Function3<List<MediaData>, Boolean, String, Unit> function3 = this.LIZ.E;
        if (function3 != null) {
            if (mediaDataLJIJI == null || (listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(mediaDataLJIJI)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            function3.invoke(listEmptyList, Boolean.FALSE, "fast_album");
        }
        if (uploadPicData != null && uploadPicData.getMediaType() == 3) {
            this.LIZ.LJIIIZ(mediaDataLJIJI);
            InterfaceC2307201FCp interfaceC2307201FCp = this.LIZ.f12855t;
            if (interfaceC2307201FCp != null) {
                if (uploadPicData != null) {
                    id = uploadPicData.getId();
                    stickerId = uploadPicData.getStickerId();
                    if (uploadPicData.getMediaType() == 1) {
                        z = true;
                    }
                    interfaceC2307201FCp.LJ(new C673890QOq(id, stickerId, z), this.LIZ.T);
                } else {
                    id = null;
                }
                z = false;
                interfaceC2307201FCp.LJ(new C673890QOq(id, stickerId, z), this.LIZ.T);
            }
            UploadPicStickerARPresenter uploadPicStickerARPresenter2 = this.LIZ;
            uploadPicStickerARPresenter2.x1 = ClickContent.GIPHY_REUSE;
            uploadPicStickerARPresenter2.y1 = 0;
            uploadPicStickerARPresenter2.C1 = 1;
        } else {
            this.LIZ.LJIIJ(mediaDataLJIJI);
            UploadPicStickerARPresenter uploadPicStickerARPresenter3 = this.LIZ;
            uploadPicStickerARPresenter3.x1 = ClickContent.PHOTO;
            uploadPicStickerARPresenter3.y1 = 1;
            uploadPicStickerARPresenter3.C1 = 0;
        }
        this.LIZ.getClass();
        this.LIZ.LJJIFFI(true);
        this.LIZ.LJJIFFI(false);
    }

    @Override // X.C1FCJ
    public final void LIZJ(boolean z, UploadPicData selectData, List<MediaData> mediaList, Map<UploadPicData, Integer> uploadPicDataList) {
        String imgPath;
        int i;
        String algorithmImgK;
        String algorithmImgK2;
        Intrinsics.checkNotNullParameter(selectData, "selectData");
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        Intrinsics.checkNotNullParameter(uploadPicDataList, "uploadPicDataList");
        if (!z && (imgPath = selectData.getImgPath()) != null && C0RQX.LJIL(this.LIZ.T) && FileUtils.LIZJ(imgPath)) {
            UploadPicStickerARPresenter uploadPicStickerARPresenter = this.LIZ;
            selectData.setMediaSource("media_tray");
            Effect effect = uploadPicStickerARPresenter.T;
            if (effect != null) {
                uploadPicStickerARPresenter.LJIIZILJ(effect, selectData, null);
            }
            uploadPicStickerARPresenter.U = selectData;
            UploadPicStickerARPresenter uploadPicStickerARPresenter2 = this.LIZ;
            MediaData mediaDataLJIJI = uploadPicStickerARPresenter2.LJIJI(uploadPicStickerARPresenter2.U);
            if (mediaDataLJIJI == null) {
                return;
            }
            EffectSdkInfo effectSdkInfo = this.LIZ.P0;
            if (effectSdkInfo != null) {
                i = effectSdkInfo.LIZLLL;
            } else {
                i = 0;
            }
            String str = "";
            if (uploadPicDataList.containsKey(selectData) && ((ArrayList) this.LIZ.V0).size() < i) {
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RealTimeDuetSticker doAnimateImageToPreview, select, filePath: ");
                String str2 = mediaDataLJIJI.LIZ;
                if (str2 == null) {
                    str2 = "";
                }
                sb.append(str2);
                interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                UploadPicStickerARPresenter uploadPicStickerARPresenter3 = this.LIZ;
                Function4<Effect, List<MediaData>, String, Boolean, Unit> function4 = uploadPicStickerARPresenter3.r;
                Effect effect2 = uploadPicStickerARPresenter3.T;
                List<MediaData> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(mediaDataLJIJI);
                UploadPicData uploadPicData = this.LIZ.U;
                if (uploadPicData != null && (algorithmImgK2 = uploadPicData.getAlgorithmImgK()) != null) {
                    str = algorithmImgK2;
                }
                function4.invoke(effect2, listMutableListOf, str, Boolean.TRUE);
                List list = CollectionsKt___CollectionsKt.toList(this.LIZ.V0);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((MediaData) it.next()).LIZ);
                }
                if (!arrayList.contains(mediaDataLJIJI.LIZ)) {
                    ((ArrayList) this.LIZ.V0).add(mediaDataLJIJI);
                }
            } else {
                InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("RealTimeDuetSticker doAnimateImageToPreview, unselect, filePath: ");
                String str3 = mediaDataLJIJI.LIZ;
                if (str3 == null) {
                    str3 = "";
                }
                sb2.append(str3);
                interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
                UploadPicStickerARPresenter uploadPicStickerARPresenter4 = this.LIZ;
                Function4<Effect, List<MediaData>, String, Boolean, Unit> function42 = uploadPicStickerARPresenter4.r;
                Effect effect3 = uploadPicStickerARPresenter4.T;
                List<MediaData> listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(mediaDataLJIJI);
                UploadPicData uploadPicData2 = this.LIZ.U;
                if (uploadPicData2 != null && (algorithmImgK = uploadPicData2.getAlgorithmImgK()) != null) {
                    str = algorithmImgK;
                }
                function42.invoke(effect3, listMutableListOf2, str, Boolean.FALSE);
                List<MediaData> list2 = CollectionsKt___CollectionsKt.toList(this.LIZ.V0);
                UploadPicStickerARPresenter uploadPicStickerARPresenter5 = this.LIZ;
                for (MediaData mediaData : list2) {
                    if (TextUtils.equals(mediaData.LIZ, mediaDataLJIJI.LIZ)) {
                        ((ArrayList) uploadPicStickerARPresenter5.V0).remove(mediaData);
                    }
                }
            }
            Function1<List<String>, Unit> function1 = this.LIZ.k;
            if (function1 != null) {
                function1.invoke(CollectionsKt__CollectionsJVMKt.listOf(imgPath));
            }
            this.LIZ.L1 = "multi_images";
        }
    }
}
