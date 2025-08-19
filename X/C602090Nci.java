package X;

import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.store.setting.ECStoreSettings;
import com.bytedance.android.shopping.store.live.SwitchLiveTabSource;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C602090Nci implements InterfaceC778480UYx {
    public final ECStoreViewModel LIZ;
    public final Fragment LIZIZ;
    public boolean LIZJ;
    public final Lazy LIZLLL;
    public final TransmitHandler LJ;

    @Override // X.InterfaceC778480UYx
    public final void LIZJ() {
    }

    @Override // X.InterfaceC778480UYx
    public final String tag() {
        return "ec_shop_live_bottom_guide";
    }

    @Override // X.InterfaceC778480UYx
    public final ViewGroup LIZIZ() {
        return (ViewGroup) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC778480UYx
    public final void LIZ() {
        int iIntValue;
        String method;
        ECSPService eCSPService = ECSPService.INSTANCE;
        int i = eCSPService.getInt("ec_shop_live_tab_bottom_guide_show_count", 0);
        if (!this.LIZJ) {
            Integer numLIZIZ = ECStoreSettings.LJI().LIZIZ();
            if (numLIZIZ != null) {
                iIntValue = numLIZIZ.intValue();
            } else {
                iIntValue = 3;
            }
            if (i < iIntValue) {
                this.LIZJ = true;
                eCSPService.setInt("ec_shop_live_tab_bottom_guide_show_count", i + 1);
                C602130Ncm c602130NcmLJI = ECStoreSettings.LJI();
                ECStoreViewModel eCStoreViewModel = this.LIZ;
                PageFinder pageFinderVia = PageFinder.via(this.LIZIZ);
                Pair<String, String>[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("text", ECStoreSettings.LJI().LIZJ());
                SwitchLiveTabSource switchLiveTabSource = this.LIZ.D;
                if (switchLiveTabSource == null || (method = switchLiveTabSource.getMethod()) == null) {
                    method = SwitchLiveTabSource.CLICK_TAB.getMethod();
                }
                pairArr[1] = TuplesKt.to("enter_method", method);
                pairArr[2] = TuplesKt.to("enter_from_merge", "store_page");
                eCStoreViewModel.doEventAction("livesdk_shop_live_component_draw_to_next_show", "a1.b6269.c568638.d793868", pageFinderVia, pairArr);
                C2148108My c2148108My = (C2148108My) this.LIZLLL.getValue();
                String strLIZJ = c602130NcmLJI.LIZJ();
                String strLIZLLL = c602130NcmLJI.LIZLLL();
                TextView textView = c2148108My.b;
                if (strLIZJ != null) {
                    textView.setText(strLIZJ);
                }
                ECColorUtils.INSTANCE.getClass();
                Integer numLIZIZ2 = ECColorUtils.LIZIZ(strLIZLLL);
                if (numLIZIZ2 != null) {
                    textView.setTextColor(numLIZIZ2.intValue());
                }
                this.LJ.postDelayed(new Runnable() { // from class: X.07sC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        long jLongValue;
                        C2148108My c2148108My2 = (C2148108My) this.a.LIZLLL.getValue();
                        c2148108My2.getClass();
                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, c2148108My2.a);
                        valueAnimatorOfInt.setDuration(200L);
                        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
                        valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(c2148108My2, 13));
                        valueAnimatorOfInt.start();
                        final C602090Nci c602090Nci = this.a;
                        TransmitHandler transmitHandler = c602090Nci.LJ;
                        Runnable runnable = new Runnable() { // from class: X.07sB
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C2148108My c2148108My3 = (C2148108My) c602090Nci.LIZLLL.getValue();
                                if (c2148108My3.getVisibility() != 8) {
                                    ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(c2148108My3.a, 0);
                                    valueAnimatorOfInt2.setDuration(200L);
                                    valueAnimatorOfInt2.setInterpolator(new AccelerateDecelerateInterpolator());
                                    valueAnimatorOfInt2.addUpdateListener(new AUListenerS192S0100000_4(c2148108My3, 11));
                                    valueAnimatorOfInt2.start();
                                }
                            }
                        };
                        Long lLIZ = ECStoreSettings.LJI().LIZ();
                        if (lLIZ != null) {
                            jLongValue = lLIZ.longValue();
                        } else {
                            jLongValue = 5000;
                        }
                        transmitHandler.postDelayed(runnable, jLongValue);
                    }
                }, PageSessionHandleDelay.DEFAULT);
            }
        }
    }

    public C602090Nci(Fragment fragment, ECStoreViewModel storeViewModel) {
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = storeViewModel;
        this.LIZIZ = fragment;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 58));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveTabBottomGuideComponent_<init>_mainHandler");
        this.LJ = transmitHandler;
    }
}
