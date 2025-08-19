package X;

import android.net.Uri;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.utils.GsonUtils;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1GC7, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GC7 implements C1GD2<C968240bC7, C504080Jj1> {
    public static final PiaMethod<C968240bC7, C504080Jj1> LIZ = new PiaMethod<>("pia.removeSnapshot", PiaMethod.Scope.Render, new C1G1G() { // from class: X.1GDD
        @Override // X.C1G1G
        public final Object create() {
            return new C1GC7();
        }

        @Override // X.C1G1G
        public final Object create(Object obj) {
            return create();
        }
    });

    @Override // X.C1GD2
    public final void LIZ(C1GCT bridge, Object obj, final C1GCX resolve, final C2332751GCw reject) {
        final C968240bC7 params = (C968240bC7) obj;
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        ThreadUtil.LIZJ(new Runnable() { // from class: X.1GBe
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                String string;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[SnapShot] pia.removeSnapshot called (Query: ");
                sb.append(params.LIZ());
                sb.append(", URL: ");
                sb.append(params.LIZJ());
                sb.append(", SDK: ");
                sb.append(params.LIZIZ());
                sb.append(')');
                C1GBK.LIZ(6, StringBuilderCache.release(sb), null);
                Number numberLIZIZ = params.LIZIZ();
                if (numberLIZIZ != null) {
                    numberLIZIZ.intValue();
                }
                String strLIZJ = params.LIZJ();
                JsonObject jsonObjectLIZ = params.LIZ();
                if (jsonObjectLIZ == null || (string = jsonObjectLIZ.toString()) == null) {
                    string = "";
                }
                if (strLIZJ == null) {
                    reject.accept(new PiaMethod.InvalidParamsError());
                    return;
                }
                JSONObject jSONObject = (JSONObject) GsonUtils.LIZ(string, JSONObject.class);
                if (jSONObject == null) {
                    reject.accept(new PiaMethod.InvalidParamsError(""));
                    return;
                }
                C1GBZ.LIZ.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[SnapShot] Remove a snapshot (URL: ");
                sb2.append(strLIZJ);
                sb2.append(", Query: ");
                sb2.append(jSONObject);
                sb2.append(')');
                C1GBK.LJI(6, StringBuilderCache.release(sb2), null);
                ThreadUtil.LIZ().post(RunnableC20018013Dz.a);
                Keva keva = C20017913Dy.LIZ;
                resolve.accept(new Object(C20017913Dy.LJFF(C029N.LIZIZ(Uri.parse(strLIZJ)), C20017913Dy.LIZLLL(jSONObject), jSONObject)) { // from class: X.0Jj1

                    @SerializedName("delete")
                    public final boolean LIZ;

                    public final Object[] LIZ() {
                        return new Object[]{Boolean.valueOf(this.LIZ)};
                    }

                    public final boolean equals(Object obj2) {
                        if (this == obj2) {
                            return true;
                        }
                        if (obj2 instanceof C504080Jj1) {
                            return CheckNpe.checkEqual(((C504080Jj1) obj2).LIZ(), LIZ());
                        }
                        return false;
                    }

                    public final int hashCode() {
                        return Objects.hash(LIZ());
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("PiaRemoveSnapshot$Result:%s", LIZ());
                    }

                    {
                        this.LIZ = z;
                    }
                });
            }
        });
    }
}
