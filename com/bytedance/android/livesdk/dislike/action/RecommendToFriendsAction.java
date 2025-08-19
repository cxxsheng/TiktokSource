package com.bytedance.android.livesdk.dislike.action;

import X.C07MK;
import X.C1528205rp;
import X.C1621630sBy;
import X.C1794006tb;
import android.view.View;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback;
import com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsService;
import com.bytedance.android.livesdk.dislike.ActionsManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS74S0110000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class RecommendToFriendsAction extends OptionAction {
    public final ActionsManager LJ;
    public boolean LJFF;
    public final long LJI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendToFriendsAction(ActionsManager actionsManager) {
        long roomId;
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.LJ = actionsManager;
        Room room = this.LIZIZ;
        if (room != null) {
            roomId = room.getRoomId();
        } else {
            roomId = 0;
        }
        this.LJI = roomId;
    }

    @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
    public final void LIZLLL(final Function1<? super Map<String, ? extends Object>, Unit> function1) {
        String str;
        Disposable disposableLIZ = C1794006tb.LIZ(this.LJI, new ILiveRecommendToFriendsCallback() { // from class: com.bytedance.android.livesdk.dislike.action.RecommendToFriendsAction$onShow$1
            @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback
            public final void onFailed() {
                Function1<Map<String, ? extends Object>, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(new HashMap());
                }
            }

            @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback
            public final void onSuccess(long j) {
                boolean z;
                int i;
                if (j == 1) {
                    z = true;
                } else {
                    z = false;
                }
                Pair[] pairArr = new Pair[2];
                if (z) {
                    i = R.string.__res_0x7f11acf5;
                } else {
                    i = R.string.__res_0x7f11acf8;
                }
                pairArr[0] = TuplesKt.to(MiPushMessage.KEY_TITLE, C1621630sBy.LJJIII(i));
                pairArr[1] = TuplesKt.to("option_action", new ALambdaS74S0110000_3(this, z, 8));
                HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                Function1<Map<String, ? extends Object>, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(mapHashMapOf);
                }
            }
        });
        if (disposableLIZ != null) {
            RxUtilKt.LIZIZ(disposableLIZ, (CompositeDisposable) this.LIZJ.getValue());
        }
        Room room = this.LIZIZ;
        if (C1794006tb.LIZJ(this.LJI)) {
            str = "shared";
        } else {
            str = "not_shared";
        }
        C1794006tb.LJ(room, str, "long_press");
    }

    @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
    public final void LIZ(View v) {
        long roomId;
        Intrinsics.checkNotNullParameter(v, "v");
        if (C07MK.LIZJ()) {
            this.LJFF = C1794006tb.LIZJ(this.LJI);
        }
        if (!this.LJFF) {
            ILiveRecommendToFriendsService iLiveRecommendToFriendsServiceLIZIZ = C1794006tb.LIZIZ();
            if (iLiveRecommendToFriendsServiceLIZIZ != null && !iLiveRecommendToFriendsServiceLIZIZ.isFirstRecommend()) {
                C1794006tb.LIZLLL(this.LIZIZ, "shared", "long_press");
                C1794006tb.LJFF(this.LJI, new ILiveRecommendToFriendsCallback() { // from class: X.06tc
                    @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback
                    public final void onFailed() {
                        ToastUtil.centerToast(R.string.__res_0x7f11b170);
                    }

                    @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback
                    public final void onSuccess(long j) {
                        long j2 = this.LIZ.LJI;
                        ILiveRecommendToFriendsService iLiveRecommendToFriendsServiceLIZIZ2 = C1794006tb.LIZIZ();
                        if (iLiveRecommendToFriendsServiceLIZIZ2 != null) {
                            iLiveRecommendToFriendsServiceLIZIZ2.setRoomRecommended(j2);
                        }
                        ToastUtil.centerToast(R.string.__res_0x7f11b171);
                        long j3 = this.LIZ.LJI;
                        ILiveRecommendToFriendsService iLiveRecommendToFriendsServiceLIZIZ3 = C1794006tb.LIZIZ();
                        if (iLiveRecommendToFriendsServiceLIZIZ3 != null) {
                            iLiveRecommendToFriendsServiceLIZIZ3.postRecommendEvent(j3, true);
                        }
                    }
                });
                return;
            }
            RxBus.LIZJ().LIZ(new C1528205rp(this.LJI));
            ILiveRecommendToFriendsService iLiveRecommendToFriendsServiceLIZIZ2 = C1794006tb.LIZIZ();
            if (iLiveRecommendToFriendsServiceLIZIZ2 == null) {
                return;
            }
            iLiveRecommendToFriendsServiceLIZIZ2.setIsFirstRecommend();
            return;
        }
        C1794006tb.LIZLLL(this.LIZIZ, "not_shared", "long_press");
        Room room = this.LJ.LIZIZ;
        if (room != null) {
            roomId = room.getRoomId();
        } else {
            roomId = 0;
        }
        ILiveRecommendToFriendsCallback iLiveRecommendToFriendsCallback = new ILiveRecommendToFriendsCallback() { // from class: X.06td
            @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback
            public final void onFailed() {
                ToastUtil.centerToast(R.string.__res_0x7f11b170);
            }

            @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback
            public final void onSuccess(long j) {
                long j2 = this.LIZ.LJI;
                ILiveRecommendToFriendsService iLiveRecommendToFriendsServiceLIZIZ3 = C1794006tb.LIZIZ();
                if (iLiveRecommendToFriendsServiceLIZIZ3 != null) {
                    iLiveRecommendToFriendsServiceLIZIZ3.removeRoomRecommended(j2);
                }
                ToastUtil.centerToast(R.string.__res_0x7f11b16f);
                long j3 = this.LIZ.LJI;
                ILiveRecommendToFriendsService iLiveRecommendToFriendsServiceLIZIZ4 = C1794006tb.LIZIZ();
                if (iLiveRecommendToFriendsServiceLIZIZ4 != null) {
                    iLiveRecommendToFriendsServiceLIZIZ4.postRecommendEvent(j3, false);
                }
            }
        };
        ILiveRecommendToFriendsService iLiveRecommendToFriendsServiceLIZIZ3 = C1794006tb.LIZIZ();
        if (iLiveRecommendToFriendsServiceLIZIZ3 == null) {
            return;
        }
        iLiveRecommendToFriendsServiceLIZIZ3.cancelRecommendRoom(roomId, false, iLiveRecommendToFriendsCallback);
    }
}
