package com.bytedance.android.livesdk.chatroom.replay.toolbar.widget;

import X.AbstractC1699306eK;
import X.C06YM;
import X.C1669806Yz;
import X.C1673506aA;
import X.C1673606aB;
import X.C1673706aC;
import X.C1699106eI;
import X.C1700006eR;
import X.C1703806f3;
import X.InterfaceC1669606Yx;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayABSToolBarPresenter;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSToolbarConfigData;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayBottomRightToolbarWidget extends AbstractC1699306eK implements Observer<KVData> {
    public ViewGroup d;
    public boolean f;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(150));
    public final List<ToolbarButton> c = new ArrayList();
    public final List<View> e = new ArrayList();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d42d7;
    }

    @Override // X.AbstractC1699306eK, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1699306eK
    public final ReplayABSToolBarPresenter Ig() {
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        return new C1699106eI(dataCenter, this);
    }

    @Override // X.AbstractC1699306eK, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onClear() {
        super.onClear();
        Jg().d.clear();
        C1673506aA.LJ();
    }

    @Override // X.AbstractC1699306eK, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        super.onUnload();
        this.dataCenter.get("data_message_manager", (String) null);
        Jg().d.clear();
        this.dataCenter.removeObserver(this);
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            ToolbarButton toolbarButton = (ToolbarButton) it.next();
            ExtendedToolbarButton.g.getClass();
            C1673606aB c1673606aBLIZ = C1673706aC.LIZ(toolbarButton);
            View view = Jg().LIZJ().get(c1673606aBLIZ);
            if (view != null) {
                ViewGroup viewGroup = this.d;
                Intrinsics.checkNotNull(viewGroup);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                Jg().LIZIZ().LJJIFFI(view, c1673606aBLIZ);
            }
        }
        ((ArrayList) this.c).clear();
        C1673506aA.LIZIZ();
        C06YM c06ymProvideVSPlayerViewControlService = ((InterfaceC1669606Yx) this.b.getValue()).provideVSPlayerViewControlService(this.dataCenter);
        if (c06ymProvideVSPlayerViewControlService != null) {
            c06ymProvideVSPlayerViewControlService.LJ(PlayerViewControl.KEY.LandscapeBottomToolBar);
        }
    }

    @Override // X.AbstractC1699306eK, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ej);
        this.d = viewGroup;
        if (viewGroup != null) {
            C1669806Yz.LIZIZ(viewGroup, UtilityKotlinExtentionsKt.LIZJ(36));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    public static List Kg(List list) {
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next == ToolbarButton.VS_VIDEO_QUALITY) {
                if (next != null) {
                    list = new ArrayList();
                    list.add(next);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (obj != ToolbarButton.VS_VIDEO_QUALITY) {
                            arrayList.add(obj);
                        }
                    }
                    list.addAll(arrayList);
                }
            }
        }
        return list;
    }

    public final void Lg(Episode episode) {
        Object next;
        if (this.dataCenter == null || ((ArrayList) this.c).isEmpty()) {
            return;
        }
        boolean zContains = ((ArrayList) this.c).contains(ToolbarButton.VS_SHARE);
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
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                Context context = this.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                List listKg = Kg(C1700006eR.LIZLLL(context, dataCenter));
                ((ArrayList) this.c).clear();
                ((ArrayList) this.c).addAll(listKg);
                Jg().LIZIZ().LIZ(ToolbarButton.VS_SHARE.extended());
                return;
            }
            List<ToolbarButton> list2 = this.c;
            ToolbarButton toolbarButton = ToolbarButton.VS_SHARE;
            ((ArrayList) list2).remove(toolbarButton);
            Jg().LIZIZ().LJ(toolbarButton.extended());
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Pair pair;
        Object first;
        Episode episode;
        KVData kVData = (KVData) obj;
        if (kVData != null && kVData.getData() != null) {
            String key = kVData.getKey();
            int i = 4;
            switch (key.hashCode()) {
                case -2061887717:
                    if (key.equals("data_vs_episode_data") && (episode = (Episode) kVData.getData()) != null) {
                        Lg(episode);
                        break;
                    }
                    break;
                case -1755796428:
                    if (key.equals("cmd_hide_other_toolbar")) {
                        Object data = kVData.getData(Boolean.FALSE);
                        Intrinsics.checkNotNull(data);
                        boolean zBooleanValue = ((Boolean) data).booleanValue();
                        List<ToolbarButton> list = this.c;
                        if (zBooleanValue) {
                            if (!this.f) {
                                this.f = true;
                                ((ArrayList) this.e).clear();
                                Iterator it = ((ArrayList) list).iterator();
                                while (it.hasNext()) {
                                    ToolbarButton toolbarButton = (ToolbarButton) it.next();
                                    Map<ExtendedToolbarButton, View> mapLIZJ = Jg().LIZJ();
                                    ExtendedToolbarButton.g.getClass();
                                    View view = mapLIZJ.get(C1673706aC.LIZ(toolbarButton));
                                    if (view != null && toolbarButton != ToolbarButton.GAME_EXIT && toolbarButton != ToolbarButton.MORE && toolbarButton != ToolbarButton.GAME_GUESS && view.getVisibility() == 0) {
                                        view.setVisibility(8);
                                        ((ArrayList) this.e).add(view);
                                    }
                                }
                                break;
                            }
                        } else if (this.f) {
                            this.f = false;
                            Iterator it2 = ((ArrayList) this.e).iterator();
                            while (it2.hasNext()) {
                                ((View) it2.next()).setVisibility(0);
                            }
                            ((ArrayList) this.e).clear();
                            break;
                        }
                    }
                    break;
                case -968289056:
                    if (key.equals("cmd_toolbar_visibility_controller") && (pair = (Pair) kVData.getData()) != null && (first = pair.getFirst()) != ToolbarButton.GAME_GUESS.extended()) {
                        int iIntValue = ((Number) pair.getSecond()).intValue();
                        View view2 = Jg().LIZJ().get(first);
                        if (view2 != null) {
                            if (iIntValue == 0) {
                                UIUtils.setViewVisibility(view2, 8);
                                ((ArrayList) this.e).add(view2);
                                break;
                            } else {
                                ((ArrayList) this.e).remove(view2);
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
                            this.contentView.setVisibility(4);
                            break;
                        } else {
                            this.contentView.setVisibility(0);
                            break;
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
                        this.contentView.setVisibility(i);
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x014e  */
    @Override // X.AbstractC1699306eK, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.toolbar.widget.ReplayBottomRightToolbarWidget.onLoad(java.lang.Object[]):void");
    }
}
