package X;

import Y.AObjectS143S0100000_3;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayABSToolBarPresenter;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdkapi.replay.PaidReplayCallback;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06eQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1699906eQ extends AbstractC1699306eK implements Observer<KVData> {
    public ViewGroup b;
    public C1819406xh f;
    public final CompositeDisposable c = new CompositeDisposable();
    public final List<ToolbarButton> d = new ArrayList();
    public Map<ExtendedToolbarButton, View> e = new LinkedHashMap();
    public final AObjectS143S0100000_3 g = new AObjectS143S0100000_3(this, 74);
    public final C1700506eW h = new PaidReplayCallback() { // from class: X.06eW
        @Override // com.bytedance.android.livesdkapi.replay.PaidReplayCallback
        public final void onFreePlayCountDown(long j) {
            PaidReplayCallback.DefaultImpls.onFreePlayCountDown(this, j);
        }

        @Override // com.bytedance.android.livesdkapi.replay.PaidReplayCallback
        public final void onStateUpdate(int i) {
            this.a.Kg();
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4104;
    }

    @Override // X.AbstractC1699306eK, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1699306eK
    public final ReplayABSToolBarPresenter Ig() {
        final DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        return new ReplayABSToolBarPresenter(dataCenter, this) { // from class: X.06eU
            @Override // com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayABSToolBarPresenter
            public final boolean LJFF() {
                return true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(dataCenter, this);
                Intrinsics.checkNotNullParameter(this, "owner");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
            }
        };
    }

    @Override // X.AbstractC1699306eK, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onClear() {
        super.onClear();
        this.c.clear();
    }

    public final void Kg() {
        C1819406xh c1819406xh;
        MutableLiveData<Boolean> mutableLiveData;
        NextLiveData<Boolean> nextLiveData;
        InterfaceC1819206xf interfaceC1819206xfLIZJ = C1704906fE.LIZJ();
        if (interfaceC1819206xfLIZJ != null && interfaceC1819206xfLIZJ.LJJII(this.dataCenter, Boolean.FALSE)) {
            InterfaceC1819206xf interfaceC1819206xfLIZJ2 = C1704906fE.LIZJ();
            if (interfaceC1819206xfLIZJ2 != null && interfaceC1819206xfLIZJ2.LJIJI(this.dataCenter)) {
                ViewGroup viewGroup = this.containerView;
                if (viewGroup != null) {
                    UtilityKotlinExtentionsKt.LJII(viewGroup);
                    return;
                }
                return;
            }
            ViewGroup viewGroup2 = this.containerView;
            if (viewGroup2 == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIIIZ(viewGroup2);
            return;
        }
        C1819406xh c1819406xh2 = this.f;
        if ((c1819406xh2 != null && (nextLiveData = c1819406xh2.LIZIZ) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE)) || ((c1819406xh = this.f) != null && (mutableLiveData = c1819406xh.LIZJ) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE))) {
            ViewGroup viewGroup3 = this.containerView;
            if (viewGroup3 != null) {
                UtilityKotlinExtentionsKt.LJII(viewGroup3);
                return;
            }
            return;
        }
        ViewGroup viewGroup4 = this.containerView;
        if (viewGroup4 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIIIZ(viewGroup4);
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1c9_res_0x7f0ab241);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        boolean zBooleanValue;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null) {
            int iHashCode = key.hashCode();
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
        }
    }

    @Override // X.AbstractC1699306eK, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) throws Throwable {
        float f;
        C1819406xh c1819406xhLIZLLL;
        MutableLiveData<Boolean> mutableLiveData;
        NextLiveData<Boolean> nextLiveData;
        InterfaceC1702406ep<InterfaceC1732506jg> interfaceC1702406epEl1;
        InterfaceC1732506jg value;
        super.onLoad(objArr);
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
            viewGroup = null;
        }
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        float f2 = 16.0f;
        if (ReplayRoomFragmentScopeUtil.LIZ(C1700806eZ.class).LJII()) {
            f = 16.0f;
        } else {
            f = 8.0f;
        }
        int iLIZIZ = (int) UtilityKotlinExtentionsKt.LIZIZ(f);
        if (!ReplayRoomFragmentScopeUtil.LIZ(C1700806eZ.class).LJII()) {
            f2 = 8.0f;
        }
        UIUtils.updateLayoutMargin(viewGroup, -3, iLIZIZ, (int) UtilityKotlinExtentionsKt.LIZIZ(f2), 0);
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
        InterfaceC1700606eX.LIZ.getClass();
        List<C1700406eV> listLJI = new C1700106eS().LIZ(dataCenter2).LJI(context, dataCenter2);
        for (C1700406eV c1700406eV : listLJI) {
            C078W c078w = c1700406eV.LIZIZ;
            if (c078w != null) {
                C1673506aA.LJFF().LIZIZ(c1700406eV.LIZ, c078w);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJI) {
            if (((C1700406eV) obj).LIZ.a) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1673606aB c1673606aB = ((C1700406eV) it.next()).LIZ;
            Intrinsics.checkNotNull(c1673606aB, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton.LocalIcon");
            arrayList2.add(c1673606aB.i);
        }
        ((ArrayList) list).addAll(C1703806f3.LIZLLL(dataCenter2, arrayList2, 2, DataCenterExtensionsKt.LIZLLL(dataCenter2, true)));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        if (layoutInflaterFrom != null) {
            Iterator it2 = ((ArrayList) this.d).iterator();
            while (it2.hasNext()) {
                ToolbarButton toolbarButton = (ToolbarButton) it2.next();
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
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                C1669806Yz.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, UtilityKotlinExtentionsKt.LIZJ(36));
                C1669806Yz.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, UtilityKotlinExtentionsKt.LIZJ(36));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(toolbarButton);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setVisibility(0);
                UIUtils.updateLayoutMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (int) UtilityKotlinExtentionsKt.LIZIZ(5.0f), 0, 0, 0);
                Jg().getClass();
                ReplayABSToolBarPresenter.LJ(toolbarButton, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, true);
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
        InterfaceC1819206xf interfaceC1819206xfLIZJ = C1704906fE.LIZJ();
        if (interfaceC1819206xfLIZJ != null && interfaceC1819206xfLIZJ.LJJII(this.dataCenter, Boolean.FALSE)) {
            Kg();
            InterfaceC1819206xf interfaceC1819206xfLIZJ2 = C1704906fE.LIZJ();
            if (interfaceC1819206xfLIZJ2 != null) {
                interfaceC1819206xfLIZJ2.LJIILLIIL(this.dataCenter, this, this.h);
            }
        } else {
            C1704406f9 c1704406f9 = ReplayDataContext.Q;
            DataCenter dataCenter3 = this.dataCenter;
            c1704406f9.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter3);
            if (replayDataContextLIZIZ != null && (interfaceC1702406epEl1 = replayDataContextLIZIZ.el1()) != null && (value = interfaceC1702406epEl1.getValue()) != null) {
                c1819406xhLIZLLL = value.LIZLLL();
            } else {
                c1819406xhLIZLLL = null;
            }
            this.f = c1819406xhLIZLLL;
            Kg();
            C1819406xh c1819406xh = this.f;
            if (c1819406xh != null && (nextLiveData = c1819406xh.LIZIZ) != null) {
                nextLiveData.observe(this, this.g);
            }
            C1819406xh c1819406xh2 = this.f;
            if (c1819406xh2 != null && (mutableLiveData = c1819406xh2.LIZJ) != null) {
                mutableLiveData.observe(this, this.g);
            }
        }
        C06YM c06ymProvideVSPlayerViewControlService = C1704906fE.LJ().provideVSPlayerViewControlService(this.dataCenter);
        if (c06ymProvideVSPlayerViewControlService != null) {
            PlayerViewControl.KEY key = PlayerViewControl.KEY.VSPortraitTopToolBar;
            PlayerViewControl.Type type = PlayerViewControl.Type.TOP;
            PlayerViewControl.Style style = PlayerViewControl.Style.HIDE;
            ViewGroup viewGroup5 = this.b;
            if (viewGroup5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
                viewGroup5 = null;
            }
            c06ymProvideVSPlayerViewControlService.LIZLLL(0.0f, viewGroup5, null, key, style, type, false, false, false);
        }
    }
}
