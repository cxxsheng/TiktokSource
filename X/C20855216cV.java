package X;

import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.SearchPopInfo;
import com.ss.android.ugc.aweme.framework.pop.mix.GeneralSearchTrigger;
import com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService;
import com.ss.android.ugc.aweme.search.api.appwidget.SearchWidgetKevaHelper;
import com.ss.android.ugc.aweme.search.mob.pop.SearchPopDismissEvent;
import com.ss.android.ugc.aweme.search.mob.pop.SearchPopShowFailedEvent;
import com.ss.android.ugc.aweme.search.widget.service.DySearchWidgetServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16cV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20855216cV extends SimpleCustomPopViewTask {
    public final String a;
    public final Trigger b;
    public final Lazy c;

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    public final SearchPopInfo LJFF() {
        return (SearchPopInfo) this.c.getValue();
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        long j;
        int iIntValue;
        String popName;
        String popName2;
        String popName3;
        String popName4;
        Intrinsics.checkNotNullParameter(context, "context");
        if (LJFF() == null) {
            return false;
        }
        if (!C1168060gOP.LIZ(context.LIZ).LJIIJJI()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("popName=");
            SearchPopInfo searchPopInfoLJFF = LJFF();
            if (searchPopInfoLJFF != null) {
                popName4 = searchPopInfoLJFF.getPopName();
            } else {
                popName4 = null;
            }
            sb.append(popName4);
            sb.append(": canShowBySync, shouldShowLightGuideWidget == false");
            LJI(null, StringBuilderCache.release(sb));
            return false;
        }
        if (!C161300cq.LIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("popName=");
            SearchPopInfo searchPopInfoLJFF2 = LJFF();
            if (searchPopInfoLJFF2 != null) {
                popName3 = searchPopInfoLJFF2.getPopName();
            } else {
                popName3 = null;
            }
            sb2.append(popName3);
            sb2.append(": canShowBySync, SearchWidgetLightGuideExperiment == false");
            LJI(null, StringBuilderCache.release(sb2));
            return false;
        }
        C19591911eE c19591911eE = C898930Z8e.LIZ;
        if (Intrinsics.areEqual("popup", "light_guide")) {
            j = SearchWidgetKevaHelper.LIZ().getLong("widget_frequency_last_request_time_for_popup", 0L);
        } else {
            j = SearchWidgetKevaHelper.LIZ().getLong("widget_frequency_last_request_time_for_light_guide", 0L);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Integer numLIZJ = C898930Z8e.LIZ.LIZJ();
        if (numLIZJ != null) {
            iIntValue = numLIZJ.intValue();
        } else {
            iIntValue = 0;
        }
        if (jCurrentTimeMillis - j > iIntValue * 1000) {
            ISearchWidgetService iSearchWidgetServiceLIZ = DySearchWidgetServiceImpl.LIZ();
            if (iSearchWidgetServiceLIZ == null || !iSearchWidgetServiceLIZ.isAppWidgetInstalled()) {
                return true;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("popName=");
            SearchPopInfo searchPopInfoLJFF3 = LJFF();
            if (searchPopInfoLJFF3 != null) {
                popName2 = searchPopInfoLJFF3.getPopName();
            } else {
                popName2 = null;
            }
            sb3.append(popName2);
            sb3.append(": canShowBySync, checkAppWidgetInstalled == true");
            LJI(null, StringBuilderCache.release(sb3));
            return false;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("popName=");
        SearchPopInfo searchPopInfoLJFF4 = LJFF();
        if (searchPopInfoLJFF4 != null) {
            popName = searchPopInfoLJFF4.getPopName();
        } else {
            popName = null;
        }
        sb4.append(popName);
        sb4.append(": canShowBySync, isAllowRequestFrequencyApi == false");
        LJI(null, StringBuilderCache.release(sb4));
        return false;
    }

    public C20855216cV(GeneralSearchTrigger trigger, String popName) {
        Intrinsics.checkNotNullParameter(popName, "popName");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.a = popName;
        this.b = trigger;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 215));
    }

    public final void LJI(C856600XcF c856600XcF, String str) {
        String popName;
        C1181120gjT.LIZ("SearchPopupManager_onFailed", str);
        if (c856600XcF != null) {
            c856600XcF.LIZJ();
        }
        SearchPopShowFailedEvent searchPopShowFailedEvent = new SearchPopShowFailedEvent();
        SearchPopInfo searchPopInfoLJFF = LJFF();
        if (searchPopInfoLJFF != null) {
            popName = searchPopInfoLJFF.getPopName();
        } else {
            popName = null;
        }
        searchPopShowFailedEvent.LJJI("pop_name", popName);
        searchPopShowFailedEvent.LJJJJI(this.b.getTag());
        searchPopShowFailedEvent.LJJI("error_msg", str);
        searchPopShowFailedEvent.post();
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        String popName;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        if (context.LIZJ() == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("popName=");
            SearchPopInfo searchPopInfoLJFF = LJFF();
            if (searchPopInfoLJFF != null) {
                popName = searchPopInfoLJFF.getPopName();
            } else {
                popName = null;
            }
            sb.append(popName);
            sb.append(": showPopView, activity|fragment == null");
            LJI(wrapper, StringBuilderCache.release(sb));
        }
    }

    @Override // X.AbstractC856610XcG
    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        String popName = null;
        if (toState == PopViewState.ON_DISMISSED) {
            SearchPopDismissEvent searchPopDismissEvent = new SearchPopDismissEvent();
            SearchPopInfo searchPopInfoLJFF = LJFF();
            if (searchPopInfoLJFF != null) {
                popName = searchPopInfoLJFF.getPopName();
            }
            searchPopDismissEvent.LJJI("pop_name", popName);
            String trigger = this.b.getTag();
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            searchPopDismissEvent.LJJI("trigger", trigger);
            searchPopDismissEvent.post();
            return;
        }
        if (toState != PopViewState.ON_IGNORED) {
            return;
        }
        SearchPopShowFailedEvent searchPopShowFailedEvent = new SearchPopShowFailedEvent();
        SearchPopInfo searchPopInfoLJFF2 = LJFF();
        if (searchPopInfoLJFF2 != null) {
            popName = searchPopInfoLJFF2.getPopName();
        }
        searchPopShowFailedEvent.LJJI("pop_name", popName);
        searchPopShowFailedEvent.LJJJJI(this.b.getTag());
        searchPopShowFailedEvent.LJJI("error_msg", "ignored");
        searchPopShowFailedEvent.post();
    }
}
