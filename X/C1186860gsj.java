package X;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.FilterCornerBg;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.IconStruct;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.mob.ClickFilterOptionMobEvent;
import com.ss.android.ugc.aweme.search.mob.ClickSearchFilterMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gsj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1186860gsj extends C1187580gtt {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f3017t = 0;
    public String s;

    @Override // X.AbstractViewOnClickListenerC1187620gtx, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void onPutCachedPool() {
        super.onPutCachedPool();
        this.s = "aweme://lynxview_popup/?&channel=groupon_lynx_detail_components_secondary&bundle=delivery_address%2Ftemplate.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Faweme_trade_lynx%2Fgroupon_lynx_detail_components_secondary%2Fdelivery_address%2Ftemplate.js&height_percent=75&window=360&mask_color=00000080&use_bdx=1&disable_outside_click_close=0&gravity=bottom&radius=60&drag_down_close_threshold=156&container_bg_color=F8F8F8FF&enable_pull_down_close=1&resize_duration=0.25&trace_session_id=b812c50b12d5d2844e48f39cc106a3bd";
    }

    public final String LJJJI() {
        try {
            String queryParameter = Uri.parse(this.s).getQueryParameter("trace_session_id");
            if (queryParameter == null) {
                return "";
            }
            return queryParameter;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.p.poi78", "gtra1sesid", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // X.C1187580gtt, X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, UnsupportedEncodingException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJJ(this, view);
        } else {
            OperateMonitor.onClick(view, C1186860gsj.class.getName());
            LJJJ(this, view);
        }
    }

    @Override // X.C1187580gtt, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJIIJ(RenderItem renderItem) {
        String str;
        IconStruct defaultHeadIcon;
        String defaultTextColor;
        C1186870gsk c1186870gsk;
        C1186870gsk c1186870gsk2;
        IconStruct selectedTailIcon;
        IconStruct selectedHeadIcon;
        String selectedTextColor;
        C1186870gsk c1186870gsk3;
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIIJ(renderItem);
        FilterViewModel filterViewModel = this.b;
        IconStruct defaultTailIcon = null;
        if (filterViewModel != null && (c1186870gsk3 = filterViewModel.u) != null) {
            str = c1186870gsk3.LIZ;
        } else {
            str = null;
        }
        if (filterViewModel != null && (c1186870gsk2 = filterViewModel.u) != null && c1186870gsk2.LJ && str != null && str.length() != 0) {
            TextView textView = this.k;
            if (textView != null) {
                LJJIII(textView, str);
            }
            TextView textView2 = this.k;
            if (textView2 != null) {
                StyleItem styleItem = renderItem.getStyleItem();
                if (styleItem != null) {
                    selectedTextColor = styleItem.getSelectedTextColor();
                } else {
                    selectedTextColor = null;
                }
                AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView2, selectedTextColor);
            }
            SmartImageView smartImageView = this.h;
            if (smartImageView != null) {
                StyleItem styleItem2 = renderItem.getStyleItem();
                if (styleItem2 == null || (selectedHeadIcon = styleItem2.getSelectedTextIcon()) == null) {
                    StyleItem styleItem3 = renderItem.getStyleItem();
                    if (styleItem3 != null) {
                        selectedHeadIcon = styleItem3.getSelectedHeadIcon();
                    } else {
                        selectedHeadIcon = null;
                    }
                }
                LJJI(smartImageView, selectedHeadIcon);
            }
            SmartImageView smartImageView2 = this.i;
            if (smartImageView2 != null) {
                StyleItem styleItem4 = renderItem.getStyleItem();
                if (styleItem4 != null) {
                    selectedTailIcon = styleItem4.getSelectedTailIcon();
                } else {
                    selectedTailIcon = null;
                }
                LJJI(smartImageView2, selectedTailIcon);
            }
        }
        FilterViewModel filterViewModel2 = this.b;
        if (filterViewModel2 != null && (c1186870gsk = filterViewModel2.u) != null && c1186870gsk.LJ) {
            return;
        }
        TextView textView3 = this.k;
        if (textView3 != null) {
            textView3.setTypeface(Typeface.DEFAULT);
        }
        TextView textView4 = this.k;
        if (textView4 != null) {
            StyleItem styleItem5 = renderItem.getStyleItem();
            if (styleItem5 != null) {
                defaultTextColor = styleItem5.getDefaultTextColor();
            } else {
                defaultTextColor = null;
            }
            AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView4, defaultTextColor);
        }
        SmartImageView smartImageView3 = this.h;
        if (smartImageView3 != null) {
            StyleItem styleItem6 = renderItem.getStyleItem();
            if (styleItem6 == null || (defaultHeadIcon = styleItem6.getDefaultTextIcon()) == null) {
                StyleItem styleItem7 = renderItem.getStyleItem();
                if (styleItem7 != null) {
                    defaultHeadIcon = styleItem7.getDefaultHeadIcon();
                } else {
                    defaultHeadIcon = null;
                }
            }
            LJJI(smartImageView3, defaultHeadIcon);
        }
        SmartImageView smartImageView4 = this.i;
        if (smartImageView4 == null) {
            return;
        }
        StyleItem styleItem8 = renderItem.getStyleItem();
        if (styleItem8 != null) {
            defaultTailIcon = styleItem8.getDefaultTailIcon();
        }
        LJJI(smartImageView4, defaultTailIcon);
    }

    @Subscribe
    public final void onComponentLoaded(C470450IQe event) {
        String strOptString;
        String str;
        SelectItemStatus selectItemStatusLJIIIIZZ;
        InterfaceC1188230guw mob;
        String type;
        String logText;
        String searchType;
        String strW0;
        String strW02;
        String keyword;
        String enterFrom;
        SearchResultParam searchResultParamI0;
        String keyword2;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1186810gse interfaceC1186810gse2;
        InterfaceC1188230guw mob2;
        SearchResultParam searchResultParamI02;
        InterfaceC1186810gse interfaceC1186810gse3;
        InterfaceC1188230guw mob3;
        BusinessItem businessItem;
        BusinessItem businessItem2;
        InterfaceC1186810gse interfaceC1186810gse4;
        SelectItemStatus selectItemStatusLIZ;
        SelectStatusHelper selectStatusHelper;
        String statusPath;
        FilterViewModel filterViewModel;
        SelectStatusHelper selectStatusHelper2;
        SelectStatusHelper selectStatusHelper3;
        String statusPath2;
        C1186870gsk c1186870gsk;
        Intrinsics.checkNotNullParameter(event, "event");
        String strOptString2 = event.LIZ.optString("session_id");
        String strLJJJI = LJJJI();
        if (TextUtils.equals(strOptString2, strLJJJI) || TextUtils.isEmpty(strLJJJI)) {
            JSONObject jSONObjectOptJSONObject = event.LIZ.optJSONObject("location_address");
            String dataId = null;
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("location_name");
            } else {
                strOptString = null;
            }
            String strOptString3 = event.LIZ.optString("user_address_id");
            String strOptString4 = event.LIZ.optString("location_id");
            String strOptString5 = event.LIZ.optString("bizName");
            FilterViewModel filterViewModel2 = this.b;
            if (filterViewModel2 != null && (c1186870gsk = filterViewModel2.u) != null) {
                str = c1186870gsk.LJFF;
            } else {
                str = null;
            }
            C1186870gsk c1186870gsk2 = new C1186870gsk(strOptString, strOptString4, strOptString3, strOptString5, str, 16);
            if (filterViewModel2 != null && (selectStatusHelper3 = filterViewModel2.l) != null) {
                RenderItem renderItemLIZ = LIZ();
                if (renderItemLIZ != null) {
                    statusPath2 = renderItemLIZ.getStatusPath();
                } else {
                    statusPath2 = null;
                }
                selectItemStatusLJIIIIZZ = selectStatusHelper3.LJIIIIZZ(statusPath2);
            } else {
                selectItemStatusLJIIIIZZ = null;
            }
            if (selectItemStatusLJIIIIZZ == null) {
                RenderItem renderItemLIZ2 = LIZ();
                if (renderItemLIZ2 != null && (filterViewModel = this.b) != null && (selectStatusHelper2 = filterViewModel.l) != null) {
                    selectItemStatusLIZ = selectStatusHelper2.LIZ(renderItemLIZ2);
                    if (selectItemStatusLIZ != null) {
                        selectItemStatusLIZ.setRawData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(event.LIZ));
                    }
                } else {
                    selectItemStatusLIZ = null;
                }
                FilterViewModel filterViewModel3 = this.b;
                if (filterViewModel3 != null && (selectStatusHelper = filterViewModel3.l) != null) {
                    RenderItem renderItemLIZ3 = LIZ();
                    if (renderItemLIZ3 != null) {
                        statusPath = renderItemLIZ3.getStatusPath();
                    } else {
                        statusPath = null;
                    }
                    selectStatusHelper.LJIL(statusPath, selectItemStatusLIZ, false);
                }
            } else {
                selectItemStatusLJIIIIZZ.setRawData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(event.LIZ));
            }
            String str2 = c1186870gsk2.LIZIZ;
            if (str2 != null && str2.length() != 0) {
                FilterViewModel filterViewModel4 = this.b;
                if (filterViewModel4 != null) {
                    filterViewModel4.u = c1186870gsk2;
                }
                String str3 = c1186870gsk2.LIZ;
                if (str3 != null && str3.length() != 0) {
                    c1186870gsk2.LJ = true;
                    RenderItem renderItemLIZ4 = LIZ();
                    if (renderItemLIZ4 != null) {
                        LJIIJ(renderItemLIZ4);
                    }
                }
            }
            FilterViewModel filterViewModel5 = this.b;
            if (filterViewModel5 != null && (interfaceC1186810gse4 = filterViewModel5.p) != null) {
                mob = interfaceC1186810gse4.getMob();
            } else {
                mob = null;
            }
            ClickFilterOptionMobEvent clickFilterOptionMobEvent = new ClickFilterOptionMobEvent();
            RenderItem renderItemLIZ5 = LIZ();
            if (renderItemLIZ5 != null && (businessItem2 = renderItemLIZ5.getBusinessItem()) != null) {
                type = businessItem2.getType();
            } else {
                type = null;
            }
            clickFilterOptionMobEvent.LJJI("filter_type", type);
            RenderItem renderItemLIZ6 = LIZ();
            if (renderItemLIZ6 != null && (businessItem = renderItemLIZ6.getBusinessItem()) != null) {
                logText = businessItem.getLogText();
            } else {
                logText = null;
            }
            clickFilterOptionMobEvent.LJJI("filter_option", logText);
            FilterViewModel filterViewModel6 = this.b;
            if (filterViewModel6 != null && (interfaceC1186810gse3 = filterViewModel6.p) != null && (mob3 = interfaceC1186810gse3.getMob()) != null) {
                searchType = mob3.getSearchType();
            } else {
                searchType = null;
            }
            clickFilterOptionMobEvent.LJLIIIL(searchType);
            if (mob != null) {
                strW0 = mob.w0();
            } else {
                strW0 = null;
            }
            clickFilterOptionMobEvent.LJJLL(strW0);
            C882420Ycn c882420Ycn = C1972707hK.LIZ;
            if (mob != null) {
                strW02 = mob.w0();
            } else {
                strW02 = null;
            }
            clickFilterOptionMobEvent.LJJLIIIJL(c882420Ycn.LJFF(strW02));
            if (mob != null && (searchResultParamI02 = mob.i0()) != null) {
                keyword = searchResultParamI02.getKeyword();
            } else {
                keyword = null;
            }
            clickFilterOptionMobEvent.LJJZ(keyword);
            clickFilterOptionMobEvent.LJJI("is_hidden", ProfileManager.VERSION);
            if (mob != null) {
                enterFrom = mob.getEnterFrom();
            } else {
                enterFrom = null;
            }
            clickFilterOptionMobEvent.LJJIJIIJI(enterFrom);
            clickFilterOptionMobEvent.post();
            FilterViewModel filterViewModel7 = this.b;
            if (filterViewModel7 != null && (interfaceC1186810gse2 = filterViewModel7.p) != null && (mob2 = interfaceC1186810gse2.getMob()) != null) {
                searchResultParamI0 = mob2.i0();
            } else {
                searchResultParamI0 = null;
            }
            SearchResultParam searchResultParam = new SearchResultParam();
            if (searchResultParamI0 != null) {
                keyword2 = searchResultParamI0.getKeyword();
            } else {
                keyword2 = null;
            }
            searchResultParam.setKeyword(keyword2);
            RenderItem renderItemLIZ7 = LIZ();
            if (renderItemLIZ7 != null) {
                dataId = renderItemLIZ7.getDataId();
            }
            searchResultParam.setCurrentRenderItemDataId(dataId);
            searchResultParam.setHidden(true);
            FilterViewModel filterViewModel8 = this.b;
            if (filterViewModel8 != null && (interfaceC1186810gse = filterViewModel8.p) != null) {
                Intrinsics.checkNotNull(searchResultParam);
                interfaceC1186810gse.search(false, false, searchResultParam, false);
            }
        }
    }

    @Override // X.C1187580gtt, X.AbstractViewOnClickListenerC1187620gtx
    public final void LJIJJLI(FilterViewModel viewModel, RenderItem renderItem) throws JSONException {
        String extraData;
        SelectItemStatus selectItemStatusLIZ;
        BusinessItem businessItem;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIJJLI(viewModel, renderItem);
        RenderItem renderItemLIZ = LIZ();
        String statusPath = null;
        if (renderItemLIZ != null && (businessItem = renderItemLIZ.getBusinessItem()) != null) {
            extraData = businessItem.getExtraData();
        } else {
            extraData = null;
        }
        String str = this.s;
        if (extraData != null) {
            try {
                JSONObject jSONObject = new JSONObject(extraData);
                viewModel.u.LIZIZ = jSONObject.optString("location_id");
                viewModel.u.LIZLLL = jSONObject.optString("biz_name");
                viewModel.u.LIZJ = jSONObject.optString("user_address_id");
                String strOptString = jSONObject.optString("component_schema");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                str = strOptString;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.p.poi78", "obi", "java/lang/Exception", ProfileManager.VERSION);
                C1181120gjT.LIZ("SearchPoiAddressBoard", "extra data is no json string");
            }
        }
        RenderItem renderItemLIZ2 = LIZ();
        if (renderItemLIZ2 != null) {
            selectItemStatusLIZ = viewModel.l.LIZ(renderItemLIZ2);
            if (selectItemStatusLIZ != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("location_id", viewModel.u.LIZIZ);
                selectItemStatusLIZ.setRawData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            }
        } else {
            selectItemStatusLIZ = null;
        }
        SelectStatusHelper selectStatusHelper = viewModel.l;
        RenderItem renderItemLIZ3 = LIZ();
        if (renderItemLIZ3 != null) {
            statusPath = renderItemLIZ3.getStatusPath();
        }
        selectStatusHelper.LJIL(statusPath, selectItemStatusLIZ, false);
        if (TextUtils.isEmpty(str)) {
            str = "aweme://lynxview_popup/?&channel=groupon_lynx_detail_components_secondary&bundle=delivery_address%2Ftemplate.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Faweme_trade_lynx%2Fgroupon_lynx_detail_components_secondary%2Fdelivery_address%2Ftemplate.js&height_percent=75&window=360&mask_color=00000080&use_bdx=1&disable_outside_click_close=0&gravity=bottom&radius=60&drag_down_close_threshold=156&container_bg_color=F8F8F8FF&enable_pull_down_close=1&resize_duration=0.25&trace_session_id=b812c50b12d5d2844e48f39cc106a3bd";
        }
        this.s = str;
        if (TextUtils.isEmpty(LJJJI())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.s);
            sb.append("&trace_session_id=b812c50b12d5d2844e48f39cc106a3bd");
            this.s = StringBuilderCache.release(sb);
        }
    }

    public static void LJJJ(final C1186860gsj c1186860gsj, View view) throws JSONException, UnsupportedEncodingException {
        InterfaceC1188230guw mob;
        String strW0;
        String str;
        C1186870gsk c1186870gsk;
        String str2;
        String str3;
        C1186870gsk c1186870gsk2;
        C1186870gsk c1186870gsk3;
        String str4;
        String str5;
        C1186870gsk c1186870gsk4;
        C1186870gsk c1186870gsk5;
        InterfaceC1186810gse interfaceC1186810gse;
        FilterViewModel filterViewModel = c1186860gsj.b;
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
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("search_params", jSONObject);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("poi_id", "1753365624463367");
        FilterViewModel filterViewModel2 = c1186860gsj.b;
        if (filterViewModel2 == null || (c1186870gsk5 = filterViewModel2.u) == null || (str = c1186870gsk5.LIZLLL) == null) {
            str = "project_detail_page";
        }
        jSONObject3.put("bizName", str);
        jSONObject3.put("showCitySelect", false);
        jSONObject3.put("extra_track_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        FilterViewModel filterViewModel3 = c1186860gsj.b;
        if (filterViewModel3 != null && (c1186870gsk3 = filterViewModel3.u) != null && (str4 = c1186870gsk3.LIZJ) != null && str4.length() != 0) {
            FilterViewModel filterViewModel4 = c1186860gsj.b;
            if (filterViewModel4 != null && (c1186870gsk4 = filterViewModel4.u) != null) {
                str5 = c1186870gsk4.LIZJ;
            } else {
                str5 = null;
            }
            jSONObject3.put("user_address_id", str5);
        }
        FilterViewModel filterViewModel5 = c1186860gsj.b;
        if (filterViewModel5 != null && (c1186870gsk = filterViewModel5.u) != null && (str2 = c1186870gsk.LIZIZ) != null && str2.length() != 0) {
            FilterViewModel filterViewModel6 = c1186860gsj.b;
            if (filterViewModel6 != null && (c1186870gsk2 = filterViewModel6.u) != null) {
                str3 = c1186870gsk2.LIZIZ;
            } else {
                str3 = null;
            }
            jSONObject3.put("location_id", str3);
        }
        String strEncode = URLEncoder.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3), "utf-8");
        Uri.Builder builderBuildUpon = Uri.parse(c1186860gsj.s).buildUpon();
        builderBuildUpon.appendQueryParameter("rawData", strEncode);
        Uri uriBuild = builderBuildUpon.build();
        Context context = c1186860gsj.a.getContext();
        if (context != null) {
            BulletSdk bulletSdk = BulletSdk.INSTANCE;
            Intrinsics.checkNotNull(uriBuild);
            RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
            routerOpenConfig.setUiLifecycleListener(new IBulletUILifecycleListener() { // from class: X.0grw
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
                    FilterViewModel filterViewModel7 = this.a.b;
                    String keyword = null;
                    if (filterViewModel7 != null && (interfaceC1186810gse3 = filterViewModel7.p) != null) {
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
                    FilterViewModel filterViewModel8 = this.a.b;
                    if (filterViewModel8 != null && (interfaceC1186810gse2 = filterViewModel8.p) != null && (mob3 = interfaceC1186810gse2.getMob()) != null) {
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
                    C1186380grx.LIZ = false;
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
                    FilterViewModel filterViewModel7 = this.a.b;
                    String keyword = null;
                    if (filterViewModel7 != null && (interfaceC1186810gse3 = filterViewModel7.p) != null) {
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
                    FilterViewModel filterViewModel8 = this.a.b;
                    if (filterViewModel8 != null && (interfaceC1186810gse2 = filterViewModel8.p) != null && (mob3 = interfaceC1186810gse2.getMob()) != null) {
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
                    C1186380grx.LIZ = true;
                }
            });
            bulletSdk.open(context, uriBuild, routerOpenConfig, "default_bid");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1186860gsj.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.p.poi78", "com_ss_android_ugc_aweme_search_filter_poi_PoiAddressEditBoardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1186860gsj(View root, LinearLayout linearLayout, SmartImageView smartImageView, SmartImageView smartImageView2, TextView textView, FilterCornerBg filterCornerBg) {
        super(root, linearLayout, smartImageView, smartImageView2, null, textView, filterCornerBg);
        Intrinsics.checkNotNullParameter(root, "root");
        this.s = "aweme://lynxview_popup/?&channel=groupon_lynx_detail_components_secondary&bundle=delivery_address%2Ftemplate.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Faweme_trade_lynx%2Fgroupon_lynx_detail_components_secondary%2Fdelivery_address%2Ftemplate.js&height_percent=75&window=360&mask_color=00000080&use_bdx=1&disable_outside_click_close=0&gravity=bottom&radius=60&drag_down_close_threshold=156&container_bg_color=F8F8F8FF&enable_pull_down_close=1&resize_duration=0.25&trace_session_id=b812c50b12d5d2844e48f39cc106a3bd";
        this.a.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0gsG
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                EventBusWrapper.register(this.a);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                EventBusWrapper.unregister(this.a);
            }
        });
    }
}
