package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import X.AbstractC1128204Mr;
import X.C059H;
import X.C06VI;
import X.C078Z;
import X.C07NY;
import X.C0XNL;
import X.C1560805x5;
import X.C1808706vy;
import X.C1811406wP;
import X.C1812906we;
import X.C1813006wf;
import X.C1813306wi;
import X.C1888507Lc;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1162204Zt;
import X.InterfaceC1473450oKy;
import X.InterfaceC1702406ep;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.tetris.vr.viewmodel.LiveVrContext;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.viewmodel.IAnimationScheduler;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubble;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS416S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class ToolbarVrModeBehavior extends C1811406wP {
    public long j;
    public final long k;

    @Override // X.C1811406wP, X.C078W
    public final void Fq(C1888507Lc c1888507Lc) {
        super.Fq(c1888507Lc);
    }

    public ToolbarVrModeBehavior(DataCenter dataCenter) {
        super(dataCenter);
        this.k = 15000L;
    }

    @Override // X.C1811406wP, android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarVrModeBehavior.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C1811406wP, X.C078W
    public final void qd(AbstractC1128204Mr command) throws JSONException {
        Context context;
        InterfaceC1702406ep<InterfaceC1473450oKy<IconBubbleCommand>> interfaceC1702406epBn1;
        String idString;
        Room room;
        Room room2;
        User owner;
        Integer num;
        Intrinsics.checkNotNullParameter(command, "command");
        super.qd(command);
        InterfaceC1473450oKy<IconBubbleCommand> value = null;
        idStr = null;
        String idStr = null;
        value = null;
        if (command instanceof C078Z) {
            if (((C078Z) command).LIZ == 0) {
                int iLJIIIZ = VrUtils.LJIIIZ(this.a);
                DataCenter dataCenter = this.a;
                if (dataCenter == null || (num = (Integer) dataCenter.get("cmd_last_vr_toolbar_orientation", (String) null)) == null || iLJIIIZ != num.intValue()) {
                    DataCenter dataCenter2 = this.a;
                    if (dataCenter2 != null) {
                        dataCenter2.lambda$put$1("cmd_last_vr_toolbar_orientation", Integer.valueOf(iLJIIIZ));
                    }
                    String strValueOf = String.valueOf(VrUtils.LJIIIZ(this.a));
                    ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                    Pair[] pairArr = new Pair[6];
                    DataCenter dataCenter3 = this.a;
                    if (dataCenter3 != null && (room2 = DataCenterExtensionsKt.room(dataCenter3)) != null && (owner = room2.getOwner()) != null) {
                        idString = owner.getIdString();
                    } else {
                        idString = null;
                    }
                    pairArr[0] = TuplesKt.to("anchor_id", idString);
                    DataCenter dataCenter4 = this.a;
                    if (dataCenter4 != null && (room = DataCenterExtensionsKt.room(dataCenter4)) != null) {
                        idStr = room.getIdStr();
                    }
                    pairArr[1] = TuplesKt.to("room_id", idStr);
                    pairArr[2] = TuplesKt.to("vr_type", VrUtils.LJIIJ());
                    pairArr[3] = TuplesKt.to("is_vr_machine", ProfileManager.VERSION);
                    pairArr[4] = TuplesKt.to("is_original_vr", ProfileManager.VERSION);
                    pairArr[5] = TuplesKt.to("screen_direction", strValueOf);
                    iLiveLoggerLIZLLL.sendLog("livesdk_live_vr_label_show", MapsKt__MapsKt.mapOf(pairArr), C274780Aj3.class);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("vr_icon_show", true);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.too54", "rsalo", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    LiveTraceLogger.inst().LJIIL("LiveVRMonitor_live_play", jSONObject);
                    return;
                }
                return;
            }
            return;
        }
        if (command instanceof IconBubbleCommand) {
            RoomContext roomContext = this.b;
            if (roomContext != null && (interfaceC1702406epBn1 = roomContext.bn1()) != null) {
                value = interfaceC1702406epBn1.getValue();
            }
            View view = this.c;
            if (view != null && (context = view.getContext()) != null) {
                View view2 = this.c;
                if (value != null && view2 != null) {
                    value.cf0(command, ((IconBubbleCommand) command).LJIIIZ, new ToolbarBubble(context, view2), new ALambdaS834S0100000_3(this, 298));
                    this.j = System.currentTimeMillis();
                }
            }
        }
    }

    @Override // X.C1811406wP, X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        IAnimationScheduler iAnimationSchedulerLIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        super.j0(view, dataCenter);
        IAnimationScheduler.LLJILJIL.getClass();
        if (IAnimationScheduler.Companion.LIZIZ() && (iAnimationSchedulerLIZ = IAnimationScheduler.Companion.LIZ(this.a)) != null) {
            iAnimationSchedulerLIZ.F11(this.i);
        }
    }

    @Override // X.C1811406wP, X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Object objValueOf;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        super.LLLLLLIL(view, dataCenter);
        IAnimationScheduler.LLJILJIL.getClass();
        if (IAnimationScheduler.Companion.LIZIZ()) {
            try {
                if (!C1813306wi.LIZ.getValue().booleanValue()) {
                    ALogger.i("ToolbarVrModeBehavior", "register group purchase by no delay");
                    IAnimationScheduler iAnimationSchedulerLIZ = IAnimationScheduler.Companion.LIZ(this.a);
                    if (iAnimationSchedulerLIZ != null) {
                        iAnimationSchedulerLIZ.Yj(this.i);
                        objValueOf = Unit.INSTANCE;
                    } else {
                        objValueOf = null;
                    }
                } else {
                    ALogger.i("ToolbarVrModeBehavior", "register group purchase by delay");
                    Handler handlerLIZIZ = GlobalHandler.LIZIZ();
                    Runnable runnable = new Runnable() { // from class: X.06wS
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IAnimationScheduler.Companion companion = IAnimationScheduler.LLJILJIL;
                            DataCenter dataCenter2 = this.a;
                            companion.getClass();
                            IAnimationScheduler iAnimationSchedulerLIZ2 = IAnimationScheduler.Companion.LIZ(dataCenter2);
                            if (iAnimationSchedulerLIZ2 != null) {
                                iAnimationSchedulerLIZ2.Yj(this.i);
                            }
                        }
                    };
                    Long value = C1813006wf.LIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    objValueOf = Boolean.valueOf(handlerLIZIZ.postDelayed(runnable, value.longValue()));
                }
                Result.m1866constructorimpl(objValueOf);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vie2.too.too44", "regani", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        HSImageView hSImageView = this.d;
        if (hSImageView == null) {
            return;
        }
        Intrinsics.checkNotNull(hSImageView);
        TimonTransmit.android_view_View_post(hSImageView, new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarVrModeBehavior$onLoad$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLIZ;
                final ToolbarVrModeBehavior toolbarVrModeBehavior = this.a;
                AbstractDraweeController abstractDraweeControllerBuild = null;
                if (!DataCenterExtensionsKt.isAnchor(toolbarVrModeBehavior.a, false) && C07NY.LIZ.getValue().booleanValue()) {
                    strLIZ = "https://p3-webcast.douyinpic.com/obj/webcast/live_toolbar_ic_v2_vr_effect_guide_3.webp";
                } else if (C1808706vy.LIZIZ(Boolean.valueOf(DataCenterExtensionsKt.isAnchor(toolbarVrModeBehavior.a, false)))) {
                    strLIZ = C1812906we.LIZ("obj/live-android/vr38.webp");
                } else {
                    strLIZ = "https://p6-webcast.douyinpic.com/img/webcast/ttlive_vr_audience_entrance_anim.webp~tplv-obj.image";
                }
                ToolbarVrModeBehavior toolbarVrModeBehavior2 = this.a;
                HSImageView hSImageView2 = toolbarVrModeBehavior2.d;
                final ALambdaS834S0100000_3 aLambdaS834S0100000_3 = new ALambdaS834S0100000_3(toolbarVrModeBehavior2, 299);
                final ALambdaS834S0100000_3 aLambdaS834S0100000_32 = new ALambdaS834S0100000_3(this.a, 300);
                AFLambdaS416S0000000_3 onProgressChange = AFLambdaS416S0000000_3.get$arr$(15);
                Intrinsics.checkNotNullParameter(onProgressChange, "onProgressChange");
                if (hSImageView2 != null && !TextUtils.isEmpty(strLIZ)) {
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(strLIZ);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<Object>() { // from class: X.06wX
                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                            View view2;
                            C1811406wP c1811406wP = toolbarVrModeBehavior;
                            c1811406wP.f = true;
                            if (c1811406wP.g && (view2 = c1811406wP.c) != null) {
                                view2.setVisibility(8);
                            }
                            if (animatable instanceof AnimatedDrawable2) {
                                final Function0<Unit> function0 = aLambdaS834S0100000_3;
                                final Function0<Unit> function02 = aLambdaS834S0100000_32;
                                ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.06wg
                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable2, int i) {
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationStart(AnimatedDrawable2 animatedDrawable2) {
                                        function0.invoke();
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
                                        function02.invoke();
                                    }
                                });
                            }
                        }
                    });
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                    abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                    hSImageView2.setController(abstractDraweeControllerBuild);
                }
                toolbarVrModeBehavior.e = abstractDraweeControllerBuild;
            }
        });
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(IRoom.class);
        if (filter != null && (filter instanceof IMiddlewareRoomFilter)) {
            ((IMiddlewareRoomFilter) filter).setCurrentVrType(VrUtils.LJIIJJI(dataCenter));
        }
    }

    public static void LIZ(ToolbarVrModeBehavior toolbarVrModeBehavior, View view) {
        Context context;
        boolean z;
        String idString;
        String idStr;
        Room room;
        Room room2;
        User owner;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIP0;
        boolean z2;
        toolbarVrModeBehavior.getClass();
        String simpleName = null;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        LiveVrContext.z.getClass();
        C06VI c06viLIZ = C1560805x5.LIZ();
        if (c06viLIZ != null && (interfaceC1162204ZtIP0 = c06viLIZ.IP0()) != null) {
            if (System.currentTimeMillis() - toolbarVrModeBehavior.j <= toolbarVrModeBehavior.k) {
                z2 = true;
            } else {
                z2 = false;
            }
            interfaceC1162204ZtIP0.setValue(Boolean.valueOf(z2));
        }
        C06VI c06viLIZ2 = C1560805x5.LIZ();
        if (c06viLIZ2 != null) {
            c06viLIZ2.Na1(context);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strValueOf = String.valueOf(VrUtils.LJIIIZ(toolbarVrModeBehavior.a));
        long j = C059H.LIZ;
        if (jCurrentTimeMillis > j - 20000 && jCurrentTimeMillis < j) {
            z = true;
        } else {
            z = false;
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[8];
        DataCenter dataCenter = toolbarVrModeBehavior.a;
        if (dataCenter != null && (room2 = DataCenterExtensionsKt.room(dataCenter)) != null && (owner = room2.getOwner()) != null) {
            idString = owner.getIdString();
        } else {
            idString = null;
        }
        pairArr[0] = TuplesKt.to("anchor_id", idString);
        DataCenter dataCenter2 = toolbarVrModeBehavior.a;
        if (dataCenter2 != null && (room = DataCenterExtensionsKt.room(dataCenter2)) != null) {
            idStr = room.getIdStr();
        } else {
            idStr = null;
        }
        pairArr[1] = TuplesKt.to("room_id", idStr);
        pairArr[2] = TuplesKt.to("vr_type", VrUtils.LJIIJ());
        pairArr[3] = TuplesKt.to("is_vr_machine", ProfileManager.VERSION);
        String str = "0";
        pairArr[4] = TuplesKt.to("is_switch_model", "0");
        pairArr[5] = TuplesKt.to("is_original_vr", ProfileManager.VERSION);
        if (z) {
            str = ProfileManager.VERSION;
        }
        pairArr[6] = TuplesKt.to("bubble_show", str);
        pairArr[7] = TuplesKt.to("screen_direction", strValueOf);
        iLiveLoggerLIZLLL.sendLog("livesdk_live_vr_label_click", MapsKt__MapsKt.mapOf(pairArr), C274780Aj3.class);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(toolbarVrModeBehavior.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.too54", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarVrModeBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
