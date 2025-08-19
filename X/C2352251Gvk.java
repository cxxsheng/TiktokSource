package X;

import Y.AContinuationS695S0100000_51;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.service.IBaseBroadcastService;
import com.bytedance.common.utility.UIUtils;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.utils.GlobalHandler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1Gvk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2352251Gvk extends C638280Otz {
    public final /* synthetic */ C2352271Gvm a;

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final int LJJJJLL() {
        return 0;
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void MI(Map<String, String> map) {
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final boolean Te() {
        return this.a.k;
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void onCloseButtonClick() {
        IRecordingOperationPanel iRecordingOperationPanel = this.a.b;
        if (iRecordingOperationPanel != null) {
            iRecordingOperationPanel.closeRecording();
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1Gvs] */
    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final InterfaceC1449330ni4 s1() {
        C2352271Gvm c2352271Gvm = this.a;
        if (c2352271Gvm.x == null) {
            C2352271Gvm c2352271Gvm2 = this.a;
            final InterfaceC2352261Gvl interfaceC2352261Gvl = c2352271Gvm2.i;
            final InterfaceC2352431Gw2 interfaceC2352431Gw2 = c2352271Gvm2.f4934t;
            c2352271Gvm.x = new InterfaceC1449330ni4(interfaceC2352261Gvl, interfaceC2352431Gw2) { // from class: X.1Gvs
                public final InterfaceC2352261Gvl LIZ;
                public final InterfaceC2352431Gw2 LIZIZ;

                {
                    this.LIZ = interfaceC2352261Gvl;
                    this.LIZIZ = interfaceC2352431Gw2;
                }

                @Override // X.InterfaceC1449330ni4
                public final void processScaleEvent(float f, float f2) {
                    InterfaceC2352261Gvl interfaceC2352261Gvl2 = this.LIZ;
                    if (interfaceC2352261Gvl2 != null) {
                        interfaceC2352261Gvl2.LJIILIIL(f, f2);
                    }
                }

                @Override // X.InterfaceC1449330ni4
                public final void processTouchEvent(float f, float f2) {
                    InterfaceC2352261Gvl interfaceC2352261Gvl2 = this.LIZ;
                    if (interfaceC2352261Gvl2 != null) {
                        interfaceC2352261Gvl2.LJIIIIZZ(f, f2);
                    }
                }

                @Override // X.InterfaceC1449330ni4
                public final void LIZ(float f, float f2) {
                    InterfaceC2352261Gvl interfaceC2352261Gvl2 = this.LIZ;
                    if (interfaceC2352261Gvl2 != null) {
                        interfaceC2352261Gvl2.LJIILLIIL(f, f2, 0, 1);
                    }
                }

                @Override // X.InterfaceC1449330ni4
                public final void LIZIZ(float f, float f2) {
                    InterfaceC2352261Gvl interfaceC2352261Gvl2 = this.LIZ;
                    if (interfaceC2352261Gvl2 != null) {
                        interfaceC2352261Gvl2.LJIILLIIL(f, f2, 2, 1);
                    }
                }

                @Override // X.InterfaceC1449330ni4
                public final void processLongPressEvent(float f, float f2) {
                    InterfaceC2352261Gvl interfaceC2352261Gvl2 = this.LIZ;
                    if (interfaceC2352261Gvl2 != null) {
                        interfaceC2352261Gvl2.LJIILLIIL(f, f2, 3, 1);
                    }
                }

                @Override // X.InterfaceC1449330ni4
                public final void processPanEvent(float f, float f2, float f3, float f4, float f5) {
                    InterfaceC2352261Gvl interfaceC2352261Gvl2 = this.LIZ;
                    if (interfaceC2352261Gvl2 != null) {
                        interfaceC2352261Gvl2.LJIILJJIL(f, f2, f3, f4, f5);
                    }
                }

                @Override // X.InterfaceC1449330ni4
                public final void LIZJ(float f, float f2, float f3, float f4, int i, int i2, int i3) {
                    InterfaceC2352431Gw2 interfaceC2352431Gw22 = this.LIZIZ;
                    if (interfaceC2352431Gw22 != null) {
                        interfaceC2352431Gw22.LJFF(f, f2, f3, f4, i, i2, i3);
                    }
                }
            };
        }
        return this.a.x;
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void Q1() {
        if (((Integer) LiveOuterService.LLLLLLIL().LLJJJJ().LIZ("live_preview_page_new_restart_mode", 0)).intValue() > 0) {
            Bundle bundle = this.a.w;
            if (bundle == null) {
                bundle = new Bundle();
            }
            this.a.w.putBoolean("extra_restart_full_page", true);
            this.a.LJFF(bundle);
            return;
        }
        this.a.LIZJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1Gvt] */
    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void T() {
        C2352271Gvm c2352271Gvm = this.a;
        if (c2352271Gvm.i != null && !c2352271Gvm.n && C912920Zkt.LJI.LIZ().booleanValue()) {
            C2352271Gvm c2352271Gvm2 = this.a;
            c2352271Gvm2.n = true;
            c2352271Gvm2.i.LJIIJ(new InterfaceC703830RcQ() { // from class: X.1Gvt
                @Override // X.InterfaceC703830RcQ
                public final void onError() {
                }

                @Override // X.InterfaceC703830RcQ
                public final void LIZ(final float f, final int i) {
                    if (this.LIZ.a.k) {
                        GlobalHandler.getMainHandler().post(new Runnable() { // from class: X.0jtx
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                IBaseBroadcastService iBaseBroadcastService = (IBaseBroadcastService) C912940Zkv.LIZLLL(IBaseBroadcastService.class);
                                if (iBaseBroadcastService != null) {
                                    iBaseBroadcastService.cameraDirtyDetect(f, i);
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void onViewCreated() {
        C2352271Gvm c2352271Gvm = this.a;
        c2352271Gvm.f4933m = true;
        c2352271Gvm.getClass();
        if (this.a.f != null) {
            Task.delay(200L).continueWith(new AContinuationS695S0100000_51(this.a, 23), Task.UI_THREAD_EXECUTOR);
        }
    }

    public C2352251Gvk(C2352271Gvm c2352271Gvm) {
        this.a = c2352271Gvm;
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void LJJJLIIL(boolean z) {
        InterfaceC694780R6z interfaceC694780R6z = this.a.u;
        if (interfaceC694780R6z != null) {
            interfaceC694780R6z.LJJJLIIL(z);
        }
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final int LJIIJ(String[] strArr) {
        InterfaceC2352261Gvl interfaceC2352261Gvl = this.a.i;
        if (interfaceC2352261Gvl != null) {
            interfaceC2352261Gvl.LIZ();
            this.a.i.LIZIZ(Arrays.asList(strArr));
            return 0;
        }
        return 0;
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void Xl(boolean z) {
        IRecordingOperationPanel iRecordingOperationPanel = this.a.b;
        if (iRecordingOperationPanel != null) {
            if (z) {
                iRecordingOperationPanel.onHidePanel("livestreaming");
            } else {
                iRecordingOperationPanel.onShowPanel("livestreaming");
            }
        }
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final int LJJIJIL(String[] strArr) {
        String[] strArr2 = new String[0];
        InterfaceC2352261Gvl interfaceC2352261Gvl = this.a.i;
        if (interfaceC2352261Gvl != null) {
            interfaceC2352261Gvl.LIZ();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < strArr.length; i++) {
                if (i >= 0) {
                    arrayList.add(strArr[i]);
                    arrayList2.add("");
                } else {
                    arrayList.add(strArr[i]);
                    arrayList2.add(strArr2[i]);
                }
            }
            this.a.i.LJIJ(arrayList, arrayList2);
        }
        return 0;
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void LJJLIIJ(int i) {
        if (i != this.a.b.getCameraPos()) {
            this.a.b.setCameraPos(i);
        }
        Task.delay(100L).continueWith(new AContinuationS695S0100000_51(this.a, 22), Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final int LJJLIIIJJI(String str, String str2) {
        InterfaceC2352261Gvl interfaceC2352261Gvl = this.a.i;
        if (interfaceC2352261Gvl != null) {
            interfaceC2352261Gvl.LJJLIIIJJI(str, str2);
            return 0;
        }
        return 0;
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final int LJJIIJ(String[] strArr, String[] strArr2) {
        InterfaceC2352261Gvl interfaceC2352261Gvl = this.a.i;
        if (interfaceC2352261Gvl != null) {
            interfaceC2352261Gvl.LIZ();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < strArr.length; i++) {
                if (i >= strArr2.length) {
                    arrayList.add(strArr[i]);
                    arrayList2.add("");
                } else {
                    arrayList.add(strArr[i]);
                    arrayList2.add(strArr2[i]);
                }
            }
            this.a.i.LJFF(arrayList, arrayList2);
        }
        return 0;
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void dt(Sticker sticker, String str) {
        IRecordingOperationPanel iRecordingOperationPanel = this.a.b;
        if (iRecordingOperationPanel != null) {
            iRecordingOperationPanel.onStickerCancel(C1434670nKQ.LIZJ(sticker), str);
        }
        if ((this.a.i != null && sticker.getId() == 0) || sticker.getEnableRhythm()) {
            C2352271Gvm c2352271Gvm = this.a;
            c2352271Gvm.v = null;
            c2352271Gvm.i.f();
        }
        C944780aaH.LIZ.put("last_sticker_id", "null");
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void qF(Sticker sticker, String str) {
        IRecordingOperationPanel iRecordingOperationPanel = this.a.b;
        if (iRecordingOperationPanel != null) {
            iRecordingOperationPanel.onStickerChosen(C1434670nKQ.LIZJ(sticker), str);
        }
        if (this.a.i != null) {
            if (sticker.getEnableRhythm()) {
                this.a.v = sticker.getRhythmParam();
                C2352271Gvm c2352271Gvm = this.a;
                c2352271Gvm.i.LL(c2352271Gvm.v);
            } else {
                C2352271Gvm c2352271Gvm2 = this.a;
                c2352271Gvm2.v = null;
                c2352271Gvm2.i.f();
            }
        }
        HashMap<String, String> map = C944780aaH.LIZ;
        C944780aaH.LIZ.put("last_sticker_id", String.valueOf(Long.valueOf(sticker.getId())));
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void G0(String str, boolean z) {
        ImageRequest[] imageRequestArr;
        if (z) {
            C2352271Gvm c2352271Gvm = this.a;
            if (c2352271Gvm.k) {
                c2352271Gvm.d.setImageAlpha(255);
                this.a.d.setVisibility(0);
                final float screenWidth = UIUtils.getScreenWidth(this.a.a) / UIUtils.getScreenHeight(this.a.a);
                if (!TextUtils.isEmpty(str)) {
                    this.a.d.getHierarchy().setPlaceholderImage(R.drawable.__res_0x7f0860af);
                    SimpleDraweeView simpleDraweeView = this.a.d;
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    if (simpleDraweeView != null && !TextUtils.isEmpty(str)) {
                        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                        if (config != null) {
                            ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                            imageDecodeOptionsBuilder.setBitmapConfig(config);
                            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(new ImageDecodeOptions(imageDecodeOptionsBuilder));
                        }
                        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(null);
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
                        simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                        return;
                    }
                    return;
                }
                User curUser = AccountProxyService.userService().getCurUser();
                SimpleDraweeView simpleDraweeView2 = this.a.d;
                UrlModel avatarMedium = curUser.getAvatarMedium();
                Postprocessor postprocessor = new Postprocessor(screenWidth) { // from class: X.0wDY
                    public final float LIZ;

                    @Override // com.facebook.imagepipeline.request.Postprocessor
                    public final String getName() {
                        return "blurProcessor";
                    }

                    @Override // com.facebook.imagepipeline.request.Postprocessor
                    public final CacheKey getPostprocessorCacheKey() {
                        return new SimpleCacheKey("blur_bitmap_processor");
                    }

                    {
                        this.LIZ = screenWidth;
                    }

                    @Override // com.facebook.imagepipeline.request.Postprocessor
                    public final CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory) {
                        float f;
                        int i;
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        if (width >= 100 && height >= 100) {
                            if (width >= 200 && height >= 200) {
                                f = 0.1f;
                            } else {
                                f = 0.3f;
                            }
                        } else {
                            f = 0.6f;
                        }
                        int iRound = Math.round(width * f);
                        int iRound2 = Math.round(height * f);
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, iRound, iRound2, false);
                        if (this.LIZ != 0.0f) {
                            float f2 = iRound;
                            float f3 = iRound2;
                            if (Math.abs((f2 / f3) - 5) > 0.2f) {
                                float f4 = this.LIZ;
                                int i2 = (int) (f2 / f4);
                                if (i2 > iRound2) {
                                    i = (int) (f3 * f4);
                                    i2 = iRound2;
                                } else {
                                    i = iRound;
                                }
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, (iRound - i) >> 1, (iRound2 - i2) >> 1, i, i2);
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                iRound = i;
                                iRound2 = i2;
                            }
                        }
                        CloseableReference<Bitmap> closeableReferenceCreateBitmap = platformBitmapFactory.createBitmap(iRound, iRound2);
                        C2293841Ejj.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, closeableReferenceCreateBitmap.get(), 5);
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
                        return closeableReferenceCreateBitmap;
                    }
                };
                if (simpleDraweeView2 == null || avatarMedium == null || avatarMedium.getUrlList() == null || avatarMedium.getUrlList().size() == 0) {
                    return;
                }
                Priority priority = Priority.MEDIUM;
                Bitmap.Config config2 = Bitmap.Config.RGB_565;
                if (avatarMedium.getUrlList() != null && avatarMedium.getUrlList().size() != 0) {
                    ArrayList arrayList = new ArrayList();
                    for (String str2 : avatarMedium.getUrlList()) {
                        if (!TextUtils.isEmpty(str2)) {
                            ImageDecodeOptionsBuilder imageDecodeOptionsBuilder2 = new ImageDecodeOptionsBuilder();
                            imageDecodeOptionsBuilder2.setBitmapConfig(config2);
                            imageDecodeOptionsBuilder2.setDecodeAllFrames(false);
                            ImageDecodeOptions imageDecodeOptions = new ImageDecodeOptions(imageDecodeOptionsBuilder2);
                            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource2 = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str2));
                            imageRequestBuilderNewBuilderWithSource2.setRequestPriority(priority);
                            imageRequestBuilderNewBuilderWithSource2.setImageDecodeOptions(imageDecodeOptions);
                            imageRequestBuilderNewBuilderWithSource2.setPostprocessor(postprocessor);
                            arrayList.add(imageRequestBuilderNewBuilderWithSource2.build());
                        }
                    }
                    if (arrayList.size() == 0) {
                        imageRequestArr = new ImageRequest[0];
                    } else {
                        imageRequestArr = (ImageRequest[]) arrayList.toArray(new ImageRequest[arrayList.size()]);
                        if (imageRequestArr == null) {
                            return;
                        }
                    }
                } else {
                    imageRequestArr = new ImageRequest[0];
                }
                if (imageRequestArr.length == 0) {
                    return;
                }
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setOldController(simpleDraweeView2.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setFirstAvailableImageRequests(imageRequestArr);
                simpleDraweeView2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build());
                return;
            }
        }
        this.a.d.setVisibility(0);
        this.a.d.setImageAlpha(0);
    }

    @Override // X.C638280Otz, X.InterfaceC1445130nbI
    public final void sendEffectMsg(int i, int i2, int i3, String str) {
        InterfaceC2352261Gvl interfaceC2352261Gvl = this.a.i;
        if (interfaceC2352261Gvl != null) {
            interfaceC2352261Gvl.sendEffectMsg(i, i2, i3, str);
        }
    }
}
