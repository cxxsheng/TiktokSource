package X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiClassRankBannerStruct;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C290540BKf extends C161L {
    public Map<String, String> u;

    @Override // X.C161L, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            l2(this, view);
        } else {
            OperateMonitor.onClick(view, C290540BKf.class.getName());
            l2(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C290540BKf(View itemView, int i) {
        super(i, itemView, false);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.u = new LinkedHashMap();
    }

    public static void l2(C290540BKf c290540BKf, View view) {
        String str;
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c290540BKf.itemView, R.id.mbg).getVisibility() == 0) {
            DmtToast.makeNeutralToast(c290540BKf.itemView.getContext(), c290540BKf.itemView.getContext().getString(R.string.__res_0x7f1169cb)).show();
        } else {
            super.onClick(view);
        }
        String simpleName = null;
        if (!c290540BKf.u.isEmpty()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("anchor_id", c290540BKf.u.get("anchor_id"));
            eventMapBuilderNewBuilder.appendParam("room_id", c290540BKf.u.get("room_id"));
            eventMapBuilderNewBuilder.appendParam("live_status", c290540BKf.u.get("live_status"));
            eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", c290540BKf.u.get("enter_from"));
            PoiStruct poiStruct = c290540BKf.f4223m;
            if (poiStruct != null) {
                str = poiStruct.poiId;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("poi_id", str);
            eventMapBuilderNewBuilder.appendParam("search_type", !TextUtils.isEmpty(c290540BKf.n) ? 1 : 0);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("livesdk_anchor_poi_click", mapBuilder);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c290540BKf.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sea.loc2.PoiNewSearchViewHolder", "com_ss_android_ugc_aweme_poi_search_location_PoiNewSearchViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void k2(PoiStruct poiStruct, int i, String str, String str2, PoiClassRankBannerStruct poiClassRankBannerStruct, String str3, Map<String, String> liveMobMap) {
        String str4;
        int i2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(liveMobMap, "liveMobMap");
        h2(poiStruct, i, str, str2, poiClassRankBannerStruct);
        this.u = liveMobMap;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mbg);
        ViewGroup.LayoutParams layoutParams = null;
        if (poiStruct != null) {
            str4 = poiStruct.poiId;
        } else {
            str4 = null;
        }
        int dp = 0;
        if (str4 != null && Intrinsics.areEqual(str3, poiStruct.poiId)) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView.setVisibility(i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mbf).setVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mbc).getVisibility());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mba);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mbf).getVisibility() == 0) {
                dp = DimensUtilKt.getDp(6);
            }
            marginLayoutParams.leftMargin = dp;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mba);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, marginLayoutParams);
            }
        }
    }
}
