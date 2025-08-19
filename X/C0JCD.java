package X;

import Y.ACListenerS17S0200000_3;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.cpapi.impl.handler.entity.GamePanelModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JCD, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JCD extends FrameLayout implements C1C60 {
    public BdpAppContext a;
    public final List<C492110JBm> b;
    public Map<Integer, View> c;

    @Override // X.C1C64
    public String getRecommendType() {
        return "one_style_type";
    }

    @Override // X.C1C64
    public List<C492110JBm> getDataList() {
        return this.b;
    }

    @Override // X.C1C60
    public final void hide() {
        setVisibility(8);
    }

    @Override // X.C1C64
    public final boolean hasData() {
        if (((ArrayList) this.b).size() > 0) {
            return true;
        }
        return false;
    }

    @Override // X.C1C64
    public final boolean isShowing() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.C1C64
    public final boolean isLandScape() {
        IAppInfo appInfo;
        BdpAppContext bdpAppContext = this.a;
        if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null) {
            return appInfo.isLandScape();
        }
        return false;
    }

    @Override // X.C1C60
    public final void onDestroy() {
        ViewGroup viewGroup;
        hide();
        ((ArrayList) this.b).clear();
        ViewParent parent = getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
        }
    }

    @Override // X.C1C60
    public void setCurrentAppContext(BdpAppContext bdpAppContext) {
        this.a = bdpAppContext;
    }

    @Override // X.C1C60
    public void setData(List<C492110JBm> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ((ArrayList) this.b).clear();
        ((ArrayList) this.b).addAll(list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0JCD(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d249f, this);
        this.b = new ArrayList();
        this.c = new LinkedHashMap();
    }

    public final View LIZIZ(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.v.OneRecommendGameView", "com_minigame_merge_miniapp_view_OneRecommendGameView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C1C60
    public final void LIZ(C492120JBn clickListener, C1C62 closeListener, GamePanelModel gamePanelModel) {
        Triple triple;
        FrameLayout.LayoutParams layoutParams;
        int i;
        int i2;
        LinearLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(closeListener, "closeListener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZIZ(R.id.qwt), new ACListenerS17S0200000_3(closeListener, this, 56));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZIZ(R.id.qv1), new ACListenerS17S0200000_3(this, clickListener, 57));
        if (((ArrayList) this.b).size() > 0) {
            C492110JBm c492110JBm = (C492110JBm) ((ArrayList) this.b).get(0);
            String str = null;
            if (gamePanelModel != null) {
                str = gamePanelModel.oneGameSize;
            }
            if (Intrinsics.areEqual(str, "small")) {
                triple = new Triple(Float.valueOf(50.0f), Float.valueOf(10.0f), Float.valueOf(46.0f));
            } else if (Intrinsics.areEqual(str, "large")) {
                triple = new Triple(Float.valueOf(62.0f), Float.valueOf(12.0f), Float.valueOf(58.0f));
            } else {
                triple = new Triple(Float.valueOf(56.0f), Float.valueOf(11.0f), Float.valueOf(52.0f));
            }
            float fFloatValue = ((Number) triple.getFirst()).floatValue();
            float fFloatValue2 = ((Number) triple.getSecond()).floatValue();
            float fFloatValue3 = ((Number) triple.getThird()).floatValue();
            ViewGroup.LayoutParams layoutParams3 = LIZIZ(R.id.qwq).getLayoutParams();
            if (layoutParams3 != null) {
                getContext();
                layoutParams3.width = (int) C496360JRv.LIZIZ(fFloatValue);
            }
            ((TextView) LIZIZ(R.id.qwq)).setTextSize(1, fFloatValue2);
            ((TextView) LIZIZ(R.id.qwq)).setText(c492110JBm.LIZIZ);
            ViewGroup.LayoutParams layoutParams4 = LIZIZ(R.id.qwm).getLayoutParams();
            if ((layoutParams4 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams4) != null) {
                getContext();
                layoutParams2.width = (int) C496360JRv.LIZIZ(fFloatValue3);
                getContext();
                layoutParams2.height = (int) C496360JRv.LIZIZ(fFloatValue3);
            }
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(c492110JBm.LIZJ, LIZIZ(R.id.qwm));
            getContext();
            bdpLoadImageOptions.angle(C496360JRv.LIZIZ(10.0f));
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions);
            ViewGroup.LayoutParams layoutParams5 = LIZIZ(R.id.qwu).getLayoutParams();
            if ((layoutParams5 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams5) != null) {
                if (gamePanelModel != null && gamePanelModel.hasPositionData()) {
                    layoutParams.gravity = 8388659;
                    if (gamePanelModel != null) {
                        i = gamePanelModel.top;
                    } else {
                        i = 0;
                    }
                    layoutParams.topMargin = i;
                    if (gamePanelModel != null) {
                        i2 = gamePanelModel.left;
                    } else {
                        i2 = 0;
                    }
                    layoutParams.leftMargin = i2;
                } else {
                    layoutParams.gravity = 8388693;
                    getContext();
                    layoutParams.setMarginEnd((int) C496360JRv.LIZIZ(8.0f));
                    getContext();
                    layoutParams.bottomMargin = (int) C496360JRv.LIZIZ(50.0f);
                }
            }
            setVisibility(0);
        }
    }
}
