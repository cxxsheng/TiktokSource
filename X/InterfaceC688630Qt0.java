package X;

import android.content.Context;
import com.bytedance.als.feature.FeatureApiComponent;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerModule;
import com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipFetchStatus;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.0Qt0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public interface InterfaceC688630Qt0 extends FeatureApiComponent, IStickerModule, InterfaceC686280QpD {
    void A21(boolean z);

    void C3();

    void Ch(Effect effect);

    void Cv(C0R6O c0r6o);

    void Dc();

    void Dd(boolean z);

    C0RBT De();

    void Dg();

    C431470GpC Eb();

    void G9(boolean z);

    boolean H2();

    C694510R5y Hd();

    void Ii();

    Observable<Pair<Effect, C533890Kq0>> J5();

    void Jc(String str, boolean z);

    InterfaceC696300RCv K6();

    C694510R5y Kf();

    boolean LJIILJJIL();

    void LJLIIL(String str);

    void LLLLIIL(String str);

    void LLLLLLL(String str);

    C692300Qyv LLLLZLLLI();

    String M0();

    void M9();

    C694510R5y O8();

    void PL(PresetResource presetResource, SlipBottomStatus slipBottomStatus, SlipEffect slipEffect, SlipFetchStatus slipFetchStatus, String str, boolean z, boolean z2, boolean z3);

    boolean Ph1();

    void Q9(boolean z);

    C694510R5y U7();

    C694510R5y U80();

    void Ue();

    void XH0();

    InterfaceC688670Qt4 Xb();

    void YD0(Effect effect);

    boolean Z();

    void Z6();

    boolean Zm0();

    void b7(boolean z);

    void d9();

    void dH0();

    InterfaceC688580Qsv du0();

    List<AVChallenge> dw();

    void ga(int i);

    Effect getCurrentEffect();

    FaceStickerBean getCurrentSticker();

    boolean graySticker(Effect effect);

    C694510R5y i8();

    void jV(Context context);

    void je(Effect effect);

    C694510R5y kd();

    void kh();

    boolean m2();

    C694510R5y n3();

    void nb(boolean z);

    void p7();

    Effect qc();

    void r3(String str);

    void rg1();

    void te();

    C694510R5y uh();

    void wB(Observable<PanelInfoModel> observable);

    boolean x9();
}
