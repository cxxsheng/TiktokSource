package X;

import Y.AObjectS155S0100000_17;
import Y.AObjectS308S0100000_17;
import Y.AObserverS247S0100000_17;
import Y.AObserverS388S0200000_17;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.util.Pair;
import android.view.SurfaceView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.editor.nlepro.operate.sticker.BaseStickerParams;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.compile.OptimizedRatioTransformOperation;
import com.ss.android.ugc.tools.utils.FileUtils;
import dmt.av.video.VEPreviewParams;
import dmt.av.video.editorfactory.VEVideoEditor;
import java.io.File;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0S0u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718650S0u extends C0S1E {
    public VEPreviewParams LJJIJLIJ;
    public Pair<Integer, Integer> LJJIL;
    public InfoStickerModel LJJIZ;
    public C713010RrE LJJJ;

    public C718650S0u(InterfaceC718640S0t interfaceC718640S0t) {
        super(interfaceC718640S0t);
    }

    public static void LJIIJ(InfoStickerModel infoStickerModel, HashMap map) {
        if (infoStickerModel != null && !Lists.isEmpty(infoStickerModel.stickers)) {
            map.clear();
            for (StickerItemModel stickerItemModel : infoStickerModel.stickers) {
                if (stickerItemModel.isSubtitle() || stickerItemModel.isSubtitleRule()) {
                    map.put(stickerItemModel.uuid, stickerItemModel);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(dmt.av.video.VEPreviewParams r8, androidx.lifecycle.LifecycleOwner r9, boolean r10) {
        /*
            r7 = this;
            java.lang.String r0 = "NLE:changePreviewParam"
            androidx.core.os.TraceCompat.beginSection(r0)
            X.C718550S0k.LIZ(r8)
            dmt.av.video.editorfactory.VEVideoEditor r2 = r7.LJJIIZI
            X.0S0y r0 = new X.0S0y
            r0.<init>()
            r2.LJIJJ = r0
            android.content.Context r1 = r7.LIZIZ
            android.view.SurfaceView r0 = r7.LIZLLL
            int r6 = r2.LJJII(r1, r8, r0, r9)
            Y.AObjectS497S0100000_17 r1 = new Y.AObjectS497S0100000_17
            r0 = 16
            r1.<init>(r7, r0)
            java.lang.String r0 = ""
            X.C715310Ruw.LJ(r0, r1)
            dmt.av.video.editorfactory.VEVideoEditor r0 = r7.LJJIIZI
            X.0S1H r0 = r0.LJJ()
            r7.LJIJJ = r0
            r4 = 1
            r5 = 0
            if (r10 == 0) goto L63
            if (r8 == 0) goto L4c
            int r1 = r8.getCanvasWidth()
            int r0 = r8.getCanvasHeight()
            if (r1 > r0) goto L63
            com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter r3 = com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter.LIZ
            android.view.SurfaceView r2 = r7.LIZLLL
            int r1 = r8.getCanvasWidth()
            int r0 = r8.getCanvasHeight()
            r3.LIZJ(r1, r0, r2)
        L4c:
            android.view.SurfaceView r0 = r7.LIZLLL
            if (r0 == 0) goto L63
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r1 = (android.widget.FrameLayout.LayoutParams) r1
            int r0 = r1.height
            int r0 = r0 + (-1)
            r1.height = r0
            r1.topMargin = r5
            android.view.SurfaceView r0 = r7.LIZLLL
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r1)
        L63:
            dmt.av.video.editorfactory.VEVideoEditor r0 = r7.LJJIIZI
            X.1Aws r1 = r0.LJI
            r7.LJIJI = r1
            if (r8 == 0) goto L72
            boolean r0 = r8.mEnableAutoStart
            if (r0 != 0) goto L72
            r1.LIZJ(r4, r5)
        L72:
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r7.LJJI
            if (r0 == 0) goto L79
            r0.invoke()
        L79:
            dmt.av.video.editorfactory.VEVideoEditor r1 = r7.LJJIIZI
            boolean r0 = r7.LJJIIJZLJL
            if (r0 == 0) goto L8b
            if (r8 == 0) goto L9b
            com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData r0 = r8.getRecordData()
            boolean r0 = r0.isMultiEditRetake()
            if (r0 != 0) goto L9b
        L8b:
            r1.LJJIII(r4)
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r7.LJIJJLI
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r1.postValue(r0)
            androidx.core.os.TraceCompat.endSection()
            return
        L9b:
            r4 = 0
            goto L8b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C718650S0u.LJIIIZ(dmt.av.video.VEPreviewParams, androidx.lifecycle.LifecycleOwner, boolean):void");
    }

    public final void LJIIJJI(LifecycleOwner lifecycleOwner, SurfaceView surfaceView, VideoPublishEditModel videoPublishEditModel) {
        this.LJJIII = false;
        this.LIZLLL = surfaceView;
        this.LIZIZ = null;
        this.LIZJ = lifecycleOwner;
        VEPreviewParams vEPreviewParams = this.LJJIJLIJ;
        if (vEPreviewParams != null) {
            LJIIIZ(vEPreviewParams, lifecycleOwner, false);
        }
        Pair<Integer, Integer> pair = this.LJJIL;
        if (pair != null) {
            this.LJIJJ.LLILLL(((Integer) pair.first).intValue(), ((Integer) this.LJJIL.second).intValue());
        }
        if (this.LJJIZ != null) {
            int iIntValue = videoPublishEditModel.getOutputSize().getFirst().intValue();
            int iIntValue2 = videoPublishEditModel.getOutputSize().getSecond().intValue();
            if (videoPublishEditModel.isEnableOptimizedRatioMask()) {
                iIntValue2 = (int) (iIntValue / 0.75f);
            }
            LJIIIIZZ(this.LJJIZ, iIntValue, iIntValue2, videoPublishEditModel);
            LJIIJ(this.LJJIZ, C2268221DjV.LIZ().LJIIZILJ().LJJIIJ());
        }
        C713010RrE c713010RrE = this.LJJJ;
        if (c713010RrE != null && c713010RrE.LIZIZ == 1) {
            VEVideoEditor vEVideoEditor = this.LJJIIZI;
            String str = C1390140mAb.LIZ;
            C0SD0.LIZ();
            vEVideoEditor.LIZLLL(c713010RrE);
        }
        if (videoPublishEditModel.isEnableOptimizedRatioMask()) {
            C1114490f00 c1114490f00 = (C1114490f00) this.LJIJJ;
            new OptimizedRatioTransformOperation(0.75f).LIZJ(c1114490f00.LLJJIII());
            c1114490f00.LJLJI();
        }
    }

    public final void LJIIIIZZ(final InfoStickerModel infoStickerModel, final int i, final int i2, final InterfaceC718640S0t interfaceC718640S0t) {
        C715310Ruw.LIZLLL("", this.LJIJJ, new AObjectS308S0100000_17(interfaceC718640S0t, 53));
        if (infoStickerModel != null && !Lists.isEmpty(infoStickerModel.stickers)) {
            C715310Ruw.LIZLLL("", this.LJIJJ, new Function1() { // from class: X.0S0s
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    BaseStickerParams baseStickerParamsLJIJI;
                    int iIntValue;
                    int iIntValue2;
                    String strRelease;
                    float fLJJJJLI;
                    C718650S0u c718650S0u = this.a;
                    InfoStickerModel infoStickerModel2 = infoStickerModel;
                    int i3 = i;
                    int i4 = i2;
                    InterfaceC718640S0t interfaceC718640S0t2 = interfaceC718640S0t;
                    C712410RqG c712410RqG = (C712410RqG) obj;
                    c718650S0u.getClass();
                    for (StickerItemModel stickerItemModel : infoStickerModel2.stickers) {
                        if (stickerItemModel.isImageStickerLayer) {
                            if (FileUtils.LIZJ(stickerItemModel.path)) {
                                strRelease = stickerItemModel.path;
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(infoStickerModel2.infoStickerDraftDir);
                                sb.append(File.separator);
                                sb.append(new File(stickerItemModel.path).getName());
                                strRelease = StringBuilderCache.release(sb);
                            }
                            if (!FileUtils.LIZJ(strRelease)) {
                                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("infoSticker not exist ");
                                sb2.append(stickerItemModel);
                                C1G59.LJIIIZ(c1776250wDM, new Exception(StringBuilderCache.release(sb2)));
                            } else {
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strRelease, options);
                                float f = stickerItemModel.currentOffsetY;
                                if (i3 != 0 && i4 != 0) {
                                    fLJJJJLI = ((i3 * 1.0f) / i4) / ((options.outWidth * 1.0f) / options.outHeight);
                                } else {
                                    fLJJJJLI = c712410RqG.LIZ.LJIIIZ().LJJJJLI() * stickerItemModel.w * ((options.outHeight * 1.0f) / options.outWidth);
                                }
                                C713840RsZ c713840RsZ = new C713840RsZ();
                                c713840RsZ.LJIIJJI = strRelease;
                                c713840RsZ.LJIIL = stickerItemModel.w;
                                if (interfaceC718640S0t2.isEnableOptimizedRatioMask() && c718650S0u.LJJIJ != 6) {
                                    fLJJJJLI *= 0.75f;
                                    f = 0.5f + ((stickerItemModel.currentOffsetY - 0.5f) * 0.75f);
                                }
                                c713840RsZ.LJIILIIL = fLJJJJLI;
                                c713840RsZ.LJFF = stickerItemModel.currentOffsetX;
                                c713840RsZ.LJI = f;
                                c713840RsZ.LJIIIZ = stickerItemModel.scale;
                                c713840RsZ.LJII = stickerItemModel.rotateAngle;
                                c713840RsZ.LIZLLL = stickerItemModel.startTime;
                                c713840RsZ.LJ = stickerItemModel.endTime;
                                c713840RsZ.LIZJ = C733630SjO.LIZ(stickerItemModel.type, stickerItemModel.layerWeight);
                                c712410RqG.LJII().LJJJIL(c713840RsZ);
                            }
                        } else if (c718650S0u.LJJIJ == 6 && (baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(stickerItemModel.uuid)) != null) {
                            if (baseStickerParamsLJIJI instanceof C713840RsZ) {
                                C713840RsZ c713840RsZ2 = (C713840RsZ) baseStickerParamsLJIJI;
                                c713840RsZ2.LJIILIIL = (((c713840RsZ2.LJIIL * 1.0f) * i3) * stickerItemModel.ratio) / i4;
                            }
                            if (c718650S0u.LJJIJIIJIL) {
                                kotlin.Pair<Integer, Integer> outputSize = interfaceC718640S0t2.getOutputSize();
                                iIntValue = outputSize.getSecond().intValue();
                                iIntValue2 = outputSize.getFirst().intValue();
                            } else {
                                iIntValue = 1920;
                                iIntValue2 = 1080;
                            }
                            if (interfaceC718640S0t2.isCanvasMode()) {
                                iIntValue2 = interfaceC718640S0t2.getOriginSize().getFirst().intValue();
                                iIntValue = interfaceC718640S0t2.getOriginSize().getSecond().intValue();
                            }
                            float f2 = ((iIntValue2 * 1.0f) / i3) * i4;
                            float f3 = iIntValue;
                            baseStickerParamsLJIJI.LJI = (((baseStickerParamsLJIJI.LJI * 1.0f) * f3) - ((f3 - f2) / 2.0f)) / f2;
                            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
                        }
                        if (stickerItemModel.isPin()) {
                            c718650S0u.LJI();
                        }
                    }
                    return null;
                }
            });
        }
    }

    @Override // X.C0S1E
    public final void LIZLLL(Context context, final LifecycleOwner lifecycleOwner, SurfaceView surfaceView, boolean z, final boolean z2, InterfaceC718640S0t interfaceC718640S0t) {
        this.LJJIII = z;
        this.LIZIZ = context;
        this.LIZJ = lifecycleOwner;
        this.LIZLLL = surfaceView;
        this.LJFF.observe(lifecycleOwner, new Observer<VEPreviewParams>() { // from class: X.0S0x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.c.LJIIIZ((VEPreviewParams) obj, lifecycleOwner, z2);
            }
        });
        this.LJIIIIZZ.observe(this.LIZJ, new AObjectS155S0100000_17(this, 226));
        MutableLiveData<Pair<Integer, Integer>> mutableLiveData = this.LJIILLIIL;
        if (mutableLiveData != null) {
            mutableLiveData.observe(this.LIZJ, new AObserverS247S0100000_17(this, 26));
        }
        MutableLiveData<InfoStickerModel> mutableLiveData2 = this.LJIILL;
        if (mutableLiveData2 != null) {
            mutableLiveData2.observe(this.LIZJ, new AObserverS247S0100000_17(this, 27));
        }
        MutableLiveData<InfoStickerModel> mutableLiveData3 = this.LJIIZILJ;
        if (mutableLiveData3 != null) {
            mutableLiveData3.observe(this.LIZJ, new AObserverS388S0200000_17(this, interfaceC718640S0t, 0));
        }
        LiveData<C713010RrE> liveData = this.LJIJ;
        if (liveData != null) {
            liveData.observe(this.LIZJ, new C718700S0z<C713010RrE>() { // from class: X.0S0v
                @Override // X.C718700S0z, androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C713010RrE c713010RrE = (C713010RrE) obj;
                    if (c713010RrE != null && c713010RrE.LIZIZ == 1) {
                        VEVideoEditor vEVideoEditor = this.b.LJJIIZI;
                        String str = C1390140mAb.LIZ;
                        C0SD0.LIZ();
                        vEVideoEditor.LIZLLL(c713010RrE);
                    }
                }
            });
        }
    }
}
