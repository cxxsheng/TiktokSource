package Y;

import X.C1D92;
import android.view.View;
import com.ss.android.ugc.aweme.im.sdk.chat.gameinvite.LoadingStatusCanCloseDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.gameinvite.OpenPlatformSchemaUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameShareInviteContent;
import com.ss.android.ugc.aweme.widget.RoundCornerFrameLayout;
import io.reactivex.functions.Action;
import java.util.List;

/* loaded from: classes44.dex */
public class AActionS422S0200000_48 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public static final void run$0(AActionS422S0200000_48 aActionS422S0200000_48) {
        List<String> list = OpenPlatformSchemaUtils.LIZ;
        OpenPlatformSchemaUtils.LIZJ((IMGameShareInviteContent) aActionS422S0200000_48.l0, "cancel");
        ((LoadingStatusCanCloseDialog) aActionS422S0200000_48.l1).dismiss();
    }

    public static final void run$1(AActionS422S0200000_48 aActionS422S0200000_48) {
        View view = (View) aActionS422S0200000_48.l0;
        if (view != null) {
            view.setVisibility(0);
        }
        ((C1D92) aActionS422S0200000_48.l1).LIZIZ((View) aActionS422S0200000_48.l0);
    }

    public AActionS422S0200000_48(IMGameShareInviteContent iMGameShareInviteContent, LoadingStatusCanCloseDialog loadingStatusCanCloseDialog, int i) {
        this.$t = i;
        this.l0 = iMGameShareInviteContent;
        this.l1 = loadingStatusCanCloseDialog;
    }

    public AActionS422S0200000_48(RoundCornerFrameLayout roundCornerFrameLayout, C1D92 c1d92, String str, int i) {
        this.$t = i;
        this.l0 = roundCornerFrameLayout;
        this.l1 = c1d92;
    }
}
