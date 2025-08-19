package Y;

import android.content.DialogInterface;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.AudioTalkSettingFragment;

/* loaded from: classes52.dex */
public class ACListenerS12S0102000_6 implements DialogInterface.OnClickListener {
    public final int $t;
    public int i1;
    public int i2;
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

    public static final void onClick$0(ACListenerS12S0102000_6 aCListenerS12S0102000_6, DialogInterface dialogInterface, int i) {
        ((AudioTalkSettingFragment) aCListenerS12S0102000_6.l0).SV(aCListenerS12S0102000_6.i1, aCListenerS12S0102000_6.i2, 0);
        dialogInterface.dismiss();
    }

    public static final void onClick$1(ACListenerS12S0102000_6 aCListenerS12S0102000_6, DialogInterface dialogInterface, int i) {
        ((AudioTalkSettingFragment) aCListenerS12S0102000_6.l0).SV(aCListenerS12S0102000_6.i1, aCListenerS12S0102000_6.i2, 0);
        dialogInterface.dismiss();
    }

    public ACListenerS12S0102000_6(AudioTalkSettingFragment audioTalkSettingFragment, int i, int i2, int i3) {
        this.$t = i3;
        this.l0 = audioTalkSettingFragment;
        this.i1 = i;
        this.i2 = i2;
    }
}
