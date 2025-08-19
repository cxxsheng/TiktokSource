package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.162k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207523162k extends BaseDitoView<C929503dS> {
    public Map<Integer, View> v;

    public final void LJJJLL() {
        C207527162o c207527162oLIZJ;
        DitoViewModel ditoViewModel = getDitoViewModel();
        C929503dS model = getModel();
        if (model != null) {
            c207527162oLIZJ = model.LIZJ();
        } else {
            c207527162oLIZJ = null;
        }
        C1002310c54.LIZJ("click_personal_collection", C207521162i.LJI(ditoViewModel, this, c207527162oLIZJ));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        super.onCreate();
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d28dc, this);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onResume() {
        getParams().put("component_mob_map", C207521162i.LJI(getDitoViewModel(), this, null));
        super.onResume();
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01f0  */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C207523162k.LJJJJI():void");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.com3.DitoPoiCollectCard", "com_ss_android_ugc_aweme_collect_component_DitoPoiCollectCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final PoiBundle LJJJLIIL(SimplePoiInfoStruct simplePoiInfoStruct) {
        String str;
        PoiBundle poiBundle = new PoiBundle();
        poiBundle.poiId = simplePoiInfoStruct.getPoiId();
        poiBundle.poiName = simplePoiInfoStruct.getPoiName();
        String str2 = "collection_poi";
        poiBundle.from = "collection_poi";
        poiBundle.enterMethod = "click_full_list";
        poiBundle.filterOption = C207521162i.LJFF(getDitoViewModel());
        poiBundle.sortOption = C207521162i.LJIIIIZZ(getDitoViewModel());
        poiBundle.collectRank = String.valueOf(getPosition());
        Pair<String, String> pairLJII = C207521162i.LJII(getDitoViewModel());
        poiBundle.quickFilterTypeService = pairLJII.getFirst();
        poiBundle.quickFilterTypeClass = pairLJII.getSecond();
        DitoViewModel ditoViewModel = getDitoViewModel();
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        String str3 = ditoViewModel.y.get("tab_name");
        if (str3 != null) {
            str2 = str3;
        }
        poiBundle.tabName = str2;
        Object obj = getDitoViewModel().z.get("enter_from");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        poiBundle.previousEnterFrom = str;
        return poiBundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C207523162k(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = new LinkedHashMap();
    }
}
