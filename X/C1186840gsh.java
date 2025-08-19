package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.IconStruct;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.mob.ClickSearchFilterMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gsh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1186840gsh extends AbstractC1186690gsS {
    public static final /* synthetic */ int q = 0;
    public final LinearLayout f;
    public final TextView g;
    public final SmartImageView h;
    public final LinearLayout i;
    public final TextView j;
    public final TextView k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f3016m;
    public String n;
    public String o;
    public C2044807sx p;

    @Override // X.AbstractViewOnClickListenerC1187620gtx, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void onPutCachedPool() {
        super.onPutCachedPool();
        this.n = "aweme://lynxview_popup/?storage_key=local_life_hotel_custom_calendar_search&mask_color=00000080&radius=12&sub_title_type=right&hide_nav_bar=1&scene=20&title=%E9%80%89%E6%8B%A9%E5%85%A5%E7%A6%BB%E6%97%A5%E6%9C%9F&is_resource_preload=0&close_by_mask=1&default_start=2023-08-18&channel=poi_lynx_trade_second_pages&close_by_gesture=1&trace_session_id=d4103458c7b62bb95322541d845f9e7a&disabled_day_click_no_toast=1&dynamic=1&poi_id=6601133030322997256&sub_title=%E4%BB%A5%E4%B8%8B%E4%BB%B7%E6%A0%BC%E4%B8%BA%E5%8D%95%E6%99%9A%E5%8F%82%E8%80%83%E4%BB%B7&trans_status_bar=1&is_multi=1&bundle=hotel_calendar%2Ftemplate.js&height_percent=90&default_end=2023-08-19&industry_biz_type=41&popup_enter_type=bottom&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Faweme%2Fpoi%2Flynx%2Fpoi_lynx_trade_second_pages%2Fhotel_calendar%2Ftemplate.js";
        this.o = null;
    }

    @Override // X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJIJIIJIL(this, view);
        } else {
            OperateMonitor.onClick(view, C1186840gsh.class.getName());
            LJJIJIIJIL(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJIIJ(RenderItem renderItem) {
        boolean z;
        String hintColor;
        String dateColor;
        String hintColor2;
        String str;
        C1186850gsi c1186850gsi;
        String str2;
        C1186850gsi c1186850gsi2;
        String str3;
        C1186850gsi c1186850gsi3;
        String str4;
        C1186850gsi c1186850gsi4;
        String defaultTextColor;
        C1186850gsi c1186850gsi5;
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIIJ(renderItem);
        FilterViewModel filterViewModel = this.b;
        if (filterViewModel != null && (c1186850gsi5 = filterViewModel.y) != null) {
            z = c1186850gsi5.LJI;
        } else {
            z = false;
        }
        String dateColor2 = null;
        IconStruct defaultTailIcon = null;
        if (!z) {
            LinearLayout linearLayout = this.f;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            LinearLayout linearLayout2 = this.i;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            String text = renderItem.getText();
            TextView textView = this.g;
            if (textView != null) {
                textView.setText(text);
            }
            TextView textView2 = this.g;
            if (textView2 != null) {
                StyleItem styleItem = renderItem.getStyleItem();
                if (styleItem != null) {
                    defaultTextColor = styleItem.getDefaultTextColor();
                } else {
                    defaultTextColor = null;
                }
                AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView2, defaultTextColor);
            }
            SmartImageView smartImageView = this.h;
            if (smartImageView != null) {
                StyleItem styleItem2 = renderItem.getStyleItem();
                if (styleItem2 != null) {
                    defaultTailIcon = styleItem2.getDefaultTailIcon();
                }
                LJJI(smartImageView, defaultTailIcon);
                return;
            }
            return;
        }
        LinearLayout linearLayout3 = this.f;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(8);
        }
        LinearLayout linearLayout4 = this.i;
        if (linearLayout4 != null) {
            linearLayout4.setVisibility(0);
        }
        TextView textView3 = this.j;
        if (textView3 != null) {
            FilterViewModel filterViewModel2 = this.b;
            if (filterViewModel2 != null && (c1186850gsi4 = filterViewModel2.y) != null) {
                str4 = c1186850gsi4.LIZ;
            } else {
                str4 = null;
            }
            textView3.setText(str4);
        }
        TextView textView4 = this.k;
        if (textView4 != null) {
            FilterViewModel filterViewModel3 = this.b;
            if (filterViewModel3 != null && (c1186850gsi3 = filterViewModel3.y) != null) {
                str3 = c1186850gsi3.LIZJ;
            } else {
                str3 = null;
            }
            textView4.setText(str3);
        }
        TextView textView5 = this.l;
        if (textView5 != null) {
            FilterViewModel filterViewModel4 = this.b;
            if (filterViewModel4 != null && (c1186850gsi2 = filterViewModel4.y) != null) {
                str2 = c1186850gsi2.LIZIZ;
            } else {
                str2 = null;
            }
            textView5.setText(str2);
        }
        TextView textView6 = this.f3016m;
        if (textView6 != null) {
            FilterViewModel filterViewModel5 = this.b;
            if (filterViewModel5 != null && (c1186850gsi = filterViewModel5.y) != null) {
                str = c1186850gsi.LIZLLL;
            } else {
                str = null;
            }
            textView6.setText(str);
        }
        TextView textView7 = this.j;
        if (textView7 != null) {
            StyleItem styleItem3 = renderItem.getStyleItem();
            if (styleItem3 != null) {
                hintColor2 = styleItem3.getHintColor();
            } else {
                hintColor2 = null;
            }
            AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView7, hintColor2);
        }
        TextView textView8 = this.k;
        if (textView8 != null) {
            StyleItem styleItem4 = renderItem.getStyleItem();
            if (styleItem4 != null) {
                dateColor = styleItem4.getDateColor();
            } else {
                dateColor = null;
            }
            AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView8, dateColor);
        }
        TextView textView9 = this.l;
        if (textView9 != null) {
            StyleItem styleItem5 = renderItem.getStyleItem();
            if (styleItem5 != null) {
                hintColor = styleItem5.getHintColor();
            } else {
                hintColor = null;
            }
            AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView9, hintColor);
        }
        TextView textView10 = this.f3016m;
        if (textView10 == null) {
            return;
        }
        StyleItem styleItem6 = renderItem.getStyleItem();
        if (styleItem6 != null) {
            dateColor2 = styleItem6.getDateColor();
        }
        AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView10, dateColor2);
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x01d1  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onComponentLoaded(X.C2044807sx r9) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1186840gsh.onComponentLoaded(X.07sx):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00d5  */
    @Override // X.AbstractViewOnClickListenerC1187620gtx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(com.ss.android.ugc.aweme.search.components.filter.FilterViewModel r10, com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem r11) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1186840gsh.LJIJJLI(com.ss.android.ugc.aweme.search.components.filter.FilterViewModel, com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem):void");
    }

    public static void LJJIJIIJIL(final C1186840gsh c1186840gsh, View view) throws JSONException {
        InterfaceC1188230guw mob;
        String strW0;
        boolean z;
        String str;
        C1186850gsi c1186850gsi;
        String str2;
        C1186850gsi c1186850gsi2;
        C1186850gsi c1186850gsi3;
        InterfaceC1186810gse interfaceC1186810gse;
        FilterViewModel filterViewModel = c1186840gsh.b;
        String simpleName = null;
        if (filterViewModel != null && (interfaceC1186810gse = filterViewModel.p) != null) {
            mob = interfaceC1186810gse.getMob();
        } else {
            mob = null;
        }
        JSONObject jSONObject = new JSONObject();
        if (mob != null) {
            strW0 = mob.w0();
        } else {
            strW0 = null;
        }
        jSONObject.put("search_id", strW0);
        Uri element = Uri.parse(c1186840gsh.n);
        FilterViewModel filterViewModel2 = c1186840gsh.b;
        if (filterViewModel2 != null && (c1186850gsi3 = filterViewModel2.y) != null) {
            z = c1186850gsi3.LJI;
        } else {
            z = false;
        }
        if (z) {
            Intrinsics.checkNotNullExpressionValue(element, "element");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            FilterViewModel filterViewModel3 = c1186840gsh.b;
            String str3 = "";
            if (filterViewModel3 == null || (c1186850gsi2 = filterViewModel3.y) == null || (str = c1186850gsi2.LJ) == null) {
                str = "";
            }
            linkedHashMap.put("default_start", str);
            FilterViewModel filterViewModel4 = c1186840gsh.b;
            if (filterViewModel4 != null && (c1186850gsi = filterViewModel4.y) != null && (str2 = c1186850gsi.LJFF) != null) {
                str3 = str2;
            }
            linkedHashMap.put("default_end", str3);
            element = C5799027u.LIZ(element, linkedHashMap);
        }
        element.buildUpon().appendQueryParameter("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).build();
        if (TextUtils.isEmpty(c1186840gsh.o)) {
            c1186840gsh.o = element.getQueryParameter(Scene.SCENE_SERVICE);
        }
        Context context = c1186840gsh.a.getContext();
        if (context != null) {
            BulletSdk bulletSdk = BulletSdk.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(element, "element");
            RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
            routerOpenConfig.setUiLifecycleListener(new IBulletUILifecycleListener() { // from class: X.0grv
                @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onLoadFailed(IBulletUIComponent iBulletUIComponent, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onLoadSuccess(IBulletUIComponent component) {
                    Intrinsics.checkNotNullParameter(component, "component");
                }

                @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onClose(IBulletUIComponent component) {
                    InterfaceC1188230guw mob2;
                    String type;
                    String searchType;
                    String strW02;
                    String strW03;
                    SearchResultParam searchResultParamI0;
                    InterfaceC1186810gse interfaceC1186810gse2;
                    InterfaceC1188230guw mob3;
                    BusinessItem businessItem;
                    InterfaceC1186810gse interfaceC1186810gse3;
                    Intrinsics.checkNotNullParameter(component, "component");
                    FilterViewModel filterViewModel5 = this.a.b;
                    String keyword = null;
                    if (filterViewModel5 != null && (interfaceC1186810gse3 = filterViewModel5.p) != null) {
                        mob2 = interfaceC1186810gse3.getMob();
                    } else {
                        mob2 = null;
                    }
                    ClickSearchFilterMobEvent clickSearchFilterMobEvent = new ClickSearchFilterMobEvent();
                    RenderItem renderItemLIZ = this.a.LIZ();
                    if (renderItemLIZ != null && (businessItem = renderItemLIZ.getBusinessItem()) != null) {
                        type = businessItem.getType();
                    } else {
                        type = null;
                    }
                    clickSearchFilterMobEvent.LJJI("filter_type", type);
                    clickSearchFilterMobEvent.LJJI("button_type", "close_filter");
                    FilterViewModel filterViewModel6 = this.a.b;
                    if (filterViewModel6 != null && (interfaceC1186810gse2 = filterViewModel6.p) != null && (mob3 = interfaceC1186810gse2.getMob()) != null) {
                        searchType = mob3.getSearchType();
                    } else {
                        searchType = null;
                    }
                    clickSearchFilterMobEvent.LJLIIIL(searchType);
                    if (mob2 != null) {
                        strW02 = mob2.w0();
                    } else {
                        strW02 = null;
                    }
                    clickSearchFilterMobEvent.LJJLL(strW02);
                    C882420Ycn c882420Ycn = C1972707hK.LIZ;
                    if (mob2 != null) {
                        strW03 = mob2.w0();
                    } else {
                        strW03 = null;
                    }
                    clickSearchFilterMobEvent.LJJLIIIJL(c882420Ycn.LJFF(strW03));
                    if (mob2 != null && (searchResultParamI0 = mob2.i0()) != null) {
                        keyword = searchResultParamI0.getKeyword();
                    }
                    clickSearchFilterMobEvent.LJJZ(keyword);
                    clickSearchFilterMobEvent.LJJI("is_hidden", ProfileManager.VERSION);
                    clickSearchFilterMobEvent.post();
                }

                @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onOpen(IBulletUIComponent component) {
                    InterfaceC1188230guw mob2;
                    String type;
                    String searchType;
                    String strW02;
                    String strW03;
                    SearchResultParam searchResultParamI0;
                    InterfaceC1186810gse interfaceC1186810gse2;
                    InterfaceC1188230guw mob3;
                    BusinessItem businessItem;
                    InterfaceC1186810gse interfaceC1186810gse3;
                    Intrinsics.checkNotNullParameter(component, "component");
                    FilterViewModel filterViewModel5 = this.a.b;
                    String keyword = null;
                    if (filterViewModel5 != null && (interfaceC1186810gse3 = filterViewModel5.p) != null) {
                        mob2 = interfaceC1186810gse3.getMob();
                    } else {
                        mob2 = null;
                    }
                    ClickSearchFilterMobEvent clickSearchFilterMobEvent = new ClickSearchFilterMobEvent();
                    RenderItem renderItemLIZ = this.a.LIZ();
                    if (renderItemLIZ != null && (businessItem = renderItemLIZ.getBusinessItem()) != null) {
                        type = businessItem.getType();
                    } else {
                        type = null;
                    }
                    clickSearchFilterMobEvent.LJJI("filter_type", type);
                    clickSearchFilterMobEvent.LJJI("button_type", "open_filter");
                    FilterViewModel filterViewModel6 = this.a.b;
                    if (filterViewModel6 != null && (interfaceC1186810gse2 = filterViewModel6.p) != null && (mob3 = interfaceC1186810gse2.getMob()) != null) {
                        searchType = mob3.getSearchType();
                    } else {
                        searchType = null;
                    }
                    clickSearchFilterMobEvent.LJLIIIL(searchType);
                    if (mob2 != null) {
                        strW02 = mob2.w0();
                    } else {
                        strW02 = null;
                    }
                    clickSearchFilterMobEvent.LJJLL(strW02);
                    C882420Ycn c882420Ycn = C1972707hK.LIZ;
                    if (mob2 != null) {
                        strW03 = mob2.w0();
                    } else {
                        strW03 = null;
                    }
                    clickSearchFilterMobEvent.LJJLIIIJL(c882420Ycn.LJFF(strW03));
                    if (mob2 != null && (searchResultParamI0 = mob2.i0()) != null) {
                        keyword = searchResultParamI0.getKeyword();
                    }
                    clickSearchFilterMobEvent.LJJZ(keyword);
                    clickSearchFilterMobEvent.LJJI("is_hidden", ProfileManager.VERSION);
                    clickSearchFilterMobEvent.post();
                }
            });
            bulletSdk.open(context, element, routerOpenConfig, "default_bid");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1186840gsh.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.p.poi68", "com_ss_android_ugc_aweme_search_filter_poi_PoiDateEditBoardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static String LJJIJIL(int i, String str, boolean z) throws ParseException {
        try {
            Date date = new SimpleDateFormat("yyyy-MM-dd").parse(str);
            long j = 1000;
            long time = date.getTime() / j;
            long jCurrentTimeMillis = System.currentTimeMillis() / j;
            if (z && i == 1 && time < jCurrentTimeMillis) {
                date.setTime(date.getTime() + 86400000);
            }
            String str2 = new SimpleDateFormat("MM/dd").format(date);
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.p.poi68", "pada", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0gs0] */
    public C1186840gsh(View root, LinearLayout linearLayout, TextView textView, SmartImageView smartImageView, LinearLayout linearLayout2, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        this.f = linearLayout;
        this.g = textView;
        this.h = smartImageView;
        this.i = linearLayout2;
        this.j = textView2;
        this.k = textView3;
        this.l = textView4;
        this.f3016m = textView5;
        this.n = "aweme://lynxview_popup/?storage_key=local_life_hotel_custom_calendar_search&mask_color=00000080&radius=12&sub_title_type=right&hide_nav_bar=1&scene=20&title=%E9%80%89%E6%8B%A9%E5%85%A5%E7%A6%BB%E6%97%A5%E6%9C%9F&is_resource_preload=0&close_by_mask=1&default_start=2023-08-18&channel=poi_lynx_trade_second_pages&close_by_gesture=1&trace_session_id=d4103458c7b62bb95322541d845f9e7a&disabled_day_click_no_toast=1&dynamic=1&poi_id=6601133030322997256&sub_title=%E4%BB%A5%E4%B8%8B%E4%BB%B7%E6%A0%BC%E4%B8%BA%E5%8D%95%E6%99%9A%E5%8F%82%E8%80%83%E4%BB%B7&trans_status_bar=1&is_multi=1&bundle=hotel_calendar%2Ftemplate.js&height_percent=90&default_end=2023-08-19&industry_biz_type=41&popup_enter_type=bottom&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Faweme%2Fpoi%2Flynx%2Fpoi_lynx_trade_second_pages%2Fhotel_calendar%2Ftemplate.js";
        new SimpleDateFormat("MM/dd", Locale.US);
        final ?? r2 = new ByteXGenericLifecycleObserver() { // from class: X.0gs0
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                FilterViewModel filterViewModel;
                InterfaceC1186810gse interfaceC1186810gse;
                C1186840gsh c1186840gsh = this.a;
                if (c1186840gsh.p != null && (filterViewModel = c1186840gsh.b) != null && (interfaceC1186810gse = filterViewModel.p) != null) {
                    interfaceC1186810gse.refresh("calendar_filter_search_back", SearchRequestTrigger.POI_DATE_EDIT_BOARD_RESUME);
                }
                this.a.p = null;
            }
        };
        this.a.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0grz
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                ComponentActivity componentActivity;
                Lifecycle lifecycle;
                Intrinsics.checkNotNullParameter(v, "v");
                EventBusWrapper.register(this.a);
                Context context = this.a.a.getContext();
                if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
                    lifecycle.addObserver(r2);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                ComponentActivity componentActivity;
                Lifecycle lifecycle;
                Intrinsics.checkNotNullParameter(v, "v");
                EventBusWrapper.unregister(this.a);
                Context context = this.a.a.getContext();
                if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
                    lifecycle.removeObserver(r2);
                }
            }
        });
    }
}
