package com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter;

import X.C078V;
import X.C078W;
import X.C1673506aA;
import X.C1673706aC;
import X.C1701906ek;
import X.C1703806f3;
import X.C1709706g0;
import X.InterfaceC1702006el;
import X.InterfaceC1702206en;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS142S0100000_2;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSToolbarConfigData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Maybe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS226S0300000_3;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class ReplayABSToolBarPresenter {
    public final LifecycleOwner a;
    public final DataCenter b;
    public C078V c;
    public final CompositeDisposable d;
    public final Map<ToolbarButton, View> e;
    public Map<ExtendedToolbarButton, View> f;
    public final boolean g;
    public final NextLiveData<Integer> h;

    public void LIZLLL(ToolbarButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
    }

    public abstract boolean LJFF();

    public void LJI() {
    }

    public final C078V LIZIZ() {
        C078V c078v = this.c;
        if (c078v != null) {
            return c078v;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mUnfoldedToolbarManager");
        return null;
    }

    public final Map<ExtendedToolbarButton, View> LIZJ() {
        Map<ExtendedToolbarButton, View> map = this.f;
        if (map != null) {
            return map;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mViewMap");
        return null;
    }

    public void LJIIIZ() {
        C1703806f3.LIZ = null;
        C1703806f3.LIZIZ = null;
        this.d.clear();
    }

    public void LJII(Object[] objArr) {
        Episode episodeLJI;
        this.h.setValue(0);
        C078V c078vLJFF = C1673506aA.LJFF();
        Intrinsics.checkNotNull(c078vLJFF, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarManager");
        Intrinsics.checkNotNullParameter(c078vLJFF, "<set-?>");
        this.c = c078vLJFF;
        Map<ExtendedToolbarButton, View> map = LIZIZ().LIZJ;
        Intrinsics.checkNotNullExpressionValue(map, "getViewMap(...)");
        this.f = map;
        DataCenter dataCenter = this.b;
        if (dataCenter != null && (episodeLJI = DataCenterExtensionsKt.LJI(dataCenter)) != null) {
            C1703806f3.LIZIZ = episodeLJI.getRoomAuthStatus();
            C1703806f3.LIZ = episodeLJI.toolbarList;
        }
    }

    public final void LJIIIIZZ(Object model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (this.g && (model instanceof Episode)) {
            ALogger.i("VS_TOOLBAR", "onRefresh Episode");
            List<VSToolbarConfigData> list = ((Episode) model).toolbarList;
            if (list != null) {
                DataCenter dataCenter = this.b;
                ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
                boolean z = !ReplayRoomFragmentScopeUtil.LIZ(C1709706g0.class).LJFF();
                C1703806f3.LIZ = list;
                C078V c078vLJFF = C1673506aA.LJFF();
                Intrinsics.checkNotNullExpressionValue(c078vLJFF, "unfolded(...)");
                C1703806f3.LJ(dataCenter, list, c078vLJFF, z, null);
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ToolbarButton toolbarButton = (ToolbarButton) ((HashMap) C1703806f3.LIZJ).get(Integer.valueOf(((VSToolbarConfigData) it.next()).getToolbarType()));
                    if (toolbarButton != null) {
                        C078W c078wLJIILIIL = LIZIZ().LJIILIIL(toolbarButton);
                        Map<ExtendedToolbarButton, View> map = LIZIZ().LIZJ;
                        ExtendedToolbarButton.g.getClass();
                        View view = (View) ((HashMap) map).get(C1673706aC.LIZ(toolbarButton));
                        if ((c078wLJIILIIL instanceof InterfaceC1702206en) && view != null) {
                            InterfaceC1702206en interfaceC1702206en = (InterfaceC1702206en) c078wLJIILIIL;
                            Maybe<String> title = interfaceC1702206en.getTitle();
                            Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
                            this.d.add(title.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(view, 375), 196)));
                            Maybe<Drawable> icon = interfaceC1702206en.getIcon();
                            Intrinsics.checkNotNullExpressionValue(icon, "getIcon(...)");
                            view.setVisibility(0);
                            this.d.add(icon.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(view, 376), 196), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(view, 377), 196)));
                        }
                    }
                }
            }
        }
    }

    public ReplayABSToolBarPresenter(DataCenter dataCenter, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.a = owner;
        this.b = dataCenter;
        this.d = new CompositeDisposable();
        this.e = new EnumMap(ToolbarButton.class);
        this.g = true;
        NextLiveData<Integer> nextLiveData = new NextLiveData<>();
        nextLiveData.setValue(0);
        this.h = nextLiveData;
    }

    public final void LIZ(ToolbarButton button, View view) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(button, "button");
        C078W c078wLJIILIIL = LIZIZ().LJIILIIL(button);
        NextLiveData<Integer> nextLiveData = this.h;
        Integer value = nextLiveData.getValue();
        Integer numValueOf2 = null;
        if (value != null) {
            numValueOf = Integer.valueOf(value.intValue() + 1);
        } else {
            numValueOf = null;
        }
        nextLiveData.setValue(numValueOf);
        if (c078wLJIILIIL instanceof InterfaceC1702206en) {
            InterfaceC1702206en interfaceC1702206en = (InterfaceC1702206en) c078wLJIILIIL;
            Maybe<String> title = interfaceC1702206en.getTitle();
            Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
            this.d.add(title.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(view, 374), 196)));
            Maybe<Drawable> icon = interfaceC1702206en.getIcon();
            Intrinsics.checkNotNullExpressionValue(icon, "getIcon(...)");
            if (view != null) {
                view.setVisibility(0);
            }
            this.d.add(icon.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS226S0300000_3(view, button, this, 8), 196), new AConsumerS91S0100000_3((Function1) new ALambdaS475S0200000_2(this, view, 8), 196)));
            return;
        }
        if (c078wLJIILIIL instanceof InterfaceC1702006el) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add IVSDynamicIconBehavior observe for ");
            sb.append(button.name());
            ALogger.d("VS_TOOLBAR", StringBuilderCache.release(sb));
            ((InterfaceC1702006el) c078wLJIILIIL).LJIIZILJ().observe(this.a, new AObjectS142S0100000_2(this, 24), true);
            return;
        }
        NextLiveData<Integer> nextLiveData2 = this.h;
        Integer value2 = nextLiveData2.getValue();
        if (value2 != null) {
            numValueOf2 = Integer.valueOf(value2.intValue() - 1);
        }
        nextLiveData2.setValue(numValueOf2);
    }

    public static void LJ(ToolbarButton button, View view, boolean z) {
        Intrinsics.checkNotNullParameter(button, "button");
        C1701906ek vsToolbarExtendProperty = button.getVsToolbarExtendProperty();
        if (vsToolbarExtendProperty == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        if (z) {
            Integer num = vsToolbarExtendProperty.LIZJ;
            if (num != null) {
                int iIntValue = num.intValue();
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(iIntValue);
                }
            }
        } else {
            Integer num2 = vsToolbarExtendProperty.LIZ;
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(iIntValue2);
                }
            }
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_content);
        Integer num3 = vsToolbarExtendProperty.LIZIZ;
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            if (textView != null) {
                textView.setText(iIntValue3);
            }
        }
        if (z) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0t4_res_0x7f0aae9f);
            Integer num4 = vsToolbarExtendProperty.LIZLLL;
            if (num4 != null) {
                int iIntValue4 = num4.intValue();
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(iIntValue4);
                }
            }
        }
    }
}
