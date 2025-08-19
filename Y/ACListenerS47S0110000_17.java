package Y;

import X.InterfaceC719890S5o;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.privewedit.PreviewImageItemScene;
import com.ss.android.ugc.aweme.privewedit.adapter.ImagesEditPagerSceneAdapter;
import com.ss.android.ugc.aweme.test.TestRootScene;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.config.ImageAdjustConfig;

/* loaded from: classes10.dex */
public class ACListenerS47S0110000_17 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public ACListenerS47S0110000_17(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }

    public static final void onClick$1(ACListenerS47S0110000_17 aCListenerS47S0110000_17, DialogInterface dialogInterface, int i) {
        InterfaceC719890S5o interfaceC719890S5o = (InterfaceC719890S5o) ((ImageAdjustConfig) aCListenerS47S0110000_17.l0).s.getValue();
        if (interfaceC719890S5o != null) {
            interfaceC719890S5o.cz0();
        }
        ((ImageAdjustConfig) aCListenerS47S0110000_17.l0).LJJJJIZL(true, aCListenerS47S0110000_17.z1);
        dialogInterface.dismiss();
    }

    public static final void onClick$0(ACListenerS47S0110000_17 aCListenerS47S0110000_17, DialogInterface dialogInterface, int i) {
        PreviewImageItemScene currentScene = ((ImagesEditPagerSceneAdapter) ((TestRootScene) aCListenerS47S0110000_17.l0).C.getValue()).getCurrentScene();
        if (currentScene != null) {
            currentScene.LLJJJIL();
        }
        ((TestRootScene) aCListenerS47S0110000_17.l0).LLJJL(true, aCListenerS47S0110000_17.z1);
        dialogInterface.dismiss();
    }
}
