package X;

import android.content.Context;
import com.bytedance.android.livesdk.interactivity.api.message.model.AnswerReviewMessage;
import com.bytedance.android.livesdk.interactivity.api.pin.container.PinType;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import io.reactivex.Observable;

/* renamed from: X.0rVf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1595400rVf {
    String LIZ(HighlightItem highlightItem);

    boolean LIZIZ(HighlightItem highlightItem);

    void LIZJ(InterfaceC1595260rVR interfaceC1595260rVR);

    void LIZLLL(InterfaceC1595260rVR interfaceC1595260rVR);

    boolean LJ(C1595150rVG<?> c1595150rVG, HighlightItem highlightItem);

    Observable<C1595290rVU> LJFF(C1595150rVG<?> c1595150rVG);

    InterfaceC1595330rVY LJI(Context context);

    void LJII(AnswerReviewMessage answerReviewMessage);

    Observable<C1595300rVV> LJIIIIZZ(C1595140rVF<?> c1595140rVF);

    String LJIIIZ(AnswerReviewMessage answerReviewMessage);

    Long LJIIJ(HighlightItem highlightItem);

    InterfaceC1595370rVc LJIIJJI(HighlightItem highlightItem);

    void LJIIL(InterfaceC1595270rVS interfaceC1595270rVS);

    PinType LJIILIIL();

    Integer LJIILJJIL();

    InterfaceC1595330rVY LJIILL(Context context);

    void LJIILLIIL(HighlightItem highlightItem);

    void onDestroy();
}
