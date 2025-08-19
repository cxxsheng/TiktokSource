package X;

import X.C933160aHX;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptEnhancedSetting;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.multitab.ui.MainLiveMultiTabCommonVH$observeData$1$2;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import com.ss.android.ugc.aweme.xtab.newtab.view.LiveMultiTabScene;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RevisitAreaBizTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.0aFi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C932030aFi extends AbstractC932020aFh {
    public static final /* synthetic */ int h = 0;
    public final String d;
    public final DuxTextView e;
    public boolean f;
    public final RunnableC932040aFj g;

    @Override // X.AbstractC932020aFh
    public final void i2() {
        j2();
    }

    public final void j2() {
        String str;
        DuxTextView duxTextView = this.e;
        if (duxTextView != null) {
            C0APH c0aph = this.a;
            if (c0aph == null || (str = c0aph.LIZJ) == null) {
                str = "";
            }
            duxTextView.setText(str);
        }
    }

    @Override // X.AbstractC932020aFh
    public final void bind() {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ;
        MutableLiveData<Integer> mutableLiveData;
        int iIntValue;
        C283780AxZ lifeCycleOwner;
        InterfaceC931920aFX interfaceC931920aFX;
        C933440aHz c933440aHzLIZJ;
        C0APH c0aph = this.a;
        if (c0aph != null && c0aph.LJIIL) {
            this.itemView.setVisibility(4);
            j2();
            return;
        }
        if (this.itemView.getVisibility() != 0) {
            this.itemView.setVisibility(0);
        }
        j2();
        if (!LiveTabPerformanceOptEnhancedSetting.LIZ().LIZIZ()) {
            if (!this.f) {
                this.f = true;
                InterfaceC931920aFX interfaceC931920aFX2 = this.b;
                if (interfaceC931920aFX2 != null && (lifeCycleOwner = interfaceC931920aFX2.getLifeCycleOwner()) != null && (interfaceC931920aFX = this.b) != null && (c933440aHzLIZJ = interfaceC931920aFX.LIZJ()) != null) {
                    C374220Ef3.LIZJ(c933440aHzLIZJ, lifeCycleOwner, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.revisitarea.multitab.ui.MainLiveMultiTabCommonVH$observeData$1$1
                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj) {
                            return ((C933160aHX) obj).LJFF;
                        }
                    }, new MainLiveMultiTabCommonVH$observeData$1$2(this, null));
                }
            }
            InterfaceC931920aFX interfaceC931920aFX3 = this.b;
            if (interfaceC931920aFX3 != null && (liveTabFeedCommonViewModelLIZ = interfaceC931920aFX3.LIZ()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZ.l) != null) {
                C0APH c0aph2 = new C0APH();
                Integer value = mutableLiveData.getValue();
                if (value != null) {
                    iIntValue = value.intValue();
                } else {
                    iIntValue = -1;
                }
                c0aph2.LIZ = iIntValue;
                h2(c0aph2);
            }
        }
    }

    @Override // X.AbstractC932020aFh
    public final void onCellShow() {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        InterfaceC931920aFX interfaceC931920aFX;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ2;
        MutableLiveData<C0APH> mutableLiveData2;
        C0APH value2;
        C0APH c0aph = this.a;
        boolean zBooleanValue = false;
        if (c0aph != null && c0aph.LJIIL) {
            return;
        }
        if (LiveTabPerformanceOptEnhancedSetting.LIZ().LIZIZ() && (interfaceC931920aFX = this.b) != null && (liveTabFeedCommonViewModelLIZ2 = interfaceC931920aFX.LIZ()) != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZ2.f13753m) != null && (value2 = mutableLiveData2.getValue()) != null) {
            h2(value2);
        }
        String str = C932210aG0.LIZ;
        InterfaceC931920aFX interfaceC931920aFX2 = this.b;
        if (interfaceC931920aFX2 != null && (liveTabFeedCommonViewModelLIZ = interfaceC931920aFX2.LIZ()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZ.e) != null && (value = mutableLiveData.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        }
        if (C932210aG0.LIZIZ(zBooleanValue)) {
            MainThreadPostUtils.LIZJ(this.g, C932210aG0.LIZJ);
        }
    }

    @Override // X.AbstractC932020aFh
    public final void LLJLL() {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ;
        MutableLiveData<RevisitAreaBizTag> mutableLiveData;
        LiveMultiTabScene liveMultiTabScene;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ2;
        MutableLiveData<Pair<LiveMultiTabScene, Integer>> mutableLiveData2;
        String str;
        C933440aHz c933440aHzLIZJ;
        InterfaceC931920aFX interfaceC931920aFX;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ3;
        MutableLiveData<Boolean> mutableLiveData3;
        String moduleName;
        C0APH c0aph = this.a;
        if (c0aph != null) {
            if (c0aph.LJIIL) {
                return;
            }
            LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
            int adapterPosition = getAdapterPosition();
            LiveMultiTabScene liveMultiTabScene2 = this.c;
            if (liveMultiTabScene2 == null || (moduleName = liveMultiTabScene2.getModuleName()) == null) {
                moduleName = "";
            }
            HashMap map = new HashMap();
            map.put("module_name", moduleName);
            map.put("tag_text", c0aph.LIZJ);
            map.put("tab_order", String.valueOf(adapterPosition));
            LiveChannelLogger.LJIIJJI("livesdk_tab_module_click", map);
        }
        if (this.c == LiveMultiTabScene.REVISIT_MULTI_TAB && (interfaceC931920aFX = this.b) != null && (liveTabFeedCommonViewModelLIZ3 = interfaceC931920aFX.LIZ()) != null && (mutableLiveData3 = liveTabFeedCommonViewModelLIZ3.f13754t) != null) {
            mutableLiveData3.setValue(Boolean.TRUE);
        }
        InterfaceC931920aFX interfaceC931920aFX2 = this.b;
        if (interfaceC931920aFX2 != null && interfaceC931920aFX2.getLifeCycleOwner() != null) {
            InterfaceC931920aFX interfaceC931920aFX3 = this.b;
            if (interfaceC931920aFX3 != null && (c933440aHzLIZJ = interfaceC931920aFX3.LIZJ()) != null) {
                c933440aHzLIZJ.cl1(this.a, true);
            }
            String str2 = this.d;
            StringBuilder sb = StringBuilderCache.get();
            C0APH c0aph2 = this.a;
            if (c0aph2 != null) {
                str = c0aph2.LIZJ;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append(" selected");
            C932530aGW.LIZIZ(str2, StringBuilderCache.release(sb));
        }
        InterfaceC931920aFX interfaceC931920aFX4 = this.b;
        if (interfaceC931920aFX4 != null && (liveTabFeedCommonViewModelLIZ2 = interfaceC931920aFX4.LIZ()) != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZ2.n) != null) {
            mutableLiveData2.setValue(new Pair<>(this.c, Integer.valueOf(getAdapterPosition())));
        }
        InterfaceC931920aFX interfaceC931920aFX5 = this.b;
        if (interfaceC931920aFX5 != null && (liveTabFeedCommonViewModelLIZ = interfaceC931920aFX5.LIZ()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZ.A) != null && (liveMultiTabScene = this.c) != null) {
            int i = C932050aFk.LIZ[liveMultiTabScene.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    mutableLiveData.setValue(RevisitAreaBizTag.TOP_BAR);
                    return;
                }
                return;
            }
            mutableLiveData.setValue(RevisitAreaBizTag.REVISIT_MULTI_TAB);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0aFj] */
    public C932030aFi(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.d = "MainLiveMultiTabCommonVH";
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o_i_res_0x7f0a65fc);
        this.g = new Runnable() { // from class: X.0aFj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String moduleName;
                C932030aFi c932030aFi = this.a;
                C0APH c0aph = c932030aFi.a;
                if (c0aph != null) {
                    LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
                    int adapterPosition = c932030aFi.getAdapterPosition();
                    LiveMultiTabScene liveMultiTabScene = c932030aFi.c;
                    if (liveMultiTabScene == null || (moduleName = liveMultiTabScene.getModuleName()) == null) {
                        moduleName = "";
                    }
                    LiveChannelLogger.LJIIIZ(c0aph, adapterPosition, moduleName);
                }
            }
        };
    }

    @Override // X.AbstractC932020aFh
    public final void h2(C0APH selectedTab) {
        boolean z;
        Intrinsics.checkNotNullParameter(selectedTab, "selectedTab");
        C0APH c0aph = this.a;
        if (c0aph != null && selectedTab.LIZ == c0aph.LIZ && this.itemView.isSelected()) {
            return;
        }
        C0APH c0aph2 = this.a;
        if ((c0aph2 != null && selectedTab.LIZ == c0aph2.LIZ) || this.itemView.isSelected()) {
            C0APH c0aph3 = this.a;
            if (c0aph3 != null && selectedTab.LIZ == c0aph3.LIZ) {
                z = true;
            } else {
                z = false;
            }
            String str = null;
            if (z) {
                this.itemView.setSelected(true);
                DuxTextView duxTextView = this.e;
                if (duxTextView != null) {
                    duxTextView.setTextAppearance(R.style.__res_0x7f120956);
                    duxTextView.setBackgroundResource(R.drawable.__res_0x7f0844cc);
                }
                String str2 = this.d;
                StringBuilder sb = StringBuilderCache.get();
                C0APH c0aph4 = this.a;
                if (c0aph4 != null) {
                    str = c0aph4.LIZJ;
                }
                sb.append(str);
                sb.append(" selected, change to selected item style.");
                C932530aGW.LIZIZ(str2, StringBuilderCache.release(sb));
                return;
            }
            if (!this.itemView.isSelected()) {
                return;
            }
            this.itemView.setSelected(false);
            DuxTextView duxTextView2 = this.e;
            if (duxTextView2 != null) {
                duxTextView2.setTextAppearance(R.style.__res_0x7f120957);
                duxTextView2.setBackgroundResource(R.drawable.__res_0x7f0844cd);
            }
            String str3 = this.d;
            StringBuilder sb2 = StringBuilderCache.get();
            C0APH c0aph5 = this.a;
            if (c0aph5 != null) {
                str = c0aph5.LIZJ;
            }
            sb2.append(str);
            sb2.append(" selected before, change unselected item style.");
            C932530aGW.LIZIZ(str3, StringBuilderCache.release(sb2));
        }
    }
}
