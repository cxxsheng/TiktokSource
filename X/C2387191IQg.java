package X;

import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.network.retry.IRetryService;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.1IQg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387191IQg {
    public C2387191IQg() {
        C2387231IQk.LIZ(new C2387161IQd());
        C2387231IQk.LIZ(new C2387171IQe());
        C2387231IQk.LIZ(new AbstractC2387241IQl() { // from class: X.1IQf
            public final List<Pair<String, InterfaceC2387311IQs>> LIZ = new LinkedList();
            public final C2387291IQq LIZIZ = new InterfaceC2387321IQt() { // from class: X.1IQq
            };

            @Override // X.AbstractC2387241IQl
            public final int LIZIZ() {
                return 4;
            }

            @Override // X.AbstractC2387241IQl
            public final InterfaceC2387321IQt LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC2387241IQl
            public final void LJ(String str) {
                Iterator<Pair<String, InterfaceC2387311IQs>> it = this.LIZ.iterator();
                while (it.hasNext()) {
                    if (((String) it.next().first).equals(str)) {
                        it.remove();
                        return;
                    }
                }
            }

            @Override // X.AbstractC2387241IQl
            public final void LIZJ(AbstractC2387201IQh abstractC2387201IQh, C2387261IQn c2387261IQn) {
                if (LIZLLL(c2387261IQn.LIZ.getRetryReasons())) {
                    ((LinkedList) this.LIZ).add(new Pair(c2387261IQn.LIZ.getIdentifier(), abstractC2387201IQh));
                }
            }
        });
        C2387231IQk.LIZ(new C2387151IQc());
    }

    public final synchronized void LIZIZ(String str) {
        C1GLX.LIZ.LIZ.remove(str);
        Iterator<AbstractC2387241IQl> it = C2387281IQp.LIZ.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJ(str);
        }
        ((LinkedList) C18BK.LIZ).remove(str);
    }

    public final synchronized String LIZ(final IRetryService iRetryService, C1827030xXG c1827030xXG) {
        if (iRetryService.needDistinct()) {
            LIZIZ(iRetryService.getIdentifier());
        } else {
            final String strValueOf = String.valueOf(System.currentTimeMillis());
            Logger.debug();
            iRetryService = (IRetryService) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(IRetryService.class.getClassLoader(), new Class[]{IRetryService.class}, new InvocationHandler(iRetryService, strValueOf) { // from class: X.0258
                public final Object a;
                public final String b;

                {
                    this.a = iRetryService;
                    this.b = strValueOf;
                }

                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    if ("getIdentifier".equals(method.getName())) {
                        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.a, objArr);
                        if (((String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).endsWith("/proxy_hashcode")) {
                            return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
                        sb.append("/");
                        sb.append(this.b);
                        sb.append("/proxy_hashcode");
                        return StringBuilderCache.release(sb);
                    }
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.a, objArr);
                }
            });
            if (!strValueOf.isEmpty() && iRetryService.needDistinct()) {
                LIZIZ(iRetryService.getIdentifier());
            }
        }
        C1GLX.LIZ.LIZ.put(iRetryService.getIdentifier(), new C2387261IQn(iRetryService));
        new C2387251IQm(iRetryService.getIdentifier(), c1827030xXG).LIZ(0, false);
        return iRetryService.getIdentifier();
    }
}
