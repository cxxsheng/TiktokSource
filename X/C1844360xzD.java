package X;

import X.C1844500xzR;
import X.C1844510xzS;
import X.C1855070yGU;
import Y.AConsumerS123S0100000_36;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.incentive_chat.api.model.InviteType;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.network.IncentiveChatRequest;
import com.ss.android.ugc.aweme.im.service.SelectGroupChatStatus;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS11S1000100_36;
import kotlin.jvm.internal.ALambdaS60S0100100_36;

/* renamed from: X.0xzD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844360xzD<T> implements Callback {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
    public final void run(Object obj) {
        C1842280xvr c1842280xvr = (C1842280xvr) obj;
        final String string = c1842280xvr.LIZIZ.getString("conversation_short_id");
        String strLIZ = c1842280xvr.LIZ();
        if (string != null) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            SelectGroupChatStatus.F2F_CREATE.getValue();
            IncentiveChatRequest incentiveChatRequest = C1844350xzC.LIZ;
            Observable<T> observableSubscribeOn = C1844350xzC.LIZ(InviteType.ON_SITE_INVITED.getValue(), string, strLIZ, "").observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io());
            final PitayaTaskInfo pitayaTaskInfo = null;
            final Object[] objArr = 0 == true ? 1 : 0;
            observableSubscribeOn.subscribe(new AConsumerS123S0100000_36((Function1) new Function1<C1844510xzS<C1844500xzR>, Unit>() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveChatInvitePanelServiceImpl$openIncentiveShareDialog$2$disposable$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C1844510xzS<C1844500xzR> c1844510xzS) {
                    String strLIZJ;
                    C1844500xzR c1844500xzRLIZ;
                    String strLJ;
                    C1844510xzS<C1844500xzR> c1844510xzS2 = c1844510xzS;
                    if (c1844510xzS2.LIZLLL()) {
                        C1855070yGU.LIZIZ.LJ().LIZJ(pitayaTaskInfo);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("send group in_site invite success, convShortId=");
                        sb.append(string);
                        IMLog.i("IncentiveChatService", StringBuilderCache.release(sb));
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("send group in_site invite fail, convShortId=");
                        sb2.append(string);
                        sb2.append(" error=");
                        C1844500xzR c1844500xzRLIZ2 = c1844510xzS2.LIZ();
                        if (c1844500xzRLIZ2 != null) {
                            strLIZJ = c1844500xzRLIZ2.LIZJ();
                        } else {
                            strLIZJ = null;
                        }
                        sb2.append(strLIZJ);
                        IMLog.i("IncentiveChatService", StringBuilderCache.release(sb2));
                        if (objArr != null && (c1844500xzRLIZ = c1844510xzS2.LIZ()) != null && (strLJ = c1844500xzRLIZ.LJ()) != null) {
                            Activity activity = objArr;
                            IMIncentiveChatInvitePanelServiceImpl.LIZ.getClass();
                            IMIncentiveChatInvitePanelServiceImpl.LJJIL(activity, strLJ);
                        }
                    }
                    C1855070yGU.LIZIZ.LIZIZ().LIZ("group_invite_send", null, new ALambdaS60S0100100_36(c1844510xzS2, (C1844510xzS<C1844500xzR>) jCurrentTimeMillis, 7), true);
                    return Unit.INSTANCE;
                }
            }, 22), new AConsumerS123S0100000_36((Function1) new ALambdaS11S1000100_36(string, jCurrentTimeMillis, 1), 22));
            return;
        }
        IMLog.e("IncentiveChatService", "send group in_site invite fail, convShortId null");
    }
}
