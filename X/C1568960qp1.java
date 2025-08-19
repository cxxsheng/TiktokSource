package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qp1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1568960qp1 extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "feed_interactive_area_control";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        int i;
        Fragment fragmentLIZLLL;
        C1673830tYA<Integer> c1673830tYA;
        Fragment fragmentLIZLLL2;
        C1673830tYA<Integer> c1673830tYA2;
        Fragment fragmentLIZLLL3;
        C1673830tYA<Integer> c1673830tYA3;
        C1567810qnA c1567810qnA;
        final Fragment fragmentLIZLLL4;
        Aweme awemeLIZIZ;
        C1673830tYA<Boolean> c1673830tYA4;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            int iOptInt = params.optInt("type");
            final boolean zOptBoolean = params.optBoolean("hidden");
            if (!zOptBoolean) {
                i = 2;
            } else {
                i = 1;
            }
            if (iOptInt != 1) {
                if (iOptInt != 2) {
                    if (iOptInt != 3) {
                        if (iOptInt == 4 && (c1567810qnA = this.LIZ) != null && (fragmentLIZLLL4 = c1567810qnA.LIZLLL()) != null) {
                            C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(fragmentLIZLLL4, 6);
                            if (c1673740tY1LIZ != null && (c1673830tYA4 = c1673740tY1LIZ.d) != null && Intrinsics.areEqual(c1673830tYA4.getValue(), Boolean.TRUE)) {
                                ThreadUtils.LIZIZ(new Runnable() { // from class: X.0quw
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1673830tYA<C21401418iP> c1673830tYA5;
                                        AdFeedUIControlVM adFeedUIControlVMLIZ = AdFeedUIControlVM.Companion.LIZ(fragmentLIZLLL4);
                                        if (adFeedUIControlVMLIZ != null && (c1673830tYA5 = adFeedUIControlVMLIZ.e) != null) {
                                            c1673830tYA5.setValue(new C21401418iP(zOptBoolean, "loki_jsb", false));
                                        }
                                    }
                                });
                            } else {
                                SplashAdLogger.COMMON.i("LokiInteractiveAreaControl", "ViewHolder is not selected");
                            }
                            if (zOptBoolean) {
                                C1567810qnA c1567810qnA2 = this.LIZ;
                                if (c1567810qnA2 != null) {
                                    awemeLIZIZ = c1567810qnA2.LIZIZ();
                                } else {
                                    awemeLIZIZ = null;
                                }
                                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZIZ);
                                if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isSimilarAdShowing()) {
                                    ((C13HO) ViewModelProviders.of(fragmentLIZLLL4).get(C13HO.class)).b.postValue(Unit.INSTANCE);
                                }
                            }
                            iReturn.onSuccess(null);
                            return;
                        }
                    } else {
                        C1567810qnA c1567810qnA3 = this.LIZ;
                        if (c1567810qnA3 != null && (fragmentLIZLLL3 = c1567810qnA3.LIZLLL()) != null) {
                            AdFeedUIControlVM adFeedUIControlVMLIZ = AdFeedUIControlVM.Companion.LIZ(fragmentLIZLLL3);
                            if (adFeedUIControlVMLIZ != null && (c1673830tYA3 = adFeedUIControlVMLIZ.c) != null) {
                                c1673830tYA3.postValue(Integer.valueOf(i));
                            }
                            iReturn.onSuccess(null);
                            return;
                        }
                    }
                } else {
                    C1567810qnA c1567810qnA4 = this.LIZ;
                    if (c1567810qnA4 != null && (fragmentLIZLLL2 = c1567810qnA4.LIZLLL()) != null) {
                        AdFeedUIControlVM adFeedUIControlVMLIZ2 = AdFeedUIControlVM.Companion.LIZ(fragmentLIZLLL2);
                        if (adFeedUIControlVMLIZ2 != null && (c1673830tYA2 = adFeedUIControlVMLIZ2.b) != null) {
                            c1673830tYA2.postValue(Integer.valueOf(i));
                        }
                        iReturn.onSuccess(null);
                        return;
                    }
                }
            } else {
                C1567810qnA c1567810qnA5 = this.LIZ;
                if (c1567810qnA5 != null && (fragmentLIZLLL = c1567810qnA5.LIZLLL()) != null) {
                    AdFeedUIControlVM adFeedUIControlVMLIZ3 = AdFeedUIControlVM.Companion.LIZ(fragmentLIZLLL);
                    if (adFeedUIControlVMLIZ3 != null && (c1673830tYA = adFeedUIControlVMLIZ3.a) != null) {
                        c1673830tYA.postValue(Integer.valueOf(i));
                    }
                    iReturn.onSuccess(null);
                    return;
                }
            }
            iReturn.onFailed(0, "loki context data is null");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.lok.bri.lok10", "h", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
