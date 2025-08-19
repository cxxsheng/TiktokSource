package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dyo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2277711Dyo {
    public final CompositeDisposable LIZ = new CompositeDisposable();

    public abstract void LIZ(FormatLivePlayInfo.Product product, FormatLiveLogServiceLogic formatLiveLogServiceLogic);

    public abstract boolean LIZIZ(int i, FormatLiveRoom formatLiveRoom);

    public abstract void LJ(View view);

    public abstract void LJFF(View view);

    public static C2277931DzA LIZJ(View view) {
        Context context;
        FormatLiveServiceLogic formatLiveServiceLogic;
        if (view != null && (context = view.getContext()) != null && (formatLiveServiceLogic = (FormatLiveServiceLogic) RipsDslKt.getRipsService(context, FormatLiveServiceLogic.class, RipsScene.FamiliarList)) != null) {
            return formatLiveServiceLogic.c;
        }
        return null;
    }

    public static FormatLiveLogServiceLogic LIZLLL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return (FormatLiveLogServiceLogic) RipsDslKt.getRipsService(context, FormatLiveLogServiceLogic.class, RipsScene.FamiliarList);
    }
}
