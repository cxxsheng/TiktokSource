package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.13Dz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class RunnableC20018013Dz implements Runnable {
    public static final RunnableC20018013Dz a = new RunnableC20018013Dz();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        Object objCreateFailure;
        Map<String, ?> all = C20017913Dy.LIZ.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "indexRepo.all");
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "entity.key");
            if (!StringsKt__StringsJVMKt.endsWith$default(key, "_detail_id", false, 2, null)) {
                String path = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(path, "path");
                Keva kevaLIZJ = C20017913Dy.LIZJ(path);
                if (kevaLIZJ != null) {
                    Map<String, ?> all2 = kevaLIZJ.getAll();
                    Intrinsics.checkNotNullExpressionValue(all2, "detailRepo.all");
                    for (Map.Entry<String, ?> entry2 : all2.entrySet()) {
                        try {
                            Object value = entry2.getValue();
                            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                            objCreateFailure = new JSONObject((String) value);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.pi.snapshot.sto1.SnapshotStore", "removeExpires", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                            kevaLIZJ.erase(entry2.getKey());
                        }
                        if (Result.m1873isSuccessimpl(objCreateFailure)) {
                            JSONObject jSONObject = (JSONObject) objCreateFailure;
                            if (JSONObjectProtectorUtils.getLong(jSONObject, "expire_time") <= jCurrentTimeMillis) {
                                C20017913Dy.LIZIZ.erase(JSONObjectProtectorUtils.getString(jSONObject, "content_UUID"));
                                kevaLIZJ.erase(entry2.getKey());
                            }
                        }
                    }
                    if (kevaLIZJ.count() == 0) {
                        C20017913Dy.LIZIZ(path);
                    }
                    if (Unit.INSTANCE == null) {
                    }
                }
                C20017913Dy.LIZIZ(path);
            }
        }
    }
}
