package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.AbsOpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.entertainment.basement.apm.ApmOpState;
import com.ss.android.ugc.aweme.entertainment.basement.apm.EntertainmentPerformanceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.experiment.EntBillSchemaKeyWords;
import com.ss.android.ugc.aweme.payment.experiment.PlayletInnerEntBillUsePopupInject;
import com.ss.android.ugc.aweme.payment.experiment.PlayletInnerUseAnniexCardExperment;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieXCardMonitor;
import com.ss.android.ugc.aweme.payment.inneranniex.OpenAnnieXCardVM;
import com.ss.android.ugc.aweme.payment.util.PaymentTeaPerformance;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* renamed from: X.0u5P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694440u5P {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
    public static void LIZJ(final Context context, String str, HashMap map, final HashMap monitorExtra, Aweme aweme, final AbsOpenResultCallback absOpenResultCallback, final String str2) {
        String str3;
        boolean z;
        FragmentActivity fragmentActivity;
        OpenAnnieXCardVM openAnnieXCardVM;
        Intrinsics.checkNotNullParameter(monitorExtra, "monitorExtra");
        if (str != null) {
            C1695430u70.LJI(aweme, "payment_page_will_enter", "openPaymentPage", map, monitorExtra);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Object obj = null;
            objectRef.element = LIZ(context, aweme, str, str2, map, monitorExtra, null);
            if (map == null || (str3 = (String) map.get("enter_from")) == null) {
                str3 = "";
            }
            if (aweme != null && aweme.isSeriesAweme()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (map != null) {
                    obj = map.get("ticket_entrance");
                }
                if (Intrinsics.areEqual(obj, TicketEntrance.AUTO_OPEN_ORDER_PAGE.getType())) {
                    String aid = aweme.getAid();
                    if (str2 != null && str2.length() != 0 && aid != null && aid.length() != 0) {
                        AutoOpenAnnieXCardMonitor.LIZ.put(str2, aid);
                    }
                }
            }
            String[] strArr = EntBillSchemaKeyWords.LIZ;
            if (EntBillSchemaKeyWords.LIZ((String) objectRef.element) && ((PlayletInnerUseAnniexCardExperment.LIZIZ(str3) || PlayletInnerEntBillUsePopupInject.LIZ(str3)) && (context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (openAnnieXCardVM = (OpenAnnieXCardVM) ViewModelProviders.of(fragmentActivity).get(OpenAnnieXCardVM.class)) != null && openAnnieXCardVM.e)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("use flow open ent_bill, event_type=");
                sb.append(str3);
                ALog.i("PaymentRouter", StringBuilderCache.release(sb));
                if (openAnnieXCardVM != null) {
                    openAnnieXCardVM.Yk1(new C1573880qwx((String) objectRef.element, context, str, map, monitorExtra, aweme, absOpenResultCallback, str2));
                    return;
                }
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("use smart router open, is_ent_bill_schema:");
            sb2.append(EntBillSchemaKeyWords.LIZ((String) objectRef.element));
            sb2.append(", event_type=");
            sb2.append(str3);
            ALog.i("PaymentRouter", StringBuilderCache.release(sb2));
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, (String) objectRef.element);
            smartRouteBuildRoute.withCallback(new AbsOpenResultCallback() { // from class: X.0u5Q
                @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                public final void onSuccess() {
                    super.onSuccess();
                    AbsOpenResultCallback absOpenResultCallback2 = absOpenResultCallback;
                    if (absOpenResultCallback2 != null) {
                        absOpenResultCallback2.onSuccess();
                    }
                    Context context2 = context;
                    if (context2 != null) {
                        DialogShowingManager.Companion.getInstance(context2).setPaymentPayDialogShowing(true);
                    }
                }

                @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                public final void onActionResult(Object obj2) {
                    super.onActionResult(obj2);
                    AbsOpenResultCallback absOpenResultCallback2 = absOpenResultCallback;
                    if (absOpenResultCallback2 != null) {
                        absOpenResultCallback2.onActionResult(obj2);
                    }
                }

                @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                public final void onMissed(String str4) {
                    super.onMissed(str4);
                    AbsOpenResultCallback absOpenResultCallback2 = absOpenResultCallback;
                    if (absOpenResultCallback2 != null) {
                        absOpenResultCallback2.onMissed(str4);
                    }
                }

                @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                public final void onFail(String str4, String str5) throws JSONException {
                    String str6;
                    if (Intrinsics.areEqual(objectRef.element, str4)) {
                        HashMap<String, String> map2 = monitorExtra;
                        String str7 = "";
                        if (str5 == null) {
                            str6 = "";
                        } else {
                            str6 = str5;
                        }
                        map2.put("error_desc", str6);
                        monitorExtra.put("buy_schema", objectRef.element);
                        C1694070u4o.LJ(monitorExtra, 1, 101, 3);
                        Lazy lazy = PaymentTeaPerformance.LIZ;
                        String str8 = str2;
                        if (str5 != null) {
                            str7 = str5;
                        }
                        PaymentTeaPerformance.LJ(1001, str8, str7);
                        AbsOpenResultCallback absOpenResultCallback2 = absOpenResultCallback;
                        if (absOpenResultCallback2 != null) {
                            absOpenResultCallback2.onFail(str4, str5);
                        }
                        Context context2 = context;
                        if (context2 != null) {
                            DialogShowingManager.Companion.getInstance(context2).setPaymentPayDialogShowing(false);
                        }
                    }
                    EntertainmentPerformanceImpl.LJFF().LIZJ(ApmOpState.OPEN_LYNX_VIEW, null);
                }
            });
            smartRouteBuildRoute.open();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(android.content.Context r12, com.ss.android.ugc.aweme.feed.model.Aweme r13, java.lang.String r14, java.lang.String r15, java.util.HashMap r16, java.util.HashMap r17, java.util.Map r18) {
        /*
            Method dump skipped, instructions count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1694440u5P.LIZ(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String, java.util.HashMap, java.util.HashMap, java.util.Map):java.lang.String");
    }
}
