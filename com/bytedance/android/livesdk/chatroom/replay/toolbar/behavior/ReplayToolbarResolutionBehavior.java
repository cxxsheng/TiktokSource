package com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior;

import X.AbstractC1128204Mr;
import X.AbstractC1711206gF;
import X.AnonymousClass0701;
import X.C078W;
import X.C0XNL;
import X.C1704806fD;
import X.C1704906fE;
import X.C1706906fY;
import X.C1721806hx;
import X.C1738906ki;
import X.C1739006kj;
import X.C1739306km;
import X.C1739406kn;
import X.C1888507Lc;
import X.InterfaceC1162204Zt;
import X.InterfaceC1669606Yx;
import X.InterfaceC1679906bC;
import X.InterfaceC1739206kl;
import X.InterfaceC18375071m;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.videoshop.context.VideoContext;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes34.dex */
public final class ReplayToolbarResolutionBehavior implements C078W, Observer<KVData>, InterfaceC18375071m {
    public final Context a;
    public final DataCenter b;
    public TextView c;
    public VideoResolutionItem d;
    public CompositeDisposable e;
    public VideoContext f;
    public View g;
    public View h;
    public final String i;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.InterfaceC18375071m
    public final void Vy() {
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    public final void LIZIZ() {
        VideoResolutionItem currentResolution;
        if (this.c != null && C1739406kn.LIZ(this.b)) {
            InterfaceC1739206kl interfaceC1739206klLJ = C1739306km.LJ();
            if (interfaceC1739206klLJ != null) {
                currentResolution = interfaceC1739206klLJ.getCurrentResolution();
            } else {
                currentResolution = null;
            }
            this.d = currentResolution;
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            ((C1739006kj) ReplayRoomFragmentScopeUtil.LIZ(C1739006kj.class)).LJIILL(this.d, this.c, this.h);
            TextView textView = this.c;
            if (textView != null) {
                textView.setVisibility(0);
            }
            LIZJ(true);
            return;
        }
        LIZJ(false);
    }

    public final void LIZJ(boolean z) {
        int i;
        View view = this.g;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    @Override // X.InterfaceC18375071m
    public final void JO(C1706906fY c1706906fY) {
        LIZIZ();
        if (C1704806fD.LIZ(this.b) && C1739406kn.LIZ(this.b)) {
            LIZJ(false);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ReplayToolbarResolutionBehavior.class.getName());
            LIZ(this, view);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        VideoResolutionItem videoResolutionItem;
        String name;
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            String key = kVData.getKey();
            if (key.hashCode() == 404958211 && key.equals("replay_switch_resolution_success") && (videoResolutionItem = (VideoResolutionItem) kVData.getData()) != null) {
                String name2 = videoResolutionItem.getName();
                VideoResolutionItem videoResolutionItem2 = this.d;
                if (videoResolutionItem2 != null) {
                    name = videoResolutionItem2.getName();
                } else {
                    name = null;
                }
                if (!TextUtils.equals(name2, name)) {
                    this.d = videoResolutionItem;
                    if (!TextUtils.isEmpty(videoResolutionItem.getName())) {
                        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
                        ((C1739006kj) ReplayRoomFragmentScopeUtil.LIZ(C1739006kj.class)).LJIILL(this.d, this.c, this.h);
                    }
                }
            }
        }
    }

    public ReplayToolbarResolutionBehavior(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = context;
        this.b = dataCenter;
        this.e = new CompositeDisposable();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplayToolbarResolutionBehavior[");
        sb.append(hashCode());
        sb.append(']');
        this.i = StringBuilderCache.release(sb);
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        InterfaceC1679906bC interfaceC1679906bCLIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        String str = this.i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start to Unload, dataCenter:");
        sb.append(dataCenter.hashCode());
        ALogger.d(str, StringBuilderCache.release(sb));
        this.e.dispose();
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null && (interfaceC1679906bCLIZ = interfaceC1669606YxLJ.LIZ(dataCenter)) != null) {
            interfaceC1679906bCLIZ.unregisterReplaySwitchListener(this);
        }
    }

    public static void LIZ(ReplayToolbarResolutionBehavior replayToolbarResolutionBehavior, View view) {
        String name;
        String name2;
        String string;
        replayToolbarResolutionBehavior.getClass();
        InterfaceC1739206kl interfaceC1739206klLJ = C1739306km.LJ();
        if (interfaceC1739206klLJ != null) {
            interfaceC1739206klLJ.LIZ();
        }
        VideoResolutionItem videoResolutionItem = replayToolbarResolutionBehavior.d;
        String simpleName = null;
        if (videoResolutionItem != null) {
            name = videoResolutionItem.getName();
        } else {
            name = null;
        }
        C1738906ki.LIZIZ(replayToolbarResolutionBehavior.b, name, true);
        VideoResolutionItem videoResolutionItem2 = replayToolbarResolutionBehavior.d;
        if (videoResolutionItem2 != null) {
            name2 = videoResolutionItem2.getName();
        } else {
            name2 = null;
        }
        DataCenter dataCenter = replayToolbarResolutionBehavior.b;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("vs_screen_type", "landscape");
        if (Intrinsics.areEqual(name2, "原画")) {
            string = "original";
        } else {
            if (name2 == null) {
                name2 = "";
            }
            String strLIZ = C1738906ki.LIZ(name2, true);
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = strLIZ.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            string = StringsKt__StringsKt.trim((CharSequence) lowerCase).toString();
        }
        linkedHashMap.put("vs_screen_clarity", string);
        linkedHashMap.put("vs_is_from_cast_screen", "0");
        C1721806hx.LIZ(dataCenter).LIZLLL("screen_clarity_icon_click", linkedHashMap, new Object[0]);
        C1721806hx.LIZ(dataCenter).LIZLLL("definition_setting_button", linkedHashMap, new Object[0]);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(replayToolbarResolutionBehavior.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.to.beh.ReplayToolbarResolutionBehavior", "com_bytedance_android_livesdk_chatroom_replay_toolbar_behavior_ReplayToolbarResolutionBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        TextView textView;
        String name;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1679906bC interfaceC1679906bCLIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.e = new CompositeDisposable();
        VideoContext videoContext = VideoContext.getVideoContext(this.a);
        if (videoContext == null) {
            return;
        }
        this.f = videoContext;
        if (videoContext.getVideoEngine() == null) {
            return;
        }
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1739006kj.class);
        if (abstractC1711206gFLIZ.LJ() && !abstractC1711206gFLIZ.LJII() && !abstractC1711206gFLIZ.LIZIZ()) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_content);
        } else {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ob2);
        }
        this.c = textView;
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        this.g = view;
        LIZIZ();
        this.b.observe("replay_switch_resolution_success", this);
        VideoResolutionItem videoResolutionItem = this.d;
        if (videoResolutionItem != null) {
            name = videoResolutionItem.getName();
        } else {
            name = null;
        }
        C1738906ki.LIZIZ(dataCenter, name, false);
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null && (interfaceC1679906bCLIZ = interfaceC1669606YxLJ.LIZ(dataCenter)) != null) {
            interfaceC1679906bCLIZ.registerReplaySwitchListener(this, false);
        }
        if (C1704806fD.LIZ(dataCenter) && C1739406kn.LIZ(this.b)) {
            LIZJ(false);
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode = AnonymousClass0701.LIZIZ().castScreenMode(dataCenter);
        if (interfaceC1162204ZtCastScreenMode != null && (observableOnValueChanged = interfaceC1162204ZtCastScreenMode.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 369), 192))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.e);
        }
    }
}
