package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.api.resource.LoadFrom;
import com.bytedance.pia.core.utils.StreamUtils;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.InputStream;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GC1, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GC1 implements C1GD2<C1C8J, C412580Fzp> {
    public static final PiaMethod<C1C8J, C412580Fzp> LIZ = new PiaMethod<>("pia.internal.preload.resource", PiaMethod.Scope.All, new C1G1G() { // from class: X.0Fzr
        @Override // X.C1G1G
        public final Object create() {
            return new C1GC1();
        }

        @Override // X.C1G1G
        public final Object create(Object obj) {
            return create();
        }
    });

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0phz, X.1C8K] */
    @Override // X.C1GD2
    public final void LIZ(C1GCT bridge, Object obj, final C1GCX resolve, final C2332751GCw reject) {
        InterfaceC1528540plp interfaceC1528540plpCreate;
        final C1C8J params = (C1C8J) obj;
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        C2332381GBl c2332381GBl = bridge.LIZIZ;
        if (c2332381GBl instanceof C2332381GBl) {
            Intrinsics.checkNotNull(c2332381GBl, "null cannot be cast to non-null type com.bytedance.pia.core.PiaContext");
            interfaceC1528540plpCreate = C1528550plq.LIZ(c2332381GBl.LJIILIIL);
        } else {
            C1G1G<InterfaceC1528540plp> c1g1g = C1GBB.LJ;
            if (c1g1g != null) {
                interfaceC1528540plpCreate = c1g1g.create();
            }
            reject.accept(new PiaMethod.Error("preloader is null"));
        }
        if (interfaceC1528540plpCreate != 0) {
            ?? r4 = new InterfaceC1526160phz() { // from class: X.1C8K
                @Override // X.InterfaceC1526160phz
                public final /* synthetic */ boolean isForMainFrame() {
                    return false;
                }

                @Override // X.InterfaceC1526160phz
                public final Map<String, String> getOptions() {
                    return params.LIZJ();
                }

                @Override // X.InterfaceC1526160phz
                public final Map<String, String> getRequestHeaders() {
                    return params.LIZ();
                }

                @Override // X.InterfaceC1526160phz
                public final Uri getUrl() {
                    Uri uri = Uri.parse(params.LIZLLL());
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(params.url)");
                    return uri;
                }
            };
            if (interfaceC1528540plpCreate.LIZLLL(params.LIZLLL(), r4)) {
                reject.accept(new PiaMethod.Error("resource has preloaded"));
                return;
            }
            String strLIZIZ = params.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "Auto";
            }
            interfaceC1528540plpCreate.LIZJ(new InterfaceC1508420pFN() { // from class: X.1GC6
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1508420pFN
                public final void accept(Object obj2) {
                    C0WAR c0war = (C0WAR) obj2;
                    if (c0war.getData() instanceof C2380191Hzi) {
                        InterfaceC1508420pFN<C412580Fzp> interfaceC1508420pFN = resolve;
                        InputStream data = c0war.getData();
                        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.bytedance.pia.core.misc.CopyableInputStream");
                        C2380191Hzi c2380191HziLIZ = ((C2380191Hzi) data).LIZ();
                        Intrinsics.checkNotNullExpressionValue(c2380191HziLIZ, "it.data as CopyableInputStream).copy()");
                        interfaceC1508420pFN.accept(new Object(StreamUtils.readAndClose(c2380191HziLIZ, "")) { // from class: X.0Fzp

                            @SerializedName(MiPushMessage.KEY_CONTENT)
                            public final String LIZ;

                            public final boolean equals(Object obj3) {
                                if (this == obj3) {
                                    return true;
                                }
                                return (obj3 instanceof C412580Fzp) && Intrinsics.areEqual(this.LIZ, ((C412580Fzp) obj3).LIZ);
                            }

                            public final int hashCode() {
                                String str = this.LIZ;
                                if (str == null) {
                                    return 0;
                                }
                                return str.hashCode();
                            }

                            public final String toString() {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Result(content=");
                                sb.append(this.LIZ);
                                sb.append(')');
                                return StringBuilderCache.release(sb);
                            }

                            {
                                this.LIZ = str;
                            }
                        });
                        return;
                    }
                    reject.accept(new PiaMethod.Error("stream in not a CopyableInputStream"));
                }
            }, new InterfaceC1508420pFN() { // from class: X.0pFa
                @Override // X.InterfaceC1508420pFN
                public final void accept(Object obj2) {
                    reject.accept(new PiaMethod.Error(((Throwable) obj2).toString()));
                }
            }, r4, LoadFrom.valueOf(strLIZIZ));
            return;
        }
        reject.accept(new PiaMethod.Error("preloader is null"));
    }
}
