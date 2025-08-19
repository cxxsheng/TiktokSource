package Y;

import android.content.DialogInterface;
import com.minigame.merge.miniapp.game.follow.AwemeFollowServiceImpl;
import com.ss.android.ugc.aweme.bullet.SearchWebGlobalConfigService;
import com.ss.android.ugc.aweme.bullet.novel.SearchNovelHelper;

/* loaded from: classes43.dex */
public class ADListenerS726S0100000_47 implements DialogInterface.OnDismissListener {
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
        }
    }

    public static final void onDismiss$1(ADListenerS726S0100000_47 aDListenerS726S0100000_47, DialogInterface dialogInterface) {
        ((SearchWebGlobalConfigService) aDListenerS726S0100000_47.l0).c = null;
    }

    public ADListenerS726S0100000_47(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$0(ADListenerS726S0100000_47 aDListenerS726S0100000_47, DialogInterface dialogInterface) {
        Runnable runnable = ((AwemeFollowServiceImpl) aDListenerS726S0100000_47.l0).resultRunnable;
        if (runnable != null) {
            runnable.run();
        }
    }

    public static final void onDismiss$2(ADListenerS726S0100000_47 aDListenerS726S0100000_47, DialogInterface dialogInterface) {
        ((SearchNovelHelper) aDListenerS726S0100000_47.l0).LJIILIIL();
        ((SearchNovelHelper) aDListenerS726S0100000_47.l0).LJIIIIZZ = true;
    }
}
