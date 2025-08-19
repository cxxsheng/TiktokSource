package com.bytedance.android.format.live.room.task;

import X.AbstractC2237801CbX;
import X.C12M5;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C2277901Dz7;
import X.C2277931DzA;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702306eo;
import X.InterfaceC2277881Dz5;
import X.InterfaceC918970Zue;
import Y.AConsumerS136S0100000_49;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.format.api.FormatApi;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.GetLiveRoomDataResponse;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes46.dex */
public final class GetFormatLiveRoomDataTask extends AbstractC2237801CbX {
    public final FormatLiveServiceLogic LIZIZ;
    public final FormatLiveLogServiceLogic LIZJ;
    public final Context LIZLLL;
    public boolean LJ;
    public final Long LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0aA4] */
    @Override // X.AbstractC2237801CbX
    public final void LIZ(Map<String, ? extends Object> map) {
        final String value;
        final String value2;
        final String value3;
        Observable<C12M5<GetLiveRoomDataResponse>> observableError;
        FragmentActivity fragmentActivity;
        InterfaceC1702306eo<String> interfaceC1702306eoZl1;
        String value4;
        InterfaceC1162204Zt<String> interfaceC1162204ZtFl1;
        InterfaceC1702306eo<String> interfaceC1702306eoNl1;
        InterfaceC1702306eo<String> interfaceC1702306eoMl1;
        if (this.LJ) {
            return;
        }
        this.LJ = true;
        C2277931DzA c2277931DzA = this.LIZIZ.c;
        final String str = "";
        if (c2277931DzA == null || (interfaceC1702306eoMl1 = c2277931DzA.ml1()) == null || (value = interfaceC1702306eoMl1.getValue()) == null) {
            value = "";
        }
        C2277931DzA c2277931DzA2 = this.LIZIZ.c;
        if (c2277931DzA2 == null || (interfaceC1702306eoNl1 = c2277931DzA2.nl1()) == null || (value2 = interfaceC1702306eoNl1.getValue()) == null) {
            value2 = "";
        }
        C2277931DzA c2277931DzA3 = this.LIZIZ.c;
        if (c2277931DzA3 == null || (interfaceC1162204ZtFl1 = c2277931DzA3.Fl1()) == null || (value3 = interfaceC1162204ZtFl1.getValue()) == null) {
            value3 = "";
        }
        C2277931DzA c2277931DzA4 = this.LIZIZ.c;
        if (c2277931DzA4 != null && (interfaceC1702306eoZl1 = c2277931DzA4.zl1()) != null && (value4 = interfaceC1702306eoZl1.getValue()) != null) {
            str = value4;
        }
        FormatLiveLogServiceLogic formatLiveLogServiceLogic = this.LIZJ;
        if (formatLiveLogServiceLogic != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "/webcast/format/avatar_live/get_live_room_data");
            formatLiveLogServiceLogic.LJIJI("format_live_tech_request_common", linkedHashMap);
        }
        FormatApi formatApi = C2277901Dz7.LIZ;
        ?? r1 = new Object(value3, value, value2, str) { // from class: X.0aA4

            @SerializedName("room_id")
            public final String LIZ;

            @SerializedName("enter_from")
            public final String LIZIZ;

            @SerializedName("enter_method")
            public final String LIZJ;

            @SerializedName("play_id")
            public final String LIZLLL;

            public final Object[] LIZ() {
                return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C928530aA4) {
                    return CheckNpe.checkEqual(((C928530aA4) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("GetLiveRoomDataRequest:%s,%s,%s,%s", LIZ());
            }

            {
                Intrinsics.checkNotNullParameter(value3, "roomId");
                Intrinsics.checkNotNullParameter(value, "enterFrom");
                Intrinsics.checkNotNullParameter(value2, "enterMethod");
                Intrinsics.checkNotNullParameter(str, "playId");
                this.LIZ = value3;
                this.LIZIZ = value;
                this.LIZJ = value2;
                this.LIZLLL = str;
            }
        };
        FormatApi formatApi2 = C2277901Dz7.LIZ;
        if (formatApi2 == 0 || (observableError = formatApi2.getFormatLiveRoomData(r1)) == null) {
            observableError = Observable.error(new IllegalStateException("formatApi is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Observable<R> observableCompose = observableError.compose(new C945080aal());
        Context context = this.LIZLLL;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        ((InterfaceC918970Zue) observableCompose.as(C1634230sWI.LJ(fragmentActivity))).LIZJ(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 72), 29), new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 73), 29));
    }

    public GetFormatLiveRoomDataTask(InterfaceC2277881Dz5 formatLifecycleDispatcher, FormatLiveServiceLogic formatLiveServiceLogic, FormatLiveLogServiceLogic formatLiveLogServiceLogic, Context context) {
        Long longOrNull;
        Intrinsics.checkNotNullParameter(formatLifecycleDispatcher, "formatLifecycleDispatcher");
        Intrinsics.checkNotNullParameter(formatLiveServiceLogic, "formatLiveServiceLogic");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = formatLiveServiceLogic;
        this.LIZJ = formatLiveLogServiceLogic;
        this.LIZLLL = context;
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        if (currentUserIdStr != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(currentUserIdStr);
        } else {
            longOrNull = null;
        }
        this.LJFF = longOrNull;
    }
}
