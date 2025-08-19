package Y;

import X.C1891780zDh;
import X.C18IZ;
import X.C18J8;
import X.C18JV;
import X.C19917912pi;
import X.C21302618Ib;
import X.C21303418Ij;
import X.C21304218Ir;
import X.C21304818Ix;
import X.C21305618Jf;
import X.C21306118Jk;
import X.C21306418Jn;
import X.InterfaceC21302218Hx;
import X.InterfaceC21302418Hz;
import X.InterfaceC21303918Io;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.bridge.method.abs.CreateCalendarEventResultModel;
import com.bytedance.android.annie.bridge.method.abs.DeleteCalendarEventResultModel;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ad.feed.mask.AppointmentLayoutDelegate;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes40.dex */
public class AConsumerS289S0200000_44 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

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
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
            case 6:
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
            case 8:
                accept$8(this, obj);
                break;
            case 9:
                accept$9(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS289S0200000_44 aConsumerS289S0200000_44, Object obj) {
        C21305618Jf c21305618Jf = (C21305618Jf) aConsumerS289S0200000_44.l0;
        CreateCalendarEventResultModel createCalendarEventResultModel = new CreateCalendarEventResultModel();
        C18JV c18jv = (C18JV) aConsumerS289S0200000_44.l1;
        createCalendarEventResultModel.LIZ(CreateCalendarEventResultModel.Code.Failed);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete calendar event failed. error msg = ");
        sb.append(((Throwable) obj).getMessage());
        sb.append(", request id = ");
        sb.append(c18jv.LIZLLL());
        createCalendarEventResultModel.LIZIZ(StringBuilderCache.release(sb));
        c21305618Jf.finishWithResult(createCalendarEventResultModel);
    }

    public static final void accept$1(AConsumerS289S0200000_44 aConsumerS289S0200000_44, Object obj) {
        C21306118Jk c21306118Jk = (C21306118Jk) aConsumerS289S0200000_44.l0;
        DeleteCalendarEventResultModel deleteCalendarEventResultModel = new DeleteCalendarEventResultModel();
        C21306418Jn c21306418Jn = (C21306418Jn) aConsumerS289S0200000_44.l1;
        deleteCalendarEventResultModel.LIZ(DeleteCalendarEventResultModel.Code.Failed);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete calendar with unknown failure. id = ");
        sb.append(c21306418Jn.LIZ());
        sb.append(" , error msg = ");
        sb.append(((Throwable) obj).getMessage());
        deleteCalendarEventResultModel.LIZIZ(StringBuilderCache.release(sb));
        c21306118Jk.finishWithResult(deleteCalendarEventResultModel);
    }

    public static final void accept$2(AConsumerS289S0200000_44 aConsumerS289S0200000_44, Object obj) {
        String appointmentFailToast;
        Throwable th = (Throwable) obj;
        ((Ref.BooleanRef) aConsumerS289S0200000_44.l0).element = false;
        Context contextLIZ = C1891780zDh.LIZ();
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(((AppointmentLayoutDelegate) aConsumerS289S0200000_44.l1).d);
        if (awemeRawAdLIZIZ != null) {
            appointmentFailToast = awemeRawAdLIZIZ.getAppointmentFailToast();
        } else {
            appointmentFailToast = null;
        }
        DmtToast.makeNeutralToast(contextLIZ, appointmentFailToast).show();
        if (th != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static final void accept$3(AConsumerS289S0200000_44 aConsumerS289S0200000_44, Object obj) {
        String appointmentFailToast;
        Throwable th = (Throwable) obj;
        ((Ref.BooleanRef) aConsumerS289S0200000_44.l0).element = false;
        Context contextLIZ = C1891780zDh.LIZ();
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(((AppointmentLayoutDelegate) aConsumerS289S0200000_44.l1).d);
        if (awemeRawAdLIZIZ != null) {
            appointmentFailToast = awemeRawAdLIZIZ.getAppointmentFailToast();
        } else {
            appointmentFailToast = null;
        }
        DmtToast.makeNeutralToast(contextLIZ, appointmentFailToast).show();
        if (th != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static final void accept$4(AConsumerS289S0200000_44 aConsumerS289S0200000_44, Object obj) {
        CalendarErrorCode calendarErrorCode = (CalendarErrorCode) obj;
        if (calendarErrorCode == CalendarErrorCode.Success) {
            ((C18IZ) aConsumerS289S0200000_44.l0).LIZ(new C19917912pi(), "create calendar success!");
        } else {
            ALog.w(((C21302618Ib) aConsumerS289S0200000_44.l1).a, "create calendar failed!");
            ((C18IZ) aConsumerS289S0200000_44.l0).onFailure(calendarErrorCode.getValue(), "create calendar failed!");
        }
    }

    public static final void accept$5(AConsumerS289S0200000_44 aConsumerS289S0200000_44, Object obj) {
        C18IZ c18iz = (C18IZ) aConsumerS289S0200000_44.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete calendar event failed. error msg = ");
        sb.append(((Throwable) obj).getMessage());
        sb.append(", request id = ");
        sb.append(((C21304818Ix) aConsumerS289S0200000_44.l1).LIZ);
        c18iz.onFailure(0, StringBuilderCache.release(sb));
    }

    public static final void accept$6(AConsumerS289S0200000_44 aConsumerS289S0200000_44, Object obj) {
        InterfaceC21303918Io interfaceC21303918Io = (InterfaceC21303918Io) aConsumerS289S0200000_44.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete calendar with unknown failure. id = ");
        sb.append(((C21304218Ir) aConsumerS289S0200000_44.l1).LIZ());
        sb.append(" , error msg = ");
        sb.append(((Throwable) obj).getMessage());
        interfaceC21303918Io.onFailure(0, StringBuilderCache.release(sb));
    }

    public static final void accept$7(AConsumerS289S0200000_44 aConsumerS289S0200000_44, Object obj) {
        CalendarErrorCode calendarErrorCode = (CalendarErrorCode) obj;
        if (calendarErrorCode == CalendarErrorCode.Success) {
            ((CompletionBlock) aConsumerS289S0200000_44.l0).onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC21302418Hz.class)), "create calendar success!");
        } else {
            ALog.w(((C21303418Ij) aConsumerS289S0200000_44.l1).d, "create calendar failed!");
            CompletionBlock.DefaultImpls.onFailure$default((CompletionBlock) aConsumerS289S0200000_44.l0, calendarErrorCode.getValue(), "create calendar failed!", null, 4, null);
        }
    }

    public static final void accept$8(AConsumerS289S0200000_44 aConsumerS289S0200000_44, Object obj) {
        CompletionBlock completionBlock = (CompletionBlock) aConsumerS289S0200000_44.l0;
        int value = CalendarErrorCode.Failed.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete calendar event failed. error msg = ");
        sb.append(((Throwable) obj).getMessage());
        sb.append(", request id = ");
        sb.append(((C18J8) aConsumerS289S0200000_44.l1).getIdentifier());
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, value, StringBuilderCache.release(sb), null, 4, null);
    }

    public static final void accept$9(AConsumerS289S0200000_44 aConsumerS289S0200000_44, Object obj) {
        CompletionBlock completionBlock = (CompletionBlock) aConsumerS289S0200000_44.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete calendar with unknown failure. id = ");
        sb.append(((InterfaceC21302218Hx) aConsumerS289S0200000_44.l1).getIdentifier());
        sb.append(" , error msg = ");
        sb.append(((Throwable) obj).getMessage());
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, StringBuilderCache.release(sb), null, 4, null);
    }

    public AConsumerS289S0200000_44(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
