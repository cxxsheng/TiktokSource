package Y;

import android.content.DialogInterface;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;

/* loaded from: classes2.dex */
public class ACListenerS202S0000000_9 implements DialogInterface.OnClickListener {
    public final int $t;

    public static final void onClick$0(ACListenerS202S0000000_9 aCListenerS202S0000000_9, DialogInterface dialogInterface, int i) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                AIGCMobUtils.LJJLIIIJJIZ("ai_record", "rethink");
                break;
        }
    }

    public ACListenerS202S0000000_9(int i) {
        this.$t = i;
    }
}
