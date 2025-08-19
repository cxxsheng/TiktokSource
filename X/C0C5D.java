package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcastgame.api.interactgame.IAudienceGameDataService;
import com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;

/* renamed from: X.0C5D, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C5D {
    public static final /* synthetic */ int LIZ = 0;

    public static FragmentActivity LIZ(Context context) {
        FragmentActivity fragmentActivity;
        IGameDataService iGameDataService = (IGameDataService) ServiceManager.getService(IAudienceGameDataService.class);
        if (iGameDataService != null && iGameDataService.isGameFullPanelShowing()) {
            Activity topActivity = ((IMiddlewareHostApp) ServiceManager.LJIIJ(IMiddlewareHostApp.class)).getTopActivity();
            if (!(topActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) topActivity) == null) {
                return C1295704vQ.LIZIZ(context);
            }
            return fragmentActivity;
        }
        return C1295704vQ.LIZIZ(context);
    }
}
