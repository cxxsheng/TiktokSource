package X;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.room.LiveRoomCacheManager;
import com.bytedance.android.livesdk.config.LIVE_PINCH_CLEAR_SCREEN_ENABLE;
import com.bytedance.android.livesdk.config.MultiSceneInnerDrawPreloadConfig;
import com.bytedance.android.livesdk.live.LiveInnerCommonController;
import com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider;
import com.bytedance.android.livesdk.slideuptip.SlideUpTipsTriggerSource;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.LoadMoreTrigger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import t.TimonTransmit;

/* renamed from: X.0Aiq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C274650Aiq extends C277150Ams {
    public final /* synthetic */ String i;
    public final /* synthetic */ String j;
    public final /* synthetic */ int k;
    public final /* synthetic */ Bundle l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C271440Adf f1355m;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        TimonTransmit.android_view_View_post(this.f1355m.v2, new Runnable() { // from class: X.0Ai1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws NumberFormatException {
                C271440Adf c271440Adf;
                C275350Ajy c275350Ajy;
                if (this.a.f1355m.getActivity() != null && !this.a.f1355m.getActivity().isFinishing()) {
                    C271440Adf c271440Adf2 = this.a.f1355m;
                    c271440Adf2.getClass();
                    if (c271440Adf2.getCurrentFragment() != null && (c275350Ajy = (c271440Adf = this.a.f1355m).b4) != null) {
                        c275350Ajy.onPageSelected(c271440Adf.v2.getCurrentItem());
                    }
                    this.a.f1355m.wW(LoadMoreTrigger.DATA_NOTIFY_TRIGGER.getSource(), false);
                }
            }
        });
        String strHV = this.f1355m.HV();
        this.f1355m.getClass();
        C271440Adf c271440Adf = this.f1355m;
        AbstractC272200Aet abstractC272200Aet = c271440Adf.P2;
        C272790Afq c272790Afq = c271440Adf.G5;
        if (C271970AeW.LIZJ) {
            C271970AeW.LIZIZ(strHV, abstractC272200Aet, false, c272790Afq);
        }
        C271440Adf c271440Adf2 = this.f1355m;
        if (c271440Adf2.p2 != null) {
            FragmentActivity activity = c271440Adf2.getActivity();
            C271440Adf c271440Adf3 = this.f1355m;
            AbstractC272200Aet abstractC272200Aet2 = c271440Adf3.P2;
            C272270Af0 c272270Af0 = c271440Adf3.p2;
            String strHV2 = c271440Adf3.HV();
            String strIV = this.f1355m.IV();
            InterfaceC274590Aik interfaceC274590Aik = new InterfaceC274590Aik() { // from class: X.0AiJ
                @Override // X.InterfaceC274590Aik
                public final boolean LIZ() {
                    LiveInnerCommonController liveInnerCommonController = this.LIZ.f1355m.Q4;
                    if (liveInnerCommonController != null && liveInnerCommonController.LIZ() != null) {
                        return this.LIZ.f1355m.Q4.LIZ().LJIILIIL;
                    }
                    return false;
                }
            };
            if (C274600Ail.LJI) {
                C274600Ail.LJIIJJI(activity, abstractC272200Aet2, false, c272270Af0, strHV2, strIV, SlideUpTipsTriggerSource.LOAD_MORE, interfaceC274590Aik);
            }
            this.f1355m.p2 = null;
        }
    }

    @Override // X.C277150Ams, com.bytedance.android.livesdk.widget.LiveFragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup viewGroup, int i) {
        boolean z;
        Room room;
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC275220Ajl interfaceC275220Ajl = (InterfaceC275220Ajl) super.instantiateItem(viewGroup, i);
        interfaceC275220Ajl.getRealAction().setLiveRoomListener(this.f1355m);
        if (interfaceC275220Ajl.getFragment() != null) {
            interfaceC275220Ajl.getFragment().getArguments().putString("extra_enter_source_uniqueid", this.f1355m.GV());
            interfaceC275220Ajl.getFragment().getArguments().putInt("rts_preload_state", this.f1355m.getArguments().getInt("rts_preload_state"));
            interfaceC275220Ajl.getFragment().getArguments().putString("live.intent.extra.ENTER_LIVE_SOURCE", this.i);
            if (LIVE_PINCH_CLEAR_SCREEN_ENABLE.INSTANCE.getValue().booleanValue() && (this.f1355m.getArguments().getBoolean("live_pinch_log") || this.f1355m.getArguments().getBoolean("enter_from_pinch"))) {
                interfaceC275220Ajl.getFragment().getArguments().putBoolean("live_pinch_log", true);
            }
            interfaceC275220Ajl.getFragment().getArguments().putString("enter_from_merge", this.f1355m.P0);
            interfaceC275220Ajl.getFragment().getArguments().putString("enter_method", this.f1355m.L0);
            interfaceC275220Ajl.getFragment().getArguments().putLong("live.intent.extra.EXTRA_LIVE_PLAY_FRAGMENT_CREATE", jCurrentTimeMillis);
            interfaceC275220Ajl.getFragment().getArguments().putString("extra_room_business_extra", this.j);
            if (i == 0) {
                if (this.f1355m.O4 instanceof Parcelable) {
                    interfaceC275220Ajl.getFragment().getArguments().putParcelable("live.intent.extra.MONITOR_SESSION_PARCELABLE", (Parcelable) this.f1355m.O4);
                }
                this.f1355m.k5 = interfaceC275220Ajl;
            }
            interfaceC275220Ajl.getFragment().getArguments().putLong("live.intent.extra.EXTRA_LIVE_PLAY_FRAGMENT_CREATE", jCurrentTimeMillis);
            if (this.f1355m.P2 instanceof DrawRoomListProvider) {
                interfaceC275220Ajl.getFragment().getArguments().putString("scene_id", "1005");
            }
            if (this.k == i) {
                interfaceC275220Ajl.getFragment().getArguments().putBoolean("first_enter_room", true);
                C271440Adf c271440Adf = this.f1355m;
                if (c271440Adf.q) {
                    c271440Adf.q = false;
                    interfaceC275220Ajl.getRealAction().onSelected(true);
                }
                if (C274750Aj0.LIZ.getValue().booleanValue()) {
                    if (!this.f1355m.p.booleanValue()) {
                        this.f1355m.p = Boolean.TRUE;
                        interfaceC275220Ajl.getFragment().getArguments().putBoolean("first_enter_for_radio", true);
                    } else {
                        interfaceC275220Ajl.getFragment().getArguments().remove("first_enter_for_radio");
                    }
                }
            }
            C271440Adf c271440Adf2 = this.f1355m;
            if (c271440Adf2.j5 == i) {
                c271440Adf2.j5 = -1;
                interfaceC275220Ajl.getFragment().getArguments().putBoolean("extra_need_prefetch_room_info", true);
            }
            this.f1355m.A.LJIILJJIL(interfaceC275220Ajl.getFragment().getArguments(), this.l);
            RoomBundleUtilsKt.putEnterLiveExtra(interfaceC275220Ajl.getFragment().getArguments(), this.l);
            Bundle arguments = interfaceC275220Ajl.getFragment().getArguments();
            if (this.f1355m.getArguments() != null && this.f1355m.getArguments().getBoolean("adapting_bottom", false)) {
                z = true;
            } else {
                z = false;
            }
            arguments.putBoolean("adapting_bottom", z);
            interfaceC275220Ajl.getFragment().getArguments().putInt("extra_live_room_draw_index", i);
            interfaceC275220Ajl.getRealAction().setScrollStatusObservable(this.f1355m.D4);
            interfaceC275220Ajl.getRealAction().setRefreshStatusObservable(this.f1355m.C4);
            int i2 = this.f1355m.getArguments().getInt("live.intent.extra.DESIRED_TOP_SPACE_HEIGHT", -1);
            if (i2 == -1) {
                C1503405np.LIZJ = false;
            } else {
                C1503405np.LIZJ = true;
                interfaceC275220Ajl.getFragment().getArguments().putInt("live.intent.extra.DESIRED_TOP_SPACE_HEIGHT", i2);
            }
            interfaceC275220Ajl.getFragment().getArguments().putBoolean("extra_from_live_room_fragment", true);
            this.f1355m.gW(interfaceC275220Ajl);
            AbstractC272200Aet abstractC272200Aet = this.f1355m.P2;
            if (abstractC272200Aet != null && abstractC272200Aet.LJJIIJ().size() > i && (room = this.f1355m.P2.LJJIIJ().get(i)) != null) {
                C529270KiY.LIZ.LIZ(room.getIdStr(), room.getGameStickerTypes());
                if (room.hasMicRoomField()) {
                    Lazy<LiveRoomCacheManager> lazy = LiveRoomCacheManager.LIZLLL;
                    C04KM.LIZ().LIZLLL(room.getId());
                } else if (C284470Ayg.LIZJ()) {
                    Lazy<LiveRoomCacheManager> lazy2 = LiveRoomCacheManager.LIZLLL;
                    C04KM.LIZ().LJ(room);
                }
                interfaceC275220Ajl.getFragment().getArguments().putBoolean("live.intent.extra.extra_room_disable_texture_render", !C0ZNW.LIZ(room));
                if (MultiSceneInnerDrawPreloadConfig.INSTANCE.isInnerDrawPreload()) {
                    C445490HSe.LIZIZ(interfaceC275220Ajl.getFragment().getArguments(), "multi_scene_pre_load_room_binder", new BinderC280170Ark(room));
                }
            }
        }
        return interfaceC275220Ajl;
    }

    @Override // X.C277150Ams, com.bytedance.android.livesdk.widget.LiveFragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        super.destroyItem(viewGroup, i, obj);
        C271440Adf c271440Adf = this.f1355m;
        if (obj == c271440Adf.k5) {
            c271440Adf.k5 = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C274650Aiq(C271440Adf c271440Adf, FragmentManager fragmentManager, AbstractC272200Aet abstractC272200Aet, InterfaceC272670Afe interfaceC272670Afe, String str, String str2, String str3, int i, Bundle bundle) {
        super(fragmentManager, abstractC272200Aet, interfaceC272670Afe, str);
        this.f1355m = c271440Adf;
        this.i = str2;
        this.j = str3;
        this.k = i;
        this.l = bundle;
    }
}
