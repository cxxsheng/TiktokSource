package X;

import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.hook.proxy.AbsObjectProxy;
import com.bytedance.mira.log.MiraLogger;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0HqC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457570HqC extends AbsObjectProxy {
    public static final Map<Object, Pair<String, String>> h;
    public final Object f;
    public final Pair<String, String> g;

    @Override // X.InterfaceC457710HqQ
    public final void onHookInstall() {
        try {
            Object objLIZIZ = C02TL.LIZIZ(this.f, "provider");
            if (objLIZIZ != null) {
                Pair<String, String> pair = this.g;
                if (pair != null) {
                    ((ConcurrentHashMap) h).put(objLIZIZ, pair);
                }
                this.b = true;
                this.c = objLIZIZ;
                C02TL.LJ(this.f, "provider", C02O0.LIZ(objLIZIZ, this));
                MiraLogger.LJ("mira/provider", "MiraContentProviderProxy.hook");
            }
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/provider", "MiraContentProviderProxy hook failed.", e);
        }
    }

    static {
        final int i = 0;
        AbstractC457690HqO abstractC457690HqO = new AbstractC457690HqO(i) { // from class: X.0HqB
            @Override // X.AbstractC457690HqO
            public final void LIZIZ(Object obj, Method method, Object[] objArr) {
                Uri uri;
                BaseBundle bundle;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MiraContentProviderProxy >> ");
                sb.append(method.getName());
                sb.append(", ");
                String strRelease = StringBuilderCache.release(sb);
                Pair pair = (Pair) ((ConcurrentHashMap) C457570HqC.h).get(obj);
                if (pair != null) {
                    String str = (String) pair.first;
                    String str2 = (String) pair.second;
                    if ("call".equals(method.getName())) {
                        int iLIZIZ = C02TI.LIZIZ(method, Bundle.class);
                        if (iLIZIZ != -1) {
                            Object obj2 = objArr[iLIZIZ];
                            if (obj2 != null) {
                                bundle = (BaseBundle) obj2;
                            } else {
                                bundle = new Bundle();
                                objArr[iLIZIZ] = bundle;
                            }
                            bundle.putString("stub_authority", str2);
                            bundle.putString("target_authority", str);
                        }
                        if (C457930Hqm.LIZLLL() && objArr.length > 3) {
                            objArr[2] = str2;
                        } else if (C457930Hqm.LIZJ() && objArr.length > 2) {
                            objArr[1] = str2;
                        }
                        String str3 = String.format("target_authority[%s] >>> stub_authority[%s]", str, str2);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("MiraContentProviderProxy << ");
                        sb2.append(method.getName());
                        sb2.append(", ");
                        sb2.append(str3);
                        MiraLogger.LJ("mira/provider", StringBuilderCache.release(sb2));
                        return;
                    }
                    if (objArr == null || objArr.length <= 0 || TextUtils.isEmpty(str2)) {
                        return;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("MiraContentProviderProxy << ");
                    sb3.append(method.getName());
                    sb3.append(", ");
                    String strRelease2 = StringBuilderCache.release(sb3);
                    int iLIZIZ2 = C02TI.LIZIZ(method, Uri.class);
                    if (iLIZIZ2 >= 0) {
                        uri = (Uri) objArr[iLIZIZ2];
                        if (uri != null) {
                            objArr[iLIZIZ2] = new Uri.Builder().scheme(uri.getScheme()).authority(str2).path(uri.getPath()).query(uri.getQuery()).fragment(uri.getFragment()).appendQueryParameter("target_authority", uri.getAuthority()).build();
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(strRelease2);
                            sb4.append("build uri = ");
                            sb4.append(objArr[iLIZIZ2]);
                            MiraLogger.LJ("mira/provider", StringBuilderCache.release(sb4));
                            return;
                        }
                    } else {
                        uri = null;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(strRelease2);
                    sb5.append("uriIndex or targetUri invalid, uriIndex = ");
                    sb5.append(iLIZIZ2);
                    sb5.append(", targetUri = ");
                    sb5.append(uri);
                    MiraLogger.LJ("mira/provider", StringBuilderCache.release(sb5));
                    return;
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(strRelease);
                sb6.append("authPair null");
                MiraLogger.LJ("mira/provider", StringBuilderCache.release(sb6));
            }
        };
        HashMap<String, AbstractC457690HqO> map = AbsObjectProxy.d;
        map.put("call", abstractC457690HqO);
        map.put("getType", abstractC457690HqO);
        map.put("query", abstractC457690HqO);
        map.put("insert", abstractC457690HqO);
        map.put("bulkInsert", abstractC457690HqO);
        map.put("delete", abstractC457690HqO);
        map.put("update", abstractC457690HqO);
        map.put("openFile", abstractC457690HqO);
        map.put("openAssetFile", abstractC457690HqO);
        h = new ConcurrentHashMap();
    }

    public C457570HqC(Object obj, Pair<String, String> pair) {
        this.f = obj;
        this.g = pair;
    }

    @Override // com.bytedance.mira.hook.proxy.AbsObjectProxy, java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        return super.invoke(obj, method, objArr);
    }
}
