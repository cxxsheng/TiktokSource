package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.model.bean.KtvSongWaitingUser;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.viewmodel.KtvComponentOrderSongViewModel;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AbV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C270100AbV<T> implements C04YE {
    public final /* synthetic */ KtvComponentOrderSongViewModel a;
    public final /* synthetic */ KtvSongWaitingUser b;

    public C270100AbV(KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel, KtvSongWaitingUser ktvSongWaitingUser) {
        this.a = ktvComponentOrderSongViewModel;
        this.b = ktvSongWaitingUser;
    }

    @Override // X.C04YE, io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        String idString;
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel = this.a;
            IBaseUser user = this.b.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            ktvComponentOrderSongViewModel.tl1(idString, this.a.U);
            ToastUtil.centerToast(R.string.__res_0x7f119ddd);
        }
    }
}
