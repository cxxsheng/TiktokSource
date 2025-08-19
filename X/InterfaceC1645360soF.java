package X;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import io.reactivex.Observable;
import java.util.List;

/* renamed from: X.0soF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1645360soF {
    Observable<ExtraResponse<ISendGiftResult, ? extends Extra>> LIZ();

    C1644730snE LIZIZ();

    void LIZJ(InterfaceC1644880snT interfaceC1644880snT);

    boolean LIZLLL();

    ISendGiftResult LJ();

    C1645340soD LJFF();

    List<AbstractC1644900snV> LJI();

    int LJII(int i);

    boolean LJIIIIZZ();

    void LJIIIZ(C1644910snW c1644910snW);

    void finish();

    boolean isDisposed();
}
