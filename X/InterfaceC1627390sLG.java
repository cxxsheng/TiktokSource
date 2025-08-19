package X;

import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.sti.ITempShortTermManager;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import java.util.Map;

/* renamed from: X.0sLG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1627390sLG {
    void Bx(C1627370sLE c1627370sLE);

    PublishSubject J70();

    void NG0(int i);

    void OL0(ShortTermIndicatorConfig shortTermIndicatorConfig);

    void U70(C1627370sLE c1627370sLE);

    Disposable Wu(InterfaceC1627390sLG interfaceC1627390sLG, InterfaceC1628000sMF<List<C1627370sLE>> interfaceC1628000sMF);

    void YA(AbstractC1627460sLN abstractC1627460sLN);

    void fl0(Map<Integer, ? extends C265150AKo> map);

    ITempShortTermManager gY();

    List<C1627370sLE> getIcons();

    int getPriority(int i);

    void kI(C1627370sLE c1627370sLE);

    int re1(C1627370sLE c1627370sLE);

    void yr(C1627290sL6 c1627290sL6);
}
