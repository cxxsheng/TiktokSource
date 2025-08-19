package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GCc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332551GCc implements C1GD2<C503990Jis, C503170JhY> {
    public static final PiaMethod<C503990Jis, C503170JhY> LIZ = new PiaMethod<>("pia.internal.cache.getContent", PiaMethod.Scope.All, new C1G1G() { // from class: X.1GDE
        @Override // X.C1G1G
        public final Object create() {
            return new C2332551GCc();
        }

        @Override // X.C1G1G
        public final Object create(Object obj) {
            return create();
        }
    });

    @Override // X.C1GD2
    public final void LIZ(C1GCT bridge, Object obj, final C1GCX resolve, final C2332751GCw reject) {
        Object objCreateFailure;
        C503990Jis params = (C503990Jis) obj;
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
            CatcherTrace.reportThrowable(th, "c.b.pi.co.br.met1.CacheGetContentMethod", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
            Uri uri2 = (Uri) objCreateFailure;
            String strLJ = C029N.LJ(uri2, null);
            if (strLJ != null && strLJ.length() != 0) {
                final String strLJ2 = C029N.LJ(uri2, params.LIZ());
                if (strLJ2 != null && strLJ2.length() != 0) {
                    ThreadUtil.LIZJ(new Runnable() { // from class: X.1GCf
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                String str = "";
                                if (!C1GCY.LJ.get()) {
                                    resolve.accept(new Object(str) { // from class: X.0JhY

                                        @SerializedName(MiPushMessage.KEY_CONTENT)
                                        public final String LIZ;

                                        public final int hashCode() {
                                            return Objects.hash(this.LIZ);
                                        }

                                        public final String toString() {
                                            return CheckNpe.toStringFormat("CacheGetContentMethod$Result:%s", this.LIZ);
                                        }

                                        {
                                            Intrinsics.checkNotNullParameter(str, "content");
                                            this.LIZ = str;
                                        }

                                        public final boolean equals(Object obj2) {
                                            if (this == obj2) {
                                                return true;
                                            }
                                            if (!(obj2 instanceof C503170JhY)) {
                                                return false;
                                            }
                                            return CheckNpe.checkEqual(new Object[]{((C503170JhY) obj2).LIZ}, new Object[]{this.LIZ});
                                        }
                                    });
                                    return;
                                }
                                String strLJIIIZ = null;
                                C2332621GCj c2332621GCjLJIIJ = C1GCY.LJIIJ(null, strLJ2);
                                if (c2332621GCjLJIIJ != null) {
                                    Number numberLIZ = c2332621GCjLJIIJ.LIZ();
                                    String strLJ3 = c2332621GCjLJIIJ.LJ();
                                    if (numberLIZ != null && numberLIZ.longValue() > System.currentTimeMillis() && !TextUtils.isEmpty(strLJ3)) {
                                        strLJIIIZ = C1GCY.LJIIIZ(strLJ2);
                                    }
                                }
                                InterfaceC1508420pFN<C503170JhY> interfaceC1508420pFN = resolve;
                                if (strLJIIIZ != null) {
                                    str = strLJIIIZ;
                                }
                                interfaceC1508420pFN.accept(new Object(str) { // from class: X.0JhY

                                    @SerializedName(MiPushMessage.KEY_CONTENT)
                                    public final String LIZ;

                                    public final int hashCode() {
                                        return Objects.hash(this.LIZ);
                                    }

                                    public final String toString() {
                                        return CheckNpe.toStringFormat("CacheGetContentMethod$Result:%s", this.LIZ);
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(str, "content");
                                        this.LIZ = str;
                                    }

                                    public final boolean equals(Object obj2) {
                                        if (this == obj2) {
                                            return true;
                                        }
                                        if (!(obj2 instanceof C503170JhY)) {
                                            return false;
                                        }
                                        return CheckNpe.checkEqual(new Object[]{((C503170JhY) obj2).LIZ}, new Object[]{this.LIZ});
                                    }
                                });
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.pi.co.br.met1.CacheGetContentMethod$invoke$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                InterfaceC1508420pFN<PiaMethod.Error> interfaceC1508420pFN2 = reject;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("[Cache] PIA Cache Get Content Failed, reason: (");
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
