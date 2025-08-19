package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17kZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21160017kZ implements C07VH, C17MY {
    public final InterfaceC647230PKc a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C21160017kZ(InterfaceC647230PKc tokenManager) {
        Intrinsics.checkNotNullParameter(tokenManager, "tokenManager");
        this.a = tokenManager;
    }

    @Override // X.C17MY
    public final void reportEvent(String eventName, Map<String, String> eventProperties, List<? extends Object> eventContext) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventProperties, "eventProperties");
        Intrinsics.checkNotNullParameter(eventContext, "eventContext");
        Gson gson = GsonHelper.get();
        ArrayList arrayList = new ArrayList();
        for (Object obj : eventContext) {
            try {
                InterfaceC647250PKe interfaceC647250PKe = (InterfaceC647250PKe) gson.fromJson(gson.toJsonTree(obj), InterfaceC647250PKe.class);
                InterfaceC647230PKc interfaceC647230PKc = this.a;
                Intrinsics.checkNotNull(interfaceC647250PKe);
                Object objLIZ = C647240PKd.LIZ(interfaceC647230PKc, interfaceC647250PKe);
                if (objLIZ != null) {
                    arrayList.add(objLIZ);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.rec5.et.aio.aio2", "re", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("failed to evaluate object '");
                sb.append(obj);
                sb.append("': ");
                sb.append(th.getMessage());
                C21223317um.LIZJ(4, "AioRechargeEventTrackerService", StringBuilderCache.release(sb), null);
            }
        }
        C21152917jQ.LIZ.LIZJ(eventName, arrayList, eventProperties);
    }
}
