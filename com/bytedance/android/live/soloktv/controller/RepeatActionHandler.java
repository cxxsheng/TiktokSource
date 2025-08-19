package com.bytedance.android.live.soloktv.controller;

import X.AbstractC653280Pd5;
import X.C0XNL;
import X.C652710PcA;
import X.C653100Pcn;
import X.C653200Pcx;
import X.C653210Pcy;
import X.C653240Pd1;
import X.C653560PdX;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.soloktv.view.MusicControlItem;
import com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class RepeatActionHandler extends AbsSingActionHandler<C653100Pcn> {
    public MusicControlItem controlButton;
    public final PracticeSongViewModel viewModel;

    @Override // com.bytedance.android.live.soloktv.controller.AbsSingActionHandler
    public void handle(C653100Pcn action) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    public final PracticeSongViewModel getViewModel() {
        return this.viewModel;
    }

    @Override // com.bytedance.android.live.soloktv.controller.AbsSingActionHandler
    public void initFuntionView() throws Resources.NotFoundException {
        MusicControlItem musicControlItem = (MusicControlItem) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContainer(), R.id.qmm);
        this.controlButton = musicControlItem;
        if (musicControlItem != null) {
            Drawable drawable = getContext().getResources().getDrawable(R.drawable.__res_0x7f086e14);
            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
            musicControlItem.LIZ(drawable, "重唱");
        }
        MusicControlItem musicControlItem2 = this.controlButton;
        if (musicControlItem2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(musicControlItem2, new View.OnClickListener() { // from class: com.bytedance.android.live.soloktv.controller.RepeatActionHandler.initFuntionView.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                    AbstractC653280Pd5 abstractC653280Pd5;
                    C653240Pd1 value = RepeatActionHandler.this.getViewModel().g.getValue();
                    String simpleName = null;
                    if (value != null) {
                        abstractC653280Pd5 = value.LIZ;
                    } else {
                        abstractC653280Pd5 = null;
                    }
                    C652710PcA.LJJIJIL("again");
                    if (!(abstractC653280Pd5 instanceof C653210Pcy)) {
                        RepeatActionHandler.this.sendAction(new C653200Pcx(false, false));
                    }
                    C652710PcA.LJJJJI();
                    C653560PdX c653560PdX = C653560PdX.LIZ;
                    Context context = RepeatActionHandler.this.getContainer().getContext();
                    ALambdaS540S0200000_15 aLambdaS540S0200000_15 = new ALambdaS540S0200000_15(abstractC653280Pd5, RepeatActionHandler.this, 31);
                    ALambdaS846S0100000_15 aLambdaS846S0100000_15 = new ALambdaS846S0100000_15(RepeatActionHandler.this, 207);
                    c653560PdX.getClass();
                    C653560PdX.LJIIJJI(context, "是否要重唱当前歌曲", "取消", "确定", "again", aLambdaS540S0200000_15, aLambdaS846S0100000_15);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.sol.con2.RepeatActionHandler$initFuntionView$1", "com_bytedance_android_live_soloktv_controller_RepeatActionHandler$initFuntionView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RepeatActionHandler(LifecycleOwner owner, ViewGroup container, PracticeSongViewModel viewModel) {
        super(owner, container);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
    }
}
