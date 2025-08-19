package Y;

import X.AbstractBinderC1112620ewz;
import X.C1748690vUu;
import X.InterfaceC1110690ets;
import X.InterfaceC1396280mKV;
import android.content.DialogInterface;
import cn.everphohto.template_base.process.clip.CutClipActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLESegmentBrushSticker;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.ss.android.ugc.aweme.brush.BrushMobHelpKt;
import com.ss.android.ugc.aweme.tools.infini.brush.ui.InfiniBrushUIComponentV2;

/* loaded from: classes19.dex */
public class ACListenerS551S0100000_25 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS551S0100000_25(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$1(ACListenerS551S0100000_25 aCListenerS551S0100000_25, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((InterfaceC1110690ets) aCListenerS551S0100000_25.l0).LIZ("install");
    }

    public static final void onClick$2(ACListenerS551S0100000_25 aCListenerS551S0100000_25, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((InterfaceC1110690ets) aCListenerS551S0100000_25.l0).LIZ("cancel");
        ((InterfaceC1110690ets) aCListenerS551S0100000_25.l0).LIZIZ();
    }

    public static final void onClick$0(ACListenerS551S0100000_25 aCListenerS551S0100000_25, DialogInterface dialogInterface, int i) {
        ((CutClipActivity) aCListenerS551S0100000_25.l0).finish();
        CutClipActivity cutClipActivity = (CutClipActivity) aCListenerS551S0100000_25.l0;
        AbstractBinderC1112620ewz abstractBinderC1112620ewz = cutClipActivity.f5114m;
        if (abstractBinderC1112620ewz != null) {
            abstractBinderC1112620ewz.report(1021, String.valueOf(cutClipActivity.n), ProfileManager.VERSION, null, null, null, null);
        }
    }

    public static final void onClick$3(ACListenerS551S0100000_25 aCListenerS551S0100000_25, DialogInterface dialogInterface, int i) {
        BrushMobHelpKt.LIZIZ(((InfiniBrushUIComponentV2) aCListenerS551S0100000_25.l0).B0());
        InfiniBrushUIComponentV2 infiniBrushUIComponentV2 = (InfiniBrushUIComponentV2) aCListenerS551S0100000_25.l0;
        NLEModel nLEModelLJJJJ = NLEModel.LJJJJ(infiniBrushUIComponentV2.F0().r5().getEditor().LIZ.LJIIIZ());
        NLETrack nLETrackLJJJJI = nLEModelLJJJJ.LJJJJI("brush_track_key", "brush_track_tag");
        if (nLETrackLJJJJI != null && C1748690vUu.LIZIZ(nLETrackLJJJJI.LJJLIIIJLLLLLLLZ())) {
            nLEModelLJJJJ.LJJLIIIJLLLLLLLZ(nLETrackLJJJJI);
            InterfaceC1396280mKV interfaceC1396280mKVA0 = infiniBrushUIComponentV2.A0();
            if (interfaceC1396280mKVA0 != null) {
                String strX0 = infiniBrushUIComponentV2.x0();
                NLESegmentBrushSticker nLESegmentBrushSticker = infiniBrushUIComponentV2.o;
                if (nLESegmentBrushSticker == null) {
                    nLESegmentBrushSticker = new NLESegmentBrushSticker();
                }
                interfaceC1396280mKVA0.LJIJI(strX0, nLESegmentBrushSticker);
            }
        }
        ((InfiniBrushUIComponentV2) aCListenerS551S0100000_25.l0).s0(true);
    }
}
