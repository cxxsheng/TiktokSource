package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.utils.GsonUtils;
import com.bytedance.pia.snapshot.storage.ISnapshotStore$SnapshotConflictException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1GBp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332421GBp implements C1GD2<C968340bCH, C408890Fts> {
    public static final PiaMethod<C968340bCH, C408890Fts> LIZ = new PiaMethod<>("pia.saveSnapshot", PiaMethod.Scope.Render, new C1G1G() { // from class: X.0Fwd
        @Override // X.C1G1G
        public final Object create() {
            return new C2332421GBp();
        }

        @Override // X.C1G1G
        public final Object create(Object obj) {
            return create();
        }
    });

    @Override // X.C1GD2
    public final void LIZ(C1GCT bridge, Object obj, C1GCX resolve, C2332751GCw reject) {
        long jLongValue;
        String string;
        int iIntValue;
        boolean zBooleanValue;
        String string2;
        C968340bCH params = (C968340bCH) obj;
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SnapShot] pia.saveSnapshot called (Expires: ");
        sb.append(params.LIZJ());
        sb.append(", Query: ");
        sb.append(params.LJ());
        sb.append(", SDK: ");
        sb.append(params.LJFF());
        sb.append(", Version: ");
        sb.append(params.LJII());
        sb.append(", URL: ");
        sb.append(params.LJI());
        sb.append("), Enforce: ");
        sb.append(params.LIZIZ());
        C1GBK.LIZ(6, StringBuilderCache.release(sb), null);
        String strLIZ = params.LIZ();
        String strLIZLLL = params.LIZLLL();
        Number numberLIZJ = params.LIZJ();
        if (numberLIZJ != null) {
            jLongValue = numberLIZJ.longValue();
        } else {
            jLongValue = 604800000;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() + jLongValue;
        JsonObject jsonObjectLJ = params.LJ();
        String str = "";
        if (jsonObjectLJ == null || (string = jsonObjectLJ.toString()) == null) {
            string = "";
        }
        Integer numLJFF = params.LJFF();
        if (numLJFF != null) {
            iIntValue = numLJFF.intValue();
        } else {
            iIntValue = 1;
        }
        Number numberLJII = params.LJII();
        if (numberLJII != null && (string2 = numberLJII.toString()) != null) {
            str = string2;
        }
        String strLJI = params.LJI();
        Boolean boolLIZIZ = params.LIZIZ();
        if (boolLIZIZ != null) {
            zBooleanValue = boolLIZIZ.booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (!TextUtils.isEmpty(strLIZ) && !TextUtils.isEmpty(strLJI)) {
            try {
                JSONObject jSONObject = (JSONObject) GsonUtils.LIZ(string, JSONObject.class);
                if (jSONObject == null) {
                    reject.accept(new PiaMethod.InvalidParamsError());
                    return;
                }
                C1GBZ c1gbz = C1GBZ.LIZ;
                Intrinsics.checkNotNull(strLIZ);
                Intrinsics.checkNotNull(strLJI);
                c1gbz.getClass();
                final Boolean boolValueOf = Boolean.valueOf(C1GBZ.LIZ(strLIZ, strLIZLLL, jCurrentTimeMillis, jSONObject, iIntValue, str, strLJI, zBooleanValue));
                resolve.accept(new Object(boolValueOf) { // from class: X.0Fts

                    @SerializedName("update")
                    public final Boolean LIZ;

                    public final boolean equals(Object obj2) {
                        if (this == obj2) {
                            return true;
                        }
                        return (obj2 instanceof C408890Fts) && Intrinsics.areEqual(this.LIZ, ((C408890Fts) obj2).LIZ);
                    }

                    public final int hashCode() {
                        Boolean bool = this.LIZ;
                        if (bool == null) {
                            return 0;
                        }
                        return bool.hashCode();
                    }

                    public final String toString() {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Result(update=");
                        sb2.append(this.LIZ);
                        sb2.append(')');
                        return StringBuilderCache.release(sb2);
                    }

                    {
                        this.LIZ = boolValueOf;
                    }
                });
                return;
            } catch (ISnapshotStore$SnapshotConflictException e) {
                CatcherTrace.reportThrowable(e, "c.b.pi.snapshot.br.PiaSaveSnapshotMethod", "inv1", "com/bytedance/pia/snapshot/storage/ISnapshotStore$SnapshotConflictException", ProfileManager.VERSION);
                C2332381GBl c2332381GBl = bridge.LIZIZ;
                Intrinsics.checkNotNull(c2332381GBl, "null cannot be cast to non-null type com.bytedance.pia.core.PiaContext");
                c2332381GBl.LJIIIZ.LIZ("snapshot", 1015);
                reject.accept(new PiaMethod.Error(e.toString()));
                return;
            }
        }
        reject.accept(new PiaMethod.InvalidParamsError());
    }
}
