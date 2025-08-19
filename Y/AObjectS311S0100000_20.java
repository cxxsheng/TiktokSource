package Y;

import X.C0XEW;
import X.C0XEX;
import X.C0XK5;
import X.C1517805q9;
import X.C374370EfI;
import X.C383960Eul;
import X.C383970Eum;
import X.C824500WFx;
import X.C832570Wea;
import X.C847670X7a;
import X.C847750X7i;
import X.C855740Xar;
import android.content.Context;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.application.AwemeApplicationImpl;
import com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class AObjectS311S0100000_20 implements Function1 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public AObjectS311S0100000_20(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$1(AObjectS311S0100000_20 aObjectS311S0100000_20, Object obj) {
        Function1 function1 = (Function1) aObjectS311S0100000_20.l0;
        C824500WFx it = (C824500WFx) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new C824500WFx(it.LIZ, it.LIZIZ, it.LIZJ));
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS311S0100000_20 aObjectS311S0100000_20, Object obj) {
        Context context = (Context) aObjectS311S0100000_20.l0;
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new AObjectS500S0100000_20(context, 4));
        return callScope.onDefault(new AObjectS500S0100000_20(context, 5));
    }

    public static final Object invoke$5(AObjectS311S0100000_20 aObjectS311S0100000_20, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(5, new ARunnableS356S0100000_20((Set) aObjectS311S0100000_20.l0, 11));
        return callScope.onDefault(new ARunnableS152S0000000_20(1));
    }

    public static final Object invoke$6(AObjectS311S0100000_20 aObjectS311S0100000_20, Object obj) {
        Context context = (Context) aObjectS311S0100000_20.l0;
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new ARunnableS351S0100000_15(context, 19));
        return callScope.onDefault(new ARunnableS351S0100000_15(context, 20));
    }

    public static final Object invoke$4(AObjectS311S0100000_20 aObjectS311S0100000_20, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue()) {
            if (EzHomePage.getBottomTabAbility() != null && !C1517805q9.LIZ()) {
                EzHomePage.getBottomTabAbility().QO0(null);
            }
        } else if (EzHomePage.getBottomTabAbility() != null) {
            EzHomePage.getBottomTabAbility().xZ0(null);
        }
        C855740Xar c855740Xar = C855740Xar.LIZ;
        String strA4 = ((SettingCommonProtocolActivity) aObjectS311S0100000_20.l0).a4();
        boolean zBooleanValue = bool.booleanValue();
        c855740Xar.getClass();
        C855740Xar.LIZ(strA4, zBooleanValue);
        return null;
    }

    public static final Object invoke$2(AObjectS311S0100000_20 aObjectS311S0100000_20, Object obj) {
        AwemeApplicationImpl awemeApplicationImpl = (AwemeApplicationImpl) aObjectS311S0100000_20.l0;
        CallScope callScope = (CallScope) obj;
        awemeApplicationImpl.getClass();
        List listEmptyList = Collections.emptyList();
        Map mapEmptyMap = Collections.emptyMap();
        String[] strArr = {"com.amap.api.location.APSService", "com.minigame.merge.miniapphost.placeholder.MiniappService0", "com.ss.android.ugc.aweme.impl.ListenMainProcessService", "com.bytedance.common.process.service.CrossProcessServiceForPush", "com.bytedance.common.process.service.CrossProcessServiceForMain", "com.bytedance.common.wschannel.server.WsChannelService", "com.aweme.storage.CompatJobService", "com.ss.android.ugc.aweme.process.ListenerMainProcessExitService", "com.ss.android.message.NotifyService", "com.ss.android.message.log.LogService", "com.ss.android.ugc.aweme.impl.downgrade.notice.MainProcessWsChannelService"};
        ArrayList arrayList = new ArrayList(11);
        int i = 0;
        do {
            String str = strArr[i];
            Objects.requireNonNull(str);
            arrayList.add(str);
            i++;
        } while (i < 11);
        return callScope.onDefault(new ARunnableS157S0200000_20(awemeApplicationImpl, new C832570Wea(true, true, 120000L, false, listEmptyList, mapEmptyMap, Collections.unmodifiableList(arrayList)), 4));
    }

    public static final Object invoke$0(AObjectS311S0100000_20 aObjectS311S0100000_20, Object obj) {
        EzPagingEvent ezPagingEvent = (EzPagingEvent) aObjectS311S0100000_20.l0;
        C374370EfI setState = (C374370EfI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (ezPagingEvent instanceof C383970Eum) {
            int i = C847750X7i.LIZ[((C383970Eum) ezPagingEvent).LIZIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return C374370EfI.LIZ(setState, null, ezPagingEvent, false, false, true, false, false, 109);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return C374370EfI.LIZ(setState, null, ezPagingEvent, false, true, false, false, false, 117);
            }
            return C374370EfI.LIZ(setState, null, ezPagingEvent, true, false, false, false, false, BuildConfig.VERSION_CODE);
        }
        if (ezPagingEvent instanceof EzPagingEvent.Success.Refresh) {
            EzPagingEvent.Success.Refresh refresh = (EzPagingEvent.Success.Refresh) ezPagingEvent;
            return C374370EfI.LIZ(setState, refresh.getData(), refresh, false, false, false, refresh.LJ, refresh.LIZLLL, 24);
        }
        if (ezPagingEvent instanceof C0XEX) {
            C0XEX c0xex = (C0XEX) ezPagingEvent;
            return C374370EfI.LIZ(setState, c0xex.getData(), ezPagingEvent, false, false, false, c0xex.LIZLLL, false, 84);
        }
        if (ezPagingEvent instanceof C0XEW) {
            C0XEW c0xew = (C0XEW) ezPagingEvent;
            return C374370EfI.LIZ(setState, c0xew.getData(), ezPagingEvent, false, false, false, false, c0xew.LIZLLL, 44);
        }
        if (ezPagingEvent instanceof C383960Eul) {
            return C374370EfI.LIZ(setState, null, ezPagingEvent, false, false, false, false, false, 97);
        }
        if (ezPagingEvent instanceof C0XK5) {
            return C374370EfI.LIZ(setState, ((C0XK5) ezPagingEvent).LIZIZ, ezPagingEvent, false, false, false, false, false, 124);
        }
        if (ezPagingEvent instanceof C847670X7a) {
            throw new RuntimeException("Undefined PagingEvent is only for init state in ListViewModel");
        }
        throw new NoWhenBranchMatchedException();
    }
}
