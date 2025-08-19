package com.bytedance.android.livesdk.chatroom.widget.landscape;

import X.C06FF;
import X.C06VK;
import X.C0XNL;
import X.C1567205y7;
import X.C1618306Fe;
import X.C1699506eM;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1162204Zt;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LandscapeLockTetris extends LiveTetris implements View.OnClickListener {
    public AppCompatImageView o;
    public RoomContext p;
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 319));
    public final List<C06VK> r = new ArrayList();
    public final CompositeDisposable s = new CompositeDisposable();

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final AppCompatImageView LJJJJ() {
        AppCompatImageView appCompatImageView = this.o;
        if (appCompatImageView != null) {
            return appCompatImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lockView");
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEn1;
        super.onDestroy();
        RoomContext roomContext = this.p;
        if (roomContext != null && (interfaceC1162204ZtEn1 = roomContext.En1()) != null) {
            interfaceC1162204ZtEn1.setValue(Boolean.FALSE);
        }
        if (VrUtils.LJIILLIIL(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter(), false)) {
            VrUtils.LIZIZ(false, this.r, ((C1567205y7) LJJIJIIJI()).LIZIZ());
            ((ArrayList) this.r).clear();
        }
        this.s.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEn1;
        int i;
        RoomContext roomContextLIZIZ = ((C1567205y7) LJJIJIIJI()).LIZIZ();
        this.p = roomContextLIZIZ;
        if (roomContextLIZIZ != null && roomContextLIZIZ.LLFZ()) {
            AppCompatImageView appCompatImageViewLJJJJ = LJJJJ();
            if (LJJJJ().isSelected()) {
                i = R.drawable.__res_0x7f087012;
            } else {
                i = R.drawable.__res_0x7f087011;
            }
            appCompatImageViewLJJJJ.setImageResource(i);
        } else {
            LJJJJ().setImageResource(R.drawable.__res_0x7f087193);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJJJ(), this);
        RoomContext roomContext = this.p;
        if (roomContext != null && (interfaceC1162204ZtEn1 = roomContext.En1()) != null) {
            interfaceC1162204ZtEn1.setValue(Boolean.FALSE);
        }
        if (VrUtils.LJIILLIIL(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter(), false)) {
            ((ArrayList) this.r).add(new C06VK(new WeakReference(LJJJJ()), false));
            VrUtils.LIZ(this.r, this.s, ((C1567205y7) LJJIJIIJI()).LIZIZ());
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        AppCompatImageView appCompatImageView = (AppCompatImageView) inflater.LIZ(AppCompatImageView.class);
        Intrinsics.checkNotNullParameter(appCompatImageView, "<set-?>");
        this.o = appCompatImageView;
        return LJJJJ();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJJIL(this, view);
        } else {
            OperateMonitor.onClick(view, LandscapeLockTetris.class.getName());
            LJJJIL(this, view);
        }
    }

    public static void LJJJIL(LandscapeLockTetris landscapeLockTetris, View view) {
        String str;
        String str2;
        String simpleName;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEn1;
        int i;
        landscapeLockTetris.LJJJJ().setSelected(!landscapeLockTetris.LJJJJ().isSelected());
        RoomContext roomContext = landscapeLockTetris.p;
        if (roomContext != null && roomContext.LLFZ()) {
            AppCompatImageView appCompatImageViewLJJJJ = landscapeLockTetris.LJJJJ();
            if (landscapeLockTetris.LJJJJ().isSelected()) {
                i = R.drawable.__res_0x7f087012;
            } else {
                i = R.drawable.__res_0x7f087011;
            }
            appCompatImageViewLJJJJ.setImageResource(i);
        }
        ((C06FF) landscapeLockTetris.q.getValue()).c.setValue(Boolean.valueOf(landscapeLockTetris.LJJJJ().isSelected()));
        RoomContext roomContext2 = landscapeLockTetris.p;
        if (roomContext2 != null && (interfaceC1162204ZtEn1 = roomContext2.En1()) != null) {
            interfaceC1162204ZtEn1.setValue(Boolean.valueOf(landscapeLockTetris.LJJJJ().isSelected()));
        }
        boolean zIsSelected = landscapeLockTetris.LJJJJ().isSelected();
        HashMap map = new HashMap();
        if (zIsSelected) {
            str = "lock";
        } else {
            str = "unlock";
        }
        map.put("lock_type", str);
        if (C1618306Fe.LJIIJ((C1567205y7) landscapeLockTetris.LJJIJIIJI())) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        map.put("room_orientation", str2);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "other";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLog("landscape_screen_lock_click", map, c274780Aj3, Room.class);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(landscapeLockTetris.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.lan.LandscapeLockTetris", "com_bytedance_android_livesdk_chatroom_widget_landscape_LandscapeLockTetris_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
