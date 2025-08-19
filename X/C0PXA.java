package X;

import android.view.Surface;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0PXA, reason: invalid class name */
/* loaded from: classes8.dex */
public interface C0PXA extends InterfaceC658070Pko {
    void LIZ();

    void LIZIZ(IMessageManager iMessageManager, boolean z);

    void LIZLLL(KtvMVInfo ktvMVInfo, C0PWQ c0pwq, boolean z);

    void LJFF();

    KtvMVInfo LJI();

    InterfaceC650590PXa LJII(long j, String str);

    int LJIIIIZZ();

    void LJIIIZ(C0PWQ c0pwq, String str, int i, boolean z);

    void LJIIJ(C0PWQ c0pwq, boolean z);

    void LJIIJJI(List<MusicPanel> list, Function1<? super Long, Boolean> function1);

    void LJIIL();

    @Override // X.InterfaceC658070Pko
    AbstractC658040Pkl<?> getPlayerClient();

    @Override // X.InterfaceC658070Pko
    void release();

    @Override // X.InterfaceC658070Pko
    void setDisplay(Surface surface);
}
