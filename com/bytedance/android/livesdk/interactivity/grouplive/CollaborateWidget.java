package com.bytedance.android.livesdk.interactivity.grouplive;

import X.C04YG;
import X.C1486130ofQ;
import X.C1503405np;
import X.C1606010rmm;
import X.C1621630sBy;
import X.C1633706Lc;
import X.C1689206ch;
import X.C1777606qx;
import X.C2359291HGy;
import X.C2530509p6;
import X.C274780Aj3;
import X.C285720B1r;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.config.LIVE_PLAYER_LAYOUT_OPT_V1;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.api.IGroupLiveService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomOthersData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS100S0400000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class CollaborateWidget extends RoomRecyclableWidget implements OnMessageListener {
    public TextView a;
    public TextView b;
    public Disposable c;
    public Disposable d;
    public boolean e;
    public boolean f;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d38e3;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Disposable disposable;
        Disposable disposable2;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        C1633706Lc.LIZLLL(this);
        InterfaceC1591810rPs interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, this.dataCenter);
        if (interfaceC1591810rPsLJFF != null && (interfaceC1702406epLJIIL = interfaceC1591810rPsLJFF.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.removeMessageListener(this);
        }
        Disposable disposable3 = this.c;
        if (disposable3 != null && !disposable3.isDisposed() && (disposable2 = this.c) != null) {
            disposable2.dispose();
        }
        this.c = null;
        Disposable disposable4 = this.d;
        if (disposable4 != null && !disposable4.isDisposed() && (disposable = this.d) != null) {
            disposable.dispose();
        }
        this.d = null;
        if (!this.e) {
            IGroupLiveService iGroupLiveService = (IGroupLiveService) ServiceManager.getService(IGroupLiveService.class);
            if (iGroupLiveService != null) {
                iGroupLiveService.setAnchorIdBeforeJump("");
            }
            IGroupLiveService iGroupLiveService2 = (IGroupLiveService) ServiceManager.getService(IGroupLiveService.class);
            if (iGroupLiveService2 != null) {
                iGroupLiveService2.setRoomIdBeforeJump(0L);
            }
        } else {
            this.e = false;
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(viewGroup, false);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ;
        TextView textView;
        this.a = (TextView) findViewById(R.id.nvx);
        this.b = (TextView) findViewById(R.id.nvy);
        C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
        if (c1486130ofQ != null && (iHostLiveOpenPlatformLJIJJ = c1486130ofQ.LJIJJ()) != null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            Typeface duxFontSync = iHostLiveOpenPlatformLJIJJ.getDuxFontSync(context);
            if (duxFontSync != null && (textView = this.a) != null) {
                textView.setTypeface(duxFontSync, 2);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        String anchorIdBeforeJump;
        C2530509p6 cloudCollaborateData;
        C2530509p6 cloudCollaborateData2;
        Long lValueOf = null;
        if (LIVE_PLAYER_LAYOUT_OPT_V1.INSTANCE.getValue().booleanValue() && !DataCenterExtensionsKt.isAnchor(this.dataCenter, false) && C1503405np.LIZIZ && C1503405np.LIZJ && C1503405np.LIZJ()) {
            ViewGroup containerView = this.containerView;
            Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
            LayoutParamExtensionsKt.LJIILJJIL(UtilityKotlinExtentionsKt.LJIIJ(UtilityKotlinExtentionsKt.LJIIL(C1503405np.LIZ(this.context)) + 138), containerView);
        }
        if (this.f) {
            this.f = false;
            IGroupLiveService iGroupLiveService = (IGroupLiveService) ServiceManager.getService(IGroupLiveService.class);
            if (iGroupLiveService != null) {
                iGroupLiveService.setAnchorIdBeforeJump("");
                iGroupLiveService.setRoomIdBeforeJump(0L);
            }
        }
        C1633706Lc.LIZJ(this);
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(viewGroup, false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoad anchorIdBeforeJump:");
        IGroupLiveService iGroupLiveService2 = (IGroupLiveService) ServiceManager.getService(IGroupLiveService.class);
        if (iGroupLiveService2 != null) {
            anchorIdBeforeJump = iGroupLiveService2.getAnchorIdBeforeJump();
        } else {
            anchorIdBeforeJump = null;
        }
        sb.append(anchorIdBeforeJump);
        ALogger.d("CollaborateWidget", StringBuilderCache.release(sb));
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null) {
            IMessageManager value = roomContextLIZLLL.LJIIL().getValue();
            if (value != null) {
                value.addMessageListener("WebcastCloudCollaborateMemberMessage", this);
            }
            Room value2 = roomContextLIZLLL.getRoom().getValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onLoad cloudCollaborateData:, ");
            RoomOthersData roomOthersData = value2.others;
            if (roomOthersData != null && (cloudCollaborateData2 = roomOthersData.getCloudCollaborateData()) != null) {
                lValueOf = Long.valueOf(cloudCollaborateData2.b);
            }
            sb2.append(lValueOf);
            ALogger.d("CollaborateWidget", StringBuilderCache.release(sb2));
            RoomOthersData roomOthersData2 = value2.others;
            if (roomOthersData2 != null && (cloudCollaborateData = roomOthersData2.getCloudCollaborateData()) != null) {
                long j = cloudCollaborateData.b;
                if (j != 0 && j != value2.getId()) {
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_grouped_lived", ProfileManager.VERSION));
                    TextView textView = this.b;
                    if (textView != null) {
                        textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119d5d));
                    }
                    this.c = Observable.interval(1L, TimeUnit.SECONDS).take(cloudCollaborateData.d).observeOn(AndroidSchedulers.mainThread()).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS100S0400000_22(this, (CollaborateWidget) cloudCollaborateData, (C2530509p6) mapMutableMapOf, (Map<String, String>) value2, (Room) 7), 105));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0094  */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r22) {
        /*
            Method dump skipped, instructions count: 844
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.grouplive.CollaborateWidget.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    public final void Ig(long j, Map<String, String> map, String str, Long l, boolean z) {
        String str2;
        String str3;
        long jLongValue = 0;
        if (j == 0) {
            return;
        }
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (!filter.getMap().containsKey("enter_from_merge")) {
            str2 = "";
        } else {
            str2 = filter.getMap().get("enter_from_merge");
        }
        if (!filter.getMap().containsKey("enter_method")) {
            str3 = "";
        } else {
            str3 = filter.getMap().get("enter_method");
        }
        Bundle bundle = new Bundle();
        bundle.putString("enter_from_merge", str2);
        bundle.putString("enter_method", str3);
        if (z && new SSettingKey<Boolean>() { // from class: X.0OnK
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            bundle.putBoolean("finish_current_activity", true);
        }
        C285720B1r c285720B1r = new C285720B1r(j, "live_detail", bundle);
        c285720B1r.LJIIIIZZ = "jump_source_cloud_collaborate";
        c285720B1r.LIZJ = "jump_source_cloud_collaborate";
        c285720B1r.LJ = false;
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_show", map, LiveShareLog.class, C1777606qx.class);
        IGroupLiveService iGroupLiveService = (IGroupLiveService) ServiceManager.getService(IGroupLiveService.class);
        if (iGroupLiveService != null) {
            if (str != null && str.length() != 0 && !Intrinsics.areEqual(str, "0")) {
                if (str == null) {
                    str = "";
                }
                iGroupLiveService.setAnchorIdBeforeJump(str);
                if (l != null) {
                    jLongValue = l.longValue();
                }
                iGroupLiveService.setRoomIdBeforeJump(jLongValue);
            } else {
                this.f = true;
            }
        }
        this.e = true;
        RxBus.LIZJ().LIZ(c285720B1r);
    }
}
