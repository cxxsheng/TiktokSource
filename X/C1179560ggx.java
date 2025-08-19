package X;

import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiClassFilterOptionStruct;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiOptionStruct;
import com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0ggx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1179560ggx extends GuideSearchHeadView implements InterfaceC1181090gjQ {
    public Map<Integer, View> s;

    /* renamed from: t, reason: collision with root package name */
    public C1179570ggy f2992t;
    public boolean u;
    public FilterOption v;

    @Override // com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView
    public int getJsFilterId() {
        return R.layout.__res_0x7f0d3220;
    }

    public final boolean getPopIsShow() {
        return false;
    }

    private final ImageView getFilterIcon() {
        throw null;
    }

    private final FragmentActivity getMFragmentActivity() {
        throw null;
    }

    public final LinearLayout getFilterContainer() {
        throw null;
    }

    public final List<PoiClassFilterOptionStruct> getFilterSettings() {
        throw null;
    }

    public final DmtTextView getFilterText() {
        throw null;
    }

    public final C1179570ggy getMGuideSearchContainerAmbientHelper() {
        return this.f2992t;
    }

    public final C1180980gjF getPopWindow() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView
    public final void LJFF() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(getPopWindow());
        LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView
    public final void LJIIJ() {
        this.u = false;
        LJIILL(false, false);
        setFilterTextColor(false);
    }

    public final InterfaceC1177850geC getFixedBackgroundOfPopupWindow() {
        return new C1177600gdn(getPopWindow().LIZLLL.LJI());
    }

    public final InterfaceC1177850geC getScrollableBackgroundOfPopupWindow() {
        SmartImageView smartImageViewLJ = getPopWindow().LIZLLL.LJ();
        if (smartImageViewLJ instanceof SmartImageView) {
            final C1177810ge8 c1177810ge8 = new C1177810ge8(smartImageViewLJ);
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0gh4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1177810ge8 c1177810ge82 = c1177810ge8;
                    C1179560ggx c1179560ggx = this;
                    c1179560ggx.getClass();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c1179560ggx, new int[2]);
                    c1177810ge82.LJII = -(r1[1] + c1179560ggx.getHeight() + ((int) C938603ev.LIZ(20)));
                }
            });
            addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0gh2
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    C1177810ge8 c1177810ge82 = c1177810ge8;
                    this.getClass();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
                    c1177810ge82.LJII = -(r1[1] + view.getHeight() + ((int) C938603ev.LIZ(20)));
                    this.removeOnAttachStateChangeListener(this);
                }
            });
            return c1177810ge8;
        }
        return null;
    }

    private final FilterOption getFilterOption() {
        PoiClassFilterOptionStruct next;
        List<PoiOptionStruct> list;
        FilterOption filterOption = new FilterOption("0", "0", "");
        Iterator<PoiClassFilterOptionStruct> it = getFilterSettings().iterator();
        while (it.hasNext() && (list = (next = it.next()).optionStructList) != null) {
            for (PoiOptionStruct poiOptionStruct : list) {
                if (poiOptionStruct.isSelected) {
                    String str = next.name;
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    String str3 = poiOptionStruct.value;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    filterOption.putOption(str, str2);
                }
            }
        }
        return filterOption;
    }

    public final void setMGuideSearchContainerAmbientHelper(C1179570ggy c1179570ggy) {
        this.f2992t = c1179570ggy;
    }

    @Override // com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView
    public final View LIZJ(int i) {
        if (this.s == null) {
            this.s = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.s).get(Integer.valueOf(R.id.recycler_view));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.recycler_view);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.s.put(Integer.valueOf(R.id.recycler_view), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.GuideSearchWithFilterHeadView", "com_ss_android_ugc_aweme_discover_widget_GuideSearchWithFilterHeadView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setFilterTextColor(boolean z) {
        C1179570ggy c1179570ggy = this.f2992t;
        if (C0ZDO.LIZ(getMFragmentActivity()) && c1179570ggy != null) {
            c1179570ggy.LIZJ(z, this.u);
        } else if (!z && !this.u) {
            getFilterText().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198));
        } else {
            getFilterText().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
        }
    }

    @Override // X.InterfaceC1181090gjQ
    public final void LIZIZ(PoiOptionStruct struct) {
        String str;
        String str2;
        SearchCommonMobParam searchCommonMobParamLIZ;
        List<PoiOptionStruct> list;
        List<PoiOptionStruct> list2;
        Intrinsics.checkNotNullParameter(struct, "struct");
        struct.isSelected = true;
        int i = struct.type;
        if (i >= 0 && i < getFilterSettings().size() && (list2 = getFilterSettings().get(i).optionStructList) != null) {
            for (PoiOptionStruct poiOptionStruct : list2) {
                if (!Intrinsics.areEqual(poiOptionStruct.value, struct.value)) {
                    poiOptionStruct.isSelected = false;
                }
            }
        }
        getPopWindow().LJFF(getFilterSettings());
        this.u = false;
        Iterator<PoiClassFilterOptionStruct> it = getFilterSettings().iterator();
        loop1: while (true) {
            if (!it.hasNext() || (list = it.next().optionStructList) == null) {
                break;
            }
            for (PoiOptionStruct poiOptionStruct2 : list) {
                if (!poiOptionStruct2.isDefault && poiOptionStruct2.isSelected) {
                    this.u = true;
                    break loop1;
                }
            }
        }
        LJIILL(this.u, true);
        this.v = getFilterOption();
        int i2 = struct.type;
        String str3 = "";
        if (i2 < 0 || i2 >= getFilterSettings().size() || (str = getFilterSettings().get(i2).logName) == null) {
            str = "";
        }
        String str4 = struct.logValue;
        if (str4 != null) {
            str3 = str4;
        }
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("search_type", getSearchLabel());
        eventMapBuilder.appendParam("search_keyword", getOriginalKeyword());
        if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) != null) {
            str2 = searchCommonMobParamLIZ.LIZ;
        } else {
            str2 = null;
        }
        eventMapBuilder.appendParam("search_id", str2);
        eventMapBuilder.appendParam("filter_type", str);
        eventMapBuilder.appendParam("filter_option", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("choose_search_filter", C16EO.LJJJJLL(eventMapBuilder.builder()), "com.ss.android.ugc.aweme.discover.widget.GuideSearchWithFilterHeadView", "com.ss.android.ugc.aweme.discover.widget.GuideSearchWithFilterHeadView", "mobChooseFilterEvent", "(Lcom/ss/android/ugc/aweme/discover/model/globaldoodle/PoiOptionStruct;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView
    public final void LJI(GuideSearchWord word, GuideSearchWordsExtra guideSearchWordsExtra) {
        Intrinsics.checkNotNullParameter(word, "word");
        InterfaceC1179700ghB itemClickListener = getItemClickListener();
        if (itemClickListener != null) {
            itemClickListener.Cl(word, guideSearchWordsExtra, this.v);
        }
    }

    public final void LJIILL(boolean z, boolean z2) {
        C1179570ggy c1179570ggy = this.f2992t;
        if (C0ZDO.LIZ(getMFragmentActivity()) && c1179570ggy != null) {
            c1179570ggy.LIZIZ(z, z2);
            return;
        }
        if (z2) {
            if (z) {
                getFilterIcon().setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f085626));
                return;
            } else {
                getFilterIcon().setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f085620));
                return;
            }
        }
        if (z) {
            getFilterIcon().setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f085626));
        } else {
            getFilterIcon().setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f085623));
        }
    }
}
