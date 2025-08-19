package Y;

import android.view.View;
import com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog;

/* loaded from: classes38.dex */
public class ACListenerS264S0000000_42 implements View.OnClickListener {
    public final int $t;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                BaseQRCodeShareDialog.lambda$initBaseUI$4(view);
                break;
            case 1:
                BaseQRCodeShareDialog.lambda$initBaseUI$5(view);
                break;
        }
    }

    public ACListenerS264S0000000_42(int i) {
        this.$t = i;
    }
}
