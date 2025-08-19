package com.bytedance.android.format.live.rips.interaction.edit.tools;

import X.C1295704vQ;
import X.C2274608ov;
import X.C2277581Dyb;
import X.C2277701Dyn;
import X.C2277931DzA;
import X.C969800bEd;
import X.InterfaceC1162704Zy;
import X.InterfaceC1728110uxi;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS42S0100000_4;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.utils.FormatUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes46.dex */
public final class FormatLiveEditToolsUI extends RipsUI<FormatLiveEditToolsLogic, C969800bEd> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public View backgroundChooseBtn;
    public ImageView backgroundImageIv;
    public final ReadOnlyProperty formatLiveServiceLogic$delegate;
    public final ReadOnlyProperty logServiceLogic$delegate;
    public FrameLayout musicChooseBtn;
    public TextView musicNameTv;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d3b84;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final View getBackgroundChooseBtn() {
        return this.backgroundChooseBtn;
    }

    public final ImageView getBackgroundImageIv() {
        return this.backgroundImageIv;
    }

    public final FrameLayout getMusicChooseBtn() {
        return this.musicChooseBtn;
    }

    public final TextView getMusicNameTv() {
        return this.musicNameTv;
    }

    public final FormatLiveServiceLogic getFormatLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.formatLiveServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final FormatLiveLogServiceLogic getLogServiceLogic() {
        return (FormatLiveLogServiceLogic) this.logServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C969800bEd initialState() {
        return new C969800bEd(null);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveEditToolsUI.class, "formatLiveServiceLogic", "getFormatLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveEditToolsUI.class, "logServiceLogic", "getLogServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void setBackgroundChooseBtn(View view) {
        this.backgroundChooseBtn = view;
    }

    public final void setBackgroundImageIv(ImageView imageView) {
        this.backgroundImageIv = imageView;
    }

    public final void setMusicChooseBtn(FrameLayout frameLayout) {
        this.musicChooseBtn = frameLayout;
    }

    public final void setMusicNameTv(TextView textView) {
        this.musicNameTv = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveEditToolsUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.formatLiveServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatLiveServiceLogic.class, null);
        this.logServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatLiveLogServiceLogic.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        this.musicChooseBtn = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.rp__res_0x7f0a7528);
        this.backgroundChooseBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.bld);
        this.musicNameTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.rqb);
        this.backgroundImageIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.bw_);
        return viewOnCreateView;
    }

    public final void mobClickEvent(String str) {
        InterfaceC1162704Zy<FormatLivePlayInfo> interfaceC1162704ZyOl1;
        FormatLivePlayInfo value;
        FormatLiveLogServiceLogic logServiceLogic;
        C2277701Dyn c2277701DynLIZIZ;
        C2277931DzA c2277931DzA = getFormatLiveServiceLogic().c;
        if (c2277931DzA != null && (interfaceC1162704ZyOl1 = c2277931DzA.ol1()) != null && (value = interfaceC1162704ZyOl1.getValue()) != null && (logServiceLogic = getLogServiceLogic()) != null) {
            HashMap map = new HashMap();
            TransmitHandler transmitHandler = FormatUtil.LIZ;
            map.put("production_type", FormatUtil.LJII(value.getTaskType()));
            map.put("production_name", FormatUtil.LJIIIZ(value));
            map.put("click_type", str);
            C2277581Dyb interactPlayData = value.getInteractPlayData();
            if (interactPlayData != null && (c2277701DynLIZIZ = interactPlayData.LIZIZ()) != null) {
                map.put("play_script_id", String.valueOf(c2277701DynLIZIZ.LJFF()));
            }
            logServiceLogic.LJIIZILJ("format_production_preview_page_click", map);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        FrameLayout frameLayout = this.musicChooseBtn;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS42S0100000_4(this, 18));
        }
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(myView.getContext());
        if (fragmentActivityLIZIZ != null) {
            supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager();
        } else {
            supportFragmentManager = null;
        }
        View view = this.backgroundChooseBtn;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS18S0200000_4(this, supportFragmentManager, 4));
        }
        getLogic().checkCurBgm(new ALambdaS933S0100000_49(this, 52));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.bytedance.android.format.live.rips.interaction.edit.tools.FormatLiveEditToolsUI.onViewCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C969800bEd) obj).a;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2274608ov(new ALambdaS505S0200000_32(this, myView, 0)));
    }
}
