package Y;

import android.content.DialogInterface;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene.AIProfilePortraitArchivesScene;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene;

/* loaded from: classes2.dex */
public class ACListenerS59S1200000_9 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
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

    public static final void onClick$0(ACListenerS59S1200000_9 aCListenerS59S1200000_9, DialogInterface dialogInterface, int i) {
        ((AIProfilePortraitArchivesScene) aCListenerS59S1200000_9.l1).getUiActions().LJII.invoke((AiPortraitModelStruct) aCListenerS59S1200000_9.l2);
        AIGCMobUtils.LJJJ(aCListenerS59S1200000_9.s0, "reset");
        AIGCMobUtils.LJJLIIIJLLLLLLLZ(aCListenerS59S1200000_9.s0, "confirm");
    }

    public static final void onClick$1(ACListenerS59S1200000_9 aCListenerS59S1200000_9, DialogInterface dialogInterface, int i) {
        ((LoraMultiPortraitManagerUIScene) aCListenerS59S1200000_9.l1).getUiActions().LIZLLL.invoke((AiPortraitModelStruct) aCListenerS59S1200000_9.l2);
        AIGCMobUtils.LJJJ(aCListenerS59S1200000_9.s0, "reset");
        AIGCMobUtils.LJJLIIIJLLLLLLLZ(aCListenerS59S1200000_9.s0, "confirm");
    }

    public ACListenerS59S1200000_9(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
