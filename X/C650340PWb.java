package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.viewmodel.KtvComponentMidiViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.midi.KtvComponentMidiView;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PWb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C650340PWb implements C0PYX {
    public final /* synthetic */ KtvComponentUIWidget LIZ;

    public C650340PWb(KtvComponentUIWidget ktvComponentUIWidget) {
        this.LIZ = ktvComponentUIWidget;
    }

    @Override // X.C0PYX
    public final void LIZ(long j) {
        C0PWW c0pww;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Pair<Long, C656340Pi1>> mutableLiveData2;
        Pair<Long, C656340Pi1> value;
        C656340Pi1 second;
        C0PWW c0pww2;
        MutableLiveData<Boolean> mutableLiveData3;
        this.LIZ.getClass();
        if (KtvComponentUIWidget.Kg() && (c0pww2 = this.LIZ.f6723t) != null && (mutableLiveData3 = c0pww2.n) != null && Intrinsics.areEqual(mutableLiveData3.getValue(), Boolean.TRUE)) {
            KtvComponentMidiView ktvComponentMidiView = this.LIZ.U.LJIIJJI;
            if (ktvComponentMidiView != null) {
                ktvComponentMidiView.V2(j);
                return;
            }
            return;
        }
        this.LIZ.getClass();
        if (KtvComponentUIWidget.Kg() || (c0pww = this.LIZ.f6723t) == null || (mutableLiveData = c0pww.p) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            return;
        }
        KtvComponentUIWidget ktvComponentUIWidget = this.LIZ;
        KtvComponentMidiViewModel ktvComponentMidiViewModel = ktvComponentUIWidget.f6719O;
        if (ktvComponentMidiViewModel != null && (mutableLiveData2 = ktvComponentMidiViewModel.v) != null && (value = mutableLiveData2.getValue()) != null && (second = value.getSecond()) != null) {
            ktvComponentUIWidget.xh(new Pair<>(Long.valueOf(j), second));
        }
        KtvComponentMidiView ktvComponentMidiView2 = ktvComponentUIWidget.U.LJIIJJI;
        if (ktvComponentMidiView2 == null) {
            return;
        }
        ktvComponentMidiView2.V2(j);
    }
}
