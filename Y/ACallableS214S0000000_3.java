package Y;

import android.graphics.Bitmap;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.player.PlayerCompositeWidget;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.view.IRenderView;
import java.util.concurrent.Callable;

/* loaded from: classes34.dex */
public class ACallableS214S0000000_3 implements Callable {
    public final int $t;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public ACallableS214S0000000_3(int i) {
        this.$t = i;
    }

    public static final Object call$0(ACallableS214S0000000_3 aCallableS214S0000000_3) {
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null) {
            Bitmap bitmap = currentClient.getBitmap();
            if (bitmap == null) {
                if (currentClient.getRenderView() != null) {
                    return currentClient.getRenderView().getBitmap();
                }
                return null;
            }
            return bitmap;
        }
        return null;
    }

    public static final Object call$1(ACallableS214S0000000_3 aCallableS214S0000000_3) {
        IRenderView renderView;
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient == null) {
            return null;
        }
        Bitmap bitmap = currentClient.getBitmap();
        if (bitmap == null) {
            if (currentClient == null || (renderView = currentClient.getRenderView()) == null) {
                return null;
            }
            return renderView.getBitmap();
        }
        return bitmap;
    }

    public ACallableS214S0000000_3(PlayerCompositeWidget playerCompositeWidget, int i) {
        this.$t = i;
    }
}
