package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.app.deprecated.services.TrackPushGdLabelManger;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.push.IPushParamsManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19en, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21633819en {
    public static final EventMapBuilder LIZ(EventMapBuilder eventMapBuilder, Context context) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        eventMapBuilder.appendParamIfNotNull("gd_label", TrackPushGdLabelManger.LIZJ().W(context));
        return eventMapBuilder;
    }

    public static final void LIZIZ(FragmentActivity activity, IPushParamsManager iPushParamsManager) {
        Intrinsics.checkNotNullParameter(iPushParamsManager, "<this>");
        Intrinsics.checkNotNullParameter(activity, "activity");
        TrackPushGdLabelManger.LIZJ().LIZ(activity, iPushParamsManager);
    }
}
