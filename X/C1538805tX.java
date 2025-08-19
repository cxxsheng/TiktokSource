package X;

import Y.AConsumerS91S0100000_3;
import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.LiveProfileSettingDialog;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05tX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1538805tX extends MiddlewareRoomWidget implements Observer<KVData> {
    public LiveProfileSettingDialog a;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        C1633706Lc.LIZJ(this);
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1530305sA.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3(this, 310));
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_show_fans_club_setting", this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        LiveProfileSettingDialog liveProfileSettingDialog = this.a;
        if (liveProfileSettingDialog != null && liveProfileSettingDialog.isShowing()) {
            LiveProfileSettingDialog liveProfileSettingDialog2 = this.a;
            Intrinsics.checkNotNull(liveProfileSettingDialog2);
            liveProfileSettingDialog2.dismiss();
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C1530305sA c1530305sA;
        KVData kvData = (KVData) obj;
        Intrinsics.checkNotNullParameter(kvData, "kvData");
        if (isViewValid() && !TextUtils.isEmpty(kvData.getKey()) && kvData.getData() != null) {
            String key = kvData.getKey();
            if (key.hashCode() == -424351287 && key.equals("cmd_show_fans_club_setting") && (c1530305sA = (C1530305sA) kvData.getData()) != null) {
                Ig(c1530305sA);
            }
        }
    }

    public final void Ig(C1530305sA c1530305sA) {
        FragmentManager childFragmentManager;
        LiveProfileSettingDialog liveProfileSettingDialog;
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(getComponentContext());
        boolean z = true;
        if (interfaceC1540405tnLIZIZ == null || (!interfaceC1540405tnLIZIZ.LP0() && !interfaceC1540405tnLIZIZ.isAudiencePortrait())) {
            z = false;
        }
        LiveProfileSettingDialog liveProfileSettingDialog2 = this.a;
        if (liveProfileSettingDialog2 == null) {
            IService service = ServiceManager.getService(IUserService.class);
            Intrinsics.checkNotNull(service);
            IUser currentUser = ((IUserService) service).user().getCurrentUser();
            DataCenter dataCenter = this.dataCenter;
            c1530305sA.getClass();
            this.a = LiveProfileSettingDialog.instance(currentUser, z, dataCenter, null, null);
        } else {
            c1530305sA.getClass();
            liveProfileSettingDialog2.setFansClubList(null, null);
        }
        if (interfaceC1540405tnLIZIZ != null && (childFragmentManager = interfaceC1540405tnLIZIZ.getChildFragmentManager()) != null && (liveProfileSettingDialog = this.a) != null) {
            liveProfileSettingDialog.show(childFragmentManager, LiveProfileSettingDialog.TAG);
        }
    }
}
