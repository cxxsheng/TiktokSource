package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.utils.ManifestUtils;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GCa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332531GCa implements C1GD2<C504020Jiv, C321020CbR> {
    public static final PiaMethod<C504020Jiv, C321020CbR> LIZ = new PiaMethod<>("pia.internal.cache.save", PiaMethod.Scope.All, new C1G1G() { // from class: X.1GDH
        @Override // X.C1G1G
        public final Object create() {
            return new C2332531GCa();
        }

        @Override // X.C1G1G
        public final Object create(Object obj) {
            return create();
        }
    });

    @Override // X.C1GD2
    public final void LIZ(C1GCT bridge, Object obj, final C1GCX resolve, final C2332751GCw reject) {
        Object objCreateFailure;
        C504020Jiv params = (C504020Jiv) obj;
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        if (TextUtils.isEmpty(params.LIZJ())) {
            reject.accept(new PiaMethod.InvalidParamsError("Parameter 'url' invalid!"));
            return;
        }
        try {
            Uri uri = Uri.parse(params.LIZJ());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(params.url)");
            objCreateFailure = C029N.LIZ(uri);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.br.met1.CacheSaveMethod", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
            final Uri uri2 = (Uri) objCreateFailure;
            String strLJ = C029N.LJ(uri2, null);
            if (strLJ != null && strLJ.length() != 0) {
                final List<String> listLIZIZ = params.LIZIZ();
                String strLJ2 = C029N.LJ(uri2, listLIZIZ);
                if (strLJ2 != null && strLJ2.length() != 0) {
                    if (Intrinsics.areEqual(strLJ, strLJ2)) {
                        reject.accept(new PiaMethod.Error(-10001, "Can't modify the original html."));
                        return;
                    }
                    String strLIZ = params.LIZ();
                    if (strLIZ != null && strLIZ.length() != 0) {
                        final String strLIZ2 = params.LIZ();
                        final JsonObject jsonObjectLIZJ = ManifestUtils.LIZJ(strLIZ2);
                        if (jsonObjectLIZJ == null) {
                            reject.accept(new PiaMethod.Error(-10002, "Invalid manifest in content."));
                            return;
                        }
                        C2332621GCj c2332621GCjLJII = C1GCY.LJII(jsonObjectLIZJ);
                        if (c2332621GCjLJII == null || (c2332621GCjLJII.LIZJ() != null && c2332621GCjLJII.LIZJ().longValue() <= 0)) {
                            reject.accept(new PiaMethod.Error(-10003, "Invalid cache in manifest."));
                            return;
                        } else {
                            ThreadUtil.LIZJ(new Runnable() { // from class: X.1GCg
                                public CallbackRunnable _d_p;

                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.lang.Runnable
                                public final void run() {
                                    try {
                                        Keva keva = C1GCY.LIZ;
                                        if (!C1GCY.LJ.get()) {
                                            C1GCY.LIZLLL();
                                        }
                                        resolve.accept(new Object(C1GCY.LJIILJJIL(uri2, strLIZ2, jsonObjectLIZJ, listLIZIZ)) { // from class: X.0CbR

                                            @SerializedName("isUpdate")
                                            public final boolean LIZ;

                                            public final Object[] LIZ() {
                                                return new Object[]{Boolean.valueOf(this.LIZ)};
                                            }

                                            public final boolean equals(Object obj2) {
                                                if (this == obj2) {
                                                    return true;
                                                }
                                                if (obj2 instanceof C321020CbR) {
                                                    return CheckNpe.checkEqual(((C321020CbR) obj2).LIZ(), LIZ());
                                                }
                                                return false;
                                            }

                                            public final int hashCode() {
                                                return Objects.hash(LIZ());
                                            }

                                            public final String toString() {
                                                return CheckNpe.toStringFormat("CacheSaveMethod$Result:%s", LIZ());
                                            }

                                            {
                                                this.LIZ = z;
                                            }
                                        });
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.pi.co.br.met1.CacheSaveMethod$invoke$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                        InterfaceC1508420pFN<PiaMethod.Error> interfaceC1508420pFN = reject;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("[Cache] PIA Cache Save Failed, reason: (");
                                        sb.append(e.getMessage());
                                        sb.append(')');
                                        interfaceC1508420pFN.accept(new PiaMethod.Error(StringBuilderCache.release(sb)));
                                    }
                                }
                            });
                            return;
                        }
                    }
                    reject.accept(new PiaMethod.InvalidParamsError("Parameter 'content' invalid!"));
                    return;
                }
                reject.accept(new PiaMethod.InvalidParamsError("Parameter 'url' & 'extraVary' invalid!"));
                return;
            }
            reject.accept(new PiaMethod.InvalidParamsError("Parameter 'url' invalid!"));
            return;
        }
        reject.accept(new PiaMethod.InvalidParamsError("Parameter 'url' invalid!"));
    }
}
