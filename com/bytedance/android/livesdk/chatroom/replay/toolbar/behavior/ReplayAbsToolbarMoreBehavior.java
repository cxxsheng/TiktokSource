package com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior;

import X.AnonymousClass0701;
import X.AnonymousClass0731;
import X.C06YM;
import X.C078W;
import X.C1700006eR;
import X.C1704406f9;
import X.C1704906fE;
import X.C1706906fY;
import X.C1721806hx;
import X.C1888507Lc;
import X.C289910BHu;
import X.InterfaceC1162204Zt;
import X.InterfaceC18375071m;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.ReplayToolbarStatisticsLog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class ReplayAbsToolbarMoreBehavior implements C078W, Observer<KVData>, InterfaceC18375071m {
    public final Context a;
    public DataCenter b;
    public final boolean c;
    public final List<ToolbarButton> d;
    public final List<ToolbarButton> e;
    public Dialog f;
    public View g;
    public View h;
    public final CompositeDisposable i;
    public IRoom j;
    public C06YM k;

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

    public final void LIZ() {
        Boolean boolLIZ;
        if (this.c) {
            boolLIZ = AnonymousClass0731.LJIILJJIL.LIZ();
        } else {
            boolLIZ = AnonymousClass0731.LJIILL.LIZ();
        }
        if (!boolLIZ.booleanValue()) {
            View view = this.g;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        View view2 = this.g;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    @Override // X.InterfaceC18375071m
    public final void JO(C1706906fY c1706906fY) {
        List listLIZ = C1700006eR.LIZ(this.a, this.b);
        ((ArrayList) this.d).clear();
        ((ArrayList) this.d).addAll(listLIZ);
        List listLIZIZ = C1700006eR.LIZIZ(this.a, this.b);
        ((ArrayList) this.e).clear();
        ((ArrayList) this.e).addAll(listLIZIZ);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Dialog dialog;
        Intrinsics.checkNotNullParameter(v, "v");
        if (!Lists.isEmpty(this.d) && (dialog = this.f) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        }
        HashMap map = new HashMap();
        DataCenter dataCenter = this.b;
        if (dataCenter != null) {
            C1721806hx.LIZ(dataCenter).LIZLLL("more_icon_click", map, new Object[0]);
        }
        if (this.c) {
            PluginProperty<VideoResolutionItem> pluginProperty = AnonymousClass0731.LIZ;
            PluginProperty<Boolean> pluginProperty2 = AnonymousClass0731.LJIILJJIL;
            Boolean bool = Boolean.TRUE;
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, bool);
        } else {
            PluginProperty<VideoResolutionItem> pluginProperty3 = AnonymousClass0731.LIZ;
            PluginProperty<Boolean> pluginProperty4 = AnonymousClass0731.LJIILL;
            Boolean bool2 = Boolean.TRUE;
            pluginProperty4.getClass();
            C289910BHu.LJ(pluginProperty4, bool2);
        }
        LIZ();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null && !Intrinsics.areEqual("cmd_toolbar_click_filter", kVData.getKey()) && !Intrinsics.areEqual("data_has_interact_more", kVData.getKey()) && !Intrinsics.areEqual("data_interact_dot_show", kVData.getKey())) {
            if (!Intrinsics.areEqual("cmd_dismiss_dialog_end", kVData.getKey()) && !Intrinsics.areEqual("cmd_dismiss_anchor_more_dialog", kVData.getKey())) {
                if (!Intrinsics.areEqual("data_hide_screen", kVData.getKey())) {
                    if (Intrinsics.areEqual("DATA_AUDIENCE_COMMERCE_MORE_SHOW", kVData.getKey())) {
                        Object data = kVData.getData(Boolean.FALSE);
                        Intrinsics.checkNotNull(data);
                        if (((Boolean) data).booleanValue()) {
                            List<ToolbarButton> list = this.d;
                            ToolbarButton toolbarButton = ToolbarButton.COMMERCE_MORE;
                            if (!((ArrayList) list).contains(toolbarButton)) {
                                ((ArrayList) this.d).add(0, toolbarButton);
                                return;
                            }
                            return;
                        }
                        ((ArrayList) this.d).remove(ToolbarButton.COMMERCE_MORE);
                        return;
                    }
                    if (!Intrinsics.areEqual("DATA_AUDIENCE_TRANSFORM_WIDGET_MORE_SHOW", kVData.getKey())) {
                        return;
                    }
                    Object data2 = kVData.getData(Boolean.FALSE);
                    Intrinsics.checkNotNull(data2);
                    if (((Boolean) data2).booleanValue()) {
                        List<ToolbarButton> list2 = this.d;
                        ToolbarButton toolbarButton2 = ToolbarButton.TRANSFORM_WIDGET_AUDIENCE_MORE;
                        if (((ArrayList) list2).contains(toolbarButton2)) {
                            return;
                        }
                        ((ArrayList) this.d).add(0, toolbarButton2);
                        return;
                    }
                    ((ArrayList) this.d).remove(ToolbarButton.TRANSFORM_WIDGET_AUDIENCE_MORE);
                    return;
                }
                return;
            }
            Dialog dialog = this.f;
            if (dialog == null) {
                return;
            }
            Intrinsics.checkNotNull(dialog);
            dialog.dismiss();
        }
    }

    @Override // X.C078W
    public void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Dialog dialog = this.f;
        if (dialog != null) {
            Intrinsics.checkNotNull(dialog);
            dialog.dismiss();
        }
        dataCenter.removeObserver(this);
        this.i.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.06gO] */
    @Override // X.C078W
    public void LLLLLLIL(View view, DataCenter dataCenter) {
        ?? EmptyList;
        InterfaceC1162204Zt interfaceC1162204Zt;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
        this.h = view;
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4p__res_0x7f0ac739);
        this.b = dataCenter;
        this.j = (IRoom) dataCenter.get("data_room", (String) null);
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"cmd_toolbar_click_filter", "cmd_dismiss_anchor_more_dialog", "cmd_show_aud_backtrack_finished_popup", "data_hide_screen", "data_has_interact_more", "data_interact_dot_show", "data_user_in_room", "data_backtrack_progress_changed", "data_backtrack_state_changed", "cmd_anchor_backtrack_tip", "DATA_AUDIENCE_COMMERCE_MORE_SHOW", "DATA_AUDIENCE_TRANSFORM_WIDGET_MORE_SHOW"}).iterator();
        while (it.hasNext()) {
            dataCenter.observe((String) it.next(), this);
        }
        Iterator it2 = CollectionsKt__CollectionsJVMKt.listOf("data_live_mini_app_commerce_status").iterator();
        while (it2.hasNext()) {
            dataCenter.observe((String) it2.next(), this, true);
        }
        List listLIZ = C1700006eR.LIZ(this.a, dataCenter);
        ((ArrayList) this.d).clear();
        ((ArrayList) this.d).addAll(listLIZ);
        List listLIZIZ = C1700006eR.LIZIZ(this.a, this.b);
        ((ArrayList) this.e).clear();
        ((ArrayList) this.e).addAll(listLIZIZ);
        this.b.observe("data_is_portrait", this);
        ?? LJJI = AnonymousClass0701.LJJI();
        if (((ArrayList) this.d).size() + ((ArrayList) this.e).size() > 0) {
            EmptyList = new ArrayList(((ArrayList) this.d).size() + ((ArrayList) this.e).size());
            Iterator it3 = ((ArrayList) this.d).iterator();
            while (it3.hasNext()) {
                EmptyList.add(((ToolbarButton) it3.next()).name());
            }
            Iterator it4 = ((ArrayList) this.e).iterator();
            while (it4.hasNext()) {
                EmptyList.add(((ToolbarButton) it4.next()).name());
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        LJJI.LJIIJJI(EmptyList);
        LIZ();
        ReplayToolbarStatisticsLog.LIZ(dataCenter);
        ReplayDataContext.Q.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) replayDataContextLIZIZ.M.LIZ(replayDataContextLIZIZ, ReplayDataContext.R[41])) != null) {
            DataContextExtensionKt.LIZ(interfaceC1162204Zt, new ALambdaS476S0200000_3(dataCenter, this, 52));
        }
        this.k = C1704906fE.LJ().provideVSPlayerViewControlService(dataCenter);
    }

    public ReplayAbsToolbarMoreBehavior(Context mContext, DataCenter mDataCenter, boolean z) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mDataCenter, "mDataCenter");
        this.a = mContext;
        this.b = mDataCenter;
        this.c = z;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.i = new CompositeDisposable();
    }
}
