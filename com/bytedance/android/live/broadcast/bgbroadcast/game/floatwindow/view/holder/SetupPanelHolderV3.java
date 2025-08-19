package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.holder;

import X.C0XNL;
import X.C1366605Gj;
import X.C1457080nuZ;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C183P;
import X.C270180Abd;
import X.InterfaceC1458260nwT;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.MenuType;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.SmoothLinearLayoutManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes25.dex */
public final class SetupPanelHolderV3 extends ConstraintLayout implements InterfaceC1458260nwT {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final C1457080nuZ h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    @Override // android.view.View, X.InterfaceC1458260nwT
    public View getRootView() {
        return this;
    }

    @Override // X.InterfaceC1458260nwT
    public RecyclerView.ViewHolder getViewHolder() {
        return null;
    }

    @Override // X.InterfaceC1458260nwT
    public MenuType getType() {
        return MenuType.SETUP;
    }

    @Override // X.InterfaceC1458260nwT
    public final RecyclerView LLLLII() {
        return getRecyclerView();
    }

    @Override // X.InterfaceC1458260nwT
    public final void onHide() {
        FloatWindowDebugLog.LIZIZ("FunctionPanelHolder", "onHide");
    }

    private final TextView getCancelFinishBtn() {
        return (TextView) this.f.getValue();
    }

    private final TextView getConfirmFinishBtn() {
        return (TextView) this.g.getValue();
    }

    private final int getDefaultOpacity() {
        return ((Number) this.l.getValue()).intValue();
    }

    private final TextView getFinishContent() {
        return (TextView) this.e.getValue();
    }

    private final View getFinishView() {
        return (View) this.d.getValue();
    }

    private final List<C1366605Gj> getFunctionList() {
        return (List) this.i.getValue();
    }

    private final RecyclerView getRecyclerView() {
        return (RecyclerView) this.a.getValue();
    }

    private final View getTransparencyView() {
        return (View) this.c.getValue();
    }

    @Override // X.InterfaceC1458260nwT
    public final List<View> e1() {
        return CollectionsKt__CollectionsKt.mutableListOf(getTransparencyView());
    }

    public final int getMaxOpacity() {
        return ((Number) this.j.getValue()).intValue();
    }

    public final int getMinOpacity() {
        return ((Number) this.k.getValue()).intValue();
    }

    public final SeekBar getSeekbar() {
        return (SeekBar) this.b.getValue();
    }

    public final void D1() {
        getFinishView().setVisibility(8);
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        getTransparencyView().setVisibility(0);
    }

