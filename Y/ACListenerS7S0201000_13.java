package Y;

import X.C0LZL;
import X.C0XNL;
import X.C0Y83;
import X.C0YG0;
import X.C0YG4;
import X.C1298460jmj;
import X.C1472110oIo;
import X.C550920LcN;
import X.C551050Lca;
import X.C551060Lcb;
import X.C551890Ldw;
import X.C552370Lei;
import X.InterfaceC549290LZk;
import X.InterfaceC549410LZw;
import X.InterfaceC549450La0;
import android.content.Context;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementCardListAdapter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingViewModel;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.GalleryPreviewParams;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.discovery.model.Channel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes6.dex */
public class ACListenerS7S0201000_13 implements View.OnClickListener {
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
        }
    }

    public static final void onClick$0(ACListenerS7S0201000_13 aCListenerS7S0201000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS7S0201000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0201000_13.class.getName());
            LIZ$0(aCListenerS7S0201000_13, view);
        }
    }

    public static final void onClick$1(ACListenerS7S0201000_13 aCListenerS7S0201000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS7S0201000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0201000_13.class.getName());
            LIZ$1(aCListenerS7S0201000_13, view);
        }
    }

    public static final void onClick$2(ACListenerS7S0201000_13 aCListenerS7S0201000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS7S0201000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0201000_13.class.getName());
            LIZ$2(aCListenerS7S0201000_13, view);
        }
    }

    public static final void onClick$3(ACListenerS7S0201000_13 aCListenerS7S0201000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS7S0201000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0201000_13.class.getName());
            LIZ$3(aCListenerS7S0201000_13, view);
        }
    }

    public static final void onClick$4(ACListenerS7S0201000_13 aCListenerS7S0201000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS7S0201000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0201000_13.class.getName());
            LIZ$4(aCListenerS7S0201000_13, view);
        }
    }

    public static final void onClick$5(ACListenerS7S0201000_13 aCListenerS7S0201000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS7S0201000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0201000_13.class.getName());
            LIZ$5(aCListenerS7S0201000_13, view);
        }
    }

    public static final void onClick$6(ACListenerS7S0201000_13 aCListenerS7S0201000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS7S0201000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0201000_13.class.getName());
            LIZ$6(aCListenerS7S0201000_13, view);
        }
    }

    public static final void onClick$7(ACListenerS7S0201000_13 aCListenerS7S0201000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS7S0201000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0201000_13.class.getName());
            LIZ$7(aCListenerS7S0201000_13, view);
        }
    }

    public static void LIZ$0(ACListenerS7S0201000_13 aCListenerS7S0201000_13, View view) {
        String simpleName;
        if (((C1472110oIo) aCListenerS7S0201000_13.l0).a.isChecked()) {
            ShelfManagementCardListAdapter shelfManagementCardListAdapter = (ShelfManagementCardListAdapter) aCListenerS7S0201000_13.l1;
            Boolean[] boolArr = shelfManagementCardListAdapter.i;
            int i = aCListenerS7S0201000_13.i2;
            boolArr[i] = Boolean.TRUE;
            InterfaceC549450La0 interfaceC549450La0 = shelfManagementCardListAdapter.c;
            if (interfaceC549450La0 != null) {
                interfaceC549450La0.onSelected(i);
            }
        } else {
            ShelfManagementCardListAdapter shelfManagementCardListAdapter2 = (ShelfManagementCardListAdapter) aCListenerS7S0201000_13.l1;
            Boolean[] boolArr2 = shelfManagementCardListAdapter2.i;
            int i2 = aCListenerS7S0201000_13.i2;
            boolArr2[i2] = Boolean.FALSE;
            InterfaceC549450La0 interfaceC549450La02 = shelfManagementCardListAdapter2.c;
            if (interfaceC549450La02 != null) {
                interfaceC549450La02.LIZ(i2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0201000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.she.pag.management.v.ShelfManagementCardListAdapter$ShelfManagementCardItemViewHolder$onBindViewHolder$1", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_ShelfManagementCardListAdapter$ShelfManagementCardItemViewHolder$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS7S0201000_13 aCListenerS7S0201000_13, View view) {
        String simpleName;
        ((ViewPager2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C0YG0) aCListenerS7S0201000_13.l0).itemView, R.id.znt)).setCurrentItem(aCListenerS7S0201000_13.i2);
        Context context = ((View) aCListenerS7S0201000_13.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C0YG4.LJIIJJI(context, ((C0YG0) aCListenerS7S0201000_13.l0).LJJJIL(), ((C0YG0) aCListenerS7S0201000_13.l0).x, "click_head_tab", "");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0201000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.com1.gra3.SearchAdCommodityBrandImageViewHolder$initIndicator$1$1$1", "com_ss_android_ugc_aweme_discover_commodity_holder_commercialize_graphics_SearchAdCommodityBrandImageViewHolder$initIndicator$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS7S0201000_13 aCListenerS7S0201000_13, View view) {
        String simpleName;
        ((C550920LcN) aCListenerS7S0201000_13.l0).LLLLL(aCListenerS7S0201000_13.i2);
        boolean zLLLLIL = ((C550920LcN) aCListenerS7S0201000_13.l0).LLLLIL(aCListenerS7S0201000_13.i2);
        ((C0LZL) aCListenerS7S0201000_13.l1).a.setChecked(zLLLLIL);
        C550920LcN c550920LcN = (C550920LcN) aCListenerS7S0201000_13.l0;
        c550920LcN.b.LIZJ(c550920LcN.c, zLLLLIL);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0201000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sha.multiimage.MultiImageAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_feed_share_multiimage_MultiImageAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS7S0201000_13 aCListenerS7S0201000_13, View view) {
        String simpleName;
        ((C550920LcN) aCListenerS7S0201000_13.l0).LLLLL(aCListenerS7S0201000_13.i2);
        boolean zLLLLIL = ((C550920LcN) aCListenerS7S0201000_13.l0).LLLLIL(aCListenerS7S0201000_13.i2);
        ((C0LZL) aCListenerS7S0201000_13.l1).a.setChecked(zLLLLIL);
        C550920LcN c550920LcN = (C550920LcN) aCListenerS7S0201000_13.l0;
        c550920LcN.b.LIZJ(c550920LcN.c, zLLLLIL);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0201000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sha.multiimage.MultiImageAdapter$onBindViewHolder$2", "com_ss_android_ugc_aweme_feed_share_multiimage_MultiImageAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS7S0201000_13 aCListenerS7S0201000_13, View view) {
        String key;
        String simpleName;
        ChatTheme chatThemeYk1;
        String key2 = ((ChatTheme) aCListenerS7S0201000_13.l0).getKey();
        C552370Lei c552370Lei = (C552370Lei) aCListenerS7S0201000_13.l1;
        ChatThemeSettingViewModel chatThemeSettingViewModel = c552370Lei.f;
        if (chatThemeSettingViewModel == null || (chatThemeYk1 = chatThemeSettingViewModel.Yk1()) == null || (key = chatThemeYk1.getKey()) == null) {
            key = c552370Lei.a;
        }
        if (!Intrinsics.areEqual(key2, key)) {
            ChatThemeSettingViewModel chatThemeSettingViewModel2 = ((C552370Lei) aCListenerS7S0201000_13.l1).f;
            if (chatThemeSettingViewModel2 != null) {
                String key3 = ((ChatTheme) aCListenerS7S0201000_13.l0).getKey();
                if (key3 == null) {
                    key3 = "";
                }
                chatThemeSettingViewModel2.cl1(key3);
            }
            ((C552370Lei) aCListenerS7S0201000_13.l1).c.invoke((ChatTheme) aCListenerS7S0201000_13.l0, Integer.valueOf(aCListenerS7S0201000_13.i2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0201000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.chatthemesettingpge.ChatThemeItemAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_im_business_chatthemesettingpge_ChatThemeItemAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS7S0201000_13 aCListenerS7S0201000_13, View view) {
        String simpleName;
        aCListenerS7S0201000_13.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            InterfaceC549290LZk interfaceC549290LZk = ((C551890Ldw) aCListenerS7S0201000_13.l0).c;
            if (interfaceC549290LZk != null) {
                interfaceC549290LZk.onClick(aCListenerS7S0201000_13.i2);
            }
            C551890Ldw c551890Ldw = (C551890Ldw) aCListenerS7S0201000_13.l0;
            Channel channel = (Channel) aCListenerS7S0201000_13.l1;
            c551890Ldw.getClass();
            C1298460jmj.LIZ.onEvent("teen_explore_all_channel_page_click", new ALambdaS897S0100000_13(channel, 651));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0201000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.dis.ada.ChannelGridAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_teen_discovery_adapter_ChannelGridAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS7S0201000_13 aCListenerS7S0201000_13, View view) {
        String simpleName;
        if (!NetworkUtils.isNetworkAvailable(((C0Y83) aCListenerS7S0201000_13.l0).d)) {
            DmtToast.makeNegativeToast(((C0Y83) aCListenerS7S0201000_13.l0).d, R.string.network_unavailable).show();
        } else {
            ((Aweme) aCListenerS7S0201000_13.l1).getAid();
            InterfaceC549410LZw interfaceC549410LZw = ((C0Y83) aCListenerS7S0201000_13.l0).g;
            int i = aCListenerS7S0201000_13.i2;
            Intrinsics.checkNotNull(view);
            interfaceC549410LZw.LIZJ(i, view, (Aweme) aCListenerS7S0201000_13.l1, ((C0Y83) aCListenerS7S0201000_13.l0).c);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0201000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.hor1.SearchVideoHorizontalSubAdapter$onBindViewHolder$clickListener$1", "com_ss_android_ugc_aweme_xsearch_horizontal_SearchVideoHorizontalSubAdapter$onBindViewHolder$clickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS7S0201000_13 aCListenerS7S0201000_13, View view) {
        String simpleName;
        aCListenerS7S0201000_13.getClass();
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        Context context = ((C551060Lcb) aCListenerS7S0201000_13.l0).a.getContext();
        List<String> list = ((C551050Lca) aCListenerS7S0201000_13.l1).a;
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
        iPoiServiceLLJJJJLIIL.galleryClickToPreview(context, new GalleryPreviewParams(TypeIntrinsics.asMutableList(list), null, null, false, false, false, aCListenerS7S0201000_13.i2, true, null, null, null, null, null, null, null, null, null, null, 261926, null));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0201000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.ser8.pic18.ServiceRatingPicAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_enterprise_servicerating_pic_ServiceRatingPicAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS7S0201000_13(Object obj, Object obj2, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.i2 = i;
    }
}
