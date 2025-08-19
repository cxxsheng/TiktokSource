package Y;

import X.AbstractC660460Pof;
import X.C652510Pbq;
import X.C652710PcA;
import X.C653580PdZ;
import X.C660190PoE;
import X.C660540Pon;
import X.C660550Poo;
import X.C660560Pop;
import X.InterfaceC1162704Zy;
import android.content.DialogInterface;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes8.dex */
public class ACListenerS60S1200000_15 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$2(ACListenerS60S1200000_15 aCListenerS60S1200000_15, DialogInterface dialogInterface, int i) {
        AbstractC660460Pof abstractC660460Pof = C660190PoE.LIZLLL;
        if (abstractC660460Pof instanceof C660540Pon) {
            C660190PoE.LIZLLL = C660550Poo.LIZ;
        } else if (abstractC660460Pof instanceof C660560Pop) {
            C660190PoE.LIZLLL = C660550Poo.LIZ;
            ((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class)).cancelVideoPublish(C660190PoE.LJFF);
            ((Function3) aCListenerS60S1200000_15.l1).invoke(Boolean.FALSE, "cancel publish", "passive");
            ((Function2) aCListenerS60S1200000_15.l2).invoke(aCListenerS60S1200000_15.s0, 0L);
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$0(ACListenerS60S1200000_15 aCListenerS60S1200000_15, DialogInterface dialogInterface, int i) {
        MusicPanel value;
        ((Ref.BooleanRef) aCListenerS60S1200000_15.l1).element = true;
        dialogInterface.dismiss();
        String clickType = aCListenerS60S1200000_15.s0;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        HashMap map = new HashMap();
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
            C652710PcA.LJJIFFI(value, map);
            map.put("from_request_type", value.getFromRequestType());
        }
        String str = C652510Pbq.LIZ().f;
        if (str == null) {
            str = "";
        }
        map.put("click_page", str);
        map.put("click_type", clickType);
        map.put("sure_type", "sure");
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_toast_sure", map, IRoom.class);
        ((Function0) aCListenerS60S1200000_15.l2).invoke();
    }

    public static final void onClick$1(ACListenerS60S1200000_15 aCListenerS60S1200000_15, DialogInterface dialogInterface, int i) {
        MusicPanel value;
        ((Ref.BooleanRef) aCListenerS60S1200000_15.l1).element = true;
        String clickType = aCListenerS60S1200000_15.s0;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        HashMap map = new HashMap();
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
            C652710PcA.LJJIFFI(value, map);
            map.put("from_request_type", value.getFromRequestType());
        }
        String str = C652510Pbq.LIZ().f;
        if (str == null) {
            str = "";
        }
        map.put("click_page", str);
        map.put("click_type", clickType);
        map.put("sure_type", "cancel");
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_toast_sure", map, IRoom.class);
        dialogInterface.dismiss();
        Function0 function0 = (Function0) aCListenerS60S1200000_15.l2;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS60S1200000_15(Object obj, Function3<? super Boolean, ? super String, ? super String, Unit> function3, Function2<? super String, ? super Long, Unit> function2, String str) {
        this.$t = str;
        this.l1 = obj;
        this.l2 = function3;
        this.s0 = function2;
    }
}
