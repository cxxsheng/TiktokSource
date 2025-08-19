package Y;

import X.C0C57;
import X.C0C58;
import X.C0C7H;
import X.C0CKR;
import X.C1450070njG;
import X.C1606010rmm;
import X.C304780BqL;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.IPrepareApplyResult;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.functions.Consumer;

/* loaded from: classes52.dex */
public class AConsumerS13S0200100_6 implements Consumer {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS13S0200100_6 aConsumerS13S0200100_6, Object obj) {
        C304780BqL c304780BqL = (C304780BqL) aConsumerS13S0200100_6.l0;
        long j = aConsumerS13S0200100_6.j2;
        Bundle bundle = (Bundle) aConsumerS13S0200100_6.l1;
        ((C1450070njG) c304780BqL.c).hideInteractionFragment();
        ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).setCurrentRoom(null);
        C1606010rmm.LIZIZ.action().startLive(c304780BqL.getContext(), j, bundle);
        Fragment fragment = (Fragment) c304780BqL.c;
        fragment.getClass();
        if (fragment.getActivity() != null) {
            Fragment fragment2 = (Fragment) c304780BqL.c;
            fragment2.getClass();
            fragment2.getActivity().finish();
        }
    }

    public static final void accept$1(AConsumerS13S0200100_6 aConsumerS13S0200100_6, Object obj) {
        boolean z;
        C0C57 c0c57 = (C0C57) aConsumerS13S0200100_6.l0;
        Runnable runnable = (Runnable) aConsumerS13S0200100_6.l1;
        long j = aConsumerS13S0200100_6.j2;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        c0c57.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doPrepareApply success, successCallback is null: ");
        if (runnable == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALogger.d("LinkControlPresenter", StringBuilderCache.release(sb));
        if (runnable != null) {
            runnable.run();
        }
        C0C58.LJIIL().LJJIJIIJI = "advance_apply";
        C0C58.LJIIL().LJJIJL = LinkApplyType.PREPARE_APPLY.getValue();
        C0C7H.LJIIJ().LJIILL(1);
        ToastUtil.centerToast(R.string.__res_0x7f119adb);
        C0CKR.LJJ(System.currentTimeMillis() - j);
        C0C57.LL("applying", ((IPrepareApplyResult) extraResponse.LIZJ).getDisplayText().getDefaultPattern());
    }

    public AConsumerS13S0200100_6(Object obj, long j, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.j2 = j;
        this.l1 = obj2;
    }
}
