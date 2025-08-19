package Y;

import X.C08VT;
import X.C711600Rox;
import X.InterfaceC744940T3x;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.davinci.bottom.panel.AdjustVideoIntervalFragment;
import com.ss.android.ugc.aweme.davinci.bottom.panel.AdjustVideoIntervalFragmentV2;
import com.ss.android.ugc.aweme.davinci.bottom.panel.NleClipTimeAdjustData;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes50.dex */
public class AObjectS294S0100000_53 implements C08VT {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
        }
    }

    public AObjectS294S0100000_53(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$1(AObjectS294S0100000_53 aObjectS294S0100000_53, Object obj) {
        Map<String, String> mapLIZ = C711600Rox.LIZ(((AdjustVideoIntervalFragment) aObjectS294S0100000_53.l0).HV().getNleEditorContext());
        AdjustVideoIntervalFragment adjustVideoIntervalFragment = (AdjustVideoIntervalFragment) aObjectS294S0100000_53.l0;
        mapLIZ.put("original_duration", String.valueOf(adjustVideoIntervalFragment.f9295t.get(adjustVideoIntervalFragment.x).LJ / 1000));
        mapLIZ.put("sync_duration", String.valueOf((adjustVideoIntervalFragment.f9295t.get(adjustVideoIntervalFragment.x).LIZLLL - adjustVideoIntervalFragment.f9295t.get(adjustVideoIntervalFragment.x).LIZJ) / 1000));
        InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) ((AdjustVideoIntervalFragment) aObjectS294S0100000_53.l0).B.getValue();
        if (interfaceC744940T3x != null) {
            AdvancedEditMobHelperKt.LJJJJJ(interfaceC744940T3x, mapLIZ);
        }
    }

    public static final void onChanged$3(AObjectS294S0100000_53 aObjectS294S0100000_53, Object obj) {
        Map<String, String> mapLIZ = C711600Rox.LIZ(((AdjustVideoIntervalFragmentV2) aObjectS294S0100000_53.l0).HV().getNleEditorContext());
        AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV2 = (AdjustVideoIntervalFragmentV2) aObjectS294S0100000_53.l0;
        mapLIZ.put("original_duration", String.valueOf(adjustVideoIntervalFragmentV2.f9296t.get(adjustVideoIntervalFragmentV2.x).LJ / 1000));
        mapLIZ.put("sync_duration", String.valueOf((adjustVideoIntervalFragmentV2.f9296t.get(adjustVideoIntervalFragmentV2.x).LIZLLL - adjustVideoIntervalFragmentV2.f9296t.get(adjustVideoIntervalFragmentV2.x).LIZJ) / 1000));
        InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) ((AdjustVideoIntervalFragmentV2) aObjectS294S0100000_53.l0).B.getValue();
        if (interfaceC744940T3x != null) {
            AdvancedEditMobHelperKt.LJJJJJ(interfaceC744940T3x, mapLIZ);
        }
    }

    public static final void onChanged$0(AObjectS294S0100000_53 aObjectS294S0100000_53, Object obj) {
        Long l = (Long) obj;
        if (l != null) {
            l.longValue();
            AdjustVideoIntervalFragment adjustVideoIntervalFragment = (AdjustVideoIntervalFragment) aObjectS294S0100000_53.l0;
            long duration = ((NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragment.v).get(adjustVideoIntervalFragment.x)).getDuration();
            AdjustVideoIntervalFragment adjustVideoIntervalFragment2 = (AdjustVideoIntervalFragment) aObjectS294S0100000_53.l0;
            ((NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragment2.v).get(adjustVideoIntervalFragment2.x)).setStartTime(l.longValue());
            AdjustVideoIntervalFragment adjustVideoIntervalFragment3 = (AdjustVideoIntervalFragment) aObjectS294S0100000_53.l0;
            NleClipTimeAdjustData nleClipTimeAdjustData = (NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragment3.v).get(adjustVideoIntervalFragment3.x);
            AdjustVideoIntervalFragment adjustVideoIntervalFragment4 = (AdjustVideoIntervalFragment) aObjectS294S0100000_53.l0;
            nleClipTimeAdjustData.setEndTime(((NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragment4.v).get(adjustVideoIntervalFragment4.x)).getStartTime() + duration);
            AdjustVideoIntervalFragment adjustVideoIntervalFragment5 = (AdjustVideoIntervalFragment) aObjectS294S0100000_53.l0;
            long endTime = ((NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragment5.v).get(adjustVideoIntervalFragment5.x)).getEndTime();
            AdjustVideoIntervalFragment adjustVideoIntervalFragment6 = (AdjustVideoIntervalFragment) aObjectS294S0100000_53.l0;
            if (endTime > ((NLETrackSlot) ((ArrayList) adjustVideoIntervalFragment6.u).get(adjustVideoIntervalFragment6.x)).LJJLIIIJILLIZJL().getResource().getDuration()) {
                AdjustVideoIntervalFragment adjustVideoIntervalFragment7 = (AdjustVideoIntervalFragment) aObjectS294S0100000_53.l0;
                NleClipTimeAdjustData nleClipTimeAdjustData2 = (NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragment7.v).get(adjustVideoIntervalFragment7.x);
                AdjustVideoIntervalFragment adjustVideoIntervalFragment8 = (AdjustVideoIntervalFragment) aObjectS294S0100000_53.l0;
                nleClipTimeAdjustData2.setEndTime(((NLETrackSlot) ((ArrayList) adjustVideoIntervalFragment8.u).get(adjustVideoIntervalFragment8.x)).LJJLIIIJILLIZJL().getResource().getDuration());
                AdjustVideoIntervalFragment adjustVideoIntervalFragment9 = (AdjustVideoIntervalFragment) aObjectS294S0100000_53.l0;
                NleClipTimeAdjustData nleClipTimeAdjustData3 = (NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragment9.v).get(adjustVideoIntervalFragment9.x);
                AdjustVideoIntervalFragment adjustVideoIntervalFragment10 = (AdjustVideoIntervalFragment) aObjectS294S0100000_53.l0;
                long endTime2 = ((NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragment10.v).get(adjustVideoIntervalFragment10.x)).getEndTime();
                AdjustVideoIntervalFragment adjustVideoIntervalFragment11 = (AdjustVideoIntervalFragment) aObjectS294S0100000_53.l0;
                nleClipTimeAdjustData3.setStartTime(endTime2 - ((NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragment11.v).get(adjustVideoIntervalFragment11.x)).getDuration());
            }
            ((AdjustVideoIntervalFragment) aObjectS294S0100000_53.l0).z = 1;
        }
    }

    public static final void onChanged$2(AObjectS294S0100000_53 aObjectS294S0100000_53, Object obj) {
        Long l = (Long) obj;
        if (l != null) {
            l.longValue();
            AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV2 = (AdjustVideoIntervalFragmentV2) aObjectS294S0100000_53.l0;
            long duration = ((NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragmentV2.v).get(adjustVideoIntervalFragmentV2.x)).getDuration();
            AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV22 = (AdjustVideoIntervalFragmentV2) aObjectS294S0100000_53.l0;
            ((NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragmentV22.v).get(adjustVideoIntervalFragmentV22.x)).setStartTime(l.longValue());
            AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV23 = (AdjustVideoIntervalFragmentV2) aObjectS294S0100000_53.l0;
            NleClipTimeAdjustData nleClipTimeAdjustData = (NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragmentV23.v).get(adjustVideoIntervalFragmentV23.x);
            AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV24 = (AdjustVideoIntervalFragmentV2) aObjectS294S0100000_53.l0;
            nleClipTimeAdjustData.setEndTime(((NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragmentV24.v).get(adjustVideoIntervalFragmentV24.x)).getStartTime() + duration);
            AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV25 = (AdjustVideoIntervalFragmentV2) aObjectS294S0100000_53.l0;
            long endTime = ((NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragmentV25.v).get(adjustVideoIntervalFragmentV25.x)).getEndTime();
            AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV26 = (AdjustVideoIntervalFragmentV2) aObjectS294S0100000_53.l0;
            if (endTime > ((NLETrackSlot) ((ArrayList) adjustVideoIntervalFragmentV26.u).get(adjustVideoIntervalFragmentV26.x)).LJJLIIIJILLIZJL().getResource().getDuration()) {
                AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV27 = (AdjustVideoIntervalFragmentV2) aObjectS294S0100000_53.l0;
                NleClipTimeAdjustData nleClipTimeAdjustData2 = (NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragmentV27.v).get(adjustVideoIntervalFragmentV27.x);
                AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV28 = (AdjustVideoIntervalFragmentV2) aObjectS294S0100000_53.l0;
                nleClipTimeAdjustData2.setEndTime(((NLETrackSlot) ((ArrayList) adjustVideoIntervalFragmentV28.u).get(adjustVideoIntervalFragmentV28.x)).LJJLIIIJILLIZJL().getResource().getDuration());
                AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV29 = (AdjustVideoIntervalFragmentV2) aObjectS294S0100000_53.l0;
                NleClipTimeAdjustData nleClipTimeAdjustData3 = (NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragmentV29.v).get(adjustVideoIntervalFragmentV29.x);
                AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV210 = (AdjustVideoIntervalFragmentV2) aObjectS294S0100000_53.l0;
                long endTime2 = ((NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragmentV210.v).get(adjustVideoIntervalFragmentV210.x)).getEndTime();
                AdjustVideoIntervalFragmentV2 adjustVideoIntervalFragmentV211 = (AdjustVideoIntervalFragmentV2) aObjectS294S0100000_53.l0;
                nleClipTimeAdjustData3.setStartTime(endTime2 - ((NleClipTimeAdjustData) ((ArrayList) adjustVideoIntervalFragmentV211.v).get(adjustVideoIntervalFragmentV211.x)).getDuration());
            }
            ((AdjustVideoIntervalFragmentV2) aObjectS294S0100000_53.l0).z = 1;
        }
    }
}
