package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdLynxCardManager;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qmy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1567690qmy extends AbstractC1569050qpA {
    public C1569150qpK LIZIZ;

    @Override // X.AbstractC1569050qpA, X.InterfaceC1519340pWz
    public final void destroy() {
    }

    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "feedLearnMoreButtonClick";
    }

    @Override // X.AbstractC1569050qpA, X.InterfaceC1519340pWz
    public final void LIZ(Object obj) {
        super.LIZ(obj);
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Object objCreateFailure;
        String strLIZIZ;
        final InterfaceC1564960qiZ interfaceC1564960qiZLJIIJ;
        Fragment fragmentLIZLLL;
        ViewModelProvider viewModelProviderLIZ;
        C1572560qup c1572560qup;
        QArchLiveData<Object> qArchLiveData;
        Fragment fragmentLIZLLL2;
        C1567820qnB c1567820qnBLIZ;
        String strLIZ;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            this.LIZIZ = (C1569150qpK) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params), C1569150qpK.class);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.lok.bri.lok6", "h", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cannot decode the params:");
            sb.append(params);
            sb.append(" to LynxButtonModel");
            iReturn.onFailed(0, StringBuilderCache.release(sb));
            return;
        }
        if (LIZJ() != null && LIZLLL() != null) {
            try {
                C1569150qpK c1569150qpK = this.LIZIZ;
                if (c1569150qpK == null || (strLIZ = c1569150qpK.LIZ()) == null) {
                    strLIZ = "{}";
                }
                JSONObject jSONObject = new JSONObject(strLIZ);
                jSONObject.put("is_loki", true);
                jSONObject.put("is_from_component", 1);
                jSONObject.put("loki_component_id", component.LJIIIZ().getComponentId());
                C1569150qpK c1569150qpK2 = this.LIZIZ;
                if (c1569150qpK2 != null) {
                    c1569150qpK2.LJIIIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.f.lok.bri.lok6", "h", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            Set<String> set = C1567820qnB.g;
            if (C1567730qn2.LIZIZ(component.LJIIIZ().getComponentId())) {
                C1567810qnA c1567810qnA = this.LIZ;
                if (c1567810qnA != null && c1567810qnA.LIZLLL() != null) {
                    C1567810qnA c1567810qnA2 = this.LIZ;
                    if (c1567810qnA2 != null && (fragmentLIZLLL2 = c1567810qnA2.LIZLLL()) != null && (c1567820qnBLIZ = C1567730qn2.LIZ(fragmentLIZLLL2)) != null) {
                        c1567820qnBLIZ.a.setValue(new C1573140qvl(this.LIZIZ, component.LJIIIZ().getComponentId()));
                    }
                    iReturn.onSuccess("success");
                    return;
                }
                iReturn.onFailed(0, "feedItemFragment is null");
                return;
            }
            C1569150qpK c1569150qpK3 = this.LIZIZ;
            if (c1569150qpK3 != null) {
                strLIZIZ = c1569150qpK3.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (Intrinsics.areEqual(strLIZIZ, "action") && C1567500qmf.LIZ(AwemeRawAdExtensions.LIZIZ(LIZJ())) != null) {
                C1567810qnA c1567810qnA3 = this.LIZ;
                if (c1567810qnA3 != null && (fragmentLIZLLL = c1567810qnA3.LIZLLL()) != null && (viewModelProviderLIZ = C951690alQ.LIZ(fragmentLIZLLL, null, true)) != null && (c1572560qup = (C1572560qup) viewModelProviderLIZ.get(C1572560qup.class)) != null && (qArchLiveData = c1572560qup.a) != null) {
                    qArchLiveData.postValue(null);
                }
                AdLynxCardManager adLynxCardManager = AdLynxCardManager.LIZ;
                C1569150qpK c1569150qpK4 = this.LIZIZ;
                Intrinsics.checkNotNull(c1569150qpK4);
                Aweme awemeLIZJ = LIZJ();
                Intrinsics.checkNotNull(awemeLIZJ);
                Context contextLIZLLL = LIZLLL();
                Intrinsics.checkNotNull(contextLIZLLL);
                adLynxCardManager.getClass();
                AdLynxCardManager.LJIIIZ(c1569150qpK4, awemeLIZJ, contextLIZLLL);
            } else {
                C1567810qnA c1567810qnA4 = this.LIZ;
                if (c1567810qnA4 != null) {
                    if (c1567810qnA4.LJIIJJI() != null && c1567810qnA4.LJIIJ() != null) {
                        final C21615119bm c21615119bmLJIIJJI = c1567810qnA4.LJIIJJI();
                        if (c21615119bmLJIIJJI != null && (interfaceC1564960qiZLJIIJ = c1567810qnA4.LJIIJ()) != null) {
                            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0qmm
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    String strLJII;
                                    if (this.a.LIZJ() != null) {
                                        C1567690qmy c1567690qmy = this.a;
                                        C21615119bm c21615119bm = c21615119bmLJIIJJI;
                                        InterfaceC1564960qiZ interfaceC1564960qiZ = interfaceC1564960qiZLJIIJ;
                                        IAdOpenUtilsService iAdOpenUtilsServiceLIZ = AdOpenUtilsService.LIZ();
                                        Aweme awemeLIZJ2 = c1567690qmy.LIZJ();
                                        C1569150qpK c1569150qpK5 = c1567690qmy.LIZIZ;
                                        Fragment fragmentLIZLLL3 = null;
                                        if (c1569150qpK5 != null) {
                                            strLJII = c1569150qpK5.LJII();
                                        } else {
                                            strLJII = null;
                                        }
                                        C1567810qnA c1567810qnA5 = c1567690qmy.LIZ;
                                        if (c1567810qnA5 != null) {
                                            fragmentLIZLLL3 = c1567810qnA5.LIZLLL();
                                        }
                                        String strLJIILL = iAdOpenUtilsServiceLIZ.LJIILL(awemeLIZJ2, strLJII, fragmentLIZLLL3);
                                        AdLynxCardManager adLynxCardManager2 = AdLynxCardManager.LIZ;
                                        C1569150qpK c1569150qpK6 = c1567690qmy.LIZIZ;
                                        Intrinsics.checkNotNull(c1569150qpK6);
                                        Aweme awemeLIZJ3 = c1567690qmy.LIZJ();
                                        Intrinsics.checkNotNull(awemeLIZJ3);
                                        Context contextLIZLLL2 = c1567690qmy.LIZLLL();
                                        Intrinsics.checkNotNull(contextLIZLLL2);
                                        adLynxCardManager2.LJIIJ(c1569150qpK6, awemeLIZJ3, contextLIZLLL2, strLJIILL, c21615119bm, interfaceC1564960qiZ);
                                    }
                                }
                            });
                        }
                    } else {
                        iReturn.onFailed(0, "adViewController or adOpenCallback is null");
                        return;
                    }
                }
            }
            iReturn.onSuccess("success");
            return;
        }
        iReturn.onFailed(0, "aweme or context is null");
    }
}
