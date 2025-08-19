package X;

import Y.AObjectS0S3201000_17;
import android.content.Context;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.port.in.IPoiService;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.InfoStickerEditView;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0SWJ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SWJ implements InterfaceC1375510ln0 {
    public final /* synthetic */ C0SXI a;

    @Override // X.InterfaceC1375510ln0
    public final void l2(Context context, CustomSticker customSticker, String str, StickerMobParams stickerMobParams) {
    }

    @Override // X.InterfaceC1375510ln0
    public final void LLZILL() {
        this.a.LJIIIZ(true, false);
    }

    @Override // X.InterfaceC1375510ln0
    public final void a2() {
        this.a.LJIIIZ(false, false);
    }

    public C0SWJ(C0SXI c0sxi) {
        this.a = c0sxi;
    }

    @Override // X.InterfaceC1375510ln0
    public final void b2(final Effect effect, String str, StickerMobParams stickerMobParams) {
        this.a.LJII();
        if (C2268221DjV.LIZ().LJIIZILJ().ce().LIZJ(effect)) {
            IPoiService iPoiService = C2317371Fga.LJIIJ;
            InterfaceC730540SeP interfaceC730540SeP = new InterfaceC730540SeP() { // from class: X.0SXX
                @Override // X.InterfaceC730540SeP
                public final void LIZ(PoiStruct poiStruct) {
                    C0SWJ c0swj = this.LIZ;
                    Effect effect2 = effect;
                    InterfaceC727030SXa interfaceC727030SXa = c0swj.a.LJFF;
                    if (interfaceC727030SXa != null) {
                        interfaceC727030SXa.hideStickerView();
                    }
                    if ("NULL".equalsIgnoreCase(poiStruct.getPoiId())) {
                        poiStruct = null;
                    }
                    C0SXI c0sxi = c0swj.a;
                    c0sxi.LJIL.LIZ(c0sxi.LIZIZ());
                    C0SXY c0sxy = c0swj.a.LJIL;
                    if (c0sxy instanceof C0SXY) {
                        c0sxy.YP(poiStruct);
                        c0swj.a.LJIL.rp0(effect2.getUnzipPath());
                        c0swj.a.LJIL.RX(effect2.getEffectId());
                    }
                }
            };
            C0SXI c0sxi = this.a;
            iPoiService.LJIIIIZZ(interfaceC730540SeP, c0sxi.LJII, false, c0sxi.LIZLLL.getEditContextModel().getCreationId());
            return;
        }
        C0SWH c0swh = this.a.LJI;
        String effectId = effect.getEffectId();
        String unzipPath = effect.getUnzipPath();
        int effectType = effect.getEffectType();
        if (c0swh.c.getStickNumber() >= c0swh.f2205t) {
            C0SXE.LIZ(null, "InfoStickerHelper#addInfoSticker");
            return;
        }
        InfoStickerEditView infoStickerEditView = c0swh.c;
        infoStickerEditView.LIZJ();
        C718760S1f c718760S1f = infoStickerEditView.i;
        C0SVY c0svy = c718760S1f.LIZIZ;
        if (c0svy != null && c0svy.e) {
            c0svy.e = false;
        }
        C715310Ruw.LIZLLL("infosep#addInfoSticker", c718760S1f.LJ, new AObjectS0S3201000_17(c718760S1f, unzipPath, effectId, str, new Ref.ObjectRef(), effectType, 0));
        infoStickerEditView.invalidate();
    }
}
