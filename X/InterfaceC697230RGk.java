package X;

import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerModule;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.0RGk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public interface InterfaceC697230RGk extends IStickerModule, InterfaceC383470Ety {
    void Ch(Effect effect);

    C0RBT De();

    void Fw0(Observable<PanelInfoModel> observable, boolean z);

    void ID0(List<? extends Effect> list, boolean z);

    Observable<Pair<Effect, C533890Kq0>> J5();

    void Jc(String str, boolean z);

    void Jz0(FrameLayout frameLayout, InterfaceC2307171FCm interfaceC2307171FCm);

    C694510R5y K41();

    C694510R5y Kf();

    void NF(Effect effect);

    C694510R5y O8();

    C681780Qhx Pw0();

    void Q9(boolean z);

    C694510R5y U7();

    void Zs(Effect effect);

    void d9();

    C694510R5y eF();

    FaceStickerBean getCurrentSticker();

    C694510R5y i8();

    C694510R5y kd();

    void kh();

    C694510R5y ln();

    void m80(Boolean bool);

    C694510R5y n3();

    void nb(boolean z);

    void o10(int i, Effect effect);

    void onEffectDownloadFinish(Effect effect);

    void p7();

    Effect qc();

    void t30(Effect effect);

    C694510R5y uh();

    void vy(String str);
}
