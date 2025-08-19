package X;

import Y.ACListenerS206S0000000_30;
import Y.ACListenerS535S0100000_6;
import Y.ACListenerS67S0100000_30;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.dialog.IllegalReviewNoticeDialog;
import com.bytedance.android.live.broadcast.dialog.LiveBroadcastEducationDialog;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nkL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1450740nkL extends AbstractC304870BqU implements InterfaceC1461670o1y, Observer<KVData> {
    public RoomCenterDialog b;
    public final InterfaceC304790BqM c;
    public final C0QK2 d;
    public final Room e;
    public C1461640o1v f;
    public IllegalReviewNoticeDialog g;
    public RoomCenterDialog h;
    public final InterfaceC1447900nfl i;
    public final InterfaceC1450420njp j;
    public C07M4 k;
    public final Queue<KVData> l = new LinkedList();

    @Override // X.InterfaceC1461670o1y
    public final void SI(int i, String str, boolean z) {
    }

    @Override // X.InterfaceC1461670o1y
    public final void f8(String str, String str2) {
    }

    @Override // X.AbstractC304870BqU, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1461670o1y
    public final void EG() {
        LiveBroadcastEducationDialog liveBroadcastEducationDialog;
        C07M4 c07m4 = this.k;
        if (c07m4 != null && (liveBroadcastEducationDialog = c07m4.LIZJ) != null) {
            liveBroadcastEducationDialog.dismiss();
            c07m4.LIZJ = null;
        }
    }

    @Override // X.InterfaceC1461670o1y
    public final void fr() {
        int i = C1461640o1v.p;
        ToastUtil.customToast(R.layout.__res_0x7f0d41a8, 0, 17);
    }

    @Override // X.InterfaceC1461670o1y
    public final void cP() {
        if (!isViewValid()) {
            return;
        }
        Jg();
        C2359291HGy.LIZLLL().sendLog("livesdk_feedback_shield_alert_click_mannual_review");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1461640o1v c1461640o1v = this.f;
        if (c1461640o1v != null) {
            c1461640o1v.detachView();
            this.f = null;
        }
        RoomCenterDialog roomCenterDialog = this.b;
        if (roomCenterDialog != null) {
            roomCenterDialog.dismiss();
            this.b = null;
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    @Override // X.AbstractC304870BqU, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        while (!this.l.isEmpty()) {
            onChanged((KVData) ((LinkedList) this.l).poll());
        }
    }

    public final void Ig() {
        if (this.b != null) {
            return;
        }
        int i = C1461640o1v.p;
        C1456850nuC c1456850nuC = new C1456850nuC(getContext(), 1);
        c1456850nuC.LIZ.LIZJ = R.layout.__res_0x7f0d3a8e;
        c1456850nuC.LJII(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086aa4));
        C1456860nuD c1456860nuD = c1456850nuC.LIZ;
        c1456860nuD.LJIJI = false;
        c1456860nuD.LJIJJ = false;
        this.b = c1456850nuC.LIZ();
    }

    @Override // X.InterfaceC1461670o1y
    public final void Pp() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_stop_live_broadcast", 105);
            LiveBroadcastBaseMonitor.LJFF(null, 105, 6);
        }
        ALogger.d("LiveBroadcastFragment", "room close forceEndLive");
        C304880BqV.LIZ(0, this.e, "force_finish_of_illegal", "");
        ((C1450070njG) this.c).vV(105);
    }

    public final void Jg() {
        if (this.g == null) {
            int i = C1461640o1v.p;
            IllegalReviewNoticeDialog illegalReviewNoticeDialog = new IllegalReviewNoticeDialog();
            illegalReviewNoticeDialog.setIllegalPresenter(this.f);
            this.g = illegalReviewNoticeDialog;
            illegalReviewNoticeDialog.setCancelable(false);
            C1461640o1v c1461640o1v = this.f;
            if (this.h == null) {
                C1456850nuC c1456850nuC = new C1456850nuC(getContext(), 2);
                c1456850nuC.LIZ.LIZJ = R.layout.__res_0x7f0d3aaa;
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b34e);
                C1456860nuD c1456860nuD = c1456850nuC.LIZ;
                c1456860nuD.LJI = strLJJIII;
                c1456860nuD.LJIJI = true;
                c1456860nuD.LJIJJ = true;
                c1456860nuD.LJIJJLI = R.style.__res_0x7f120c12;
                c1456850nuC.LIZLLL(C1621630sBy.LJJIII(R.string.__res_0x7f11a373), new ACListenerS535S0100000_6(this, 10));
                c1456850nuC.LJFF(C1621630sBy.LJJIII(R.string.__res_0x7f11b350), new ACListenerS206S0000000_30(7));
                this.h = c1456850nuC.LIZ();
            }
            c1461640o1v.l = this.h;
            this.f.k = this.g;
        }
        Fragment fragment = (Fragment) this.c;
        fragment.getClass();
        if (fragment.getActivity() != null) {
            IllegalReviewNoticeDialog illegalReviewNoticeDialog2 = this.g;
            Fragment fragment2 = (Fragment) this.c;
            fragment2.getClass();
            illegalReviewNoticeDialog2.show(fragment2.getActivity().getSupportFragmentManager(), "IllegalReviewDialog");
        }
    }

    @Override // X.InterfaceC1461670o1y
    public final void dN(CharSequence charSequence) {
        if (!isViewValid()) {
            return;
        }
        Ig();
        this.b.updateMessage(charSequence);
    }

    @Override // X.InterfaceC1461670o1y
    public final void ds(CharSequence charSequence) {
        if (!isViewValid()) {
            return;
        }
        Ig();
        this.b.updateTitle(charSequence);
    }

    @Override // X.InterfaceC1461670o1y
    public final void il(CharSequence message) {
        C07M4 c07m4 = this.k;
        if (c07m4 != null) {
            Intrinsics.checkNotNullParameter(message, "message");
            LiveBroadcastEducationDialog liveBroadcastEducationDialog = c07m4.LIZJ;
            if (liveBroadcastEducationDialog != null) {
                liveBroadcastEducationDialog.updateTopButton(message);
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(KVData kVData) {
        if (isViewValid() && kVData != null && kVData.getKey() != null && kVData.getData() != null) {
            if (!this.a) {
                ((LinkedList) this.l).offer(kVData);
                return;
            }
            String key = kVData.getKey();
            key.getClass();
            if (key.equals("cmd_show_illegal_dialog")) {
                Jg();
                this.f.h = false;
            }
        }
    }

    @Override // X.InterfaceC1461670o1y
    public final void Gn(boolean z) {
        if (isViewValid() && this.b != null) {
            Ig();
            if (z) {
                this.b.setCancelable(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.b);
                this.b.setCenterButtonListener(new ACListenerS67S0100000_30(this, 6));
                this.b.setOnBackPressedListener(new InterfaceC1451010nkm() { // from class: X.0nkW
                    @Override // X.InterfaceC1451010nkm
                    public final void onBackPressed() {
                        C1478810oTc.LIZJ(this.LIZ.getContext(), C1621630sBy.LJJIII(R.string.__res_0x7f11a37b), 1L);
                    }
                });
                this.b.setOnDialogOutsideTouchListener(new InterfaceC1451020nkn() { // from class: X.0nkX
                    @Override // X.InterfaceC1451020nkn
                    public final void LIZ() {
                        C1478810oTc.LIZJ(this.LIZ.getContext(), C1621630sBy.LJJIII(R.string.__res_0x7f11a37b), 1L);
                    }
                });
                C2359291HGy.LIZLLL().sendLog("livesdk_feedback_shield_alert_show");
                return;
            }
            this.b.dismiss();
        }
    }

    @Override // X.InterfaceC1461670o1y
    public final void Yp(CharSequence charSequence, String str) {
        C07M4 c07m4 = this.k;
        if (c07m4 != null) {
            c07m4.LIZ(str, charSequence, this.a);
        }
    }

    @Override // X.InterfaceC1461670o1y
    public final void bE(String str, boolean z) {
        if (!isViewValid()) {
            return;
        }
        Ig();
        this.b.updateCenterButton(z, str);
    }

    @Override // X.InterfaceC1461670o1y
    public final void tP(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        C0QK2 c0qk2;
        if (isViewValid() && (c0qk2 = this.d) != null) {
            c0qk2.updateSmallIllegalDialog(z, charSequence, charSequence2);
        }
    }

    @Override // X.InterfaceC1461670o1y
    public final void C6(final String str, CharSequence charSequence, boolean z) {
        if (!isViewValid()) {
            return;
        }
        Ig();
        this.b.updateIllegalDialogTip(z, charSequence, new View.OnClickListener() { // from class: X.0BqW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1450740nkL c1450740nkL = this.a;
                String str2 = str;
                c1450740nkL.getClass();
                ((IBaseBrowserService) ServiceManager.getService(IBrowserService.class)).buildFullScreenWebPage(c1450740nkL.getContext(), str2).setHideNavBar(true).jump();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1450740nkL(InterfaceC304790BqM interfaceC304790BqM, Room room, DataCenter dataCenter, C0QK2 c0qk2, InterfaceC1447900nfl interfaceC1447900nfl, InterfaceC1450420njp interfaceC1450420njp) {
        this.c = interfaceC304790BqM;
        this.d = c0qk2;
        this.e = room;
        Fragment fragment = (Fragment) interfaceC304790BqM;
        fragment.getClass();
        Context context = fragment.getContext();
        this.dataCenter = dataCenter;
        this.i = interfaceC1447900nfl;
        this.j = interfaceC1450420njp;
        long id = room.getId();
        fragment.getClass();
        fragment.getContext();
        C1461640o1v c1461640o1v = new C1461640o1v(id, interfaceC1447900nfl);
        this.f = c1461640o1v;
        c1461640o1v.attachView(this);
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observeForever("cmd_show_illegal_dialog", this);
        }
        this.k = new C07M4(context, this.f);
    }

    @Override // X.InterfaceC1461670o1y
    public final void Bd(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, String str, long j, long j2, Map<String, String> map) {
        C07M4 c07m4 = this.k;
        if (c07m4 != null) {
            c07m4.LIZIZ(charSequence, charSequence2, charSequence3, charSequence4, str, map);
        }
    }
}
