package com.bytedance.android.livesdk.ktvimpl.realtimechorus.concert;

import X.C0PAC;
import X.C0PAD;
import X.C0PRG;
import X.C0PYM;
import X.C1295704vQ;
import X.C1627510sLS;
import X.C183P;
import X.C183Q;
import X.C650550PWw;
import X.C652020Pb3;
import X.InterfaceC639450Ovs;
import X.InterfaceC650530PWu;
import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.ktv.common.tuningpanel.view.TuningPanelDialog;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.ability.KSongTuningCore;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback.ConcertTuningVolumeOuterCallback;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback.KSongTuningPanelOuterCallback;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback.KSongViceSingerTuningButtonOuterCallback;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class ConcertTuner implements C0PAD {
    public final Context LIZ;
    public final C0PAC LIZIZ;
    public Disposable LIZJ;

    @Override // X.C0PAD
    public final void destroy() {
        Disposable disposable = this.LIZJ;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    @Override // X.C0PAD
    public final void LIZ() {
        C650550PWw c650550PWw;
        InterfaceC650530PWu interfaceC650530PWu;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C650550PWw.class);
        if ((c1627510sLSLJFF instanceof C650550PWw) && (c650550PWw = (C650550PWw) c1627510sLSLJFF) != null && (interfaceC650530PWu = c650550PWw.b) != null) {
            interfaceC650530PWu.LIZ();
        }
    }

    @Override // X.C0PAD
    public final void LIZIZ(InterfaceC639450Ovs interfaceC639450Ovs) {
        Pair pairLIZ = C183P.LIZ(ConcertTuner$initTuningContext$1.INSTANCE);
        C650550PWw c650550PWw = (C650550PWw) pairLIZ.getFirst();
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        KSongTuningCore kSongTuningCore = new KSongTuningCore(interfaceC639450Ovs, null, new WeakReference(this.LIZ));
        kSongTuningCore.LJJLIIIJJIZ();
        c650550PWw.b = kSongTuningCore;
        C183Q.LIZ(C650550PWw.class, c650550PWw);
        this.LIZJ = disposable;
    }

    public ConcertTuner(Context context, C0PAC c0pac) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = c0pac;
    }

    @Override // X.C0PAD
    public final void LIZJ(int i, String source, boolean z) throws JSONException {
        FragmentManager supportFragmentManager;
        C650550PWw c650550PWw;
        DialogFragment dialogFragment;
        Intrinsics.checkNotNullParameter(source, "source");
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(this.LIZ);
        if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("TuningPanelDialog");
            InterfaceC650530PWu interfaceC650530PWu = null;
            if ((fragmentFindFragmentByTag instanceof DialogFragment) && (dialogFragment = (DialogFragment) fragmentFindFragmentByTag) != null) {
                dialogFragment.dismissAllowingStateLoss();
            }
            if (supportFragmentManager.findFragmentByTag("TuningPanelDialog") == null) {
                C0PYM c0pym = TuningPanelDialog.Companion;
                C1627510sLS c1627510sLSLJFF = C183P.LJFF(C650550PWw.class);
                if ((c1627510sLSLJFF instanceof C650550PWw) && (c650550PWw = (C650550PWw) c1627510sLSLJFF) != null) {
                    interfaceC650530PWu = c650550PWw.b;
                }
                C652020Pb3 c652020Pb3 = new C652020Pb3(false, new KSongTuningPanelOuterCallback(), new KSongViceSingerTuningButtonOuterCallback() { // from class: X.0PWv
                    @Override // com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback.KSongViceSingerTuningButtonOuterCallback
                    public final InterfaceC650530PWu LJ() {
                        C650550PWw c650550PWw2;
                        C1627510sLS c1627510sLSLJFF2 = C183P.LJFF(C650550PWw.class);
                        if (!(c1627510sLSLJFF2 instanceof C650550PWw) || (c650550PWw2 = (C650550PWw) c1627510sLSLJFF2) == null) {
                            return null;
                        }
                        return c650550PWw2.b;
                    }

                    @Override // com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback.KSongViceSingerTuningButtonOuterCallback
                    public final boolean LJFF() {
                        InterfaceC650530PWu interfaceC650530PWuLJ = LJ();
                        boolean z2 = false;
                        if (interfaceC650530PWuLJ != null && interfaceC650530PWuLJ.LJJIII()) {
                            z2 = true;
                        }
                        return !z2;
                    }
                }, new ConcertTuningVolumeOuterCallback(interfaceC650530PWu, this.LIZIZ, z, i), null, new ALambdaS899S0100000_15(interfaceC650530PWu, 705), null, interfaceC650530PWu, null, false, 13706);
                c0pym.getClass();
                new TuningPanelDialog(c652020Pb3).show(supportFragmentManager, "TuningPanelDialog");
                C0PRG.LIZIZ.getClass();
                JSONObject jSONObjectPut = new JSONObject().put("source", source);
                LinkMonitorData linkMonitorData = LinkMonitorData.BusinessAdjustTonePanelShow;
                Intrinsics.checkNotNull(jSONObjectPut);
                C0PRG.LJJIIZI(linkMonitorData, jSONObjectPut);
            }
        }
    }
}
