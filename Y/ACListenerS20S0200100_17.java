package Y;

import X.C1FIL;
import X.InterfaceC717640Ryh;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.InfiniSubtitleScene;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class ACListenerS20S0200100_17 implements DialogInterface.OnClickListener {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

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

    public static final void onClick$0(ACListenerS20S0200100_17 aCListenerS20S0200100_17, DialogInterface dialogInterface, int i) {
        ((EditSubtitleScene) aCListenerS20S0200100_17.l0).LLJJL((C1FIL) aCListenerS20S0200100_17.l1, (int) aCListenerS20S0200100_17.j2);
    }

    public static final void onClick$1(ACListenerS20S0200100_17 aCListenerS20S0200100_17, DialogInterface dialogInterface, int i) {
        InterfaceC717640Ryh interfaceC717640Ryh = ((InfiniSubtitleScene) aCListenerS20S0200100_17.l0).a;
        if (interfaceC717640Ryh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
            interfaceC717640Ryh = null;
        }
        interfaceC717640Ryh.LJIIL(true);
        ((InfiniSubtitleScene) aCListenerS20S0200100_17.l0).LLJLIL((C1FIL) aCListenerS20S0200100_17.l1, (int) aCListenerS20S0200100_17.j2);
    }

    public ACListenerS20S0200100_17(Object obj, Object obj2, long j, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.j2 = j;
    }
}
