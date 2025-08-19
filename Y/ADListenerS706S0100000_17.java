package Y;

import X.C1DRD;
import X.C2260271DSc;
import X.InterfaceC719760S5b;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.shortvideo.uikit.impl.UIKitEventMonitorHelper;
import com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniQuickSaveComponent;
import com.ss.android.ugc.aweme.view.DuxActionSheetPrompt;
import com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene;

/* loaded from: classes10.dex */
public class ADListenerS706S0100000_17 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
            case 2:
                onDismiss$2(this, dialogInterface);
                break;
            case 3:
                onDismiss$3(this, dialogInterface);
                break;
            case 4:
                onDismiss$4(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$3(ADListenerS706S0100000_17 aDListenerS706S0100000_17, DialogInterface dialogInterface) {
        ((DuxActionSheetPrompt) aDListenerS706S0100000_17.l0).LJI = false;
    }

    public ADListenerS706S0100000_17(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$1(ADListenerS706S0100000_17 aDListenerS706S0100000_17, DialogInterface dialogInterface) {
        InfiniQuickSaveComponent infiniQuickSaveComponent = (InfiniQuickSaveComponent) aDListenerS706S0100000_17.l0;
        if (infiniQuickSaveComponent.k) {
            infiniQuickSaveComponent.ik().rV("save_local_panel", false);
        }
    }

    public static final void onDismiss$2(ADListenerS706S0100000_17 aDListenerS706S0100000_17, DialogInterface dialogInterface) {
        InfiniQuickSaveComponent infiniQuickSaveComponent = (InfiniQuickSaveComponent) aDListenerS706S0100000_17.l0;
        if (infiniQuickSaveComponent.k) {
            infiniQuickSaveComponent.ik().rV("save_local_panel", false);
        }
    }

    public static final void onDismiss$4(ADListenerS706S0100000_17 aDListenerS706S0100000_17, DialogInterface dialogInterface) {
        InterfaceC719760S5b interfaceC719760S5bLLLII;
        ImageEditingRootScene imageEditingRootScene = (ImageEditingRootScene) aDListenerS706S0100000_17.l0;
        if (imageEditingRootScene.G && (interfaceC719760S5bLLLII = imageEditingRootScene.LLLII()) != null) {
            interfaceC719760S5bLLLII.resume();
        }
    }

    public static final void onDismiss$0(ADListenerS706S0100000_17 aDListenerS706S0100000_17, DialogInterface dialogInterface) {
        C2260271DSc c2260271DSc = ((C1DRD) aDListenerS706S0100000_17.l0).LIZ;
        UIKitEventMonitorHelper.LIZ(2, c2260271DSc.LJIL, c2260271DSc.LIZIZ, String.valueOf(c2260271DSc.LIZ));
        DialogInterface.OnDismissListener onDismissListener = ((C1DRD) aDListenerS706S0100000_17.l0).LIZ.LJIJJ;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }
}
