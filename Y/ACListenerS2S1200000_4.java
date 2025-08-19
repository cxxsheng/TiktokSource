package Y;

import X.C041T;
import X.C08LE;
import X.C08MI;
import X.C08S5;
import X.C08XN;
import X.C09HE;
import X.C09HG;
import X.C09HI;
import X.C0XNL;
import X.C1327680kXr;
import X.C1327710kXu;
import X.C23477091s;
import X.InterfaceC23475091q;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.discover.model.SearchMusicHeaderInfoItem;
import com.ss.android.ugc.aweme.im.sdk.module.creatorfeedback.basicpanel.CreatorFeedbackPanelViewHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lvideo.ab.TheaterHistorySchema;
import com.ss.android.ugc.aweme.lvideo.common.BaseTrackPageVM;
import com.ss.android.ugc.aweme.lvideo.theater.block.HistoryBlock;
import com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils;
import com.ss.android.ugc.aweme.poi.model.LifeGovernNotice;
import com.ss.android.ugc.aweme.poi.model.feed.PoiCommonEntryStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiListBanner;
import com.ss.android.ugc.aweme.poi.search.PoiListBannerView;
import com.ss.android.ugc.aweme.poi.search.store.PoiPunishmentBannerView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes45.dex */
public class ACListenerS2S1200000_4 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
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
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS2S1200000_4 aCListenerS2S1200000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS2S1200000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S1200000_4.class.getName());
            LIZ$0(aCListenerS2S1200000_4, view);
        }
    }

    public static final void onClick$1(ACListenerS2S1200000_4 aCListenerS2S1200000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS2S1200000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S1200000_4.class.getName());
            LIZ$1(aCListenerS2S1200000_4, view);
        }
    }

    public static final void onClick$2(ACListenerS2S1200000_4 aCListenerS2S1200000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS2S1200000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S1200000_4.class.getName());
            LIZ$2(aCListenerS2S1200000_4, view);
        }
    }

    public static final void onClick$3(ACListenerS2S1200000_4 aCListenerS2S1200000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS2S1200000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S1200000_4.class.getName());
            LIZ$3(aCListenerS2S1200000_4, view);
        }
    }

    public static final void onClick$4(ACListenerS2S1200000_4 aCListenerS2S1200000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS2S1200000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S1200000_4.class.getName());
            LIZ$4(aCListenerS2S1200000_4, view);
        }
    }

    public static final void onClick$5(ACListenerS2S1200000_4 aCListenerS2S1200000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS2S1200000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S1200000_4.class.getName());
            LIZ$5(aCListenerS2S1200000_4, view);
        }
    }

    public static final void onClick$6(ACListenerS2S1200000_4 aCListenerS2S1200000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS2S1200000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S1200000_4.class.getName());
            LIZ$6(aCListenerS2S1200000_4, view);
        }
    }

    public static void LIZ$5(ACListenerS2S1200000_4 aCListenerS2S1200000_4, View view) {
        String simpleName;
        ((C1327710kXu) ((C1327680kXr) aCListenerS2S1200000_4.l2).x).LIZ(aCListenerS2S1200000_4.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S1200000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.SchoolSearchAdapter$1", "com_ss_android_ugc_aweme_profile_ui_SchoolSearchAdapter$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS2S1200000_4 aCListenerS2S1200000_4, View view) {
        int i;
        String simpleName;
        Integer numIsSelected = ((SearchMusicHeaderInfoItem) aCListenerS2S1200000_4.l1).isSelected();
        if (numIsSelected == null || numIsSelected.intValue() != 1) {
            List<SearchMusicHeaderInfoItem> list = ((C08LE) aCListenerS2S1200000_4.l2).b;
            if (list != null) {
                SearchMusicHeaderInfoItem searchMusicHeaderInfoItem = (SearchMusicHeaderInfoItem) aCListenerS2S1200000_4.l1;
                for (SearchMusicHeaderInfoItem searchMusicHeaderInfoItem2 : list) {
                    if (searchMusicHeaderInfoItem == searchMusicHeaderInfoItem2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    searchMusicHeaderInfoItem2.setSelected(i);
                }
            }
            Set<C08MI> set = ((C08LE) aCListenerS2S1200000_4.l2).c;
            String str = aCListenerS2S1200000_4.s0;
            Iterator<C08MI> it = set.iterator();
            while (it.hasNext()) {
                it.next().LIZ(str);
            }
            ((C08LE) aCListenerS2S1200000_4.l2).LIZJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S1200000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ada.mu.fi.SearchMusicFilterView$bindItemView$1", "com_ss_android_ugc_aweme_discover_adapter_music_filter_SearchMusicFilterView$bindItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS2S1200000_4 aCListenerS2S1200000_4, View view) {
        String simpleName;
        CreatorFeedbackPanelViewHolder creatorFeedbackPanelViewHolder = (CreatorFeedbackPanelViewHolder) aCListenerS2S1200000_4.l1;
        if (creatorFeedbackPanelViewHolder.LJJIJL) {
            C08XN.LIZ((Context) aCListenerS2S1200000_4.l2, aCListenerS2S1200000_4.s0, true);
        } else if (creatorFeedbackPanelViewHolder.LJJIJLIJ) {
            C08XN.LIZ((Context) aCListenerS2S1200000_4.l2, aCListenerS2S1200000_4.s0, false);
        }
        DuxBasicPanel duxBasicPanel = C08XN.LIZ;
        if (duxBasicPanel != null) {
            duxBasicPanel.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S1200000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.cre3.bas98.CreatorFeedbackPanelsHelper$tryShowCreatorToThanksPanel$1$1", "com_ss_android_ugc_aweme_im_sdk_module_creatorfeedback_basicpanel_CreatorFeedbackPanelsHelper$tryShowCreatorToThanksPanel$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS2S1200000_4 aCListenerS2S1200000_4, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS2S1200000_4.l1)) {
            FragmentActivity activity = ((HistoryBlock.HistoryAdapter) aCListenerS2S1200000_4.l2).a.getActivity();
            Lazy lazy = TheaterHistorySchema.LIZ;
            String str = aCListenerS2S1200000_4.s0;
            if (str == null) {
                str = "";
            }
            String strLIZ = TheaterHistorySchema.LIZ(((C09HI) ((HistoryBlock.HistoryAdapter) aCListenerS2S1200000_4.l2).b.getValue()).j, str);
            BaseTrackPageVM baseTrackPageVM = (BaseTrackPageVM) ((HistoryBlock.HistoryAdapter) aCListenerS2S1200000_4.l2).b.getValue();
            baseTrackPageVM.getClass();
            C09HG.LJIIIIZZ(activity, strLIZ, new C09HE(baseTrackPageVM));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S1200000_4.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.blo.HistoryBlock$HistoryAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_lvideo_theater_block_HistoryBlock$HistoryAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS2S1200000_4 aCListenerS2S1200000_4, View view) {
        String strRelease;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((PoiListBannerView) aCListenerS2S1200000_4.l1)) {
            PoiCommonEntryStruct entry = ((PoiListBanner) aCListenerS2S1200000_4.l2).getEntry();
            if (entry != null) {
                strRelease = entry.getSchemaUrl();
            } else {
                strRelease = null;
            }
            if (C041T.LIZ(strRelease) && C041T.LIZ(aCListenerS2S1200000_4.s0)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append("&creation_id=");
                sb.append(aCListenerS2S1200000_4.s0);
                strRelease = StringBuilderCache.release(sb);
            }
            SmartRouter.buildRoute(((PoiListBannerView) aCListenerS2S1200000_4.l1).getContext(), strRelease).open();
            PoiListBannerView poiListBannerView = (PoiListBannerView) aCListenerS2S1200000_4.l1;
            poiListBannerView.getClass();
            Schedulers.io().scheduleDirect(new C08S5(poiListBannerView, "click_poi_list"));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS2S1200000_4.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sea.PoiListBannerView$initBanner$2", "com_ss_android_ugc_aweme_poi_search_PoiListBannerView$initBanner$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS2S1200000_4 aCListenerS2S1200000_4, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((PoiPunishmentBannerView) aCListenerS2S1200000_4.l1)) {
            String schema = ((LifeGovernNotice) aCListenerS2S1200000_4.l2).getSchema();
            if (C041T.LIZ(schema) && C041T.LIZ(aCListenerS2S1200000_4.s0)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(schema);
                sb.append("&creation_id=");
                sb.append(aCListenerS2S1200000_4.s0);
                schema = StringBuilderCache.release(sb);
            }
            SmartRouter.buildRoute(((PoiPunishmentBannerView) aCListenerS2S1200000_4.l1).getContext(), schema).open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS2S1200000_4.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sea.sto.PoiPunishmentBannerView$initBanner$1", "com_ss_android_ugc_aweme_poi_search_store_PoiPunishmentBannerView$initBanner$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS2S1200000_4 aCListenerS2S1200000_4, View view) {
        String simpleName;
        C09HI c09hi;
        String str;
        QLiveData<C23477091s> qLiveDataLc0;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS2S1200000_4.l1)) {
            ((HistoryBlock) aCListenerS2S1200000_4.l2).h2().el1(TrackUtils.Module.History);
            Fragment fragment = ((HistoryBlock) aCListenerS2S1200000_4.l2).e;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            if (!fragment.isDetached() && fragment.isAdded()) {
                ViewModelProvider viewModelProviderOf = ViewModelProviders.of(fragment);
                Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "of(...)");
                c09hi = (C09HI) viewModelProviderOf.get(Reflection.getOrCreateKotlinClass(C09HI.class));
            } else {
                c09hi = new C09HI();
            }
            String str2 = c09hi.h;
            ((HistoryBlock) aCListenerS2S1200000_4.l2).getClass();
            if (Intrinsics.areEqual(str2, "livesdk_co_play")) {
                HistoryBlock historyBlock = (HistoryBlock) aCListenerS2S1200000_4.l2;
                Fragment fragment2 = historyBlock.e;
                if (fragment2.isAdded()) {
                    str = historyBlock.h2().g;
                } else {
                    str = "lvideo_page";
                }
                InterfaceC23475091q interfaceC23475091qLJIILIIL = IRelatedVideoService.Companion.get().LJIILIIL(fragment2.getActivity(), str2);
                if (interfaceC23475091qLJIILIIL != null && (qLiveDataLc0 = interfaceC23475091qLJIILIIL.Lc0()) != null) {
                    Lazy lazy = TheaterHistorySchema.LIZ;
                    if (str == null) {
                        str = "";
                    }
                    String strLIZ = TheaterHistorySchema.LIZ(historyBlock.h2().j, str);
                    C09HI c09hiH2 = historyBlock.h2();
                    c09hiH2.getClass();
                    qLiveDataLc0.postValue(new C23477091s(2, C09HG.LJII(strLIZ, new C09HE(c09hiH2))));
                }
            } else {
                FragmentActivity activity = ((HistoryBlock) aCListenerS2S1200000_4.l2).e.getActivity();
                Lazy lazy2 = TheaterHistorySchema.LIZ;
                String strLIZ2 = TheaterHistorySchema.LIZ(((HistoryBlock) aCListenerS2S1200000_4.l2).h2().j, aCListenerS2S1200000_4.s0);
                C09HI c09hiH22 = ((HistoryBlock) aCListenerS2S1200000_4.l2).h2();
                c09hiH22.getClass();
                C09HG.LJIIIIZZ(activity, strLIZ2, new C09HE(c09hiH22));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ3 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S1200000_4.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ3);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.blo.HistoryBlock$_init_$lambda$2$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_lvideo_theater_block_HistoryBlock$_init_$lambda$2$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS2S1200000_4(CreatorFeedbackPanelViewHolder creatorFeedbackPanelViewHolder, Context context, int i) {
        this.$t = i;
        this.l1 = creatorFeedbackPanelViewHolder;
        this.s0 = "chat";
        this.l2 = context;
    }

    public ACListenerS2S1200000_4(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
