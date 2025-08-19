package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.api.AppointmentEventType;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.LVideoMetaAppointmentInfo;
import com.ss.android.ugc.aweme.modules.appointment.AppointmentApi;
import com.ss.android.ugc.aweme.utils.RetorfitUtilsKt;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS108S0110000_42;
import kotlin.jvm.internal.ALambdaS75S0110000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* renamed from: X.09Fy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2384709Fy implements InterfaceC2384509Fw {
    public static final C2384709Fy LIZ = new C2384709Fy();
    public static final HashMap<String, MutableStateFlow<LVideoMetaAppointmentInfo>> LIZIZ = new HashMap<>();
    public static final SimpleDateFormat LIZJ = new SimpleDateFormat("M月d日HH点", Locale.getDefault());
    public static final C09GQ LIZLLL = new FlowUseCase<C2384809Fz, BaseResponse>() { // from class: X.09GQ
        public final Lazy LIZIZ;

        {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            this.LIZIZ = RetorfitUtilsKt.LIZ(AppointmentApi.class);
        }

        @Override // com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase
        public final Flow<C09I5<BaseResponse>> LIZ(C2384809Fz c2384809Fz) {
            C2384809Fz parameters = c2384809Fz;
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            return ResultKt.LIZ(((AppointmentApi) this.LIZIZ.getValue()).addAppointment(parameters.LIZ, parameters.LIZIZ));
        }
    };
    public static final C09GR LJ = new FlowUseCase<C2384809Fz, BaseResponse>() { // from class: X.09GR
        public final Lazy LIZIZ;

        {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            this.LIZIZ = RetorfitUtilsKt.LIZ(AppointmentApi.class);
        }

        @Override // com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase
        public final Flow<C09I5<BaseResponse>> LIZ(C2384809Fz c2384809Fz) {
            C2384809Fz parameters = c2384809Fz;
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            return ResultKt.LIZ(((AppointmentApi) this.LIZIZ.getValue()).clearAppointment(parameters.LIZ, parameters.LIZIZ));
        }
    };

    @Override // X.InterfaceC2384509Fw
    public final StateFlow<LVideoMetaAppointmentInfo> LJ(String albumId) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        return LIZIZ.get(albumId);
    }

    @Override // X.InterfaceC2384509Fw
    public final String LIZLLL(long j) {
        if (j <= 0) {
            return "精彩即将上线";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ.format(new Date(j * 1000)));
        sb.append("上线");
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC2384509Fw
    public final void LIZ(String albumId, Function1<? super LVideoMetaAppointmentInfo, LVideoMetaAppointmentInfo> state) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        Intrinsics.checkNotNullParameter(state, "state");
        MutableStateFlow<LVideoMetaAppointmentInfo> mutableStateFlow = LIZIZ.get(albumId);
        if (mutableStateFlow != null) {
            mutableStateFlow.setValue(state.invoke(mutableStateFlow.getValue()));
        }
    }

    @Override // X.InterfaceC2384509Fw
    public final Flow LIZIZ(Context context, long j, boolean z, String id) {
        Flow<C09I5<BaseResponse>> flowLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        if (z) {
            flowLIZIZ = LIZLLL.LIZIZ(new C2384809Fz(id, j));
        } else {
            flowLIZIZ = LJ.LIZIZ(new C2384809Fz(id, j));
        }
        return ResultKt.LJFF(ResultKt.LJI(flowLIZIZ, new ALambdaS108S0110000_42(z, context, 3)), new ALambdaS75S0110000_4(z, context, 9));
    }

    @Override // X.InterfaceC2384509Fw
    public final void LIZJ(AppointmentEventType eventType, Aweme aweme, boolean z, Function1 paramBuilder) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(paramBuilder, "paramBuilder");
        int i = C2384609Fx.LIZ[eventType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    str = "lv_button_click_result";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str = "lv_button_click";
            }
        } else {
            str = "lv_button_show";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        paramBuilder.invoke(eventMapBuilderNewBuilder);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("enter_from", "related_video_page");
        String groupIdForMob = aweme.getGroupIdForMob();
        if (groupIdForMob == null) {
            groupIdForMob = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", groupIdForMob);
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", 1);
        eventMapBuilderNewBuilder.appendParam("group_source", C1695730u7U.LJJIFFI(aweme));
        eventMapBuilderNewBuilder.appendParam("album_id", C1695730u7U.LJIIZILJ(aweme));
        eventMapBuilderNewBuilder.appendParam("payment_type", C2379609Dz.LJI(aweme));
        if (z) {
            str2 = "appointmented";
        } else {
            str2 = "appointment";
        }
        eventMapBuilderNewBuilder.appendParam("button_name", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.modules.appointment.LongVideoAppointmentManager", "com.ss.android.ugc.aweme.modules.appointment.LongVideoAppointmentManager", "emitAppointmentMobEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZZLkotlin/jvm/functions/Function1;)V", "0");
    }
}
