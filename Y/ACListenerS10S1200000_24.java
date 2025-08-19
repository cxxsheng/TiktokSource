package Y;

import X.C0XNL;
import X.C1030900cpB;
import X.C1031020cpN;
import X.C1031040cpP;
import X.C2188171Adg;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistShootBottomFragment;
import com.ss.android.ugc.aweme.dsp.playlist.videopublishment.PlaylistVideoEntranceFragment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class ACListenerS10S1200000_24 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS10S1200000_24 aCListenerS10S1200000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS10S1200000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S1200000_24.class.getName());
            LIZ$0(aCListenerS10S1200000_24, view);
        }
    }

    public static final void onClick$1(ACListenerS10S1200000_24 aCListenerS10S1200000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS10S1200000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S1200000_24.class.getName());
            LIZ$1(aCListenerS10S1200000_24, view);
        }
    }

    public static final void onClick$2(ACListenerS10S1200000_24 aCListenerS10S1200000_24, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS10S1200000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S1200000_24.class.getName());
            LIZ$2(aCListenerS10S1200000_24, view);
        }
    }

    public static final void onClick$3(ACListenerS10S1200000_24 aCListenerS10S1200000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS10S1200000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S1200000_24.class.getName());
            LIZ$3(aCListenerS10S1200000_24, view);
        }
    }

    public static void LIZ$0(ACListenerS10S1200000_24 aCListenerS10S1200000_24, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS10S1200000_24.l1)) {
            PlaylistVideoEntranceFragment playlistVideoEntranceFragment = (PlaylistVideoEntranceFragment) aCListenerS10S1200000_24.l2;
            if (!playlistVideoEntranceFragment.g) {
                if (aCListenerS10S1200000_24.s0 != null) {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), aCListenerS10S1200000_24.s0, null, null, 0, false, null, false, 252, null);
                }
            } else {
                MusicLoggerUtil.LJIILLIIL("auto_product", playlistVideoEntranceFragment.f);
                C2188171Adg c2188171AdgVV = ((PlaylistVideoEntranceFragment) aCListenerS10S1200000_24.l2).vV();
                c2188171AdgVV.f.postValue(c2188171AdgVV.c);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S1200000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.vid186.PlaylistVideoEntranceFragment$initView$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_dsp_playlist_videopublishment_PlaylistVideoEntranceFragment$initView$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS10S1200000_24 aCListenerS10S1200000_24, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS10S1200000_24.l1)) {
            PlaylistVideoEntranceFragment playlistVideoEntranceFragment = (PlaylistVideoEntranceFragment) aCListenerS10S1200000_24.l2;
            if (!playlistVideoEntranceFragment.g) {
                if (aCListenerS10S1200000_24.s0 != null) {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), aCListenerS10S1200000_24.s0, null, null, 0, false, null, false, 252, null);
                }
            } else {
                MusicLoggerUtil.LJIILLIIL("shoot", playlistVideoEntranceFragment.f);
                PlaylistVideoEntranceFragment playlistVideoEntranceFragment2 = (PlaylistVideoEntranceFragment) aCListenerS10S1200000_24.l2;
                playlistVideoEntranceFragment2.getClass();
                try {
                    new MusicPlaylistShootBottomFragment("kTempMusicPlaylistID", playlistVideoEntranceFragment2.vV(), false).show(playlistVideoEntranceFragment2.getParentFragmentManager(), playlistVideoEntranceFragment2.getTag());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.vid186.pla88", "chousvi", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S1200000_24.toString());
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
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.pla6.vid186.PlaylistVideoEntranceFragment$initView$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_dsp_playlist_videopublishment_PlaylistVideoEntranceFragment$initView$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS10S1200000_24 aCListenerS10S1200000_24, View view) {
        String strLIZLLL;
        Integer numLJIIJ;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS10S1200000_24.l1)) {
            SmartRouter.buildRoute(((C1030900cpB) aCListenerS10S1200000_24.l2).itemView.getContext(), aCListenerS10S1200000_24.s0).open();
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", "collection_ysz_list");
            eventMapBuilder.appendParam("previous_page", "show_personal_collection");
            C1031040cpP c1031040cpP = ((C1030900cpB) aCListenerS10S1200000_24.l2).g;
            if (c1031040cpP != null) {
                strLIZLLL = c1031040cpP.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            eventMapBuilder.appendParam("movie_name", strLIZLLL);
            eventMapBuilder.appendParam("next_page", "buy_ticket_page_detail_two");
            C1031040cpP c1031040cpP2 = ((C1030900cpB) aCListenerS10S1200000_24.l2).g;
            if (c1031040cpP2 != null) {
                numLJIIJ = c1031040cpP2.LJIIJ();
            } else {
                numLJIIJ = null;
            }
            eventMapBuilder.appendParam("button_text", numLJIIJ);
            eventMapBuilder.appendParam("maidian_type", 1);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_yszlist_button", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.favorites.viewholder.MediumCollectViewHolderV2", "com.ss.android.ugc.aweme.favorites.viewholder.MediumCollectViewHolderV2$bindView$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_favorites_viewholder_MediumCollectViewHolderV2$bindView$$inlined$setDebounceClickListener$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S1200000_24.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.vie.MediumCollectViewHolderV2$bindView$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_favorites_viewholder_MediumCollectViewHolderV2$bindView$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS10S1200000_24 aCListenerS10S1200000_24, View view) throws JSONException {
        String strLJ;
        String strLIZLLL;
        Integer numLJIIJ;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS10S1200000_24.l1)) {
            Context context = ((C1031020cpN) aCListenerS10S1200000_24.l2).itemView.getContext();
            C1031040cpP c1031040cpP = ((C1031020cpN) aCListenerS10S1200000_24.l2).k;
            if (c1031040cpP != null) {
                strLJ = c1031040cpP.LJ();
            } else {
                strLJ = null;
            }
            if (context != null && !TextUtils.isEmpty("play_source_list") && !TextUtils.isEmpty("String") && !TextUtils.isEmpty(strLJ)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", "String");
                    jSONObject.put("value", strLJ);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.vie.MediumCollectViewHolder", "sexbrspva", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                KevaSpAopHook.getSharedPreferences(context, "xbridge-storage", 0).edit().putString("play_source_list", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
            }
            SmartRouter.buildRoute(((C1031020cpN) aCListenerS10S1200000_24.l2).itemView.getContext(), aCListenerS10S1200000_24.s0).open();
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", "collection_ysz_list");
            eventMapBuilder.appendParam("previous_page", "show_personal_collection");
            C1031040cpP c1031040cpP2 = ((C1031020cpN) aCListenerS10S1200000_24.l2).k;
            if (c1031040cpP2 != null) {
                strLIZLLL = c1031040cpP2.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            eventMapBuilder.appendParam("movie_name", strLIZLLL);
            eventMapBuilder.appendParam("next_page", "buy_ticket_page_detail_two");
            C1031040cpP c1031040cpP3 = ((C1031020cpN) aCListenerS10S1200000_24.l2).k;
            if (c1031040cpP3 != null) {
                numLJIIJ = c1031040cpP3.LJIIJ();
            } else {
                numLJIIJ = null;
            }
            eventMapBuilder.appendParam("button_text", numLJIIJ);
            eventMapBuilder.appendParam("maidian_type", 1);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_yszlist_button", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.favorites.viewholder.MediumCollectViewHolder", "com.ss.android.ugc.aweme.favorites.viewholder.MediumCollectViewHolder$bindView$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_favorites_viewholder_MediumCollectViewHolder$bindView$$inlined$setDebounceClickListener$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
            EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
            eventMapBuilder2.appendParam(((C1031020cpN) aCListenerS10S1200000_24.l2).h2());
            eventMapBuilder2.appendParam("area", "button");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("collection_ip_cell_click", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.favorites.viewholder.MediumCollectViewHolder", "com.ss.android.ugc.aweme.favorites.viewholder.MediumCollectViewHolder$bindView$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_favorites_viewholder_MediumCollectViewHolder$bindView$$inlined$setDebounceClickListener$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S1200000_24.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fav1.vie.MediumCollectViewHolder$bindView$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_favorites_viewholder_MediumCollectViewHolder$bindView$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS10S1200000_24(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
