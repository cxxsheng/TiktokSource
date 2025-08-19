package Y;

import X.C0YUX;
import X.C1565780qjt;
import X.C1565790qju;
import X.C1891780zDh;
import X.C18JV;
import X.C21305618Jf;
import android.content.ContentResolver;
import android.content.Context;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.feed.mask.AppointmentLayoutDelegate;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.live.model.appoint.LiveCancelAppointmentResp;
import com.ss.android.ugc.aweme.live.model.appoint.LiveMakeAppointmentResp;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes40.dex */
public class AConsumerS147S0300000_44 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS147S0300000_44 aConsumerS147S0300000_44, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            C21305618Jf c21305618Jf = (C21305618Jf) aConsumerS147S0300000_44.l0;
            C18JV c18jv = (C18JV) aConsumerS147S0300000_44.l1;
            ContentResolver contentResolver = (ContentResolver) aConsumerS147S0300000_44.l2;
            c21305618Jf.getClass();
            Intrinsics.checkNotNullExpressionValue(Single.fromCallable(new ACallableS137S0200000_44(c18jv, contentResolver, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44(c21305618Jf, 2), new AConsumerS289S0200000_44(c21305618Jf, c18jv, 0)), "private fun updateAction…  })\n            })\n    }");
            return;
        }
        if (!Intrinsics.areEqual(obj, Boolean.FALSE)) {
            return;
        }
        C21305618Jf c21305618Jf2 = (C21305618Jf) aConsumerS147S0300000_44.l0;
        C18JV c18jv2 = (C18JV) aConsumerS147S0300000_44.l1;
        ContentResolver contentResolver2 = (ContentResolver) aConsumerS147S0300000_44.l2;
        c21305618Jf2.getClass();
        Intrinsics.checkNotNullExpressionValue(Single.fromCallable(new ACallableS137S0200000_44(c18jv2, contentResolver2, 0)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS131S0100000_44(c21305618Jf2, 0), new AConsumerS131S0100000_44(c21305618Jf2, 1)), "private fun createAction… })\n\n            })\n    }");
    }

    public static final void accept$1(AConsumerS147S0300000_44 aConsumerS147S0300000_44, Object obj) {
        C1565780qjt c1565780qjtLJJLIIIJLJLI;
        String liveGroupId;
        String learnMoreBgColor;
        LiveCancelAppointmentResp liveCancelAppointmentResp = (LiveCancelAppointmentResp) obj;
        ((Ref.BooleanRef) aConsumerS147S0300000_44.l0).element = false;
        if (liveCancelAppointmentResp != null && (c1565780qjtLJJLIIIJLJLI = liveCancelAppointmentResp.LJJLIIIJLJLI()) != null) {
            AppointmentLayoutDelegate appointmentLayoutDelegate = (AppointmentLayoutDelegate) aConsumerS147S0300000_44.l1;
            AwemeRawAd awemeRawAd = (AwemeRawAd) aConsumerS147S0300000_44.l2;
            Integer numLIZ = c1565780qjtLJJLIIIJLJLI.LIZ();
            String appointmentFailToast = null;
            lValueOf = null;
            Long lValueOf = null;
            if (numLIZ != null && numLIZ.intValue() == 1) {
                DmtToast.makeNeutralToast(C1891780zDh.LIZ(), appointmentLayoutDelegate.u).show();
                TextView textViewLJIIL = appointmentLayoutDelegate.LJIIL();
                if (textViewLJIIL != null) {
                    textViewLJIIL.setText(appointmentLayoutDelegate.r);
                }
                TextView textViewLJIIL2 = appointmentLayoutDelegate.LJIIL();
                if (textViewLJIIL2 != null) {
                    if (awemeRawAd != null) {
                        learnMoreBgColor = awemeRawAd.getLearnMoreBgColor();
                    } else {
                        learnMoreBgColor = null;
                    }
                    textViewLJIIL2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(learnMoreBgColor));
                }
                appointmentLayoutDelegate.n = Boolean.FALSE;
                if (awemeRawAd != null) {
                    awemeRawAd.setAppointmentStatus(false);
                }
                if (appointmentLayoutDelegate.s - 1 >= 100) {
                    TextView textView = appointmentLayoutDelegate.p;
                    if (textView != null) {
                        textView.setVisibility(0);
                    }
                    TextView textView2 = appointmentLayoutDelegate.p;
                    if (textView2 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(appointmentLayoutDelegate.s - 1);
                        sb.append("人已预约");
                        textView2.setText(StringBuilderCache.release(sb));
                    }
                    appointmentLayoutDelegate.s--;
                }
                Boolean bool = appointmentLayoutDelegate.n;
                Intrinsics.checkNotNull(bool);
                boolean zBooleanValue = bool.booleanValue();
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(appointmentLayoutDelegate.d);
                if (awemeRawAdLIZIZ != null && (liveGroupId = awemeRawAdLIZIZ.getLiveGroupId()) != null) {
                    lValueOf = Long.valueOf(Long.parseLong(liveGroupId));
                }
                Intrinsics.checkNotNull(lValueOf);
                EventBusWrapper.post(new C0YUX(zBooleanValue, lValueOf.longValue()));
                return;
            }
            Context contextLIZ = C1891780zDh.LIZ();
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(appointmentLayoutDelegate.d);
            if (awemeRawAdLIZIZ2 != null) {
                appointmentFailToast = awemeRawAdLIZIZ2.getAppointmentFailToast();
            }
            DmtToast.makeNeutralToast(contextLIZ, appointmentFailToast).show();
        }
    }

    public static final void accept$2(AConsumerS147S0300000_44 aConsumerS147S0300000_44, Object obj) {
        C1565790qju c1565790qjuLJJLIIIJLJLI;
        String liveGroupId;
        String clickedButtonColor;
        LiveMakeAppointmentResp liveMakeAppointmentResp = (LiveMakeAppointmentResp) obj;
        ((Ref.BooleanRef) aConsumerS147S0300000_44.l0).element = false;
        if (liveMakeAppointmentResp != null && (c1565790qjuLJJLIIIJLJLI = liveMakeAppointmentResp.LJJLIIIJLJLI()) != null) {
            AppointmentLayoutDelegate appointmentLayoutDelegate = (AppointmentLayoutDelegate) aConsumerS147S0300000_44.l1;
            AwemeRawAd awemeRawAd = (AwemeRawAd) aConsumerS147S0300000_44.l2;
            Integer numLIZ = c1565790qjuLJJLIIIJLJLI.LIZ();
            String appointmentFailToast = null;
            lValueOf = null;
            Long lValueOf = null;
            if (numLIZ != null && numLIZ.intValue() == 1) {
                DmtToast.makeNeutralToast(C1891780zDh.LIZ(), appointmentLayoutDelegate.f8496t).show();
                TextView textViewLJIIL = appointmentLayoutDelegate.LJIIL();
                if (textViewLJIIL != null) {
                    textViewLJIIL.setText(appointmentLayoutDelegate.q);
                }
                TextView textViewLJIIL2 = appointmentLayoutDelegate.LJIIL();
                if (textViewLJIIL2 != null) {
                    if (awemeRawAd != null) {
                        clickedButtonColor = awemeRawAd.getClickedButtonColor();
                    } else {
                        clickedButtonColor = null;
                    }
                    textViewLJIIL2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(clickedButtonColor));
                }
                appointmentLayoutDelegate.n = Boolean.TRUE;
                if (awemeRawAd != null) {
                    awemeRawAd.setAppointmentStatus(true);
                }
                if (appointmentLayoutDelegate.s >= 100) {
                    TextView textView = appointmentLayoutDelegate.p;
                    if (textView != null) {
                        textView.setVisibility(0);
                    }
                    TextView textView2 = appointmentLayoutDelegate.p;
                    if (textView2 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(appointmentLayoutDelegate.s + 1);
                        sb.append("人已预约");
                        textView2.setText(StringBuilderCache.release(sb));
                    }
                    appointmentLayoutDelegate.s++;
                }
                Boolean bool = appointmentLayoutDelegate.n;
                Intrinsics.checkNotNull(bool);
                boolean zBooleanValue = bool.booleanValue();
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(appointmentLayoutDelegate.d);
                if (awemeRawAdLIZIZ != null && (liveGroupId = awemeRawAdLIZIZ.getLiveGroupId()) != null) {
                    lValueOf = Long.valueOf(Long.parseLong(liveGroupId));
                }
                Intrinsics.checkNotNull(lValueOf);
                EventBusWrapper.post(new C0YUX(zBooleanValue, lValueOf.longValue()));
                return;
            }
            Context contextLIZ = C1891780zDh.LIZ();
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(appointmentLayoutDelegate.d);
            if (awemeRawAdLIZIZ2 != null) {
                appointmentFailToast = awemeRawAdLIZIZ2.getAppointmentFailToast();
            }
            DmtToast.makeNeutralToast(contextLIZ, appointmentFailToast).show();
        }
    }

    public AConsumerS147S0300000_44(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
