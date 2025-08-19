package X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.photodraweeview.IRestoreTransitionProvider;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.AlbumTabListModel;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiCoinLabel;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiExtension;
import com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import com.ss.android.ugc.aweme.poi.photodraweeview.PoiPreviewDialog;
import com.ss.android.ugc.aweme.poi.photodraweeview.indicator.GoodsDetailPreviewDecorateView;
import com.ss.android.ugc.aweme.poi.photodraweeview.indicator.PoiPreviewFlexibleDecorateView;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageInfo;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoData;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoPreviewData;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoPreviewModel;
import com.ss.android.ugc.aweme.poi.photopage.model.PoiAlbumParams;
import com.ss.android.ugc.aweme.poi.photopage.model.PoiPhotoPreviewLynxData;
import com.ss.android.ugc.aweme.poi.photopage.model.PoiPreviewPhotoModel;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumPageActivity;
import com.ss.android.ugc.aweme.poi.preview.uilayer.LynxUILayer;
import com.vivo.push.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.16GY, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16GY {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, C20787716Ga poiCoverData) {
        PoiExtension poiExtension;
        int iIntValue;
        PhotoData photoData;
        boolean z;
        Integer intOrNull;
        String str;
        int size;
        List<String> urlList;
        PoiBundle poiBundle;
        List<PoiPhoto> list;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(poiCoverData, "poiCoverData");
        String str2 = "";
        boolean z2 = true;
        if (poiCoverData.LJIIL == 1) {
            PoiExtension poiExtension2 = poiCoverData.LJFF;
            if (poiExtension2 != null && (poiBundle = poiCoverData.LIZIZ) != null && (list = poiExtension2.photos) != null && !list.isEmpty()) {
                String poiId = poiBundle.poiId;
                Intrinsics.checkNotNullExpressionValue(poiId, "poiId");
                String str3 = poiCoverData.LJIIJJI.get("enter_method");
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = poiCoverData.LJIIJJI.get("75_full_flag");
                if (str4 == null) {
                    str4 = "";
                }
                boolean z3 = poiExtension2.hasUploadImagePermission;
                PoiDetail poiDetail = poiCoverData.LIZJ;
                String backendType = poiBundle.backendType;
                Intrinsics.checkNotNullExpressionValue(backendType, "backendType");
                String str5 = poiCoverData.LJIIJJI.get("poi_pic_mode");
                if (str5 != null) {
                    i = Integer.parseInt(str5);
                } else {
                    i = 0;
                }
                boolean z4 = poiCoverData.LJIIJ;
                int i2 = poiCoverData.LJI;
                PoiCoinLabel poiCoinLabel = poiCoverData.LJIJJLI;
                String str6 = poiCoverData.LJIL;
                if (str6 == null) {
                    str6 = "";
                }
                String str7 = poiCoverData.LJJ;
                boolean z5 = poiCoverData.LJJI;
                boolean z6 = poiCoverData.LJJIFFI;
                boolean z7 = poiCoverData.LJJII;
                boolean z8 = poiCoverData.LJJIII;
                String str8 = poiCoverData.LJJIIJ;
                List<AlbumTabListModel> list2 = poiCoverData.LJJIIJZLJL;
                boolean z9 = poiCoverData.LJJIIZ;
                boolean z10 = poiCoverData.LJJIIZI;
                boolean z11 = poiCoverData.LJJIJ;
                String str9 = poiCoverData.LJIIJJI.get("extra_params");
                if (str9 != null) {
                    str2 = str9;
                }
                PoiAlbumParams poiAlbumParams = new PoiAlbumParams(poiId, "", "poi_page", str3, backendType, "", "", i, str4, z3, poiBundle, poiDetail, "", z4, i2, "", str2, poiCoinLabel, str6, str7, z5, z6, z7, z8, str8, list2, z9, z10, z11, "", true);
                Intent intent = new Intent(context, (Class<?>) PoiAlbumPageActivity.class);
                intent.putExtra("poi_album_params", poiAlbumParams);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                return;
            }
            return;
        }
        PoiBundle poiBundle2 = poiCoverData.LIZIZ;
        if (poiBundle2 == null || (poiExtension = poiCoverData.LJFF) == null) {
            return;
        }
        List<PoiPhoto> list3 = poiExtension.photos;
        int i3 = poiCoverData.LJI;
        if (list3 == null || list3.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (PoiPhoto poiPhoto : list3) {
            String medium = poiPhoto.getMedium();
            PoiImageUrlModel picMedium = poiPhoto.picMedium;
            Intrinsics.checkNotNullExpressionValue(picMedium, "picMedium");
            List<String> urlList2 = picMedium.getUrlList();
            if (urlList2 == null || (size = urlList2.size()) <= 0 || (urlList = picMedium.getUrlList()) == null || (str = urlList.get(size - 1)) == null) {
                str = "";
            }
            int i4 = poiPhoto.picSourceInt;
            String str10 = str;
            arrayList.add(new PhotoData(0, medium, poiPhoto.picMedium.getUri(), null, str10, null, null, null, poiPhoto.picScore, Integer.valueOf(i4), poiPhoto.picSource, poiPhoto.uploaderId, poiPhoto.uploaderName, poiPhoto.logParams, null, null, null, 0, 0, null, null, false, false, null));
        }
        AlbumPageInfo albumPageInfo = new AlbumPageInfo("", "", 100, arrayList, null, Boolean.TRUE, 1);
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            String large = ((PoiPhoto) it.next()).getLarge();
            Intrinsics.checkNotNullExpressionValue(large, "getLarge(...)");
            arrayList2.add(new C207595165e(0, 0L, large, 0, 0, null, null, null, 508));
        }
        String str11 = poiCoverData.LJIIJJI.get("poi_pic_mode");
        if (str11 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str11)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        List<PhotoData> photoData2 = albumPageInfo.getPhotoData();
        if (photoData2 != null) {
            photoData = photoData2.get(i3);
        } else {
            photoData = null;
        }
        C20788216Gf.LJI(poiBundle2, null, null, i3, photoData, "poi_page", "click_top_pic", iIntValue, poiCoverData.LJIIJJI.get("75_full_flag"), poiCoverData.LJIIJJI, poiCoverData.LJIIIIZZ, poiCoverData.LJIIIZ, null, new ALambdaS904S0100000_20(poiCoverData, 267), 8710);
        poiCoverData.LJIILIIL = poiExtension.hasUploadImagePermission;
        PoiPreviewFlexibleDecorateView poiPreviewFlexibleDecorateView = new PoiPreviewFlexibleDecorateView(context);
        String str12 = poiBundle2.bizCode;
        String str13 = poiBundle2.poiId;
        if (poiCoverData.LJIILJJIL > arrayList2.size()) {
            z = true;
        } else {
            z = false;
        }
        PoiPreviewDialog poiPreviewDialog = new PoiPreviewDialog(context, new C165W(arrayList2, null, str12, str13, z, null, null, null, 1822), false, R.drawable.__res_0x7f084d2d, null, null);
        poiPreviewDialog.setSessionId(poiBundle2.sessionId);
        if (poiCoverData.LJIILJJIL <= arrayList2.size()) {
            z2 = false;
        }
        poiPreviewDialog.setEnableEnterAlbumPage(z2);
        poiPreviewFlexibleDecorateView.LIZLLL(C16GZ.LIZLLL(poiCoverData), new C20787816Gb(arrayList2, 0, albumPageInfo, null, poiCoverData.LJIILJJIL, poiCoverData.LIZIZ, poiCoverData.LJIIIIZZ, poiCoverData.LJIIIZ, new C790550Ut0("poi_photo_preview"), poiCoverData.LJIIJJI, null, null, null, i3, poiCoverData.LJIJJLI, 7178), poiPreviewDialog);
        poiPreviewDialog.addIndicatorView(poiPreviewFlexibleDecorateView);
        poiPreviewDialog.show(i3);
    }

    public static void LIZIZ(Context context, int i, C20787716Ga poiCoverData, final SimpleDraweeView image, InterfaceC811340VlR interfaceC811340VlR) {
        AlbumPageInfo albumPageInfo;
        List<PhotoData> photoData;
        final C16GV goodsDetailPreviewDecorateView;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        boolean zAreEqual;
        String str6;
        PhotoPreviewModel photoPreviewModel;
        List<String> photoDataForLynx;
        String str7;
        String str8;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(poiCoverData, "poiCoverData");
        Intrinsics.checkNotNullParameter(image, "image");
        if (context != null && (albumPageInfo = poiCoverData.LJIILL) != null && (photoData = albumPageInfo.getPhotoData()) != null && !photoData.isEmpty()) {
            final int i2 = poiCoverData.LJI;
            ArrayList arrayList = new ArrayList();
            for (PhotoData photoData2 : photoData) {
                if (photoData2.getMediaType() == 1) {
                    String videoUrl = photoData2.getVideoUrl();
                    if (videoUrl != null) {
                        String str9 = poiCoverData.LIZ;
                        int videoWidth = photoData2.getVideoWidth();
                        int videoHeight = photoData2.getVideoHeight();
                        Float videoDuration = photoData2.getVideoDuration();
                        if (videoDuration != null) {
                            fFloatValue = videoDuration.floatValue();
                        } else {
                            fFloatValue = 0.0f;
                        }
                        arrayList.add(new C207595165e(3, (long) (fFloatValue * 1000), videoUrl, videoWidth, videoHeight, str9, photoData2.getVideoId(), photoData2.getVideoCoverUrl(), 256));
                    }
                } else {
                    String url = photoData2.getUrl();
                    if (url != null) {
                        arrayList.add(new C207595165e(0, 0L, url, 0, 0, poiCoverData.LIZ, null, null, BuildConfig.VERSION_CODE));
                    }
                }
            }
            if (i == 0) {
                goodsDetailPreviewDecorateView = new PoiPreviewFlexibleDecorateView(context);
            } else {
                goodsDetailPreviewDecorateView = new GoodsDetailPreviewDecorateView(context);
            }
            PoiBundle poiBundle = poiCoverData.LIZIZ;
            Pair[] pairArr = new Pair[10];
            pairArr[0] = TuplesKt.to("enter_from", "album_page");
            pairArr[1] = TuplesKt.to("poi_pic_mode", "2");
            if (poiBundle != null && poiBundle.enterBy75Page) {
                str = "75";
            } else {
                str = "full";
            }
            pairArr[2] = TuplesKt.to("75_full_flag", str);
            String str10 = "";
            if (poiBundle == null || (str2 = poiBundle.poiId) == null) {
                str2 = "";
            }
            pairArr[3] = TuplesKt.to("poi_id", str2);
            if (poiBundle == null || (str3 = poiBundle.enterId) == null) {
                str3 = "";
            }
            pairArr[4] = TuplesKt.to("poi_enter_id", str3);
            if (poiBundle == null || (str4 = poiBundle.from) == null) {
                str4 = "";
            }
            pairArr[5] = TuplesKt.to("poi_enter_page", str4);
            if (poiBundle == null || (str5 = poiBundle.enterMethod) == null) {
                str5 = "";
            }
            pairArr[6] = TuplesKt.to("poi_enter_method", str5);
            if (poiBundle != null && (str8 = poiBundle.backendType) != null) {
                str10 = str8;
            }
            pairArr[7] = TuplesKt.to("poi_backend_type", str10);
            if (poiBundle != null) {
                zAreEqual = Intrinsics.areEqual(poiBundle.poiDeviceSameCity, Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                str6 = ProfileManager.VERSION;
            } else {
                str6 = "0";
            }
            pairArr[8] = TuplesKt.to("poi_device_samecity", str6);
            pairArr[9] = TuplesKt.to("tab_order", ProfileManager.VERSION);
            final PoiPreviewDialog poiPreviewDialog = new PoiPreviewDialog(context, new C165W(arrayList, null, null, null, false, null, null, MapsKt__MapsKt.mapOf(pairArr), 1022), false, R.drawable.__res_0x7f084d2d, null, interfaceC811340VlR);
            C20787816Gb c20787816Gb = new C20787816Gb(arrayList, poiCoverData.LJIIL, poiCoverData.LJIILL, poiCoverData.LJIILLIIL, poiCoverData.LJIILJJIL, poiCoverData.LIZIZ, null, null, new C790550Ut0("poi_album_photo_preview"), poiCoverData.LJIIJJI, poiCoverData.LJIIZILJ, poiCoverData.LJIJJ, poiCoverData.LJIJI, poiCoverData.LJI, poiCoverData.LJIJJLI, 192);
            if (i == 0) {
                photoPreviewModel = C16GZ.LIZLLL(poiCoverData);
            } else {
                AlbumPageInfo albumPageInfo2 = poiCoverData.LJIILL;
                if (albumPageInfo2 != null && (photoDataForLynx = albumPageInfo2.getPhotoDataForLynx()) != null && !photoDataForLynx.isEmpty()) {
                    String strLIZ = C16GZ.LIZ(poiCoverData.LJIJJ, poiCoverData.LIZ);
                    String strLIZ2 = C16GZ.LIZ(poiCoverData.LJIJI, poiCoverData.LIZ);
                    try {
                        PoiPhotoPreviewLynxData poiPhotoPreviewLynxData = new PoiPhotoPreviewLynxData(strLIZ, C16GZ.LIZIZ(poiCoverData));
                        PoiPhotoPreviewLynxData poiPhotoPreviewLynxData2 = new PoiPhotoPreviewLynxData(strLIZ2, C16GZ.LIZIZ(poiCoverData));
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(photoDataForLynx, 10));
                        int i3 = 0;
                        for (Object obj : photoDataForLynx) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            String strLIZJ = C16GZ.LIZJ(i3, (String) obj);
                            arrayList3.add(Boolean.valueOf(arrayList2.add(new PoiPreviewPhotoModel(null, 0, new PoiPhotoPreviewLynxData(strLIZ, strLIZJ), new PoiPhotoPreviewLynxData(strLIZ2, strLIZJ), null, false))));
                            i3 = i4;
                        }
                        PhotoPreviewData photoPreviewData = new PhotoPreviewData(arrayList2, poiPhotoPreviewLynxData, poiPhotoPreviewLynxData2);
                        PoiBundle poiBundle2 = poiCoverData.LIZIZ;
                        if (poiBundle2 != null) {
                            str7 = poiBundle2.sessionId;
                        } else {
                            str7 = null;
                        }
                        photoPreviewModel = new PhotoPreviewModel(str7, null, 0, "poi_head_pic", photoPreviewData, null, null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho1.pre25", "con1tgaldfogoodet", "java/lang/Exception", ProfileManager.VERSION);
                        photoPreviewModel = new PhotoPreviewModel(null, null, 0, null, null, null, null);
                    }
                } else {
                    photoPreviewModel = new PhotoPreviewModel(null, null, 0, null, null, null, null);
                }
            }
            goodsDetailPreviewDecorateView.LIZLLL(photoPreviewModel, c20787816Gb, poiPreviewDialog);
            poiPreviewDialog.addIndicatorView(goodsDetailPreviewDecorateView);
            poiPreviewDialog.setRestoreTransitionProvider(new IRestoreTransitionProvider() { // from class: X.16Ge
                @Override // com.bytedance.photodraweeview.IRestoreTransitionProvider
                public final View getRestoreView(int i5) {
                    if (i2 == i5) {
                        return image;
                    }
                    return null;
                }
            });
            if (context instanceof PoiAlbumPageActivity) {
                ((PoiAlbumPageActivity) context).a = new InterfaceC20790316Ha() { // from class: X.16Gc
                    @Override // X.InterfaceC20790316Ha
                    public final void LJJIJLIJ() {
                        IPoiLynxKitDelegate iPoiLynxKitDelegateLIZLLL;
                        poiPreviewDialog.onExitFullScreen();
                        LynxUILayer lynxUILayer = ((C16GV) goodsDetailPreviewDecorateView).d;
                        if (lynxUILayer != null && (iPoiLynxKitDelegateLIZLLL = lynxUILayer.LIZLLL()) != null) {
                            iPoiLynxKitDelegateLIZLLL.onShow();
                            View viewRealView = iPoiLynxKitDelegateLIZLLL.realView();
                            if (viewRealView != null) {
                                viewRealView.setVisibility(0);
                            }
                        }
                    }

                    @Override // X.InterfaceC20790316Ha
                    public final void onEnterFullScreen() {
                        IPoiLynxKitDelegate iPoiLynxKitDelegateLIZLLL;
                        poiPreviewDialog.onEnterFullScreen();
                        LynxUILayer lynxUILayer = ((C16GV) goodsDetailPreviewDecorateView).d;
                        if (lynxUILayer != null && (iPoiLynxKitDelegateLIZLLL = lynxUILayer.LIZLLL()) != null) {
                            iPoiLynxKitDelegateLIZLLL.onHide();
                            View viewRealView = iPoiLynxKitDelegateLIZLLL.realView();
                            if (viewRealView != null) {
                                viewRealView.setVisibility(8);
                            }
                        }
                    }
                };
            }
            poiPreviewDialog.showAnimated(i2, image);
        }
    }
}
