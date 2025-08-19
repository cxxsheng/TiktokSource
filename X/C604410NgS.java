package X;

import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.local.api.tabkit.IECTabKitDebugService;
import com.bytedance.android.ec.local.api.tabkit.LogBoxType;
import com.bytedance.android.shopping.store.utils.CommonUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NgS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C604410NgS implements InterfaceC604450NgW {
    public final RunnableC604420NgT LIZ;

    @Override // X.InterfaceC604450NgW
    public final void release() {
        TransmitHandler transmitHandler = CommonUtils.LIZ;
        RunnableC604420NgT runnable = this.LIZ;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        QmiHandler.removeCallbacks2(CommonUtils.LIZ, runnable);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0NgT] */
    public C604410NgS(final WeakReference<C603250Nea> tabKitViewModel, final ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(tabKitViewModel, "tabKitViewModel");
        this.LIZ = new Runnable() { // from class: X.0NgT
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v0, types: [X.0NgU] */
            @Override // java.lang.Runnable
            public final void run() {
                MutableLiveData<Boolean> mutableLiveData;
                ViewGroup viewGroup2;
                Long l;
                C603250Nea c603250Nea = tabKitViewModel.get();
                if (c603250Nea != null && (mutableLiveData = c603250Nea.A) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE)) {
                    final LogBoxType logBoxType = LogBoxType.POPUP_TYPE_ERROR;
                    ?? r4 = new Object(logBoxType) { // from class: X.0NgU
                        public final LogBoxType LIZ;
                        public final String LIZIZ;
                        public final String LIZJ;
                        public final boolean LIZLLL;

                        public final Object[] LIZ() {
                            return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
                        }

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (obj instanceof C604430NgU) {
                                return CheckNpe.checkEqual(((C604430NgU) obj).LIZ(), LIZ());
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return Objects.hash(LIZ());
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("ECTabKitLogBoxModel:%s,%s,%s,%s", LIZ());
                        }

                        {
                            Intrinsics.checkNotNullParameter(logBoxType, "popupType");
                            this.LIZ = logBoxType;
                            this.LIZIZ = "多tab场景未下发tab数据或单tab场景没有拼接single_tab_mode参数，可能影响可见性事件发送，请检查相关逻辑，详情联系 zouqieyi.roy@bytedance.com";
                            this.LIZJ = "LandingFinished has not been changed";
                            this.LIZLLL = true;
                        }
                    };
                    ViewGroup viewGroup3 = viewGroup;
                    if (viewGroup3 != null && (viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.g___res_0x7f0a3324)) != null) {
                        WeakReference<C603250Nea> weakReference = tabKitViewModel;
                        IECTabKitDebugService.Companion.getClass();
                        IECTabKitDebugService iECTabKitDebugServiceLIZ = C604440NgV.LIZ();
                        if (iECTabKitDebugServiceLIZ != 0) {
                            C603250Nea c603250Nea2 = weakReference.get();
                            if (c603250Nea2 != null) {
                                l = c603250Nea2.E;
                            } else {
                                l = null;
                            }
                            iECTabKitDebugServiceLIZ.showLogBox(r4, viewGroup2, l);
                        }
                    }
                }
            }
        };
    }
}
