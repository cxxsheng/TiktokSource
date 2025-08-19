package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.03Cg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C846303Cg implements InterfaceC846403Ch {
    public final URI LIZ;

    @Override // X.InterfaceC846403Ch
    public final String getHost() {
        String host;
        URI uri = this.LIZ;
        if (uri != null) {
            if (uri.getPort() != -1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(uri.getHost());
                sb.append(':');
                sb.append(uri.getPort());
                host = StringBuilderCache.release(sb);
            } else {
                host = uri.getHost();
            }
            if (host != null) {
                return host;
            }
        }
        return "";
    }

    @Override // X.InterfaceC846403Ch
    public final Map<String, String> getSearchParams() {
        String query;
        Pair pair;
        try {
            URI uri = this.LIZ;
            if (uri != null && (query = uri.getQuery()) != null) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) query, new String[]{"&"}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList();
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 2, 2, (Object) null);
                    boolean z = false;
                    String str = (String) listSplit$default2.get(0);
                    String str2 = (String) listSplit$default2.get(1);
                    if (str.length() > 0) {
                        z = true;
                    }
                    if (z) {
                        pair = TuplesKt.to(str, str2);
                    } else {
                        pair = null;
                    }
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                return MapsKt__MapsKt.toMap(arrayList);
            }
            return MapsKt__MapsKt.emptyMap();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.km.basic_ability.UrlImpl", "gseap", "java/lang/Exception", ProfileManager.VERSION);
            return MapsKt__MapsKt.emptyMap();
        }
    }

    public C846303Cg(String url) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            objCreateFailure = new URI(url);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.km.basic_ability.UrlImpl", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        this.LIZ = (URI) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
    }
}
