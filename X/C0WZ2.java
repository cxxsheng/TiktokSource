package X;

import Y.ACallableS25S1100000_42;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0WZ2, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WZ2 extends FrameLayout {
    public final List<C0WZ3> a;
    public final PoiBundle b;
    public final String c;
    public final C0WZ4 d;

    public final float getPopHeight() {
        return this.a.size() * 47.0f;
    }

    public final String getMobValueOptionList() {
        JSONArray jSONArray = new JSONArray();
        Iterator<C0WZ3> it = this.a.iterator();
        while (it.hasNext()) {
            String strLIZIZ = it.next().LIZIZ();
            if (strLIZIZ != null) {
                jSONArray.put(strLIZIZ);
            }
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.de.com3.PoiDetailMorePopView", "com_ss_android_ugc_aweme_poi_ui_detail_component_PoiDetailMorePopView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0WZ2(Context context, List moreItemList, PoiBundle poiBundle, String str, C831730WdE c831730WdE) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moreItemList, "moreItemList");
        this.a = moreItemList;
        this.b = poiBundle;
        this.c = str;
        this.d = c831730WdE;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.SDQuaternary));
        addView(linearLayout, new FrameLayout.LayoutParams(-2, -2));
        int iDip2Px = (int) UIUtils.dip2Px(context, 16.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(context, 106.0f);
        int size = moreItemList.size();
        for (int i = 0; i < size; i++) {
            final C0WZ3 c0wz3 = this.a.get(i);
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            linearLayout2.setPadding(DimensUtilKt.getDp(8), DimensUtilKt.getDp(12), DimensUtilKt.getDp(4), DimensUtilKt.getDp(12));
            linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-2, -2));
            RemoteImageView remoteImageView = new RemoteImageView(context);
            FrescoHelper.bindImage(remoteImageView, c0wz3.LIZ());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iDip2Px, iDip2Px);
            layoutParams.setMarginEnd((int) UIUtils.dip2Px(context, 8.0f));
            linearLayout2.addView(remoteImageView, layoutParams);
            DmtTextView dmtTextView = new DmtTextView(context);
            dmtTextView.setTextSize(2, 14.0f);
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
            String strLIZLLL = c0wz3.LIZLLL();
            dmtTextView.setText(strLIZLLL == null ? "" : strLIZLLL);
            linearLayout2.addView(dmtTextView, new LinearLayout.LayoutParams(-2, -2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new DebounceOnClickListener() { // from class: X.15yi
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    String str2;
                    String str3;
                    C0WZ2 c0wz2 = this.a;
                    C0WZ3 c0wz32 = c0wz3;
                    c0wz2.getClass();
                    String strLIZIZ = c0wz32.LIZIZ();
                    if (strLIZIZ != null) {
                        String str4 = "";
                        if (TextUtils.equals(strLIZIZ, "location_error")) {
                            String strLIZJ = c0wz32.LIZJ();
                            if (strLIZJ != null) {
                                C029F c029fLIZ = C029G.LIZ(strLIZJ);
                                String installId = DeviceRegisterManager.getInstallId();
                                Intrinsics.checkNotNullExpressionValue(installId, "getInstallId(...)");
                                c029fLIZ.LIZ("install_id", installId);
                                PoiBundle poiBundle2 = c0wz2.b;
                                if (poiBundle2 != null && (str3 = poiBundle2.sessionId) != null) {
                                    str4 = str3;
                                }
                                c029fLIZ.LIZ("trace_session_id", str4);
                                c029fLIZ.LIZ("entry_from", "2");
                                c029fLIZ.LIZ("enter_method", "place_error");
                                c029fLIZ.LIZ("enter_from", "poi_page");
                                SmartRouter.buildRoute(c0wz2.getContext(), c029fLIZ.LIZIZ().toString()).open();
                            }
                        } else if (TextUtils.equals(strLIZIZ, "poi_cover")) {
                            Context context2 = c0wz2.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            C20737815yf.LIZ(context2, c0wz2.b, "poi_more_option", null, false);
                        } else {
                            String strLIZJ2 = c0wz32.LIZJ();
                            if (strLIZJ2 != null) {
                                C029F c029fLIZ2 = C029G.LIZ(strLIZJ2);
                                PoiBundle poiBundle3 = c0wz2.b;
                                if (poiBundle3 != null && (str2 = poiBundle3.sessionId) != null) {
                                    str4 = str2;
                                }
                                c029fLIZ2.LIZ("trace_session_id", str4);
                                SmartRouter.buildRoute(c0wz2.getContext(), c029fLIZ2.LIZIZ().toString()).open();
                            }
                        }
                    }
                    String strLIZIZ2 = c0wz3.LIZIZ();
                    if (strLIZIZ2 != null) {
                        C0WZ2 c0wz22 = this.a;
                        c0wz22.getClass();
                        Task.call(new ACallableS25S1100000_42(c0wz22, strLIZIZ2, 3), MobClickHelper.getExecutorService());
                    }
                    C0WZ4 c0wz4 = this.a.d;
                    if (c0wz4 != null) {
                        c0wz4.LIZ();
                    }
                }
            });
            if (i < this.a.size() - 1) {
                View appCompatImageView = new AppCompatImageView(context);
                appCompatImageView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060230));
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iDip2Px2, 1);
                layoutParams2.gravity = 1;
                linearLayout.addView(appCompatImageView, layoutParams2);
            }
        }
    }
}
