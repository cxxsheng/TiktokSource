package X;

import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.audiencerecord.LiveAudienceBacktrackPreviewDialog;
import com.bytedance.android.livesdk.audiencerecord.api.BacktrackState;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.widget.LiveCircleProgressView;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.utils.landscape.LandscapeNewStyleUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;

/* renamed from: X.06pa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1769106pa implements C078W, InterfaceC2294171EkG {
    public ImageView a;
    public View b;
    public View c;
    public View d;
    public LiveCircleProgressView e;
    public InterfaceC2294141EkD f;
    public InterfaceC1769506pe g;
    public final FragmentActivity h;
    public DataCenter i;
    public Room j;
    public final boolean k;
    public Disposable l;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.InterfaceC2294171EkG
    public final void onProgressChange(float f) {
    }

    @Override // X.InterfaceC2294171EkG
    public final void onStatusChange(BacktrackState backtrackState) {
    }

    @Override // X.C078W
    public final void qd(AbstractC1128204Mr abstractC1128204Mr) {
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final RedDot q() {
        return C1770006pj.LJIILLIIL;
    }

    @Override // X.C078W
    public final boolean showRedDot() {
        return LivePluginProperties.LIVE_SHOW_BACKTRACE_RED_DOT.LIZ().booleanValue();
    }

    public final void LIZIZ() {
        Object obj;
        switch (C2294221EkL.LIZ[this.g.LIZ().ordinal()]) {
            case 1:
            case 2:
            case 3:
                if (C1952607e5.LIZLLL(this.i)) {
                    ToastUtil.centerToast(R.string.__res_0x7f11ab2f);
                    break;
                } else {
                    this.i.lambda$put$1("cmd_save_back_record_preview_info", new Object());
                    this.f.LIZIZ();
                    break;
                }
            case 4:
            case 5:
            case 6:
                FragmentActivity fragmentActivity = this.h;
                if (fragmentActivity != null) {
                    LiveAudienceBacktrackPreviewDialog.open(fragmentActivity, this.i, "", null);
                    break;
                }
                break;
        }
        HashMap map = new HashMap();
        Room room = this.j;
        if (room != null) {
            map.put("live_type", C0C7G.LIZ(room.getStreamType()));
            map.put("request_page", "live_room");
        }
        String str = "0";
        if (this.k) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("room_orientation", obj);
        if (this.g.LIZ() == BacktrackState.BACKTRACK_DOING) {
            str = ProfileManager.VERSION;
        }
        map.put("is_record_status", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_watched_record_button_click", map, Room.class, C274780Aj3.class);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1769106pa.class.getName());
            LIZ(this, view);
        }
    }

    public C1769106pa(FragmentActivity fragmentActivity, boolean z) {
        this.k = z;
        this.h = fragmentActivity;
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        Disposable disposable = this.l;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static void LIZ(C1769106pa c1769106pa, View view) {
        String simpleName;
        c1769106pa.getClass();
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_SHOW_BACKTRACE_RED_DOT;
        if (pluginProperty.LIZ().booleanValue()) {
            C289910BHu.LJ(pluginProperty, Boolean.FALSE);
            C1673506aA.LJFF().LIZLLL(ToolbarButton.MORE, new C07BA(false));
        }
        UIUtils.setViewVisibility(c1769106pa.d, 4);
        if (!((IUserService) ServiceManager.getService(IUserService.class)).user().isLogin()) {
            c1769106pa.l = ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).login(view.getContext(), MiddlewareLoginParams.builder().build()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(c1769106pa, 417), new C694602gf());
        } else {
            c1769106pa.LIZIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1769106pa.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarAudienceScreenRecordBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarAudienceScreenRecordBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) throws Throwable {
        int i;
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        InterfaceC2294141EkD interfaceC2294141EkD = (InterfaceC2294141EkD) dataCenter.get("data_audience_backtrace_service");
        this.f = interfaceC2294141EkD;
        if (viewGroup != null && interfaceC2294141EkD != null) {
            if (this.k) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), R.layout.__res_0x7f0d42e9, viewGroup, true);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), R.layout.__res_0x7f0d42e8, viewGroup, true);
            }
            this.i = dataCenter;
            this.j = (Room) dataCenter.get("data_room");
            this.g = this.f.LIZLLL();
            this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.lvs);
            this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.progress_view);
            this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.iq5);
            this.e = (LiveCircleProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.progress);
            this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot);
            this.e.setProgressColor(-1291845633);
            this.e.setCircleWidth(C1621630sBy.LIZJ(2.0f));
            this.e.setBgCircleWidth(C1621630sBy.LIZJ(2.0f));
            this.e.setBgCircleColor(436207615);
            this.e.setMaxProgress(100);
            this.g.LIZIZ(this);
            if (!this.k && LandscapeNewStyleUtils.LIZIZ()) {
                this.a.setImageResource(R.drawable.__res_0x7f086be6);
            }
            if (C1769906pi.LIZ.getValue().longValue() != 60) {
                ImageView imageView = this.a;
                Context contextLJI = C1621630sBy.LJI();
                if (this.k) {
                    i = R.drawable.__res_0x7f086bdf;
                } else if (LandscapeNewStyleUtils.LIZIZ()) {
                    i = R.drawable.__res_0x7f086be1;
                } else {
                    i = R.drawable.__res_0x7f086be0;
                }
                imageView.setImageDrawable(ContextCompat.getDrawable(contextLJI, i));
            }
            UIUtils.setViewVisibility(this.a, 0);
            UIUtils.setViewVisibility(this.b, 4);
            UIUtils.setViewVisibility(this.c, 4);
            HashMap map = new HashMap();
            Room room = this.j;
            if (room != null) {
                map.put("live_type", C0C7G.LIZ(room.getStreamType()));
                map.put("request_page", "live_room");
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_watched_record_button_show", map, Room.class, C274780Aj3.class);
        }
    }
}
