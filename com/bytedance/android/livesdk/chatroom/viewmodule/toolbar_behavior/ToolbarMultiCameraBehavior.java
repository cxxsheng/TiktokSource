package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import X.AbstractC1128204Mr;
import X.C04YG;
import X.C059N;
import X.C078W;
import X.C078Z;
import X.C07NN;
import X.C0XNL;
import X.C1674706aM;
import X.C1808706vy;
import X.C1811506wQ;
import X.C1888507Lc;
import X.InterfaceC1162704Zy;
import X.InterfaceC1473450oKy;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1702406ep;
import X.InterfaceC1940407c7;
import Y.AConsumerS91S0100000_3;
import Y.AObserverS237S0100000_3;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.View;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.multicamera.CameraInfo;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubble;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarMultiCameraBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.interfaces.DraweeController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ToolbarMultiCameraBehavior implements C078W {
    public final DataCenter a;
    public final String b;
    public RoomContext c;
    public HSImageView d;
    public HSImageView e;
    public DraweeController f;
    public Disposable g;
    public final C1811506wQ h;
    public boolean i;
    public boolean j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f6389m;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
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

    public final boolean LIZJ() {
        Integer num = (Integer) this.a.get("cmd_multicamera_biz_type", (String) (-1));
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final void LIZIZ() {
        if (this.l > 0) {
            this.f6389m += System.currentTimeMillis() - this.l;
        }
        this.a.lambda$put$1("cmd_sub_camera_total_duration", Long.valueOf(this.f6389m));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.06wQ] */
    public ToolbarMultiCameraBehavior(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
        this.b = "ToolbarMultiCameraBehavior";
        this.h = new InterfaceC1940407c7() { // from class: X.06wQ
            @Override // X.InterfaceC1940407c7
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC1940407c7
            public final ToolbarButton LIZIZ() {
                return ToolbarButton.MULTI_CAMERA;
            }

            @Override // X.InterfaceC1940407c7
            public final AbstractC1938307bm getInfo() {
                return C1813606wl.LIZIZ;
            }

            @Override // X.InterfaceC1940407c7
            public final boolean LIZ(long j) {
                HSImageView hSImageView;
                Animatable animatable;
                this.LIZ.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                int iLIZ = C1813406wj.LIZ.getValue().LIZ();
                ToolbarMultiCameraBehavior toolbarMultiCameraBehavior = this.LIZ;
                if (jCurrentTimeMillis - toolbarMultiCameraBehavior.k < iLIZ - 100) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("return time=");
                    sb.append(jCurrentTimeMillis - this.LIZ.k);
                    sb.append(",interval=");
                    sb.append(iLIZ);
                    StringBuilderCache.release(sb);
                    toolbarMultiCameraBehavior.getClass();
                    return false;
                }
                toolbarMultiCameraBehavior.k = jCurrentTimeMillis;
                HSImageView hSImageView2 = toolbarMultiCameraBehavior.e;
                if (hSImageView2 == null) {
                    return true;
                }
                hSImageView2.setVisibility(0);
                DraweeController draweeController = this.LIZ.f;
                if (draweeController != null && (animatable = draweeController.getAnimatable()) != null) {
                    animatable.start();
                }
                ToolbarMultiCameraBehavior toolbarMultiCameraBehavior2 = this.LIZ;
                if (toolbarMultiCameraBehavior2.i && (hSImageView = toolbarMultiCameraBehavior2.d) != null) {
                    hSImageView.setVisibility(8);
                }
                this.LIZ.j = true;
                return true;
            }
        };
        this.l = -1L;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarMultiCameraBehavior.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void qd(AbstractC1128204Mr command) {
        Context context;
        InterfaceC1702406ep<InterfaceC1473450oKy<IconBubbleCommand>> interfaceC1702406epBn1;
        Intrinsics.checkNotNullParameter(command, "command");
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, command);
        if (command instanceof C078Z) {
            return;
        }
        if (!(command instanceof IconBubbleCommand)) {
            return;
        }
        RoomContext roomContext = this.c;
        InterfaceC1473450oKy<IconBubbleCommand> value = null;
        if (roomContext != null && (interfaceC1702406epBn1 = roomContext.bn1()) != null) {
            value = interfaceC1702406epBn1.getValue();
        }
        HSImageView hSImageView = this.d;
        if (hSImageView == null || (context = hSImageView.getContext()) == null) {
            return;
        }
        HSImageView hSImageView2 = this.d;
        if (value == null || hSImageView2 == null) {
            return;
        }
        value.cf0(command, ((IconBubbleCommand) command).LJIIIZ, new ToolbarBubble(context, hSImageView2), new ALambdaS834S0100000_3(this, 293));
        System.currentTimeMillis();
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        Disposable disposable = this.g;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.g;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.g = null;
        }
    }

    public static void LIZ(ToolbarMultiCameraBehavior toolbarMultiCameraBehavior, View view) {
        String simpleName;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ;
        InterfaceC1162704Zy<C059N> interfaceC1162704ZyG5;
        C059N value;
        if (C07NN.LIZLLL(toolbarMultiCameraBehavior.a).hg(PaidInteractEntry.CONTROL_ENTRY_COMMUNITY_MULTI_CAMERA) && (interfaceC1583400rCJLIZ = C1674706aM.LIZ(toolbarMultiCameraBehavior.a, null)) != null && (interfaceC1162704ZyG5 = interfaceC1583400rCJLIZ.g5()) != null && (value = interfaceC1162704ZyG5.getValue()) != null) {
            value.h6();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(toolbarMultiCameraBehavior.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.too48", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarMultiCameraBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, final DataCenter dataCenter) {
        IToolbarComponentData iToolbarComponentData;
        IImageModel icon;
        List<IToolbarComponentData> toolbarDataList;
        Object next;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.c = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        this.d = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yz7);
        LiveToolbarData liveToolbarData = DataCenterExtensionsKt.room(dataCenter).toolbarData;
        if (liveToolbarData != null && (toolbarDataList = liveToolbarData.getToolbarDataList()) != null) {
            Iterator<T> it = toolbarDataList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((IToolbarComponentData) next).getId() == 42) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            iToolbarComponentData = (IToolbarComponentData) next;
        } else {
            iToolbarComponentData = null;
        }
        if (C1808706vy.LIZIZ(Boolean.valueOf(DataCenterExtensionsKt.isAnchor(dataCenter, false)))) {
            C1808706vy.LIZ(this.d);
            C1808706vy.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rno));
            if (iToolbarComponentData != null && (icon = iToolbarComponentData.getIcon()) != null) {
                ImageUtil.LJ(this.d, icon, 0);
            } else {
                HSImageView hSImageView = this.d;
                if (hSImageView != null) {
                    hSImageView.setActualImageResource(R.drawable.__res_0x7f086c9b);
                }
            }
        }
        this.e = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aw3);
        dataCenter.observe("cmd_current_sub_camera_state", new AObserverS237S0100000_3(this, 13));
        dataCenter.observe("cmd_is_current_in_background", new Observer() { // from class: X.06wN
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                boolean zBooleanValue;
                Boolean bool = (Boolean) ((KVData) obj).getData();
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                CameraInfo cameraInfo = null;
                Object obj2 = dataCenter.get("cmd_current_camera_info", (String) null);
                if (obj2 instanceof CameraInfo) {
                    cameraInfo = (CameraInfo) obj2;
                }
                if (zBooleanValue) {
                    if (cameraInfo != null && cameraInfo.getCameraType() == 0) {
                        this.LIZIZ();
                        this.l = -1L;
                        return;
                    }
                    return;
                }
                if (cameraInfo == null || cameraInfo.getCameraType() != 0) {
                    return;
                }
                this.l = System.currentTimeMillis();
            }
        });
        this.g = Observable.timer(10L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS886S0100000_2(dataCenter, 102), 402));
    }
}
