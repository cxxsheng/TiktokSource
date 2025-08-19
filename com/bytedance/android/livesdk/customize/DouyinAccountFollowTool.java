package com.bytedance.android.livesdk.customize;

import X.C1485210odw;
import X.C1486070ofK;
import X.C672860QKr;
import android.content.Context;
import com.bytedance.android.live.customize.IInternalFollowTool;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.user.FollowParams;
import com.bytedance.android.livesdk.user.UnFollowParams;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class DouyinAccountFollowTool implements IInternalFollowTool {
    @Override // com.bytedance.android.live.customize.IInternalFollowTool
    public void showToastWithFollowStateSyncCheck(Context context, Room room, C1485210odw followPair) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(followPair, "followPair");
    }

    public DouyinAccountFollowTool() {
        ServiceManager.registerService(IInternalFollowTool.class, this);
    }

    @Override // com.bytedance.android.live.customize.IInternalFollowTool
    public Observable<String> getUnFollowDialogText(String openUserId) {
        Intrinsics.checkNotNullParameter(openUserId, "openUserId");
        Observable<String> observableJust = Observable.just(C672860QKr.LIZ().getString(R.string.__res_0x7f11a3ee));
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        return observableJust;
    }

    @Override // com.bytedance.android.live.customize.IInternalFollowTool
    public boolean shouldTreatAsFollowed(Room room, C1485210odw c1485210odw) {
        boolean z = false;
        if (c1485210odw != null && c1485210odw.LJFF == 0) {
            z = true;
        }
        return true ^ z;
    }

    @Override // com.bytedance.android.live.customize.IInternalFollowTool
    public Observable<Boolean> showFollowSyncDialog(Context context, Map<String, String> logExtra) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Observable<Boolean> observable = Single.just(Boolean.FALSE).toObservable();
        Intrinsics.checkNotNullExpressionValue(observable, "toObservable(...)");
        return observable;
    }

    @Override // com.bytedance.android.live.customize.IInternalFollowTool
    public Observable<C1485210odw> makeFollowByRoom(Context context, Room room, Function1<? super Boolean, ? extends FollowParams> paramBuilder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paramBuilder, "paramBuilder");
        Observable<C1485210odw> observableFollow = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().follow(paramBuilder.invoke(Boolean.FALSE));
        Intrinsics.checkNotNullExpressionValue(observableFollow, "follow(...)");
        return observableFollow;
    }

    @Override // com.bytedance.android.live.customize.IInternalFollowTool
    public Observable<C1485210odw> makeUnFollowByRoom(Context context, Room room, Function1<? super Boolean, ? extends UnFollowParams> paramBuilder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paramBuilder, "paramBuilder");
        Observable<C1485210odw> observableUnFollow = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().unFollow(paramBuilder.invoke(Boolean.FALSE));
        Intrinsics.checkNotNullExpressionValue(observableUnFollow, "unFollow(...)");
        return observableUnFollow;
    }
}