    @Override // X.InterfaceC1458260nwT
    public final void bind() {
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new SmoothLinearLayoutManager(getContext(), 0));
        }
        RecyclerView recyclerView2 = getRecyclerView();
        if (recyclerView2 != null) {
            recyclerView2.setItemAnimator(null);
        }
        RecyclerView recyclerView3 = getRecyclerView();
        if (recyclerView3 != null) {
            final Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final List<C1366605Gj> functionList = getFunctionList();
            recyclerView3.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>(context, functionList) { // from class: X.05Gh
                public final List<C1366605Gj> a;
                public final LayoutInflater b;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.a.size();
                }

                {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(functionList, "functionList");
                    this.a = functionList;
                    LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
                    Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
                    this.b = layoutInflaterFrom;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.b, R.layout.__res_0x7f0d3c02, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new C1366505Gi(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                    C1366505Gi c1366505Gi;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    C1366605Gj c1366605Gj = this.a.get(i);
                    if ((holder instanceof C1366505Gi) && (c1366505Gi = (C1366505Gi) holder) != null) {
                        c1366505Gi.a.setText(c1366605Gj.LIZ);
                        c1366505Gi.b.setImageResource(c1366605Gj.LIZIZ);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1366505Gi.itemView, new ACListenerS40S0100000_2(c1366605Gj, 156));
                    }
                }
            });
        }
        setVisibility(8);
    }

    @Override // X.InterfaceC1458260nwT
    public final void onShow() {
        int defaultOpacity;
        FloatWindowDebugLog.LIZIZ("FunctionPanelHolder", "onShow");
        Integer value = this.h.cl1().getValue();
        if (value != null) {
            defaultOpacity = value.intValue();
        } else {
            defaultOpacity = getDefaultOpacity();
        }
        getSeekbar().setProgress(((defaultOpacity - getMinOpacity()) * 100) / (getMaxOpacity() - getMinOpacity()));
        getSeekbar().setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0nuW
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                String size = String.valueOf(((this.a.getSeekbar().getProgress() * (this.a.getMaxOpacity() - this.a.getMinOpacity())) / 100) + this.a.getMinOpacity());
                Intrinsics.checkNotNullParameter(size, "size");
                Map<String, String> mapLJ = C1456350ntO.LJ();
                mapLJ.put("btn_type", "transparency_button");
                mapLJ.put("proportion_size", size);
                C2359291HGy.LIZLLL().sendLog("livesdk_transparency_btn_click", mapLJ, new Object[0]);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clickSetupWindowBtn:");
                sb.append(mapLJ);
                FloatWindowDebugLog.LIZIZ("FloatWindowTeaLog", StringBuilderCache.release(sb));
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                this.a.h.cl1().setValue(Integer.valueOf(((i * (this.a.getMaxOpacity() - this.a.getMinOpacity())) / 100) + this.a.getMinOpacity()));
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v33, types: [T, kotlin.jvm.internal.AFLambdaS328S0000000_30] */
    /* JADX WARN: Type inference failed for: r0v36, types: [T, kotlin.jvm.internal.AFLambdaS302S0000000_6] */
    public final void E1() {
        String strRelease;
        int iIntValue;
        int iIntValue2;
        IRoomService iRoomService = (IRoomService) ServiceManager.getService(IRoomService.class);
        if (iRoomService != null && iRoomService.isRecording()) {
            ToastUtil.centerToast(R.string.__res_0x7f11ad1f);
            return;
        }
        String value = this.h.al1().getValue();
        if (Intrinsics.areEqual(value, "0")) {
            strRelease = C1621630sBy.LJJIII(R.string.__res_0x7f11a050);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 26377);
            sb.append(value);
            sb.append("人正在观看你的直播,确认结束直播?");
            strRelease = StringBuilderCache.release(sb);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Integer value2 = this.h.fl1().getValue();
        if (value2 != null) {
            iIntValue = value2.intValue();
        } else {
            iIntValue = 0;
        }
        if (C270180Abd.LIZ(iIntValue, 64)) {
            objectRef.element = AFLambdaS302S0000000_6.get$arr$(3);
            strRelease = C1621630sBy.LJJIII(R.string.__res_0x7f11a04e);
        }
        Integer value3 = this.h.fl1().getValue();
        if (value3 != null) {
            iIntValue2 = value3.intValue();
        } else {
            iIntValue2 = 0;
        }
        if (C270180Abd.LIZ(iIntValue2, 128)) {
            objectRef.element = AFLambdaS328S0000000_30.get$arr$(108);
            strRelease = C1621630sBy.LJJIII(R.string.__res_0x7f11a04e);
        }
        getFinishContent().setText(strRelease);
        getCancelFinishBtn().setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a04a));
        getConfirmFinishBtn().setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a04b));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getCancelFinishBtn(), new ACListenerS40S0100000_2(this, 154));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getConfirmFinishBtn(), new ACListenerS40S0100000_2(objectRef, 155));
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        getTransparencyView().setVisibility(8);
        getFinishView().setVisibility(0);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.fl.v.hol.set42", "com_bytedance_android_live_broadcast_bgbroadcast_game_floatwindow_view_holder_SetupPanelHolderV3_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetupPanelHolderV3(FragmentActivity context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3c01, this, true);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 30));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 31));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 32));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 25));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 24));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 22));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 23));
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C1457080nuZ.class);
        Intrinsics.checkNotNull(c1627510sLSLJFF, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.FloatWindowDataContext");
        this.h = (C1457080nuZ) c1627510sLSLJFF;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 29));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(106));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(107));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(105));
    }
}
