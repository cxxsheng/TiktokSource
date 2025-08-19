package com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter;

import X.AnonymousClass0701;
import X.C1673506aA;
import X.C1673606aB;
import X.C1673706aC;
import X.C1699606eN;
import X.C1700006eR;
import X.C1703806f3;
import X.C1704906fE;
import X.InterfaceC1669606Yx;
import X.InterfaceC1679906bC;
import X.InterfaceC18375071m;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSToolbarConfigData;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ReplayPortraitBottomToolbarPresenter extends ReplayABSToolBarPresenter implements Observer<KVData> {
    public final View i;
    public final FragmentActivity j;
    public final List<ToolbarButton> k;
    public final List<View> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6322m;
    public boolean n;
    public boolean o;
    public long p;
    public final C1699606eN q;

    @Override // com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayABSToolBarPresenter
    public final void LIZLLL(ToolbarButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayABSToolBarPresenter
    public final boolean LJFF() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayABSToolBarPresenter
    public final void LJI() {
        this.d.clear();
        C1673506aA.LJ();
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayABSToolBarPresenter
    public void LJIIIZ() {
        InterfaceC1679906bC interfaceC1679906bCLIZ;
        super.LJIIIZ();
        DataCenter dataCenter = this.b;
        if (dataCenter != null) {
            dataCenter.get("data_message_manager", (String) null);
        }
        this.d.clear();
        DataCenter dataCenter2 = this.b;
        if (dataCenter2 != null) {
            dataCenter2.removeObserver(this);
        }
        LJIILIIL();
        ((ArrayList) this.k).clear();
        C1673506aA.LIZIZ();
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null && (interfaceC1679906bCLIZ = interfaceC1669606YxLJ.LIZ(this.b)) != null) {
            interfaceC1679906bCLIZ.unregisterReplaySwitchListener(this.q);
        }
    }

    public void LJIILIIL() {
        Iterator it = ((ArrayList) this.k).iterator();
        while (it.hasNext()) {
            ToolbarButton toolbarButton = (ToolbarButton) it.next();
            ExtendedToolbarButton.g.getClass();
            C1673606aB c1673606aBLIZ = C1673706aC.LIZ(toolbarButton);
            View view = LIZJ().get(c1673606aBLIZ);
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) this.f6322m.getValue(), view);
                LIZIZ().LJJIFFI(view, c1673606aBLIZ);
            }
        }
    }

    public void LJIILJJIL() {
        ToolbarButton toolbarButton;
        if (this.b == null) {
            return;
        }
        if (((ArrayList) this.k).size() > 4) {
            if (AnonymousClass0701.LIZLLL().isSaas()) {
                toolbarButton = ToolbarButton.REPLAY_CAST_SCREEN;
            } else {
                toolbarButton = ToolbarButton.VS_CAST_SCREEN;
            }
            ((ArrayList) this.k).remove(toolbarButton);
            LIZIZ().LJ(toolbarButton.extended());
            this.b.lambda$put$1("data_replay_toolbar_cast_screen_folded", Boolean.TRUE);
            return;
        }
        this.b.lambda$put$1("data_replay_toolbar_cast_screen_folded", Boolean.FALSE);
    }

    public ViewGroup LJIIJ(ToolbarButton config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return (ViewGroup) this.f6322m.getValue();
    }

    public final void LJIIJJI(Episode episode) {
        IMainEpisode iMainEpisode;
        ReplayPaidInfo replayPaidInfo;
        if (episode != null && (iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && iMainEpisode.isPaidReplay() && (replayPaidInfo = iMainEpisode.getReplayPaidInfo()) != null && !replayPaidInfo.hasViewRight()) {
            LIZIZ().LIZ(ToolbarButton.REPLAY_TICKET_SALE.extended());
        } else {
            LIZIZ().LJ(ToolbarButton.REPLAY_TICKET_SALE.extended());
        }
    }

    public final void LJIIL(String enterSource) {
        Intrinsics.checkNotNullParameter(enterSource, "enterSource");
        if (!this.o) {
            this.o = true;
            DataCenter dataCenter = this.b;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_vs_video_portrait_toolbar_apply_count_zero", Boolean.TRUE);
            }
            View view = this.i;
            if (view != null) {
                TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZ;
                UtilityKotlinExtentionsKt.LJIIIZ(view);
                view.animate().alpha(1.0f).setDuration(200L).start();
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("do onApplyButtonCountForMetricsZero in [");
        sb.append(enterSource);
        sb.append("], cost:");
        sb.append(jCurrentTimeMillis - this.p);
        ALogger.i("ReplayToolbarWidget", StringBuilderCache.release(sb));
    }

    public final void LJIILL(Episode episode) {
        Object next;
        if (this.b == null || ((ArrayList) this.k).isEmpty()) {
            return;
        }
        boolean zContains = ((ArrayList) this.k).contains(ToolbarButton.VS_SHARE);
        List<VSToolbarConfigData> list = episode.toolbarList;
        boolean zLIZ = false;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((VSToolbarConfigData) next).getToolbarType() == 9) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            VSToolbarConfigData vSToolbarConfigData = (VSToolbarConfigData) next;
            if (vSToolbarConfigData != null) {
                zLIZ = C1703806f3.LIZ(vSToolbarConfigData.getDisplayType());
            }
        }
        if (zContains != zLIZ) {
            if (zLIZ) {
                List listLIZLLL = C1700006eR.LIZLLL(this.j, this.b);
                ((ArrayList) this.k).clear();
                ((ArrayList) this.k).addAll(listLIZLLL);
                LIZIZ().LIZ(ToolbarButton.VS_SHARE.extended());
            } else {
                List<ToolbarButton> list2 = this.k;
                ToolbarButton toolbarButton = ToolbarButton.VS_SHARE;
                ((ArrayList) list2).remove(toolbarButton);
                LIZIZ().LJ(toolbarButton.extended());
            }
        }
        LJIILJJIL();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Pair pair;
        Object first;
        Episode episode;
        KVData kVData = (KVData) obj;
        if (kVData != null && kVData.getKey() != null && kVData.getData() != null) {
            String key = kVData.getKey();
            int i = 4;
            switch (key.hashCode()) {
                case -2061887717:
                    if (key.equals("data_vs_episode_data") && (episode = (Episode) kVData.getData()) != null) {
                        LJIILL(episode);
                        break;
                    }
                    break;
                case -1755796428:
                    if (key.equals("cmd_hide_other_toolbar")) {
                        Object data = kVData.getData(Boolean.FALSE);
                        Intrinsics.checkNotNull(data);
                        boolean zBooleanValue = ((Boolean) data).booleanValue();
                        List<ToolbarButton> list = this.k;
                        if (zBooleanValue) {
                            if (!this.n) {
                                this.n = true;
                                ((ArrayList) this.l).clear();
                                Iterator it = ((ArrayList) list).iterator();
                                while (it.hasNext()) {
                                    ToolbarButton toolbarButton = (ToolbarButton) it.next();
                                    Map<ExtendedToolbarButton, View> mapLIZJ = LIZJ();
                                    ExtendedToolbarButton.g.getClass();
                                    View view = mapLIZJ.get(C1673706aC.LIZ(toolbarButton));
                                    if (view != null && toolbarButton != ToolbarButton.GAME_EXIT && toolbarButton != ToolbarButton.MORE && toolbarButton != ToolbarButton.GAME_GUESS && view.getVisibility() == 0) {
                                        view.setVisibility(8);
                                        ((ArrayList) this.l).add(view);
                                    }
                                }
                                break;
                            }
                        } else if (this.n) {
                            this.n = false;
                            Iterator it2 = ((ArrayList) this.l).iterator();
                            while (it2.hasNext()) {
                                ((View) it2.next()).setVisibility(0);
                            }
                            ((ArrayList) this.l).clear();
                            break;
                        }
                    }
                    break;
                case -968289056:
                    if (key.equals("cmd_toolbar_visibility_controller") && (pair = (Pair) kVData.getData()) != null && (first = pair.getFirst()) != ToolbarButton.GAME_GUESS.extended()) {
                        int iIntValue = ((Number) pair.getSecond()).intValue();
                        View view2 = LIZJ().get(first);
                        if (view2 != null) {
                            if (iIntValue == 0) {
                                UIUtils.setViewVisibility(view2, 8);
                                ((ArrayList) this.l).add(view2);
                                break;
                            } else {
                                ((ArrayList) this.l).remove(view2);
                                break;
                            }
                        }
                    }
                    break;
                case 1060055221:
                    if (key.equals("data_keyboard_status")) {
                        Object data2 = kVData.getData();
                        Intrinsics.checkNotNull(data2);
                        if (((Boolean) data2).booleanValue()) {
                            View view3 = this.i;
                            if (view3 != null) {
                                view3.setVisibility(4);
                                break;
                            }
                        } else {
                            View view4 = this.i;
                            if (view4 != null) {
                                view4.setVisibility(0);
                                break;
                            }
                        }
                    }
                    break;
                case 1939188655:
                    if (key.equals("data_screen_record_is_open")) {
                        Object data3 = kVData.getData();
                        Intrinsics.checkNotNull(data3);
                        if (!((Boolean) data3).booleanValue()) {
                            i = 0;
                        }
                        View view5 = this.i;
                        if (view5 != null) {
                            view5.setVisibility(i);
                            break;
                        }
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0174 A[PHI: r2
      0x0174: PHI (r2v11 android.view.View) = (r2v10 android.view.View), (r2v14 android.view.View) binds: [B:25:0x0117, B:32:0x013a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayABSToolBarPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJII(java.lang.Object[] r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 645
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayPortraitBottomToolbarPresenter.LJII(java.lang.Object[]):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.06eN] */
    public ReplayPortraitBottomToolbarPresenter(View view, FragmentActivity context, LifecycleOwner owner, DataCenter dataCenter) {
        super(dataCenter, owner);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.i = view;
        this.j = context;
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.f6322m = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 179));
        this.q = new InterfaceC18375071m() { // from class: X.06eN
            @Override // X.InterfaceC18375071m
            public final void Vy() {
            }

            @Override // X.InterfaceC18375071m
            public final void JO(C1706906fY c1706906fY) {
                this.a.LJIIJJI(c1706906fY.LIZ);
            }
        };
    }
}
