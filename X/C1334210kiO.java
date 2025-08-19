package X;

import Y.ACListenerS29S1100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.SearchPOI;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0kiO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1334210kiO extends C161P {
    public int R;
    public final C0WEN S;
    public InterfaceC1512505pI T;

    @Override // X.AbstractC1334170kiK
    public final void LLLLLLLLLL() {
        super.LLLLLLLLLL();
        C0WEN c0wen = this.S;
        if (c0wen != null) {
            c0wen.a.showEmpty();
        }
        this.R = 1;
    }

    @Override // X.AbstractC1334170kiK
    public final void resetLoadMoreState() {
        super.resetLoadMoreState();
        C0WEN c0wen = this.S;
        if (c0wen != null) {
            c0wen.a.reset();
        }
        this.R = -1;
    }

    @Override // X.AbstractC1334170kiK
    public final void showLoadMoreError() {
        super.showLoadMoreError();
        C0WEN c0wen = this.S;
        if (c0wen != null) {
            c0wen.a.showError();
        }
        this.R = 2;
    }

    @Override // X.AbstractC1334170kiK
    public final void showLoadMoreLoading() {
        super.showLoadMoreLoading();
        C0WEN c0wen = this.S;
        if (c0wen != null) {
            c0wen.a.showLoading();
        }
        this.R = 0;
    }

    @Override // X.AbstractC1334170kiK
    public final void LLLLLL(InterfaceC1512505pI interfaceC1512505pI) {
        this.o = interfaceC1512505pI;
        this.T = interfaceC1512505pI;
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return this.S;
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        InterfaceC1512505pI interfaceC1512505pI;
        Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.search.location.PoiSearchGuideAdapterSuper.PoiSearchGuideViewHolder");
        C0WEN c0wen = (C0WEN) viewHolder;
        c0wen.a.setStatus(c0wen.e.R);
        if (c0wen.a.isReset() && (interfaceC1512505pI = c0wen.e.T) != null) {
            interfaceC1512505pI.loadMore();
        }
    }

    public final void LLLLZIL(SearchPOI searchPoi) {
        int i;
        Intrinsics.checkNotNullParameter(searchPoi, "searchPoi");
        C1334220kiP c1334220kiPLJLJJI = searchPoi.LJLJJI();
        if (c1334220kiPLJLJJI == null) {
            return;
        }
        C0WEN c0wen = this.S;
        if (c0wen != null) {
            String strLIZIZ = c1334220kiPLJLJJI.LIZIZ();
            String strLIZ = c1334220kiPLJLJJI.LIZ();
            String strLIZJ = c1334220kiPLJLJJI.LIZJ();
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", "poi_choose_page");
            Map<String, String> mapBuilder = eventMapBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("more_info_show", mapBuilder);
            View statusView = c0wen.a.getStatusView(3);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(statusView, R.id.t_a_res_0x7f0a84c9)).setText(strLIZIZ);
            DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(statusView, R.id.t_b_res_0x7f0a84ca);
            dmtTextView.setText(strLIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS29S1100000_2(dmtTextView, strLIZJ, 50));
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(statusView, R.id.t9__res_0x7f0a84c8);
            if (TextUtils.isEmpty(strLIZJ)) {
                i = 8;
            } else {
                i = 0;
            }
            imageView.setVisibility(i);
            c0wen.a.showError2();
        }
        this.R = 3;
    }

    @Override // X.AbstractC1334170kiK
    public final void LLLLLLLZIL(RecyclerView recyclerView, boolean z) throws Resources.NotFoundException {
        Context context;
        super.LLLLLLLZIL(recyclerView, z);
        C0WEN c0wen = this.S;
        if (c0wen != null) {
            String string = c0wen.a.getResources().getString(R.string.__res_0x7f117258);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (StringsKt__StringsJVMKt.equals(string, (String) c0wen.b.getText(), true)) {
                c0wen.b.setText(string);
            }
            c0wen.a.showError();
            if (c0wen.d == null) {
                c0wen.d = new C858650XfY(recyclerView, c0wen.e.T);
            }
            C858650XfY c858650XfY = c0wen.d;
            if (c858650XfY != null) {
                c858650XfY.c = true;
            }
        }
        this.R = 2;
        if (z) {
            if (recyclerView != null) {
                context = recyclerView.getContext();
            } else {
                context = null;
            }
            DmtToast.makeNegativeToast(context, R.string.__res_0x7f11540f).show();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1334210kiO(Context context, PoiStruct poiStruct, boolean z, boolean z2) {
        super(poiStruct, z, z2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.R = -1;
        DmtStatusView dmtStatusView = new DmtStatusView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, new RecyclerView.LayoutParams(-1, DimensUtilKt.getDp(60)));
        TextView textView = (TextView) LayoutInflater.from(context).inflate(R.layout.view_default_empty_list, (ViewGroup) null);
        if (textView != null) {
            textView.setGravity(17);
        }
        if (z2 && textView != null) {
            textView.setText(Html.fromHtml("<font color='#FFFFFF'>没有想要的结果？你可</font><font color='#FE2C55'>创建此自定义标记</font>"));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: X.04uA
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1287904uA.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1287904uA viewOnClickListenerC1287904uA, View view) {
                    String simpleName;
                    viewOnClickListenerC1287904uA.getClass();
                    EventBusWrapper.post(new C16JU(5));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1287904uA.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sea.loc2.PoiSearchGuideAdapterSuper$1", "com_ss_android_ugc_aweme_poi_search_location_PoiSearchGuideAdapterSuper$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4472, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView2 = (TextView) viewInflate;
        textView2.setText(R.string.load_status_click_retry);
        textView2.setGravity(17);
        View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d293a, (ViewGroup) null);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        builderCreateDefaultBuilder.setEmptyView(textView);
        builderCreateDefaultBuilder.setErrorView(textView2);
        builderCreateDefaultBuilder.LJFF(viewInflate2);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        this.S = new C0WEN(this, dmtStatusView, textView2, viewInflate2);
    }
}
