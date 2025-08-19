package X;

import Y.ACListenerS34S1100000_23;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.collect.component.MultiImageLayout;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c5H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002440c5H extends BaseDitoView<C928903dM> {
    public final MultiImageLayout A;
    public Map<Integer, View> v;
    public final SmartImageView w;
    public final DmtTextView x;
    public final DmtTextView y;
    public final DmtTextView z;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onResume() {
        C207527162o c207527162oLIZJ;
        Map<String, Object> params = getParams();
        DitoViewModel ditoViewModel = getDitoViewModel();
        C928903dM model = getModel();
        if (model != null) {
            c207527162oLIZJ = model.LIZJ();
        } else {
            c207527162oLIZJ = null;
        }
        params.put("component_mob_map", C207521162i.LJI(ditoViewModel, this, c207527162oLIZJ));
        super.onResume();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        String strLIZLLL;
        C207527162o c207527162oLIZJ;
        C207527162o c207527162oLIZJ2;
        C207527162o c207527162oLIZJ3;
        C207527162o c207527162oLIZJ4;
        C964850b6e c964850b6eLJFF;
        super.LJJJJI();
        C928903dM model = getModel();
        String strLIZLLL2 = null;
        if (model != null && (c207527162oLIZJ4 = model.LIZJ()) != null && (c964850b6eLJFF = c207527162oLIZJ4.LJFF()) != null) {
            MultiImageLayout multiImageLayout = this.A;
            List<UrlModel> listLIZ = c964850b6eLJFF.LIZ();
            if (listLIZ == null) {
                listLIZ = new ArrayList<>();
            }
            multiImageLayout.getClass();
            if (listLIZ.size() >= 3) {
                Iterator<UrlModel> it = listLIZ.iterator();
                for (int i = 0; it.hasNext() && i < 4; i++) {
                    SmartImageView smartImageView = new SmartImageView(multiImageLayout.getContext());
                    multiImageLayout.addView(smartImageView);
                    FrescoHelper.LIZJ(smartImageView, it.next());
                }
            }
            FrescoHelper.LIZJ(this.w, c964850b6eLJFF.LIZLLL());
            this.y.setText(c964850b6eLJFF.LIZJ());
            this.x.setText(c964850b6eLJFF.LJ());
            setCardClickListener(c964850b6eLJFF.LIZIZ());
        }
        C928903dM model2 = getModel();
        if (model2 != null && (c207527162oLIZJ3 = model2.LIZJ()) != null) {
            strLIZLLL = c207527162oLIZJ3.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(strLIZLLL)) {
            this.z.setVisibility(0);
            DmtTextView dmtTextView = this.z;
            C928903dM model3 = getModel();
            if (model3 != null && (c207527162oLIZJ2 = model3.LIZJ()) != null) {
                strLIZLLL2 = c207527162oLIZJ2.LIZLLL();
            }
            dmtTextView.setText(strLIZLLL2);
        } else {
            this.z.setVisibility(8);
        }
        C928903dM model4 = getModel();
        if (model4 != null && (c207527162oLIZJ = model4.LIZJ()) != null) {
            if (StringUtilKt.isNotNullOrEmpty(c207527162oLIZJ.LJII())) {
                View viewLJJJJZI = LJJJJZI(R.id.twc);
                if (viewLJJJJZI != null) {
                    viewLJJJJZI.setVisibility(0);
                }
                TextView textView = (TextView) LJJJJZI(R.id.twb);
                if (textView != null) {
                    textView.setText(c207527162oLIZJ.LJII());
                    return;
                }
                return;
            }
            View viewLJJJJZI2 = LJJJJZI(R.id.twc);
            if (viewLJJJJZI2 == null) {
                return;
            }
            viewLJJJJZI2.setVisibility(8);
        }
    }

    private final void setCardClickListener(String str) {
        if (str != null && StringUtilKt.isNotNullOrEmpty(str)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS34S1100000_23(this, str, 2));
        }
    }

    public final View LJJJJZI(int i) {
        if (this.v == null) {
            this.v = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.v.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.v.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.com3.DitoPoiCategoryCollectCard", "com_ss_android_ugc_aweme_collect_component_DitoPoiCategoryCollectCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1002440c5H(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d28de, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ttj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.w = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ttn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.y = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ttl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.x = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0j0_res_0x7f0aacf8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.z = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ttk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.A = (MultiImageLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
    }
}
