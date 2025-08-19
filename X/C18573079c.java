package X;

import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.079c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18573079c {
    public final Context LIZ;
    public boolean LIZIZ;
    public C1438100nPx LIZJ;
    public C1438100nPx LIZLLL;
    public C1438100nPx LJ;
    public C1438100nPx LJFF;
    public C1438100nPx LJI;
    public C1438100nPx LJII;
    public C1438100nPx LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public View LJIIJJI;
    public DataCenter LJIIL;
    public CompositeDisposable LJIILIIL;

    public final View LIZIZ() {
        if (!this.LJIIIZ) {
            return null;
        }
        return this.LJIIJJI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZJ() {
        C1438100nPx c1438100nPx;
        DataCenter dataCenter;
        Boolean bool;
        int iCurrentTimeMillis;
        if (!this.LJIIIZ || this.LJIIJ || (((c1438100nPx = this.LJ) != null && c1438100nPx.LJII()) || (dataCenter = this.LJIIL) == null || (bool = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.FALSE)) == null || !bool.booleanValue() || this.LIZIZ)) {
            return false;
        }
        Integer numLIZ = LivePluginProperties.COMMERCE_GOODS_PAGE_STATUS.LIZ();
        if (numLIZ != null && (numLIZ.intValue() == 1 || numLIZ.intValue() == 2)) {
            return false;
        }
        IUser currentUser = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        String secUid = currentUser.getSecUid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_dou_plus_coupon_show_time_");
        sb.append(secUid);
        long jLongValue = ((Long) new PluginProperty(StringBuilderCache.release(sb), 0L).LIZ()).longValue();
        if (jLongValue == 0) {
            iCurrentTimeMillis = UserPublishActiveness.INVALID_VALUE;
        } else {
            iCurrentTimeMillis = (int) ((System.currentTimeMillis() - jLongValue) / 86400000);
        }
        JSONObject clientDouPlusPopupSettings = ((ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class)).getClientDouPlusPopupSettings();
        int iOptInt = 14;
        if (clientDouPlusPopupSettings != null) {
            iOptInt = clientDouPlusPopupSettings.optInt("douplus_live_bubble_coupon_interval_days", 14);
        }
        if (iCurrentTimeMillis < iOptInt) {
            return false;
        }
        return true;
    }

    public final void LJ() {
        View view = this.LJIIJJI;
        if (view == null) {
            return;
        }
        String secUid = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getSecUid();
        if (C277080Aml.LJIIIZ(secUid).LIZ().booleanValue()) {
            return;
        }
        C289910BHu.LJ(C277080Aml.LJIIIZ(secUid), Boolean.TRUE);
        View viewInflate = LayoutInflater.from(this.LIZ).inflate(R.layout.__res_0x7f0d4315, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_content);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText(R.string.__res_0x7f11b198);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS41S0100000_3(this, 156));
        C1438100nPx c1438100nPx = new C1438100nPx(this.LIZ);
        c1438100nPx.d = viewInflate;
        c1438100nPx.e = 0;
        c1438100nPx.f6901m = 5L;
        c1438100nPx.n = true;
        c1438100nPx.l = true;
        c1438100nPx.g = true;
        c1438100nPx.LIZ();
        this.LJII = c1438100nPx;
        Intrinsics.checkNotNull(c1438100nPx);
        c1438100nPx.LJIIIIZZ(view, 1, 4, 0, -4);
    }

    public C18573079c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LJIIIZ = true;
        this.LJIILIIL = new CompositeDisposable();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(boolean z) {
        if (z) {
            if (LIZJ()) {
                ((ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class)).fetchDouLiveCouponToast(new InterfaceC1698806eF() { // from class: X.079j
                    @Override // X.InterfaceC1698806eF
                    public final void onChanged(Object obj) {
                        String str = (String) obj;
                        if (this.a.LIZJ()) {
                            this.a.LIZLLL(str, true);
                        }
                    }
                });
                return;
            }
            return;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && this.LJIIIZ && !this.LJIIJ) {
            JSONObject clientDouPlusPopupSettings = ((ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class)).getClientDouPlusPopupSettings();
            if (clientDouPlusPopupSettings != null && clientDouPlusPopupSettings.optInt("douplus_live_bubble_delay_mins", 5) == -1) {
                return;
            }
            C1438100nPx c1438100nPx = this.LJ;
            if ((c1438100nPx != null && c1438100nPx.LJII()) || !roomContextLIZLLL.LJJJJZI().getValue().booleanValue() || this.LIZIZ) {
                return;
            }
            IUser currentUser = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser();
            Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
            String secUid = currentUser.getSecUid();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("has_dou_plus_popup_show_");
            sb.append(secUid);
            if (((Boolean) new PluginProperty(StringBuilderCache.release(sb), Boolean.FALSE).LIZ()).booleanValue()) {
                return;
            }
            IUser curUser = C1606010rmm.LIZIZ.user().getCurUser();
            if (!currentUser.isEnableShowCommerceSale() && curUser.getEnterprise() < 1) {
                return;
            }
            JSONObject clientDouPlusPopupSettings2 = ((ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class)).getClientDouPlusPopupSettings();
            String strOptString = "DOU+助你上热门";
            if (clientDouPlusPopupSettings2 != null) {
                strOptString = clientDouPlusPopupSettings2.optString("douplus_live_bubble_text", "DOU+助你上热门");
            }
            LIZLLL(strOptString, false);
        }
    }

    public static void LIZ(String str, Map map) {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZIZ = "live_take_detail";
        c274780Aj3.LIZ = "live_take";
        iLiveLoggerLIZLLL.sendLog(str, map, c274780Aj3, Room.class);
    }

    public final void LIZLLL(String str, boolean z) {
        View viewLIZIZ;
        if (TextUtils.isEmpty(str) || (viewLIZIZ = LIZIZ()) == null) {
            return;
        }
        View viewInflate = LayoutInflater.from(this.LIZ).inflate(R.layout.__res_0x7f0d3ad4, (ViewGroup) null);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_content)).setText(str);
        C1438100nPx c1438100nPx = new C1438100nPx(this.LIZ);
        c1438100nPx.d = viewInflate;
        c1438100nPx.e = 0;
        c1438100nPx.f6901m = 3L;
        c1438100nPx.n = true;
        c1438100nPx.l = true;
        c1438100nPx.LIZ();
        Intrinsics.checkNotNull(c1438100nPx);
        c1438100nPx.LJIIIIZZ(viewLIZIZ, 1, 4, 0, -8);
        this.LJIIIZ = false;
        if (z) {
            IUser currentUser = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser();
            Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
            String secUid = currentUser.getSecUid();
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("last_dou_plus_coupon_show_time_");
            sb.append(secUid);
            C289910BHu.LJ(new PluginProperty(StringBuilderCache.release(sb), 0L), Long.valueOf(jCurrentTimeMillis));
            ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
            Mob.Extra extraObtain = Mob.Extra.obtain();
            extraObtain.put("toast_type", "coupon");
            iLiveDouPlusService.logEvent(false, "show_dou_live_toast", "", extraObtain.map());
            return;
        }
        IUser currentUser2 = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser2, "getCurrentUser(...)");
        String secUid2 = currentUser2.getSecUid();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("has_dou_plus_popup_show_");
        sb2.append(secUid2);
        C289910BHu.LJ(new PluginProperty(StringBuilderCache.release(sb2), Boolean.FALSE), Boolean.TRUE);
        ILiveDouPlusService iLiveDouPlusService2 = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
        Mob.Extra extraObtain2 = Mob.Extra.obtain();
        extraObtain2.put("bubble_type", "remind_position");
        iLiveDouPlusService2.logEvent(false, "show_dou_live_bubble", "", extraObtain2.map());
    }
}
