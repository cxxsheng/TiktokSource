package X;

import Y.AConsumerS136S0100000_49;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.format.api.FormatApi;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveEngineServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS70S0100100_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dz6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2277891Dz6 extends AbstractC2237801CbX {
    public final FormatLiveServiceLogic LIZIZ;
    public final FormatLiveEngineServiceLogic LIZJ;
    public final FormatLiveLogServiceLogic LIZLLL;
    public final Context LJ;
    public Disposable LJFF;

    @Override // X.AbstractC2237801CbX
    public final void LIZ(Map<String, ? extends Object> map) {
        String value;
        String value2;
        String value3;
        String value4;
        FragmentActivity fragmentActivity;
        InterfaceC1702506eq interfaceC1702506eq;
        String str;
        InterfaceC1702306eo<String> interfaceC1702306eoUl1;
        InterfaceC1702306eo<String> interfaceC1702306eoNl1;
        InterfaceC1702306eo<String> interfaceC1702306eoMl1;
        InterfaceC1702306eo<String> interfaceC1702306eoZl1;
        Disposable disposable = this.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        C2277931DzA c2277931DzA = this.LIZIZ.c;
        if (c2277931DzA != null && C2277361DyF.LIZJ(c2277931DzA)) {
            FormatUtil.LJIIZILJ("1vN房间，不请求play detail信息");
            return;
        }
        FormatUtil.LJIIZILJ("开始请求房间Detail信息");
        C2277931DzA c2277931DzA2 = this.LIZIZ.c;
        String str2 = "";
        if (c2277931DzA2 == null || (interfaceC1702306eoZl1 = c2277931DzA2.zl1()) == null || (value = interfaceC1702306eoZl1.getValue()) == null) {
            value = "";
        }
        C2277931DzA c2277931DzA3 = this.LIZIZ.c;
        if (c2277931DzA3 == null || (interfaceC1702306eoMl1 = c2277931DzA3.ml1()) == null || (value2 = interfaceC1702306eoMl1.getValue()) == null) {
            value2 = "";
        }
        C2277931DzA c2277931DzA4 = this.LIZIZ.c;
        if (c2277931DzA4 == null || (interfaceC1702306eoNl1 = c2277931DzA4.nl1()) == null || (value3 = interfaceC1702306eoNl1.getValue()) == null) {
            value3 = "";
        }
        C2277931DzA c2277931DzA5 = this.LIZIZ.c;
        if (c2277931DzA5 == null || (interfaceC1702306eoUl1 = c2277931DzA5.ul1()) == null || (value4 = interfaceC1702306eoUl1.getValue()) == null) {
            value4 = "";
        }
        C2277931DzA c2277931DzA6 = this.LIZIZ.c;
        if (c2277931DzA6 != null && (interfaceC1702506eq = (InterfaceC1702506eq) c2277931DzA6.k.LIZ(c2277931DzA6, C2277931DzA.L1[9])) != null && (str = (String) interfaceC1702506eq.getValue()) != null) {
            str2 = str;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        FormatLiveLogServiceLogic formatLiveLogServiceLogic = this.LIZLLL;
        if (formatLiveLogServiceLogic != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "/webcast/format/avatar_live/get_play_detail");
            formatLiveLogServiceLogic.LJIJI("format_live_tech_request_common", linkedHashMap);
        }
        FormatApi formatApi = C2277901Dz7.LIZ;
        Observable observableLIZJ = C2277901Dz7.LIZJ(new C2271251DoO(value, value2, value3, value4, str2));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Observable observableCompose = observableLIZJ.compose(new C945080aal());
        Context context = this.LJ;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        this.LJFF = ((InterfaceC918970Zue) observableCompose.as(C1634230sWI.LJ(fragmentActivity))).LIZJ(new AConsumerS136S0100000_49((Function1) new ALambdaS70S0100100_49(this, jCurrentTimeMillis, 2), 31), new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 71), 31));
    }

    public C2277891Dz6(InterfaceC2277881Dz5 formatLifecycleDispatcher, FormatLiveServiceLogic formatLiveServiceLogic, FormatLiveEngineServiceLogic formatLiveEngineServiceLogic, FormatLiveLogServiceLogic formatLiveLogServiceLogic, Context context) {
        Intrinsics.checkNotNullParameter(formatLifecycleDispatcher, "formatLifecycleDispatcher");
        Intrinsics.checkNotNullParameter(formatLiveServiceLogic, "formatLiveServiceLogic");
        Intrinsics.checkNotNullParameter(formatLiveEngineServiceLogic, "formatLiveEngineServiceLogic");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = formatLiveServiceLogic;
        this.LIZJ = formatLiveEngineServiceLogic;
        this.LIZLLL = formatLiveLogServiceLogic;
        this.LJ = context;
    }
}
