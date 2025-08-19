package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GCb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332541GCb implements C1GD2<C504010Jiu, C504050Jiy> {
    public static final PiaMethod<C504010Jiu, C504050Jiy> LIZ = new PiaMethod<>("pia.internal.cache.remove", PiaMethod.Scope.All, new C1G1G() { // from class: X.1GDG
        @Override // X.C1G1G
        public final Object create() {
            return new C2332541GCb();
        }

        @Override // X.C1G1G
        public final Object create(Object obj) {
            return create();
        }
    });

    @Override // X.C1GD2
    public final void LIZ(C1GCT bridge, Object obj, final C1GCX resolve, final C2332751GCw reject) {
        Object objCreateFailure;
        C504010Jiu params = (C504010Jiu) obj;
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        if (TextUtils.isEmpty(params.LIZIZ())) {
            reject.accept(new PiaMethod.InvalidParamsError("Parameter 'url' required!"));
            return;
        }
        try {
            Uri uri = Uri.parse(params.LIZIZ());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(params.url)");
            objCreateFailure = C029N.LIZ(uri);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.br.met1.CacheRemoveMethod", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
            Uri uri2 = (Uri) objCreateFailure;
            final String strLJ = C029N.LJ(uri2, null);
            if (strLJ != null && strLJ.length() != 0) {
                final String strLJ2 = C029N.LJ(uri2, params.LIZ());
                if (strLJ2 != null && strLJ2.length() != 0) {
                    if (Intrinsics.areEqual(strLJ, strLJ2)) {
                        reject.accept(new PiaMethod.Error(-10001, "Can't modify the original html."));
                        return;
                    } else {
                        ThreadUtil.LIZJ(new Runnable() { // from class: X.1GCi
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    Keva keva = C1GCY.LIZ;
                                    boolean zLIZ = false;
                                    if (!C1GCY.LJ.get()) {
                                        resolve.accept(new Object(zLIZ) { // from class: X.0Jiy

                                            @SerializedName("delete")
                                            public final boolean LIZ;

                                            public final Object[] LIZ() {
                                                return new Object[]{Boolean.valueOf(this.LIZ)};
                                            }

                                            public final boolean equals(Object obj2) {
                                                if (this == obj2) {
                                                    return true;
                                                }
                                                if (obj2 instanceof C504050Jiy) {
                                                    return CheckNpe.checkEqual(((C504050Jiy) obj2).LIZ(), LIZ());
                                                }
                                                return false;
                                            }

                                            public final int hashCode() {
                                                return Objects.hash(LIZ());
                                            }

                                            public final String toString() {
                                                return CheckNpe.toStringFormat("CacheRemoveMethod$Result:%s", LIZ());
                                            }

                                            {
                                                this.LIZ = zLIZ;
                                            }
                                        });
                                        return;
                                    }
                                    Keva kevaLIZJ = C1GCY.LIZJ(strLJ);
                                    if (kevaLIZJ != null) {
                                        zLIZ = C1GCY.LIZ(kevaLIZJ, strLJ2);
                                    }
                                    resolve.accept(new Object(zLIZ) { // from class: X.0Jiy

                                        @SerializedName("delete")
                                        public final boolean LIZ;

                                        public final Object[] LIZ() {
                                            return new Object[]{Boolean.valueOf(this.LIZ)};
                                        }

                                        public final boolean equals(Object obj2) {
                                            if (this == obj2) {
                                                return true;
                                            }
                                            if (obj2 instanceof C504050Jiy) {
                                                return CheckNpe.checkEqual(((C504050Jiy) obj2).LIZ(), LIZ());
                                            }
                                            return false;
                                        }

                                        public final int hashCode() {
                                            return Objects.hash(LIZ());
                                        }

                                        public final String toString() {
                                            return CheckNpe.toStringFormat("CacheRemoveMethod$Result:%s", LIZ());
                                        }

                                        {
                                            this.LIZ = zLIZ;
                                        }
                                    });
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.pi.co.br.met1.CacheRemoveMethod$invoke$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    InterfaceC1508420pFN<PiaMethod.Error> interfaceC1508420pFN = reject;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("[Cache] PIA Cache Remove Failed, reason: (");
                                    sb.append(e.getMessage());
                                    sb.append(')');
                                    interfaceC1508420pFN.accept(new PiaMethod.Error(StringBuilderCache.release(sb)));
                                }
                            }
                        });
                        return;
                    }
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
