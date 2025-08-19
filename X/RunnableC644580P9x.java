package X;

import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0P9x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC644580P9x implements Runnable {
    public static final RunnableC644580P9x a = new RunnableC644580P9x();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        IInteractGameService iInteractGameService = (IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("wtn_push_stream", "");
        iInteractGameService.sendGameCastStatusSEI(false, jSONObject);
    }
}
