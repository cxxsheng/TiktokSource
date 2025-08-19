package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GCd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332561GCd implements C1GD2<C504000Jit, C967920bBb> {
    public static final PiaMethod<C504000Jit, C967920bBb> LIZ = new PiaMethod<>("pia.internal.cache.getHeaders", PiaMethod.Scope.All, new C1G1G() { // from class: X.1GDF
        @Override // X.C1G1G
        public final Object create() {
            return new C2332561GCd();
        }

        @Override // X.C1G1G
        public final Object create(Object obj) {
            return create();
        }
    });

    @Override // X.C1GD2
    public final void LIZ(C1GCT bridge, Object obj, final C1GCX resolve, final C2332751GCw reject) {
        Object objCreateFailure;
        C504000Jit params = (C504000Jit) obj;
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
            CatcherTrace.reportThrowable(th, "c.b.pi.co.br.met1.CacheGetHeadersMethod", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
            Uri uri2 = (Uri) objCreateFailure;
            String strLJ = C029N.LJ(uri2, null);
            if (strLJ != null && strLJ.length() != 0) {
                final String strLJ2 = C029N.LJ(uri2, params.LIZ());
                if (strLJ2 != null && strLJ2.length() != 0) {
                    ThreadUtil.LIZJ(new Runnable() { // from class: X.1GCh
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                if (!C1GCY.LJ.get()) {
                                    resolve.accept(new Object(new JsonObject()) { // from class: X.0bBb

                                        @SerializedName("headers")
                                        public final JsonObject LIZ;

                                        public final boolean equals(Object obj2) {
                                            if (this == obj2) {
                                                return true;
                                            }
                                            return (obj2 instanceof C967920bBb) && Intrinsics.areEqual(this.LIZ, ((C967920bBb) obj2).LIZ);
                                        }

                                        public final int hashCode() {
                                            JsonObject jsonObject = this.LIZ;
                                            if (jsonObject == null) {
                                                return 0;
                                            }
                                            return jsonObject.hashCode();
                                        }

                                        public final String toString() {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("Result(headers=");
                                            sb.append(this.LIZ);
                                            sb.append(')');
                                            return StringBuilderCache.release(sb);
                                        }

                                        {
                                            this.LIZ = jsonObject;
                                        }
                                    });
                                    return;
                                }
                                JsonObject jsonObject = null;
                                C2332621GCj c2332621GCjLJIIJ = C1GCY.LJIIJ(null, strLJ2);
                                if (c2332621GCjLJIIJ != null) {
                                    jsonObject = c2332621GCjLJIIJ.LJII();
                                }
                                InterfaceC1508420pFN<C967920bBb> interfaceC1508420pFN = resolve;
                                if (jsonObject == null) {
                                    jsonObject = new JsonObject();
                                }
                                interfaceC1508420pFN.accept(new Object(jsonObject) { // from class: X.0bBb

                                    @SerializedName("headers")
                                    public final JsonObject LIZ;

                                    public final boolean equals(Object obj2) {
                                        if (this == obj2) {
                                            return true;
                                        }
                                        return (obj2 instanceof C967920bBb) && Intrinsics.areEqual(this.LIZ, ((C967920bBb) obj2).LIZ);
                                    }

                                    public final int hashCode() {
                                        JsonObject jsonObject2 = this.LIZ;
                                        if (jsonObject2 == null) {
                                            return 0;
                                        }
                                        return jsonObject2.hashCode();
                                    }

                                    public final String toString() {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("Result(headers=");
                                        sb.append(this.LIZ);
                                        sb.append(')');
                                        return StringBuilderCache.release(sb);
                                    }

                                    {
                                        this.LIZ = jsonObject;
                                    }
                                });
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.pi.co.br.met1.CacheGetHeadersMethod$invoke$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                InterfaceC1508420pFN<PiaMethod.Error> interfaceC1508420pFN2 = reject;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("[Cache] PIA Cache Get Headers Failed, reason: (");
                                sb.append(e.getMessage());
                                sb.append(')');
                                interfaceC1508420pFN2.accept(new PiaMethod.Error(StringBuilderCache.release(sb)));
                            }
                        }
                    });
                    return;
                } else {
                    reject.accept(new PiaMethod.InvalidParamsError("Parameter 'url' & 'extraVary' invalid!"));
                    return;
                }
            }
            reject.accept(new PiaMethod.InvalidParamsError("Parameter 'url' invalid!"));
            return;
        }
        reject.accept(new PiaMethod.InvalidParamsError("Parameter 'url' invalid!"));
    }
}
