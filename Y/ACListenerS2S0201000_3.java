package Y;

import X.AnonymousClass0731;
import X.C06UJ;
import X.C06UK;
import X.C07Z9;
import X.C07ZP;
import X.C07ZR;
import X.C0U5V;
import X.C0U5Y;
import X.C0XNL;
import X.C1263404qD;
import X.C1539540q3Z;
import X.C182X;
import X.C182Y;
import X.C1872707Fa;
import X.C1872907Fc;
import X.C1C7O;
import X.C1I3K;
import X.C1I3Z;
import X.C492090JBk;
import X.C492110JBm;
import X.InterfaceC1651806Sb;
import X.InterfaceC1652706Sk;
import X.InterfaceC1678006at;
import X.InterfaceC1818706xa;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.live.broadcast.datalayer.Suggest;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.PoiMallCardStyleNewInfoView;
import com.ss.android.ugc.aweme.feed.model.poi.MallShopPoiStruct;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ACListenerS2S0201000_3 implements View.OnClickListener {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS2S0201000_3 aCListenerS2S0201000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS2S0201000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0201000_3.class.getName());
            LIZ$0(aCListenerS2S0201000_3, view);
        }
    }

    public static final void onClick$1(ACListenerS2S0201000_3 aCListenerS2S0201000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS2S0201000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0201000_3.class.getName());
            LIZ$1(aCListenerS2S0201000_3, view);
        }
    }

    public static final void onClick$2(ACListenerS2S0201000_3 aCListenerS2S0201000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS2S0201000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0201000_3.class.getName());
            LIZ$2(aCListenerS2S0201000_3, view);
        }
    }

    public static final void onClick$3(ACListenerS2S0201000_3 aCListenerS2S0201000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS2S0201000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0201000_3.class.getName());
            LIZ$3(aCListenerS2S0201000_3, view);
        }
    }

    public static final void onClick$4(ACListenerS2S0201000_3 aCListenerS2S0201000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS2S0201000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0201000_3.class.getName());
            LIZ$4(aCListenerS2S0201000_3, view);
        }
    }

    public static final void onClick$5(ACListenerS2S0201000_3 aCListenerS2S0201000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS2S0201000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0201000_3.class.getName());
            LIZ$5(aCListenerS2S0201000_3, view);
        }
    }

    public static final void onClick$6(ACListenerS2S0201000_3 aCListenerS2S0201000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS2S0201000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0201000_3.class.getName());
            LIZ$6(aCListenerS2S0201000_3, view);
        }
    }

    public static final void onClick$7(ACListenerS2S0201000_3 aCListenerS2S0201000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS2S0201000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0201000_3.class.getName());
            LIZ$7(aCListenerS2S0201000_3, view);
        }
    }

    public static final void onClick$8(ACListenerS2S0201000_3 aCListenerS2S0201000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS2S0201000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0201000_3.class.getName());
            LIZ$8(aCListenerS2S0201000_3, view);
        }
    }

    public static void LIZ$3(ACListenerS2S0201000_3 aCListenerS2S0201000_3, View it) {
        C06UK c06uk = ((C492090JBk) aCListenerS2S0201000_3.l0).b;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        c06uk.LIZ(it, (C492110JBm) aCListenerS2S0201000_3.l1, aCListenerS2S0201000_3.i2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS2S0201000_3.toString() + ',' + it.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.exi1.po.RecommendGameAdapter$onBindViewHolder$1$1", "com_minigame_merge_miniapp_exit_popup_RecommendGameAdapter$onBindViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS2S0201000_3 aCListenerS2S0201000_3, View it) {
        C06UJ c06uj = ((C1C7O) aCListenerS2S0201000_3.l0).b;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        c06uj.LIZ(it, (C492110JBm) aCListenerS2S0201000_3.l1, ((C1C7O) aCListenerS2S0201000_3.l0).c.getRecommendType(), aCListenerS2S0201000_3.i2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS2S0201000_3.toString() + ',' + it.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.v.RecommendGameView$RecommendGameAdapter$onBindViewHolder$1$1", "com_minigame_merge_miniapp_view_RecommendGameView$RecommendGameAdapter$onBindViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS2S0201000_3 aCListenerS2S0201000_3, View view) {
        String simpleName;
        InterfaceC1651806Sb clickListener;
        aCListenerS2S0201000_3.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && (clickListener = ((PoiMallCardStyleNewInfoView) aCListenerS2S0201000_3.l0).getClickListener()) != null) {
            clickListener.z(aCListenerS2S0201000_3.i2, (MallShopPoiStruct) aCListenerS2S0201000_3.l1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0201000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.PoiMallCardStyleNewInfoView$bindItemView$1", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_PoiMallCardStyleNewInfoView$bindItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS2S0201000_3 aCListenerS2S0201000_3, View view) {
        String simpleName;
        InterfaceC1678006at interfaceC1678006at = ((C0U5V) aCListenerS2S0201000_3.l0).a;
        View itemView = ((C0U5Y) aCListenerS2S0201000_3.l1).itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        interfaceC1678006at.LLFFF(aCListenerS2S0201000_3.i2, itemView);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0201000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.tem3.TemplateListScene$TemplateListAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_tools_imagetemplate_templatelist_TemplateListScene$TemplateListAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS2S0201000_3 aCListenerS2S0201000_3, View view) {
        String simpleName;
        InterfaceC1652706Sk interfaceC1652706Sk = (InterfaceC1652706Sk) aCListenerS2S0201000_3.l0;
        if (interfaceC1652706Sk != null) {
            interfaceC1652706Sk.LIZ(((C1872907Fc) aCListenerS2S0201000_3.l1).b, aCListenerS2S0201000_3.i2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0201000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.pd.al.pag.PictureViewHolder$bind$1", "com_bytedance_locallife_pdp_album_page_PictureViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS2S0201000_3 aCListenerS2S0201000_3, View view) {
        String simpleName;
        if (((C182Y) aCListenerS2S0201000_3.l0).d.get(aCListenerS2S0201000_3.i2).booleanValue()) {
            ImageView imageView = (ImageView) aCListenerS2S0201000_3.l1;
            if (imageView != null) {
                imageView.setImageDrawable(C1539540q3Z.LIZJ(R.drawable.__res_0x7f08048b, ((C182Y) aCListenerS2S0201000_3.l0).a));
            }
            ((C182Y) aCListenerS2S0201000_3.l0).d.set(aCListenerS2S0201000_3.i2, Boolean.FALSE);
        } else {
            ImageView imageView2 = (ImageView) aCListenerS2S0201000_3.l1;
            if (imageView2 != null) {
                imageView2.setImageDrawable(C1539540q3Z.LIZJ(R.drawable.__res_0x7f08048a, ((C182Y) aCListenerS2S0201000_3.l0).a));
            }
            ((C182Y) aCListenerS2S0201000_3.l0).d.set(aCListenerS2S0201000_3.i2, Boolean.TRUE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0201000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.v.AnnounceRepeatWeekItemAdapter$getView$1", "com_bytedance_android_live_broadcast_view_AnnounceRepeatWeekItemAdapter$getView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS2S0201000_3 aCListenerS2S0201000_3, View view) {
        String simpleName;
        if (((C182X) aCListenerS2S0201000_3.l0).c.get(aCListenerS2S0201000_3.i2).booleanValue()) {
            ImageView imageView = (ImageView) aCListenerS2S0201000_3.l1;
            if (imageView != null) {
                imageView.setImageDrawable(C1539540q3Z.LIZJ(R.drawable.__res_0x7f08048b, ((C182X) aCListenerS2S0201000_3.l0).a));
            }
            ((C182X) aCListenerS2S0201000_3.l0).c.set(aCListenerS2S0201000_3.i2, Boolean.FALSE);
        } else {
            ImageView imageView2 = (ImageView) aCListenerS2S0201000_3.l1;
            if (imageView2 != null) {
                imageView2.setImageDrawable(C1539540q3Z.LIZJ(R.drawable.__res_0x7f08048a, ((C182X) aCListenerS2S0201000_3.l0).a));
            }
            ((C182X) aCListenerS2S0201000_3.l0).c.set(aCListenerS2S0201000_3.i2, Boolean.TRUE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0201000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.v.AnnounceRepeatWeekItemAdapterOpt$getView$1", "com_bytedance_android_live_broadcast_view_AnnounceRepeatWeekItemAdapterOpt$getView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS2S0201000_3 aCListenerS2S0201000_3, View view) {
        String simpleName;
        C1I3K c1i3k = (C1I3K) aCListenerS2S0201000_3.l0;
        C1I3Z c1i3z = (C1I3Z) aCListenerS2S0201000_3.l1;
        c1i3k.getClass();
        C1I3K.LLLLIL("vs_download_episode_delete_click", c1i3z);
        if (!AnonymousClass0731.LJFF.LIZ().booleanValue()) {
            final C1I3K c1i3k2 = (C1I3K) aCListenerS2S0201000_3.l0;
            Context context = c1i3k2.a.LJ;
            if (context != null) {
                final int i = aCListenerS2S0201000_3.i2;
                ArrayList arrayList = new ArrayList();
                C1263404qD c1263404qD = new C1263404qD();
                c1263404qD.LIZIZ = "取消";
                arrayList.add(c1263404qD);
                C1263404qD c1263404qD2 = new C1263404qD();
                c1263404qD2.LIZIZ = "确认";
                c1263404qD2.LIZJ = new InterfaceC1818706xa() { // from class: X.073J
                    @Override // X.InterfaceC1818706xa
                    public final void LIZ(CommonAlertDialog commonAlertDialog) {
                        PluginProperty<VideoResolutionItem> pluginProperty = AnonymousClass0731.LIZ;
                        PluginProperty<Boolean> pluginProperty2 = AnonymousClass0731.LJFF;
                        Boolean bool = Boolean.TRUE;
                        pluginProperty2.getClass();
                        C289910BHu.LJ(pluginProperty2, bool);
                        c1i3k2.a.LJI(i);
                    }
                };
                arrayList.add(c1263404qD2);
                C1872707Fa c1872707Fa = new C1872707Fa(context);
                c1872707Fa.LIZJ = "本视频已下载的内容将会被删除，请确认操作";
                c1872707Fa.LJFF = arrayList;
                c1872707Fa.LIZ();
            }
        } else {
            ((C1I3K) aCListenerS2S0201000_3.l0).a.LJI(aCListenerS2S0201000_3.i2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0201000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.ca.ui.ReplayCacheAdapter$processDownloadingState$1", "com_bytedance_android_livesdk_chatroom_replay_cache_ui_ReplayCacheAdapter$processDownloadingState$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS2S0201000_3 aCListenerS2S0201000_3, View view) {
        String simpleName;
        int suggestType = ((Suggest) aCListenerS2S0201000_3.l0).getSuggestType();
        ((C07ZR) aCListenerS2S0201000_3.l1).LIZJ.LJ(new C07ZP(aCListenerS2S0201000_3.i2, suggestType));
        C07Z9 c07z9LJIIL = ((C07ZR) aCListenerS2S0201000_3.l1).LIZJ.LJIIL();
        if (c07z9LJIIL != null) {
            c07z9LJIIL.LIZ(String.valueOf(suggestType), "click");
        }
        ((C07ZR) aCListenerS2S0201000_3.l1).LIZJ.closePanel();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0201000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pa.vie.SuggestVH$bind$3$1$1", "com_bytedance_android_live_broadcast_panel_viewholder_SuggestVH$bind$3$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS2S0201000_3(Object obj, int i, Object obj2, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i2 = i;
        this.l1 = obj2;
    }
}
