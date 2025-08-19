package Y;

import X.C0S4G;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.poi.content.viewmodel.ImageAdjustConfig;
import com.ss.android.ugc.aweme.privewedit.PreviewImageItemScene;
import com.ss.android.ugc.aweme.privewedit.adapter.ImagesEditPagerSceneAdapter;

/* loaded from: classes10.dex */
public class ACListenerS64S0101000_17 implements DialogInterface.OnClickListener {
    public final int $t;
    public int i1;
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
        }
    }

    public ACListenerS64S0101000_17(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }

    public static final void onClick$1(ACListenerS64S0101000_17 aCListenerS64S0101000_17, DialogInterface dialogInterface, int i) {
        C0S4G c0s4g = (C0S4G) aCListenerS64S0101000_17.l0;
        int i2 = aCListenerS64S0101000_17.i1;
        c0s4g.r = i2;
        c0s4g.uV(i2);
        dialogInterface.dismiss();
        c0s4g.vV();
    }

    public static final void onClick$0(ACListenerS64S0101000_17 aCListenerS64S0101000_17, DialogInterface dialogInterface, int i) {
        PreviewImageItemScene currentScene;
        ImageAdjustConfig imageAdjustConfig = (ImageAdjustConfig) aCListenerS64S0101000_17.l0;
        ImagesEditPagerSceneAdapter imagesEditPagerSceneAdapter = (ImagesEditPagerSceneAdapter) imageAdjustConfig.e.getValue(imageAdjustConfig, ImageAdjustConfig.i[1]);
        if (imagesEditPagerSceneAdapter != null && (currentScene = imagesEditPagerSceneAdapter.getCurrentScene()) != null) {
            currentScene.LLJJJIL();
        }
        ((ImageAdjustConfig) aCListenerS64S0101000_17.l0).LIZJ(aCListenerS64S0101000_17.i1);
        dialogInterface.dismiss();
    }
}
