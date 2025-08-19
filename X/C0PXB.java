package X;

import android.view.View;
import com.bytedance.android.live.ktv.common.model.api.MidiConfig;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo;
import kotlin.Pair;

/* renamed from: X.0PXB, reason: invalid class name */
/* loaded from: classes8.dex */
public interface C0PXB extends InterfaceC654430Pew {
    void LJLLI(MidiSkinDressInfo midiSkinDressInfo);

    void V2(long j);

    View asView();

    void eb(InterfaceC656350Pi2 interfaceC656350Pi2, InterfaceC661320Pq3 interfaceC661320Pq3);

    void g8();

    void onDetach();

    void p1(C656340Pi1 c656340Pi1, Long l, boolean z);

    void ra(InterfaceC661600PqV interfaceC661600PqV);

    void reset();

    void setConfig(MidiConfig midiConfig);

    void setContainerVisibility(int i);

    void setPerformStrategy(InterfaceC661320Pq3 interfaceC661320Pq3);

    void xa(Pair<Integer, Integer> pair);
}
