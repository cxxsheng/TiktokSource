package X;

import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SD8, reason: invalid class name */
/* loaded from: classes10.dex */
public abstract class C0SD8 extends AbstractRunnableC721740SCr {
    public CallbackRunnable _d_p;
    public final VideoPublishEditModel b;
    public final boolean c;
    public volatile boolean d;

    public static void LJFF(C0SD9 iImageEditor) {
        Intrinsics.checkNotNullParameter(iImageEditor, "iImageEditor");
        C2268221DjV.LIZ().LJJLI().LJIJI(iImageEditor);
    }

    public final float LIZLLL(C721660SCj c721660SCj) {
        int i;
        DisplayMetrics displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        if (displayMetrics != null) {
            i = displayMetrics.widthPixels;
        } else {
            i = 0;
        }
        int i2 = this.b.mVideoCanvasHeight;
        float f = c721660SCj.LJI;
        float f2 = c721660SCj.LJII;
        float f3 = i;
        float f4 = i2;
        if ((1.0f * f3) / f4 > f / f2) {
            return f4 / f2;
        }
        return f3 / f;
    }

    public final Pair<Boolean, Integer> LIZJ(C0SD9 iImageEditor, String path) {
        Intrinsics.checkNotNullParameter(iImageEditor, "iImageEditor");
        Intrinsics.checkNotNullParameter(path, "path");
        int iLJJJLIIL = iImageEditor.LJJJLIIL(path, false, false);
        LJFF(iImageEditor);
        if (this.d) {
            return new Pair<>(Boolean.FALSE, Integer.valueOf(iLJJJLIIL));
        }
        if (iLJJJLIIL == 0) {
            return new Pair<>(Boolean.TRUE, Integer.valueOf(iLJJJLIIL));
        }
        return new Pair<>(Boolean.FALSE, Integer.valueOf(iLJJJLIIL));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0SD8(VideoPublishEditModel model, InterfaceC721760SCt interfaceC721760SCt, boolean z) {
        super(interfaceC721760SCt);
        Intrinsics.checkNotNullParameter(model, "model");
        this.b = model;
        this.c = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0SD8(VideoPublishEditModel videoPublishEditModel, InterfaceC721760SCt interfaceC721760SCt, int i) {
        boolean z;
        interfaceC721760SCt = (i & 2) != 0 ? null : interfaceC721760SCt;
        if ((i & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        this(videoPublishEditModel, interfaceC721760SCt, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(X.C0SD9 r19, X.C0SFO r20, int r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0SD8.LJI(X.0SD9, X.0SFO, int, boolean):void");
    }

    public final C0SD9 LJ(VideoPublishEditModel model, ImageEditBean imageEditBean, boolean z, Function2<? super C0SD9, ? super C0SDM, Unit> onVEImageReady) {
        float f;
        float f2;
        float f3;
        int iIntValue;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(imageEditBean, "imageEditBean");
        Intrinsics.checkNotNullParameter(onVEImageReady, "onVEImageReady");
        System.currentTimeMillis();
        C0SD9 c0sd9LJIIIZ = C2268221DjV.LIZ().LJJLI().LJIIIZ(this.b.getEditContextModel().getCreationId(), z);
        System.currentTimeMillis();
        boolean zLJJJJZI = c0sd9LJIIIZ.LJJJJZI();
        int iLJ = FileMetaInfoQueryManager.LJ(8, imageEditBean.getEditPath());
        String editPath = imageEditBean.getEditPath();
        System.currentTimeMillis();
        if (zLJJJJZI) {
            if (C2268221DjV.LIZ().LJJLI().LJIILIIL(editPath)) {
                C0SDB c0sdbLJIILJJIL = C2268221DjV.LIZ().LJJLI().LJIILJJIL(editPath);
                c0sd9LJIIIZ.LJJIJLIJ(c0sdbLJIILJJIL.LIZ, editPath, c0sdbLJIILJJIL.LIZIZ, c0sdbLJIILJJIL.LIZJ, iLJ, new InterfaceC1777660wFd() { // from class: X.0SDC
                    @Override // X.InterfaceC1777660wFd
                    public final void LJFF() {
                    }
                });
            } else {
                c0sd9LJIIIZ.LJJIFFI(imageEditBean.getEditPath(), iLJ, new InterfaceC1777660wFd() { // from class: X.0SDD
                    @Override // X.InterfaceC1777660wFd
                    public final void LJFF() {
                    }
                });
            }
        } else if (C2268221DjV.LIZ().LJJLI().LJIILIIL(editPath)) {
            C0SDB c0sdbLJIILJJIL2 = C2268221DjV.LIZ().LJJLI().LJIILJJIL(editPath);
            c0sd9LJIIIZ.LJJJJLL(c0sdbLJIILJJIL2.LIZ, editPath, c0sdbLJIILJJIL2.LIZIZ, c0sdbLJIILJJIL2.LIZJ, iLJ, new InterfaceC1777670wFe() { // from class: X.0SDE
                @Override // X.InterfaceC1777670wFe
                public final void LJLJLLL() {
                }
            });
        } else {
            c0sd9LJIIIZ.LJJIJL(imageEditBean.getEditPath(), iLJ, new InterfaceC1777670wFe() { // from class: X.0SDF
                @Override // X.InterfaceC1777670wFe
                public final void LJLJLLL() {
                }
            });
        }
        System.currentTimeMillis();
        c0sd9LJIIIZ.LJJJJIZL();
        Iterator<ImageStickerItemModel> it = imageEditBean.getStickerInfo().getStickers().iterator();
        while (it.hasNext()) {
            ImageStickerItemModel next = it.next();
            if (next.getType() == 2) {
                if (this.c) {
                    int maxStickerSublayer = imageEditBean.getStickerInfo().getMaxStickerSublayer() + 1;
                    String filePath = next.getFilePath();
                    if (filePath != null) {
                        Integer numAddImageSticker = c0sd9LJIIIZ.addImageSticker(filePath, 0.0f, 0.0f, 1.0f, 1.0f);
                        if (numAddImageSticker != null) {
                            c0sd9LJIIIZ.LIZIZ(numAddImageSticker.intValue(), maxStickerSublayer);
                        }
                        next.setHasTextSticker(true);
                    }
                }
            } else if (next.getType() != 0 && next.getType() != 10) {
                if (next.getType() == 11) {
                    C0SCY stickerUIConfigFactory = this.b.getStickerUIConfigFactory();
                    Intrinsics.checkNotNullExpressionValue(stickerUIConfigFactory, "getStickerUIConfigFactory(...)");
                    C0SFO c0sfoLIZLLL = C734120SkB.LIZLLL(next, stickerUIConfigFactory);
                    C721660SCj c721660SCjLJJJJJL = c0sd9LJIIIZ.LJJJJJL(false, false);
                    Intrinsics.checkNotNull(c721660SCjLJJJJJL);
                    LIZLLL(c721660SCjLJJJJJL);
                    String path = c0sfoLIZLLL.LIZIZ.getPath();
                    C733290Siq c733290Siq = c0sfoLIZLLL.LIZ;
                    Integer numAddImageSticker2 = c0sd9LJIIIZ.addImageSticker(path, c733290Siq.LIZ, c733290Siq.LIZIZ, c733290Siq.LJ, c733290Siq.LJFF);
                    if (numAddImageSticker2 != null && (iIntValue = numAddImageSticker2.intValue()) >= 0) {
                        LJI(c0sd9LJIIIZ, c0sfoLIZLLL, iIntValue, false);
                    }
                } else if (next.getType() == 23) {
                    TextTemplateStickerModel textTemplateStickerModelLJII = C734120SkB.LJII(next);
                    int iLJIJ = c0sd9LJIIIZ.LJIJ(textTemplateStickerModelLJII.getPath(), textTemplateStickerModelLJII.getDependResJsonString());
                    if (iLJIJ >= 0) {
                        textTemplateStickerModelLJII.setIndex(iLJIJ);
                        c0sd9LJIIIZ.LJIIZILJ(iLJIJ, textTemplateStickerModelLJII.toTextTemplateParam().toJsonString());
                        c0sd9LJIIIZ.LJJIJIIJI(null, false);
                    }
                }
            } else {
                C0SCY stickerUIConfigFactory2 = this.b.getStickerUIConfigFactory();
                Intrinsics.checkNotNullExpressionValue(stickerUIConfigFactory2, "getStickerUIConfigFactory(...)");
                C0SFO c0sfoLIZLLL2 = C734120SkB.LIZLLL(next, stickerUIConfigFactory2);
                LJI(c0sd9LJIIIZ, c0sfoLIZLLL2, c0sd9LJIIIZ.LJJIII(c0sfoLIZLLL2.LIZIZ.getPath(), c0sfoLIZLLL2.LIZIZ.getExtras(), null), true);
            }
        }
        c0sd9LJIIIZ.LJJIJIIJI(null, false);
        System.currentTimeMillis();
        FilterBean filterBeanLJIILJJIL = VideoPublishEditModelExtKt.LJIILJJIL(model, C2268221DjV.LIZ().LJJZZI().LJI(), imageEditBean);
        if (filterBeanLJIILJJIL != null) {
            float filterIntensityRatio = imageEditBean.getFilterInfo().getFilterIntensityRatio();
            String filterFolder = filterBeanLJIILJJIL.getFilterFolder();
            Intrinsics.checkNotNullExpressionValue(filterFolder, "getFilterFolder(...)");
            c0sd9LJIIIZ.LJIJI(filterFolder, filterIntensityRatio);
        }
        System.currentTimeMillis();
        if (imageEditBean.getHdrInfo().getEnableHDRNet()) {
            C0SDR c0sdr = C0SDR.LIZ;
            c0sd9LJIIIZ.LJJJJ(C0SDR.LIZIZ(), new int[0]);
            c0sd9LJIIIZ.LJJL(true);
        }
        int i = this.b.mVideoCanvasHeight;
        C721660SCj c721660SCjLJJJJJL2 = c0sd9LJIIIZ.LJJJJJL(false, false);
        float f4 = 1.0f;
        if (c721660SCjLJJJJJL2 != null) {
            f = c721660SCjLJJJJJL2.LJI;
            f4 = c721660SCjLJJJJJL2.LJII;
            if (f4 > f) {
                f3 = i;
                f2 = (f / f4) * f3;
            }
            onVEImageReady.invoke(c0sd9LJIIIZ, new C0SDM(f2, f3, f, f4));
            return c0sd9LJIIIZ;
        }
        f = 1.0f;
        f2 = i;
        f3 = (f4 / f) * f2;
        onVEImageReady.invoke(c0sd9LJIIIZ, new C0SDM(f2, f3, f, f4));
        return c0sd9LJIIIZ;
    }
}
