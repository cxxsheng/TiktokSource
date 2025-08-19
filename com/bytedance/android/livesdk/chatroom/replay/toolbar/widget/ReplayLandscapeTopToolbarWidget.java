package com.bytedance.android.livesdk.chatroom.replay.toolbar.widget;

import X.AbstractC1699306eK;
import X.C06NK;
import X.C06RT;
import X.C078V;
import X.C1621630sBy;
import X.C1669806Yz;
import X.C1673506aA;
import X.C1673606aB;
import X.C1673706aC;
import X.C1699106eI;
import X.C1700006eR;
import X.C1703806f3;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayABSToolBarPresenter;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSToolbarConfigData;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

@PlayerViewControl(key = PlayerViewControl.KEY.LandscapeTopToolBar, type = PlayerViewControl.Type.TOP)
/* loaded from: classes34.dex */
public final class ReplayLandscapeTopToolbarWidget extends AbstractC1699306eK implements Observer<KVData> {
    public ViewGroup b;
    public final CompositeDisposable c = new CompositeDisposable();
    public final List<ToolbarButton> d = new ArrayList();
    public Map<ExtendedToolbarButton, View> e = new LinkedHashMap();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(151));

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d42d8;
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
        this.c.clear();
    }

    @Override // X.AbstractC1699306eK, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        super.onUnload();
        this.c.clear();
        this.dataCenter.removeObserver(this);
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            ToolbarButton toolbarButton = (ToolbarButton) it.next();
            Map<ExtendedToolbarButton, View> map = this.e;
            C1673706aC c1673706aC = ExtendedToolbarButton.g;
            c1673706aC.getClass();
            View view = map.get(C1673706aC.LIZ(toolbarButton));
            if (view != null) {
                ViewGroup viewGroup = this.b;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
                    viewGroup = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                C078V c078vLIZIZ = Jg().LIZIZ();
                c078vLIZIZ.getClass();
                c1673706aC.getClass();
                c078vLIZIZ.LJJIFFI(view, C1673706aC.LIZ(toolbarButton));
            }
        }
        ((ArrayList) this.d).clear();
    }

    @Override // X.AbstractC1699306eK, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.b = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1cu_res_0x7f0ab232);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        Episode episode;
        boolean zBooleanValue;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null) {
            int iHashCode = key.hashCode();
            if (iHashCode != -2061887717) {
                int i = 4;
                if (iHashCode != 309908432) {
                    if (iHashCode == 1939188655 && key.equals("data_screen_record_is_open")) {
                        Boolean bool = (Boolean) kVData.getData(Boolean.FALSE);
                        if (bool == null || !bool.booleanValue()) {
                            i = 0;
                        }
                        this.contentView.setVisibility(i);
                        return;
                    }
                    return;
                }
                if (!key.equals("data_media_introduction_showing")) {
                    return;
                }
                Boolean bool2 = (Boolean) kVData.getData(Boolean.FALSE);
                if (bool2 != null) {
                    zBooleanValue = bool2.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                View view = this.contentView;
                if (!zBooleanValue) {
                    i = 0;
                }
                view.setVisibility(i);
                return;
            }
            if (!key.equals("data_vs_episode_data") || (episode = (Episode) kVData.getData()) == null) {
                return;
            }
            Kg(episode);
        }
    }

    public final void Kg(Episode episode) {
        Object next;
        if (this.dataCenter == null || ((ArrayList) this.d).isEmpty()) {
            return;
        }
        boolean zContains = ((ArrayList) this.d).contains(ToolbarButton.VS_SHARE);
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
                List listLIZJ = C1700006eR.LIZJ(context, dataCenter);
                ((ArrayList) this.d).clear();
                ((ArrayList) this.d).addAll(listLIZJ);
                Jg().LIZIZ().LIZ(ToolbarButton.VS_SHARE.extended());
                return;
            }
            List<ToolbarButton> list2 = this.d;
            ToolbarButton toolbarButton = ToolbarButton.VS_SHARE;
            ((ArrayList) list2).remove(toolbarButton);
            Jg().LIZIZ().LJ(toolbarButton.extended());
        }
    }

    @Override // X.AbstractC1699306eK, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) throws Throwable {
        super.onLoad(objArr);
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
            viewGroup = null;
        }
        UIUtils.updateLayoutMargin(viewGroup, -3, -3, 0, 0);
        ReplayABSToolBarPresenter replayABSToolBarPresenterJg = Jg();
        C06RT c06rtLIZLLL = C1673506aA.LIZLLL();
        Intrinsics.checkNotNull(c06rtLIZLLL, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarManager");
        replayABSToolBarPresenterJg.getClass();
        Intrinsics.checkNotNullParameter(c06rtLIZLLL, "<set-?>");
        replayABSToolBarPresenterJg.c = c06rtLIZLLL;
        Jg().LIZIZ().LJJIII(this.dataCenter);
        Map<ExtendedToolbarButton, View> map = Jg().LIZIZ().LIZJ;
        Intrinsics.checkNotNullExpressionValue(map, "getViewMap(...)");
        this.e = map;
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
            viewGroup2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
        DataCenter dataCenter = this.dataCenter;
        dataCenter.observe("data_screen_record_is_open", this);
        dataCenter.observe("data_media_introduction_showing", this);
        List<ToolbarButton> list = this.d;
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        ((ArrayList) list).addAll(C1700006eR.LIZJ(context, dataCenter2));
        Episode episode = (Episode) this.dataCenter.get("data_vs_episode_data", (String) null);
        if (episode != null) {
            Kg(episode);
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        if (layoutInflaterFrom != null) {
            Iterator it = ((ArrayList) this.d).iterator();
            while (it.hasNext()) {
                ToolbarButton toolbarButton = (ToolbarButton) it.next();
                ExtendedToolbarButton.g.getClass();
                C1673606aB c1673606aBLIZ = C1673706aC.LIZ(toolbarButton);
                ViewGroup viewGroup3 = this.b;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
                    viewGroup3 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, toolbarButton.getLayoutId(), viewGroup3, false);
                if (toolbarButton.getLayoutId() == R.layout.__res_0x7f0d42ef) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundResource(toolbarButton.getDrawableUnfolded());
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0t4_res_0x7f0aae9f);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height = C1621630sBy.LIZJ(40.0f);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().width = C1621630sBy.LIZJ(40.0f);
                    }
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                C1669806Yz.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, UtilityKotlinExtentionsKt.LIZJ(36));
                C1669806Yz.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, UtilityKotlinExtentionsKt.LIZJ(36));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(toolbarButton);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setVisibility(8);
                int iLIZIZ = (int) UtilityKotlinExtentionsKt.LIZIZ(10.0f);
                if (toolbarButton.isPureText()) {
                    iLIZIZ = (int) UtilityKotlinExtentionsKt.LIZIZ(2.0f);
                }
                UIUtils.updateLayoutMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, iLIZIZ, -3, -3, 0);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.icon);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0t4_res_0x7f0aae9f);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_content);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    if (toolbarButton.isPureText()) {
                        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = -2;
                        }
                        ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                        if (layoutParams2 != null) {
                            layoutParams2.height = -1;
                        }
                        if (textView != null) {
                            textView.setVisibility(0);
                            textView.setText(c1673606aBLIZ.LJI());
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                        }
                    } else {
                        if (textView != null) {
                            textView.setVisibility(8);
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                        }
                    }
                }
                Jg().getClass();
                ReplayABSToolBarPresenter.LJ(toolbarButton, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false);
                this.e.put(c1673606aBLIZ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                ViewParent parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getParent();
                if (parent instanceof ViewGroup) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                ViewGroup viewGroup4 = this.b;
                if (viewGroup4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
                    viewGroup4 = null;
                }
                viewGroup4.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Jg().LIZIZ().LJJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1673606aBLIZ);
            }
        }
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        if (((C06NK) ReplayRoomFragmentScopeUtil.LIZ(C06NK.class)).LJIILL()) {
            enableSubWidgetManager();
            this.subWidgetManager.load(R.id._1cv_res_0x7f0ab233, (Widget) this.f.getValue(), false);
        }
    }
}
