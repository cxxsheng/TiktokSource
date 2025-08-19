package Y;

import X.C1576430r14;
import X.C1578240r3z;
import X.C1578250r40;
import X.C1584160rDX;
import X.C1591080rOh;
import X.C1591280rP1;
import X.C1604100rjh;
import X.InterfaceC1576300r0r;
import X.InterfaceC1593240rSB;
import X.InterfaceC1604430rkE;
import X.InterfaceC918970Zue;
import X.ViewOnClickListenerC1575330qzI;
import X.ViewOnClickListenerC1603730rj6;
import android.graphics.Bitmap;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IOfficialChannelForAnchorMessage;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.livesdk.event.SendBarrageEvent;
import com.bytedance.android.livesdk.event.SendCommentResult;
import com.bytedance.android.livesdk.event.SendOGCFixedEmojiEvent;
import com.bytedance.android.livesdk.event.SendSubscribeEmojiEvent;
import com.bytedance.android.livesdk.event.SendTextEvent;
import com.bytedance.android.livesdk.gift.guide.GiftGuideDialog;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;

/* loaded from: classes27.dex */
public class AConsumerS283S0200000_32 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void accept$10(AConsumerS283S0200000_32 aConsumerS283S0200000_32, Object obj) {
        ((GiftGuideDialog) aConsumerS283S0200000_32.l0).lambda$onCreate$0((SpannableString) aConsumerS283S0200000_32.l1, (Bitmap) obj);
    }

    public static final void accept$9(AConsumerS283S0200000_32 aConsumerS283S0200000_32, Object obj) {
        ((GiftGuideDialog) aConsumerS283S0200000_32.l0).lambda$onCreate$1((SpannableString) aConsumerS283S0200000_32.l1, (Throwable) obj);
    }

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
            case 10:
                accept$10(this, obj);
                break;
        }
    }

    public static final void accept$1(AConsumerS283S0200000_32 aConsumerS283S0200000_32, Object obj) {
        ViewOnClickListenerC1575330qzI viewOnClickListenerC1575330qzI = (ViewOnClickListenerC1575330qzI) aConsumerS283S0200000_32.l0;
        Long l = (Long) aConsumerS283S0200000_32.l1;
        viewOnClickListenerC1575330qzI.getClass();
        viewOnClickListenerC1575330qzI.ai(l, ((C1584160rDX) obj).LIZ);
    }

    public static final void accept$7(AConsumerS283S0200000_32 aConsumerS283S0200000_32, Object obj) {
        InterfaceC1593240rSB interfaceC1593240rSB = ((C1604100rjh) ((InterfaceC1604430rkE) aConsumerS283S0200000_32.l0)).LIZIZ;
        if (interfaceC1593240rSB != null) {
            ((ViewOnClickListenerC1603730rj6) interfaceC1593240rSB).LIZ((BaseEnterUserMessage) aConsumerS283S0200000_32.l1);
        }
    }

    public static final void accept$3(AConsumerS283S0200000_32 aConsumerS283S0200000_32, Object obj) {
        C1576430r14 c1576430r14 = (C1576430r14) aConsumerS283S0200000_32.l0;
        SendOGCFixedEmojiEvent sendOGCFixedEmojiEvent = (SendOGCFixedEmojiEvent) aConsumerS283S0200000_32.l1;
        Throwable th = (Throwable) obj;
        c1576430r14.getClass();
        c1576430r14.LJJJJLI(sendOGCFixedEmojiEvent.getEmojiId(), 0L, th, false);
        C1578240r3z.LJ("subscribe", th.getMessage(), th);
        C1578250r40.LJ("ogc_fixed", "network error", th);
        if (c1576430r14.getViewInterface() != 0 && (th instanceof Exception)) {
            ((InterfaceC1576300r0r) c1576430r14.getViewInterface()).gU0((Exception) th);
        }
    }

    public static final void accept$2(AConsumerS283S0200000_32 aConsumerS283S0200000_32, Object obj) {
        C1576430r14 c1576430r14 = (C1576430r14) aConsumerS283S0200000_32.l0;
        SendBarrageEvent sendBarrageEvent = (SendBarrageEvent) aConsumerS283S0200000_32.l1;
        Throwable th = (Throwable) obj;
        c1576430r14.getClass();
        C1578240r3z.LJ("admin", th.getMessage(), th);
        C1578250r40.LJ("admin", "network error", th);
        RxBus.LIZJ().LIZ(new SendCommentResult(sendBarrageEvent, false));
        c1576430r14.c = true;
        if (c1576430r14.getViewInterface() != 0 && (th instanceof Exception)) {
            ((InterfaceC1576300r0r) c1576430r14.getViewInterface()).Tr0((Exception) th, sendBarrageEvent);
        }
    }

    public static final void accept$4(AConsumerS283S0200000_32 aConsumerS283S0200000_32, Object obj) {
        C1576430r14 c1576430r14 = (C1576430r14) aConsumerS283S0200000_32.l0;
        SendSubscribeEmojiEvent sendSubscribeEmojiEvent = (SendSubscribeEmojiEvent) aConsumerS283S0200000_32.l1;
        Throwable th = (Throwable) obj;
        c1576430r14.getClass();
        c1576430r14.LJJJJLI(sendSubscribeEmojiEvent.getEmojiId(), 0L, th, false);
        C1578240r3z.LJ("subscribe", th.getMessage(), th);
        C1578250r40.LJ("subscribe", "network error", th);
        RxBus.LIZJ().LIZ(new SendCommentResult(sendSubscribeEmojiEvent, false));
        if (c1576430r14.getViewInterface() != 0 && (th instanceof Exception)) {
            ((InterfaceC1576300r0r) c1576430r14.getViewInterface()).gU0((Exception) th);
        }
    }

    public static final void accept$5(AConsumerS283S0200000_32 aConsumerS283S0200000_32, Object obj) {
        C1576430r14 c1576430r14 = (C1576430r14) aConsumerS283S0200000_32.l0;
        SendTextEvent sendTextEvent = (SendTextEvent) aConsumerS283S0200000_32.l1;
        Throwable th = (Throwable) obj;
        c1576430r14.getClass();
        C1578240r3z.LJ(UGCMonitor.EVENT_COMMENT, th.getMessage(), th);
        C1578250r40.LJ(UGCMonitor.EVENT_COMMENT, th.getMessage(), th);
        RxBus.LIZJ().LIZ(new SendCommentResult(sendTextEvent, false));
        c1576430r14.d = true;
        if (c1576430r14.getViewInterface() != 0 && (th instanceof Exception)) {
            ((InterfaceC1576300r0r) c1576430r14.getViewInterface()).e8((Exception) th);
        }
    }

    public static final void accept$6(AConsumerS283S0200000_32 aConsumerS283S0200000_32, Object obj) {
        C1576430r14 c1576430r14 = (C1576430r14) aConsumerS283S0200000_32.l0;
        SendBarrageEvent sendBarrageEvent = (SendBarrageEvent) aConsumerS283S0200000_32.l1;
        Throwable th = (Throwable) obj;
        c1576430r14.getClass();
        c1576430r14.LJJJJLL(0L, false, sendBarrageEvent.getStyle(), th);
        C1578240r3z.LJ("privilege", th.getMessage(), th);
        C1578250r40.LJ("privilege", "network error", th);
        RxBus.LIZJ().LIZ(new SendCommentResult(sendBarrageEvent, false));
        c1576430r14.c = true;
        if (c1576430r14.getViewInterface() != 0 && (th instanceof Exception)) {
            ((InterfaceC1576300r0r) c1576430r14.getViewInterface()).Tr0((Exception) th, sendBarrageEvent);
        }
    }

    public static final void accept$8(AConsumerS283S0200000_32 aConsumerS283S0200000_32, Object obj) {
        TextMessageWidget textMessageWidget = (TextMessageWidget) aConsumerS283S0200000_32.l0;
        IOfficialChannelForAnchorMessage iOfficialChannelForAnchorMessage = (IOfficialChannelForAnchorMessage) aConsumerS283S0200000_32.l1;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(textMessageWidget.context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(textMessageWidget.k);
        View viewInflate = layoutInflaterFrom.inflate(R.layout.__res_0x7f0d4124, textMessageWidget.k);
        int i = C1591080rOh.b;
        TextView textViewLIZ = C1591280rP1.LIZ(iOfficialChannelForAnchorMessage, viewInflate);
        textMessageWidget.k.setVisibility(0);
        ObservableCompat observableCompat = ObservableCompat.LIZ;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        observableCompat.getClass();
        ((InterfaceC918970Zue) ObservableCompat.LIZJ(1L, timeUnit).take(61L).map(new AFunctionS232S0000000_19(4)).observeOn(AndroidSchedulers.mainThread()).as(textMessageWidget.autoDispose())).LIZJ(new AConsumerS276S0200000_19(textMessageWidget, textViewLIZ, 0), new AConsumerS106S0100000_19(textMessageWidget, 20));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void accept$0(Y.AConsumerS283S0200000_32 r6, java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AConsumerS283S0200000_32.accept$0(Y.AConsumerS283S0200000_32, java.lang.Object):void");
    }

    public AConsumerS283S0200000_32(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
