package Y;

import android.content.DialogInterface;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;

/* loaded from: classes2.dex */
public class ACListenerS47S1000000_9 implements DialogInterface.OnClickListener {
    public final int $t;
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
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS47S1000000_9(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final void onClick$0(ACListenerS47S1000000_9 aCListenerS47S1000000_9, DialogInterface dialogInterface, int i) {
        AIGCMobUtils.LJJLIIIJJIZ(aCListenerS47S1000000_9.s0, "rethink");
    }

    public static final void onClick$1(ACListenerS47S1000000_9 aCListenerS47S1000000_9, DialogInterface dialogInterface, int i) {
        AIGCMobUtils.LJJLIIIJJIZ(aCListenerS47S1000000_9.s0, "rethink");
    }

    public static final void onClick$2(ACListenerS47S1000000_9 aCListenerS47S1000000_9, DialogInterface dialogInterface, int i) {
        AIGCMobUtils.LJJLIIIJLLLLLLLZ(aCListenerS47S1000000_9.s0, "rethink");
    }
}
