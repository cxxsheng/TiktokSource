package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.timon.network.hook.ttnet.v2.TTnetModifier;
import java.io.ByteArrayOutputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Hwm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461650Hwm extends AbstractC1249960iWV<TTnetModifier> {
    public String LJIIJ;
    public final AtomicBoolean LJIIJJI;
    public String LJIIL;
    public final AtomicBoolean LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Request LJIIZILJ;
    public final Response LJIJ;

    @Override // X.AbstractC1249960iWV
    public final Map<String, List<String>> LJIIIIZZ() {
        return (Map) this.LJIILJJIL.getValue();
    }

    @Override // X.AbstractC1249960iWV
    public final Map<String, List<String>> LJIIIZ() {
        return (Map) this.LJIILL.getValue();
    }

    @Override // X.InterfaceC1242310iKA
    public final Map<String, List<String>> getRequestHeaders() {
        return LJIIIIZZ();
    }

    @Override // X.InterfaceC1242310iKA
    public final String LIZ() {
        String method = this.LJIIZILJ.getMethod();
        Intrinsics.checkExpressionValueIsNotNull(method, "request.method");
        return method;
    }

    @Override // X.InterfaceC1242590iKc
    public final String LIZLLL() {
        String reason;
        Response response = this.LJIJ;
        if (response != null && (reason = response.getReason()) != null) {
            return reason;
        }
        return "no_response";
    }

    @Override // X.InterfaceC1242590iKc
    public final Map<String, List<String>> LJ() {
        if (this.LJIJ == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return LJIIIZ();
    }

    @Override // X.InterfaceC1242590iKc
    public final Integer getStatusCode() {
        Response response = this.LJIJ;
        if (response != null) {
            return Integer.valueOf(response.getStatus());
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Throwable] */
    @Override // X.InterfaceC1242590iKc
    public final String LJFF() {
        TypedInput body;
        String str;
        String str2;
        if (this.LJIJ == null) {
            return "";
        }
        if (this.LJIILIIL.compareAndSet(false, true)) {
            Response response = this.LJIJ;
            String str3 = null;
            if (response != null && (body = response.getBody()) != null) {
                try {
                    if (C461670Hwo.LIZ(body.mimeType()) && (body instanceof TypedByteArray)) {
                        InputStreamReader inputStreamReader = new InputStreamReader(body.in());
                        try {
                            String text = TextStreamsKt.readText(inputStreamReader);
                            CloseableKt.closeFinally(inputStreamReader, null);
                            str2 = text;
                        } finally {
                            th = th;
                        }
                    } else {
                        str2 = null;
                    }
                    Result.m1866constructorimpl(str2);
                    str = str2;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.tim.n.hoo.ttn.v2.TTNetNetworkCallData", "parseResponseBody", "java/lang/Throwable", ProfileManager.VERSION);
                    ?? CreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(CreateFailure);
                    str = CreateFailure;
                }
                if (!Result.m1872isFailureimpl(str)) {
                    str3 = str;
                }
                str3 = str3;
            }
            this.LJIIL = str3;
        }
        String str4 = this.LJIIL;
        if (str4 == null) {
            return "";
        }
        return str4;
    }

    @Override // X.InterfaceC1242310iKA
    public final String LIZJ() {
        String string;
        String str;
        if (this.LJIIZILJ.getBody() != null) {
            if (this.LJIIJJI.compareAndSet(false, true)) {
                TypedOutput body = this.LJIIZILJ.getBody();
                String string2 = null;
                if (body != null) {
                    String strMimeType = body.mimeType();
                    if (C461670Hwo.LIZ(strMimeType)) {
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            body.writeTo(byteArrayOutputStream);
                            string2 = byteArrayOutputStream.toString();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.tim.n.hoo.ttn.v2.TTNetNetworkCallData", "getBodyAsString", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    } else if (C461670Hwo.LIZIZ(strMimeType)) {
                        try {
                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                            body.writeTo(byteArrayOutputStream2);
                            string = byteArrayOutputStream2.toString();
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.tim.n.hoo.ttn.v2.TTNetNetworkCallData", "getBodyAsString", "java/lang/Throwable", ProfileManager.VERSION);
                            string = null;
                        }
                        if (string != null) {
                            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new char[]{'&'}, false, 0, 6, (Object) null);
                            ArrayList arrayList = new ArrayList();
                            Iterator it = listSplit$default.iterator();
                            while (it.hasNext()) {
                                List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) it.next(), new char[]{'='}, false, 0, 6, (Object) null);
                                if (listSplit$default2.size() == 2) {
                                    String str2 = (String) listSplit$default2.get(0);
                                    String lowerCase = (String) listSplit$default2.get(1);
                                    if (!new Regex("-?\\d+(\\.\\d+)?").matches(lowerCase)) {
                                        if (!StringsKt__StringsJVMKt.equals("true", lowerCase, true) && !StringsKt__StringsJVMKt.equals("false", lowerCase, true)) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append('\"');
                                            sb.append(lowerCase);
                                            sb.append('\"');
                                            lowerCase = StringBuilderCache.release(sb);
                                        } else if (lowerCase != null) {
                                            lowerCase = lowerCase.toLowerCase();
                                            Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
                                        } else {
                                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                                        }
                                    }
                                    str = "\"" + str2 + "\": " + lowerCase;
                                } else {
                                    str = null;
                                }
                                if (str != null) {
                                    arrayList.add(str);
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append('{');
                                sb2.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null));
                                sb2.append('}');
                                string2 = StringBuilderCache.release(sb2);
                            }
                        }
                    }
                }
                this.LJIIJ = string2;
            }
            String str3 = this.LJIIJ;
            if (str3 != null) {
                return str3;
            }
            return "";
        }
        return "";
    }

    @Override // X.AbstractC1249960iWV
    public final void LJIIJ(String str) {
        this.LJIIJ = str;
    }

    @Override // X.AbstractC1249960iWV
    public final void LJIIJJI(String str) {
        this.LJIIL = str;
    }

    @Override // X.InterfaceC1242370iKG
    public final Object getExtra(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1360984286) {
            if (iHashCode == 517720522 && str.equals("x-logid")) {
                List<String> list = LJIIIZ().get("x-tt-logid");
                if (list == null) {
                    return LJIIIZ().get("x-login");
                }
                return list;
            }
            return null;
        }
        if (str.equals("ttnet_log")) {
            return this.LJIILLIIL.getValue();
        }
        return null;
    }

    public C461650Hwm(Request request, Response response) {
        TTnetModifier tTnetModifier = new TTnetModifier();
        String url = request.getUrl();
        Intrinsics.checkExpressionValueIsNotNull(url, "request.url");
        super(tTnetModifier, "TTNet", url);
        this.LJIIZILJ = request;
        this.LJIJ = response;
        this.LJIIJJI = new AtomicBoolean();
        this.LJIILIIL = new AtomicBoolean();
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 105));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 106));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 107));
    }
}
