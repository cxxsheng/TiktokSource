package Y;

import X.C744000T0h;
import X.C744050T0m;
import X.InterfaceC2260691DTs;
import X.InterfaceC743950T0c;
import android.content.DialogInterface;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicMobHelper;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponent;
import com.ss.ugc.android.editor.core.listener.ActionType;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class ACListenerS72S1100000_17 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS72S1100000_17(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }

    public static final void onClick$1(ACListenerS72S1100000_17 aCListenerS72S1100000_17, DialogInterface dialogInterface, int i) {
        ((C744050T0m) aCListenerS72S1100000_17.l1).LJIIJ.LJIIIIZZ();
        C744050T0m c744050T0m = (C744050T0m) aCListenerS72S1100000_17.l1;
        C744000T0h c744000T0h = c744050T0m.LJIJ;
        c744000T0h.a.setValue(Unit.INSTANCE);
        c744000T0h.b.setValue(Integer.valueOf(c744050T0m.LJIJJ.Yk1()));
        c744000T0h.d.setValue(null);
        c744000T0h.e.setValue(null);
        InterfaceC743950T0c interfaceC743950T0c = ((C744050T0m) aCListenerS72S1100000_17.l1).LJIIJJI;
        if (interfaceC743950T0c != null) {
            interfaceC743950T0c.LJIIJJI(aCListenerS72S1100000_17.s0);
        }
    }

    public static final void onClick$0(ACListenerS72S1100000_17 aCListenerS72S1100000_17, DialogInterface dialogInterface, int i) {
        UndoRedoApi undoRedoApiX0 = ((InfiniMusicPanelComponent) aCListenerS72S1100000_17.l1).X0();
        if (undoRedoApiX0 != null) {
            undoRedoApiX0.Ez(null, null, ActionType.CHANGE_VOLUME);
        }
        String str = aCListenerS72S1100000_17.s0;
        InterfaceC2260691DTs.A2.getClass();
        if (Intrinsics.areEqual(str, "music")) {
            INLEMusicEditorRuntime iNLEMusicEditorRuntimeLJIIJJI = ((InfiniMusicPanelComponent) aCListenerS72S1100000_17.l1).W0().r5().getEditor().LJIIJJI();
            NLEModel nLEModelLJIIIZ = ((InfiniMusicPanelComponent) aCListenerS72S1100000_17.l1).W0().r5().getEditor().LIZ.LJIIIZ();
            Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
            iNLEMusicEditorRuntimeLJIIJJI.LJFF(nLEModelLJIIIZ);
        } else {
            INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ = ((InfiniMusicPanelComponent) aCListenerS72S1100000_17.l1).W0().r5().getEditor().LJIIJ();
            NLEModel nLEModelLJIIIZ2 = ((InfiniMusicPanelComponent) aCListenerS72S1100000_17.l1).W0().r5().getEditor().LIZ.LJIIIZ();
            Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ2, "getModel(...)");
            iNLEMainTrackEditorRuntimeLJIIJ.LJFF(nLEModelLJIIIZ2);
        }
        InfiniMusicMobHelper.LIZLLL(((InfiniMusicPanelComponent) aCListenerS72S1100000_17.l1).B);
    }
}
