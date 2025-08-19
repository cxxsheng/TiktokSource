package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.paramtransfer.RoomParamsConsumeStage;
import com.bytedance.android.livesdk.room.LiveScope;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.enterparam.CommonEnterParamsData;
import com.bytedance.android.livesdkapi.feed.LoadMoreTrigger;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ahn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final /* synthetic */ class RunnableC274000Ahn implements Runnable {
    public final /* synthetic */ C271440Adf a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ String d;
    public final /* synthetic */ long e;

    public /* synthetic */ RunnableC274000Ahn(C271440Adf c271440Adf, String str, Bundle bundle, String str2, long j) {
        this.a = c271440Adf;
        this.b = str;
        this.c = bundle;
        this.d = str2;
        this.e = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        boolean z;
        Bundle bundle;
        C271440Adf c271440Adf = this.a;
        String str2 = this.b;
        Bundle bundle2 = this.c;
        String string = this.d;
        long j = this.e;
        int i = C271440Adf.J5;
        InterfaceC275220Ajl currentFragment = c271440Adf.getCurrentFragment();
        if (currentFragment != null && currentFragment.getFragment() != null) {
            c271440Adf.G3 = null;
            C275350Ajy c275350Ajy = c271440Adf.b4;
            if (c275350Ajy == null) {
                LiveTraceLogger.inst().getClass();
                AbstractC212611182c.LIZLLL("LiveRoomFragment", "mPageChangeListener is null !");
                C1131604Nz c1131604Nz = c271440Adf.x1;
                c1131604Nz.LIZJ = Boolean.FALSE;
                c1131604Nz.LIZLLL = GeckoXAdapter.DEFAULT_BUCKET_ID;
                return;
            }
            c275350Ajy.b = currentFragment;
            c271440Adf.h5 = 0;
            Bundle arguments = c271440Adf.getArguments();
            if (C277990AoE.LJ(c271440Adf.getArguments())) {
                str = "draw";
            } else {
                str = "click";
            }
            c271440Adf.i5 = arguments.getString("live.intent.extra.ENTER_TYPE", str);
            C04ZS c04zs = c271440Adf.p4;
            if (c04zs != null && c04zs.i && c271440Adf.r) {
                c271440Adf.i5 = "draw";
            }
            currentFragment.getFragment().getArguments().putString("live.intent.extra.ENTER_TYPE", c271440Adf.i5);
            currentFragment.getFragment().getArguments().putString("live.intent.extra.PAGE_DELAY_TYPE", str2);
            currentFragment.getFragment().getArguments().putString("live.intent.extra.EXTRA_ENTER_FEED_STYLE", c271440Adf.Y4);
            currentFragment.getFragment().getArguments().putString("draw_order", String.valueOf(c271440Adf.v2.getCurrentItem()));
            String string2 = c271440Adf.getArguments().getString("enter_from_merge_recommend", "");
            Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(c271440Adf.getArguments());
            if (TextUtils.isEmpty(string2) && enterLiveExtra != null) {
                string2 = enterLiveExtra.getString("enter_from_merge_recommend", "");
            }
            long j2 = c271440Adf.getArguments().getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", 0L);
            long j3 = c271440Adf.getArguments().getLong("live.intent.extra.EXTRA_BEGIN_START_ACTIVITY_TIME");
            long j4 = c271440Adf.getArguments().getLong("live.intent.extra.EXTRA_ACTIVITY_ON_CREATE_TIME");
            String string3 = c271440Adf.getArguments().getString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", "");
            currentFragment.getFragment().getArguments().putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", j2);
            currentFragment.getFragment().getArguments().putLong("live.intent.extra.EXTRA_BEGIN_START_ACTIVITY_TIME", j3);
            currentFragment.getFragment().getArguments().putLong("live.intent.extra.EXTRA_ACTIVITY_ON_CREATE_TIME", j4);
            currentFragment.getFragment().getArguments().putString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", string3);
            currentFragment.getFragment().getArguments().putLong("live.intent.extra.EXTRA_LIVE_PLAY_FRAGMENT_END", System.currentTimeMillis());
            String string4 = c271440Adf.getArguments().getString("live.intent.extra.EXTRA_PICO_ROOM_BG_INFO", "");
            if (!TextUtils.isEmpty(string4)) {
                currentFragment.getFragment().getArguments().putString("live.intent.extra.EXTRA_PICO_ROOM_BG_INFO", string4);
            }
            currentFragment.getFragment().getArguments().putLong("live.intent.extra.EXTRA_VS_CAMERA_ID", c271440Adf.getArguments().getLong("live.intent.extra.EXTRA_VS_CAMERA_ID", 0L));
            c271440Adf.Q4.LJ(c271440Adf.v2, c271440Adf.P2);
            boolean z2 = true;
            c271440Adf.Q4.LIZLLL(c271440Adf.g5, true);
            if (enterLiveExtra != null) {
                String string5 = enterLiveExtra.getString("live_reason", "");
                if (!TextUtils.isEmpty(string5)) {
                    enterLiveExtra.putString("live_reason", string5);
                }
            }
            CommonEnterParamsData commonEnterParamsDataLIZ = C275890Akq.LIZ(c271440Adf.getArguments());
            if (commonEnterParamsDataLIZ != null && enterLiveExtra != null) {
                enterLiveExtra.putBundle("live.intent.extra.live_common_first_room", commonEnterParamsDataLIZ.LIZIZ());
                enterLiveExtra.putBundle("live.intent.extra.live_common_first_show_room", CommonEnterParamsData.LJ(commonEnterParamsDataLIZ.f));
            }
            c271440Adf.getContext();
            C271440Adf.aW(c271440Adf.getArguments(), RoomParamsConsumeStage.START_FIRST_ROOM);
            long j5 = c271440Adf.getArguments().getLong("live.intent.extra.EXTRA_ENTER_ROOM_STAR_TIME", 0L);
            String string6 = c271440Adf.getArguments().getString("live.intent.extra.EXTRA_ENTER_ROOM_STAR_TYPE", "");
            currentFragment.getFragment().getArguments().putLong("live.intent.extra.EXTRA_ENTER_ROOM_STAR_TIME", j5);
            currentFragment.getFragment().getArguments().putLong("live.intent.extra.EXTRA_PREVIEW_ENTER_ROOM_STAR_TIME", j5);
            currentFragment.getFragment().getArguments().putString("live.intent.extra.EXTRA_ENTER_ROOM_STAR_TYPE", string6);
            currentFragment.getFragment().getArguments().putLong("live.intent.extra.EXTRA_ENTER_ROOM_STAR_INNER_TIME", c271440Adf.Z4);
            currentFragment.getFragment().getArguments().putString("enter_from_merge_recommend", string2);
            c271440Adf.gW(currentFragment);
            IAutoPageChangeManager iAutoPageChangeManager = c271440Adf.m4;
            if (iAutoPageChangeManager != null) {
                iAutoPageChangeManager.notifyPageChange(true);
            }
            C271630Ady c271630Ady = c271440Adf.F4;
            if (c271630Ady != null) {
                String str3 = c271440Adf.i5;
                Intrinsics.checkNotNullParameter(str3, "<set-?>");
                c271630Ady.LJI = str3;
            }
            if (c271440Adf.f != null) {
                c271440Adf.v2.getCurrentItem();
            }
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            if (filter != null) {
                filter.put("action_type", c271440Adf.i5);
            }
            currentFragment.startRoom();
            c271440Adf.r4 = true;
            C1131604Nz c1131604Nz2 = c271440Adf.x1;
            if (c1131604Nz2 != null) {
                c1131604Nz2.LIZJ = Boolean.TRUE;
            }
            boolean z3 = c271440Adf.getArguments().getBoolean("intercept_livesdk_live_show", false);
            if (bundle2 != null && bundle2.getBoolean("live.intent.extra.IS_BACK_PRE_ROOM_NOW", false)) {
                z = true;
            } else {
                z = false;
            }
            int i2 = currentFragment.getFragment().getArguments().getInt("live.intent.extra.ITEM_TYPE", -1);
            if (!TextUtils.equals(c271440Adf.i5, "draw") && !z && !TextUtils.equals(c271440Adf.P0, "ad_union") && !C274950AjK.LIZ(c271440Adf.P0, c271440Adf.L0) && !currentFragment.getFragment().getArguments().getBoolean("live.intent.extra.VS_SEND_SHOW_EVENT_INSIDE", false) && !"feed_top_popular_live".equals(c271440Adf.L0) && currentFragment.getFragment().getArguments().getString("live_chat_mention_msg") == null) {
                Bundle arguments2 = currentFragment.getFragment().getArguments();
                if (!((InterfaceC18559078o) ServiceManager.getService(InterfaceC18559078o.class)).isNeedSendShow(c271440Adf.P0, c271440Adf.L0) && !currentFragment.getFragment().getArguments().getBoolean("live.intent.extra.VS_SEND_SHOW_EVENT_INSIDE", false)) {
                    z2 = false;
                }
                arguments2.putBoolean("live.intent.extra.VS_NEED_SEED_SHOW", z2);
            } else {
                currentFragment.getFragment().getArguments().putBoolean("live.intent.extra.VS_NEED_SEED_SHOW", true);
                if (15 != i2 && 14 != i2 && !TextUtils.equals("trending_detail_subpage", c271440Adf.P0) && !z3) {
                    c271440Adf.WV(c271440Adf.i5, currentFragment.getFragment().getArguments(), 0);
                }
            }
            int i3 = C1155604Xf.LIZ;
            if (currentFragment.getRealAction() != null && (currentFragment.getRealAction().getCurState() == null || currentFragment.getRealAction().getCurState() == LiveRoomState.IDLE)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(c271440Adf.getContext(), R.string.__res_0x7f11a110, 0));
                c271440Adf.VV(0L, "", "init_state_invalid");
                c271440Adf.v4.exitRoom();
            }
            if (bundle2 != null) {
                bundle = bundle2.getBundle("live.intent.extra.ENTER_LIVE_EXTRA_V1");
                if (bundle != null) {
                    string = bundle.getString("live.intent.extra.ENTER_LIVE_SOURCE_V1", string);
                    bundle.remove("live.intent.extra.ENTER_LIVE_SOURCE_V1");
                    ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(Room.class);
                    if (filter2 != null) {
                        if (bundle.containsKey("is_game_data")) {
                            filter2.put("is_game_data", bundle.getString("is_game_data"));
                        } else {
                            filter2.remove("is_game_data");
                        }
                        if (bundle.containsKey("is_tag")) {
                            filter2.put("is_tag", bundle.getString("is_tag"));
                        } else {
                            filter2.remove("is_tag");
                        }
                    }
                }
            } else {
                bundle = null;
            }
            if (filter instanceof C274770Aj2) {
                filter.getClass();
            }
            if (i2 != 15 && i2 != 14) {
                c271440Adf.TV(string, j, c271440Adf.i5, currentFragment.getFragment().getArguments(), bundle);
            }
            c271440Adf.jW();
            C274950AjK.LIZIZ(currentFragment);
        } else {
            C1131604Nz c1131604Nz3 = c271440Adf.x1;
            c1131604Nz3.LIZJ = Boolean.FALSE;
            c1131604Nz3.LIZLLL = "4";
            C937020aNl.LIZ(new Throwable("startRoom failed"), "5", LiveScope.SESSION, String.valueOf(j), c271440Adf.P0, c271440Adf.L0, null);
        }
        c271440Adf.wW(LoadMoreTrigger.START_FIRST_ROOM_TRIGGER.getSource(), false);
        LiveVerticalViewPager liveVerticalViewPager = c271440Adf.v2;
        if (liveVerticalViewPager == null) {
            return;
        }
        c271440Adf.hW(liveVerticalViewPager.getCurrentItem());
    }
}
