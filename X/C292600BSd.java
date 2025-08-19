package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.livepkaudience.dialog.PkAudienceListInviteDialogFragment;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BSd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C292600BSd extends AbstractC292610BSe implements Observer<KVData> {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f1398m = 0;
    public Fragment f;
    public PkAudienceListInviteDialogFragment g;
    public DataCenter h;
    public final TransmitHandler j;
    public int k;
    public boolean l;

    @Override // X.AbstractC293330BUy, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/livepkaudience/dialog/PkGuestInviteContainerFragment";
    }

    @Override // X.AbstractC293330BUy, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PkGuestInviteContainerFragment";
    }

    @Override // X.AbstractC293330BUy
    public final String getTitle() {
        return "";
    }

    public C292600BSd() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "PkGuestInviteContainerFragment_<init>_handler");
        this.j = transmitHandler;
        this.k = -1;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        QmiHandler.removeCallbacksAndMessages2(this.j, null);
        DataCenter dataCenter = this.h;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    @Override // X.AbstractC293330BUy
    public final float uV() {
        return UtilityKotlinExtentionsKt.LJIIJJI(C1752906my.LIZJ(C1621630sBy.LJI()) * 1.2f) - 48;
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        Fragment fragment = this.f;
        if (fragment != null) {
            fragment.setUserVisibleHint(z);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == 73092145 && key.equals("data_video_talk_show_invite_list_or_search")) {
                Object data = kVData.getData();
                PkAudienceListInviteDialogFragment pkAudienceListInviteDialogFragment = this.g;
                if (pkAudienceListInviteDialogFragment != null && data != null) {
                    if (!pkAudienceListInviteDialogFragment.isAdded()) {
                        if (this.f == null) {
                            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                            fragmentTransactionBeginTransaction.add(R.id.l68, pkAudienceListInviteDialogFragment, PkAudienceListInviteDialogFragment.class.getName());
                            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                        } else {
                            FragmentTransaction fragmentTransactionBeginTransaction2 = getChildFragmentManager().beginTransaction();
                            Fragment fragment = this.f;
                            Intrinsics.checkNotNull(fragment);
                            fragmentTransactionBeginTransaction2.hide(fragment);
                            fragmentTransactionBeginTransaction2.add(R.id.l68, pkAudienceListInviteDialogFragment, PkAudienceListInviteDialogFragment.class.getName());
                            fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
                        }
                    } else {
                        Fragment fragment2 = this.f;
                        if (fragment2 != null) {
                            FragmentTransaction fragmentTransactionBeginTransaction3 = getChildFragmentManager().beginTransaction();
                            fragmentTransactionBeginTransaction3.hide(fragment2);
                            fragmentTransactionBeginTransaction3.show(pkAudienceListInviteDialogFragment);
                            fragmentTransactionBeginTransaction3.commitAllowingStateLoss();
                        }
                    }
                    this.f = pkAudienceListInviteDialogFragment;
                    pkAudienceListInviteDialogFragment.setUserVisibleHint(getUserVisibleHint());
                }
            }
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C0BVC c0bvc = this.c;
        if (c0bvc == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("fragment", "PkGuestInviteContainerFragment");
            C0CB7.LJLJJL("talk_room_invite_dialog_is_null", linkedHashMap);
            return;
        }
        DataCenter dataCenter = this.h;
        boolean z = this.l;
        PkAudienceListInviteDialogFragment pkAudienceListInviteDialogFragment = new PkAudienceListInviteDialogFragment();
        pkAudienceListInviteDialogFragment.c = c0bvc;
        pkAudienceListInviteDialogFragment.B = dataCenter;
        pkAudienceListInviteDialogFragment.l = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        pkAudienceListInviteDialogFragment.x = true;
        pkAudienceListInviteDialogFragment.F = z;
        this.g = pkAudienceListInviteDialogFragment;
        DataCenter dataCenter2 = this.h;
        if (dataCenter2 != null) {
            dataCenter2.observe("data_video_talk_show_invite_list_or_search", this);
        }
        DataCenter dataCenter3 = this.h;
        if (dataCenter3 != null) {
            dataCenter3.lambda$put$1("data_video_talk_show_invite_list_or_search", Boolean.FALSE);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39be, viewGroup, false);
    }
}
