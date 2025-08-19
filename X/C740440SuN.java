package X;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.port.in.IPoiService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.story.gesture.StoryStickerGestureLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

/* renamed from: X.0SuN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C740440SuN extends AbstractC740430SuM implements C0SXY {
    public PoiStruct r;
    public String s;

    @Override // X.InterfaceC2308961FJj
    public final InteractStickerStruct LLD() {
        return null;
    }

    @Override // X.C0SXY
    public final String getStickerId() {
        return this.s;
    }

    @Override // X.AbstractC740430SuM, X.C0SXW
    public final boolean LJFF() {
        if (this.r != null) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC740430SuM
    public final void LJIIL() {
        super.LJIIL();
        this.r = null;
    }

    public static String LJIIZILJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pi_start");
        sb.append(UUID.randomUUID().toString());
        sb.append("pi_end");
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0SXY
    public final void RX(String str) {
        this.s = str;
    }

    @Override // X.AbstractC740430SuM
    public final C742870SyI LJIIJ(Context context) {
        C742240SxH c742240SxH = new C742240SxH(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c742240SxH, new FrameLayout.LayoutParams(-1, -1));
        return c742240SxH;
    }

    @Override // X.AbstractC740430SuM
    public final boolean LJIILIIL(C742870SyI c742870SyI) {
        if (c742870SyI instanceof C742240SxH) {
            boolean zLJIILIIL = super.LJIILIIL(c742870SyI);
            this.r = null;
            return zLJIILIIL;
        }
        return false;
    }

    @Override // X.C0SXY
    public final void YP(PoiStruct poiStruct) {
        this.r = poiStruct;
        if (!TextUtils.isEmpty(poiStruct.getPoiName())) {
            if (this.i == null) {
                C742870SyI c742870SyILJIIJ = LJIIJ(this.p);
                this.i = c742870SyILJIIJ;
                this.b.addView(c742870SyILJIIJ, 0);
                C742870SyI c742870SyI = this.i;
                int i = this.f;
                int i2 = this.g;
                c742870SyI.d = i;
                c742870SyI.e = i2;
                c742870SyI.setStickerEditListener(new InterfaceC742920SyN() { // from class: X.0SZl
                    @Override // X.InterfaceC742920SyN
                    public final void LJ() {
                        AbstractC740430SuM abstractC740430SuM = this;
                        C0SYE c0sye = abstractC740430SuM.k;
                        if (c0sye != null) {
                            abstractC740430SuM.i.getDrawView();
                            c0sye.getClass();
                        }
                    }

                    @Override // X.InterfaceC742920SyN
                    public final void LJIIIZ() {
                        this.getClass();
                        this.LJIIL();
                    }

                    @Override // X.InterfaceC742920SyN
                    public final void onClick() {
                        C0SYE c0sye = this.k;
                        if (c0sye != null) {
                            IPoiService iPoiService = C2317371Fga.LJIIJ;
                            C0SXI c0sxi = ((C0SYD) c0sye).LIZ;
                            iPoiService.LJIIIIZZ(null, c0sxi.LJII, false, c0sxi.LIZLLL.getEditContextModel().getCreationId());
                        }
                    }

                    @Override // X.InterfaceC742920SyN
                    public final PointF LJFF() {
                        C742870SyI c742870SyI2;
                        AbstractC740430SuM abstractC740430SuM = this;
                        if (abstractC740430SuM.l != null && (c742870SyI2 = abstractC740430SuM.i) != null) {
                            PointF[] fourAnglePoint = c742870SyI2.getFourAnglePoint();
                            for (PointF pointF : fourAnglePoint) {
                                pointF.x += 0.0f;
                                pointF.y += 0.0f;
                            }
                            return this.l.LJIILIIL(fourAnglePoint, 0.0f, 0.0f);
                        }
                        return new PointF(0.0f, 0.0f);
                    }

                    @Override // X.InterfaceC742920SyN
                    public final Float LIZ(float f) {
                        C728380Sav c728380Sav = this.l;
                        if (c728380Sav != null) {
                            return Float.valueOf(c728380Sav.LIZ(f));
                        }
                        return Float.valueOf(f);
                    }

                    @Override // X.InterfaceC742920SyN
                    public final boolean LIZJ(float f) {
                        AbstractC740430SuM abstractC740430SuM = this;
                        C728380Sav c728380Sav = abstractC740430SuM.l;
                        if (c728380Sav != null) {
                            return c728380Sav.LJIILLIIL(abstractC740430SuM.i.getFourAnglePoint(), f);
                        }
                        return true;
                    }

                    @Override // X.InterfaceC742920SyN
                    public final boolean LJIIIIZZ(float f) {
                        AbstractC740430SuM abstractC740430SuM = this;
                        C728380Sav c728380Sav = abstractC740430SuM.l;
                        if (c728380Sav != null) {
                            return c728380Sav.LJIJI(abstractC740430SuM.i.getFourAnglePoint(), f);
                        }
                        return true;
                    }

                    @Override // X.InterfaceC742920SyN
                    public final void LJI(boolean z) {
                        C0SYE c0sye = this.k;
                        if (c0sye != null) {
                            C0SYD c0syd = (C0SYD) c0sye;
                            C0SZP c0szp = c0syd.LIZ.LJIIJ;
                            if (c0szp != null && z) {
                                c0szp.LJ();
                            }
                            C0SWH c0swh = c0syd.LIZ.LJI;
                            if (c0swh != null) {
                                if (z) {
                                    c0swh.LIZIZ();
                                } else {
                                    return;
                                }
                            } else if (!z) {
                                return;
                            }
                            this.LJIIIIZZ();
                        }
                    }

                    @Override // X.InterfaceC742920SyN
                    public final boolean LJII(float f, float f2) {
                        AbstractC740430SuM abstractC740430SuM = this;
                        C728380Sav c728380Sav = abstractC740430SuM.l;
                        if (c728380Sav != null) {
                            return c728380Sav.LJJ(abstractC740430SuM.i.getFourAnglePoint(), f, f2);
                        }
                        return true;
                    }

                    @Override // X.InterfaceC742920SyN
                    public final int LIZIZ(boolean z, boolean z2, boolean z3) {
                        AbstractC740430SuM abstractC740430SuM = this;
                        C728380Sav c728380Sav = abstractC740430SuM.l;
                        if (c728380Sav != null) {
                            if (z) {
                                c728380Sav.LIZIZ();
                                return -1;
                            }
                            C742870SyI c742870SyI2 = abstractC740430SuM.i;
                            if (c742870SyI2 == null) {
                                return -1;
                            }
                            return c728380Sav.LJII(c742870SyI2.getFourAnglePoint(), z2, z3, true);
                        }
                        return -1;
                    }

                    @Override // X.InterfaceC742920SyN
                    public final PointF LJIIJ(float f, float f2, boolean z) {
                        C742870SyI c742870SyI2;
                        AbstractC740430SuM abstractC740430SuM = this;
                        if (abstractC740430SuM.l != null && (c742870SyI2 = abstractC740430SuM.i) != null) {
                            PointF[] fourAnglePoint = c742870SyI2.getFourAnglePoint();
                            for (PointF pointF : fourAnglePoint) {
                                pointF.x += f;
                                pointF.y += f2;
                            }
                            return this.l.LJIIJ(fourAnglePoint, f, f2, z);
                        }
                        return new PointF(0.0f, 0.0f);
                    }

                    @Override // X.InterfaceC742920SyN
                    public final int LIZLLL(float f, float f2, RectF rectF, C726610SVk c726610SVk, C742870SyI c742870SyI2, boolean z) {
                        return this.LJIIJJI(f, f2, c726610SVk, c742870SyI2, z);
                    }
                });
                ((ArrayList) this.j).add(0, this.i);
            }
            C742870SyI c742870SyI2 = this.i;
            if (c742870SyI2 instanceof C742240SxH) {
                ((C742240SxH) c742870SyI2).setPoiContentTxt(poiStruct.getPoiName());
            }
            this.i.setVisibility(0);
        }
    }

    @Override // X.C0SXY
    public final void rp0(String str) {
        if (!StringUtils.isEmpty(str)) {
            if (str.contains("pi_start") && str.contains("pi_end")) {
                str.replaceAll("pi_start(.*?)pi_end", LJIIZILJ());
                return;
            }
            if (str.endsWith(File.separator)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(LJIIZILJ());
                StringBuilderCache.release(sb);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(LJIIZILJ());
            StringBuilderCache.release(sb2);
        }
    }

    @Override // X.C0SXY
    public final InteractStickerStruct zf0(VideoPublishEditModel videoPublishEditModel) {
        InfoStickerModel infoStickerModel;
        List<StickerItemModel> list;
        if (videoPublishEditModel == null || (infoStickerModel = videoPublishEditModel.infoStickerModel) == null || (list = infoStickerModel.stickers) == null || list.isEmpty()) {
            return null;
        }
        List<StickerItemModel> list2 = videoPublishEditModel.infoStickerModel.stickers;
        InteractStickerStruct interactStickerStructLJIIIZ = LJIIIZ(1);
        if (interactStickerStructLJIIIZ == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("poi_sticker_id", this.s);
        interactStickerStructLJIIIZ.setAttr(GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), map));
        interactStickerStructLJIIIZ.setPoiStruct(this.r);
        int i = 0;
        while (true) {
            if (i >= list2.size()) {
                break;
            }
            if (list2.get(i).viewHash == this.i.hashCode()) {
                interactStickerStructLJIIIZ.setIndex(list2.get(i).layerWeight);
                break;
            }
            i++;
        }
        return interactStickerStructLJIIIZ;
    }

    @Override // X.AbstractC740430SuM, X.C0SXW
    public final void LJI(Context context, StoryStickerGestureLayout storyStickerGestureLayout, FrameLayout frameLayout) {
        super.LJI(context, storyStickerGestureLayout, frameLayout);
    }
}
