package X;

import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0WZ1, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WZ1 implements Runnable {
    public static final C0WZ1 a = new C0WZ1();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        AhaUtil.Companion.getClass();
        String json = GsonProtectorUtils.toJson(Json.INSTANCE.getGson(), C0WZ0.LIZIZ);
        Keva keva = C829100WXp.LIZ;
        C829100WXp.LIZ.storeString("closed_aids", json);
    }
}
