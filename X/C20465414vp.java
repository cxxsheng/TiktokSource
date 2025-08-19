package X;

import X.AnonymousClass0242;
import X.C1B0T;
import X.C364801Nb;
import Y.AConsumerS128S0100000_41;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live.CheckAliveRollbackSetting;
import com.ss.android.ugc.aweme.im.sdk.live.IMLiveApi;
import com.ss.android.ugc.aweme.im.sdk.live.model.CheckAliveResponse;
import com.ss.android.ugc.aweme.im.sdk.live.model.FriendRoomCardDataResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14vp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20465414vp extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final Set<Long> a = new LinkedHashSet();
    public final C1B0T b = new C1B0T();

    public final void Yk1(Integer num, Integer num2, Integer num3, Long l, Long l2, Long l3, final String str, final String str2, final String str3, boolean z) {
        boolean z2;
        if (str2 != null && str3 != null && num != null && num.intValue() != 4) {
            final C1B0T c1b0t = this.b;
            c1b0t.getClass();
            if (str2.length() != 0 && str3.length() != 0) {
                C961630b1S c961630b1S = c1b0t.LIZ.get(str2);
                if (c961630b1S == null) {
                    c1b0t.LIZ.put(str2, new C961630b1S(true, 0L));
                } else {
                    if (System.currentTimeMillis() - c961630b1S.LIZIZ > 180000) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (c961630b1S.LIZ) {
                        return;
                    }
                    if (!z2 && !z) {
                        return;
                    }
                    c961630b1S.LIZ = true;
                    c961630b1S.LIZIZ = 0L;
                }
                if (1 == ((Number) CheckAliveRollbackSetting.LIZ.getValue()).intValue()) {
                    IMLiveApi iMLiveApi = C1862380ySH.LIZ;
                    String str4 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.live.IMLiveApiUtil$getRoomStatus$requestTag$1
                        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                        public final int triggerType() {
                            return 0;
                        }
                    }).second;
                    IMLiveApi iMLiveApi2 = C1862380ySH.LIZ;
                    Intrinsics.checkNotNull(str4);
                    iMLiveApi2.getRoomStatus(str4, str3).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS128S0100000_41((Function1) new Function1<CheckAliveResponse, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live.IMLiveStatePollManager$getRoomStatus$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(CheckAliveResponse checkAliveResponse) {
                            List<C364801Nb> data;
                            C364801Nb c364801Nb;
                            CheckAliveResponse checkAliveResponse2 = checkAliveResponse;
                            List<C364801Nb> data2 = null;
                            if (checkAliveResponse2 != null) {
                                data2 = checkAliveResponse2.getData();
                            }
                            if (!CollectionUtils.isEmpty(data2) && checkAliveResponse2 != null && (data = checkAliveResponse2.getData()) != null && (c364801Nb = data.get(0)) != null) {
                                C1B0T c1b0t2 = c1b0t;
                                String str5 = str;
                                String str6 = str2;
                                AnonymousClass0242 anonymousClass0242 = new AnonymousClass0242("", 0L, 0L, c364801Nb.LIZ());
                                c1b0t2.getClass();
                                C1B0T.LIZ(str5, str6, anonymousClass0242);
                                c1b0t2.LIZIZ(str6, true);
                            }
                            return Unit.INSTANCE;
                        }
                    }, 21), new AConsumerS128S0100000_41((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live.IMLiveStatePollManager$getRoomStatus$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(" onError: ");
                            sb.append(str3);
                            sb.append(' ');
                            sb.append(th);
                            IMLog.e("IMLiveStatePollManager", StringBuilderCache.release(sb));
                            c1b0t.LIZIZ(str2, false);
                            return Unit.INSTANCE;
                        }
                    }, 21));
                    return;
                }
                IMLiveApi iMLiveApi3 = C1862380ySH.LIZ;
                C1862380ySH.LIZ.getRoomStatusV2(str2, Long.valueOf(Long.parseLong(str3)), l, num3, l2, num2, l3, 5).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new Observer<FriendRoomCardDataResponse>() { // from class: X.02Kw
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(" onError: ");
                        sb.append(str3);
                        sb.append(' ');
                        sb.append(p0);
                        IMLog.e("IMLiveStatePollManager", StringBuilderCache.release(sb));
                        c1b0t.LIZIZ(str2, false);
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(FriendRoomCardDataResponse friendRoomCardDataResponse) {
                        FriendRoomCardDataResponse p0 = friendRoomCardDataResponse;
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        C1B0T c1b0t2 = c1b0t;
                        String str5 = str;
                        String str6 = str2;
                        AnonymousClass0242 anonymousClass0242LJJLIIIJLJLI = p0.LJJLIIIJLJLI();
                        c1b0t2.getClass();
                        C1B0T.LIZ(str5, str6, anonymousClass0242LJJLIIIJLJLI);
                        c1b0t.LIZIZ(str2, true);
                    }
                });
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needUpdateStatus false: ");
        sb.append(str3);
        IMLog.LIZIZ("IMChatLiveViewModel", StringBuilderCache.release(sb));
    }
}
