package X;

import android.content.Context;
import com.ss.android.ugc.aweme.api.AppointmentEventType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.LVideoMetaAppointmentInfo;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* renamed from: X.09Fw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public interface InterfaceC2384509Fw {
    void LIZ(String str, Function1<? super LVideoMetaAppointmentInfo, LVideoMetaAppointmentInfo> function1);

    Flow LIZIZ(Context context, long j, boolean z, String str);

    void LIZJ(AppointmentEventType appointmentEventType, Aweme aweme, boolean z, Function1 function1);

    String LIZLLL(long j);

    StateFlow<LVideoMetaAppointmentInfo> LJ(String str);
}
