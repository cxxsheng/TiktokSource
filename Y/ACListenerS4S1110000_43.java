package Y;

import android.view.View;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.MultiLinkSelfAnchorMicDialog;

/* loaded from: classes39.dex */
public class ACListenerS4S1110000_43 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

    public static final void onClick$0(ACListenerS4S1110000_43 aCListenerS4S1110000_43, View view) {
        MultiLinkSelfAnchorMicDialog.onAttachedToWindow$lambda$0(aCListenerS4S1110000_43.z2, aCListenerS4S1110000_43.s0, (MultiLinkSelfAnchorMicDialog) aCListenerS4S1110000_43.l1, view);
    }

    public static final void onClick$1(ACListenerS4S1110000_43 aCListenerS4S1110000_43, View view) {
        MultiLinkSelfAnchorMicDialog.onAttachedToWindow$lambda$1((MultiLinkSelfAnchorMicDialog) aCListenerS4S1110000_43.l1, aCListenerS4S1110000_43.z2, aCListenerS4S1110000_43.s0, view);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public ACListenerS4S1110000_43(MultiLinkSelfAnchorMicDialog multiLinkSelfAnchorMicDialog, String str, boolean z, int i) {
        this.$t = i;
        if (i != 0) {
            this.l1 = multiLinkSelfAnchorMicDialog;
            this.z2 = z;
            this.s0 = str;
        } else {
            this.z2 = z;
            this.s0 = str;
            this.l1 = multiLinkSelfAnchorMicDialog;
        }
    }
}
