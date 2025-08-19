package X;

import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.17MQ, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17MQ extends AbstractC21124617er implements C17MS, InterfaceC824070WEg, InterfaceC1449450niG, C07VH {
    public final C17AI d;
    public final Map<String, C01FQ> e;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17MQ(C17AI hybridServiceImpl) {
        super(hybridServiceImpl);
        Intrinsics.checkNotNullParameter(hybridServiceImpl, "hybridServiceImpl");
        this.d = hybridServiceImpl;
        this.e = new LinkedHashMap();
    }

    @Override // X.InterfaceC21124717es
    public final InterfaceC21121717eO LLIIIILZ(String uriString) {
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        InterfaceC21121717eO interfaceC21121717eO = (InterfaceC21121717eO) C21248617yr.LIZLLL(InterfaceC21121717eO.class);
        Context contextLJI = C1621630sBy.LJI();
        Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
        S(contextLJI, uriString);
        return interfaceC21121717eO;
    }

    @Override // X.InterfaceC1449450niG
    public final boolean LLJILJIL(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String host = uri.getHost();
        if (host != null) {
            return this.e.containsKey(host);
        }
        return false;
    }

    @Override // X.InterfaceC824070WEg
    public final boolean LLZLLLL(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return ((InterfaceC1636440sZr) C658270Pl8.LIZ(InterfaceC1636440sZr.class)).handleSchema(context, uri);
    }

    @Override // X.InterfaceC824070WEg
    public final boolean S(Context context, String uriString) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        return ((InterfaceC1636440sZr) C658270Pl8.LIZ(InterfaceC1636440sZr.class)).LLIIII(context, uriString);
    }

    @Override // X.InterfaceC1449450niG
    public final void C0(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (uri.getHost() == null) {
            return;
        }
        Map<String, C01FQ> map = this.e;
        String host = uri.getHost();
        Intrinsics.checkNotNull(host, "null cannot be cast to non-null type kotlin.String");
        if (((LinkedHashMap) map).get(host) == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            String queryParameter = uri.getQueryParameter(str);
            if (queryParameter == null) {
                queryParameter = "";
            }
            linkedHashMap.put(str, queryParameter);
        }
        Intrinsics.checkNotNull(GsonProtectorUtils.fromJson(C0E5W.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(linkedHashMap)), (Class) null));
        throw null;
    }
}
