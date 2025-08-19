package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.SearchPopInfo;
import com.ss.android.ugc.aweme.framework.pop.mix.GeneralSearchTrigger;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.search.mob.pop.SearchPopDismissEvent;
import com.ss.android.ugc.aweme.search.mob.pop.SearchPopShowEvent;
import com.ss.android.ugc.aweme.search.mob.pop.SearchPopShowFailedEvent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16cU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20855116cU extends SimpleCustomPopViewTask {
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

    public C20855116cU(GeneralSearchTrigger trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.a = "location_pop";
        this.b = trigger;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 212));
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        String popName;
        Intrinsics.checkNotNullParameter(context, "context");
        if (LJFF() == null) {
            return false;
        }
        if (SimpleLocationHelper.Companion.isLocationEnabled()) {
            SearchPopShowFailedEvent searchPopShowFailedEvent = new SearchPopShowFailedEvent();
            SearchPopInfo searchPopInfoLJFF = LJFF();
            if (searchPopInfoLJFF != null) {
                popName = searchPopInfoLJFF.getPopName();
            } else {
                popName = null;
            }
            searchPopShowFailedEvent.LJJI("pop_name", popName);
            searchPopShowFailedEvent.LJJJJI(this.b.getTag());
            searchPopShowFailedEvent.LJJI("error_msg", "location enabled");
            searchPopShowFailedEvent.post();
            return false;
        }
        return true;
    }

    public final void LJI(C856600XcF c856600XcF, String str) {
        String popName;
        C1181120gjT.LIZ("SearchPopupManager_onFailed", str);
        c856600XcF.LIZJ();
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

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, final C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        Fragment fragmentLJ = context.LJ();
        String popName = null;
        if (fragmentActivityLIZJ != null && fragmentLJ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a);
            sb.append("extra_context");
            C883850Yf6 c883850Yf6 = (C883850Yf6) PopViewManager.LIZLLL(StringBuilderCache.release(sb));
            if (c883850Yf6 == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("popName=");
                SearchPopInfo searchPopInfoLJFF = LJFF();
                if (searchPopInfoLJFF != null) {
                    popName = searchPopInfoLJFF.getPopName();
                }
                sb2.append(popName);
                sb2.append(": showPopView, requestLocationContext == null");
                LJI(wrapper, StringBuilderCache.release(sb2));
                return;
            }
            C884210Yfg.LIZ(fragmentActivityLIZJ, fragmentLJ, c883850Yf6.LIZ, c883850Yf6.LIZIZ, c883850Yf6.LIZJ, c883850Yf6.LIZLLL, c883850Yf6.LJ, c883850Yf6.LJFF, c883850Yf6.LJI, c883850Yf6.LJII, new InterfaceC884440Yg3() { // from class: X.16cT
                @Override // X.InterfaceC884440Yg3
                public final void LIZJ() {
                    String popName2;
                    C20855116cU c20855116cU = this.LIZ;
                    C856600XcF c856600XcF = wrapper;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("popName=");
                    SearchPopInfo searchPopInfoLJFF2 = this.LIZ.LJFF();
                    if (searchPopInfoLJFF2 != null) {
                        popName2 = searchPopInfoLJFF2.getPopName();
                    } else {
                        popName2 = null;
                    }
                    sb3.append(popName2);
                    sb3.append(": requestLocation hasGranted");
                    c20855116cU.LJI(c856600XcF, StringBuilderCache.release(sb3));
                }

                @Override // X.InterfaceC884440Yg3
                public final void onPermissionGranted() {
                    String popName2;
                    C20855116cU c20855116cU = this.LIZ;
                    C856600XcF c856600XcF = wrapper;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("popName=");
                    SearchPopInfo searchPopInfoLJFF2 = this.LIZ.LJFF();
                    if (searchPopInfoLJFF2 != null) {
                        popName2 = searchPopInfoLJFF2.getPopName();
                    } else {
                        popName2 = null;
                    }
                    sb3.append(popName2);
                    sb3.append(": requestLocation onPermissionGranted");
                    String strRelease = StringBuilderCache.release(sb3);
                    c20855116cU.getClass();
                    C1181120gjT.LIZ("SearchPopupManager_onDismissed", strRelease);
                    c856600XcF.LIZIZ();
                }

                @Override // X.InterfaceC884440Yg3
                public final void LIZIZ() {
                    String popName2;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("popName=");
                    SearchPopInfo searchPopInfoLJFF2 = this.LIZ.LJFF();
                    String popName3 = null;
                    if (searchPopInfoLJFF2 != null) {
                        popName2 = searchPopInfoLJFF2.getPopName();
                    } else {
                        popName2 = null;
                    }
                    sb3.append(popName2);
                    sb3.append(": requestLocation onShowPermission");
                    C1181120gjT.LIZ("SearchPopupManager_onShowed", StringBuilderCache.release(sb3));
                    wrapper.LJ();
                    SearchPopShowEvent searchPopShowEvent = new SearchPopShowEvent();
                    String trigger = this.LIZ.b.getTag();
                    Intrinsics.checkNotNullParameter(trigger, "trigger");
                    searchPopShowEvent.LJJI("trigger", trigger);
                    SearchPopInfo searchPopInfoLJFF3 = this.LIZ.LJFF();
                    if (searchPopInfoLJFF3 != null) {
                        popName3 = searchPopInfoLJFF3.getPopName();
                    }
                    searchPopShowEvent.LJJI("pop_name", popName3);
                    searchPopShowEvent.post();
                }

                @Override // X.InterfaceC884440Yg3
                public final void LIZ(int i, String errorMsg) {
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                    String popName2 = null;
                    if (i != 10000 && i != 10001) {
                        C20855116cU c20855116cU = this.LIZ;
                        C856600XcF c856600XcF = wrapper;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("popName=");
                        SearchPopInfo searchPopInfoLJFF2 = this.LIZ.LJFF();
                        if (searchPopInfoLJFF2 != null) {
                            popName2 = searchPopInfoLJFF2.getPopName();
                        }
                        sb3.append(popName2);
                        sb3.append(": requestLocation onPermissionDenied, errorCode=");
                        sb3.append(i);
                        sb3.append(", errorMsg=");
                        sb3.append(errorMsg);
                        String strRelease = StringBuilderCache.release(sb3);
                        c20855116cU.getClass();
                        C1181120gjT.LIZ("SearchPopupManager_onDismissed", strRelease);
                        c856600XcF.LIZIZ();
                        return;
                    }
                    C20855116cU c20855116cU2 = this.LIZ;
                    C856600XcF c856600XcF2 = wrapper;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("popName=");
                    SearchPopInfo searchPopInfoLJFF3 = this.LIZ.LJFF();
                    if (searchPopInfoLJFF3 != null) {
                        popName2 = searchPopInfoLJFF3.getPopName();
                    }
                    sb4.append(popName2);
                    sb4.append(": requestLocation onPermissionDenied, errorCode=");
                    sb4.append(i);
                    sb4.append(", errorMsg=");
                    sb4.append(errorMsg);
                    c20855116cU2.LJI(c856600XcF2, StringBuilderCache.release(sb4));
                }
            }, null, 2048);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("popName=");
        SearchPopInfo searchPopInfoLJFF2 = LJFF();
        if (searchPopInfoLJFF2 != null) {
            popName = searchPopInfoLJFF2.getPopName();
        }
        sb3.append(popName);
        sb3.append(": showPopView, activity|fragment == null");
        LJI(wrapper, StringBuilderCache.release(sb3));
    }
}
