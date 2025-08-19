package X;

import Y.AConsumerS117S0100000_30;
import android.view.View;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.dislike.ActionsManager;
import com.bytedance.android.livesdk.dislike.action.OptionAction;
import com.bytedance.android.livesdk.notification.notificationsetting.api.NotificationSettingStatusApi;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS155S1100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nPs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1438050nPs extends OptionAction {
    public final ActionsManager LJ;
    public final String LJFF;
    public final InterfaceC1438060nPt LJI;

    @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
    public final void LIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        String str = this.LJFF;
        if (str != null) {
            Observable<C941030aUE<C944220aZN>> observableUpdateFollowPushStatus = ((NotificationSettingStatusApi) LiveClient.get().getService(NotificationSettingStatusApi.class)).updateFollowPushStatus(str, str, 3);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            observableUpdateFollowPushStatus.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS155S1100000_30(this, str, 21), LivePhotoEditExperiments.DEFAULT), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1113), LivePhotoEditExperiments.DEFAULT));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1438050nPs(ActionsManager actionsManager, String str, InterfaceC1438060nPt interfaceC1438060nPt) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.LJ = actionsManager;
        this.LJFF = str;
        this.LJI = interfaceC1438060nPt;
    }
}
