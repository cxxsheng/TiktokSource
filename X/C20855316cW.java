package X;

import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.SearchPopInfo;
import com.ss.android.ugc.aweme.framework.pop.mix.GeneralSearchTrigger;
import com.ss.android.ugc.aweme.search.mob.pop.SearchPopDismissEvent;
import com.ss.android.ugc.aweme.search.mob.pop.SearchPopShowEvent;
import com.ss.android.ugc.aweme.search.mob.pop.SearchPopShowFailedEvent;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16cW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20855316cW extends SimpleCustomPopViewTask {
    public final String a;
    public final Trigger b;
    public final Lazy c;
    public String d;
    public Map<String, ? extends Object> e;

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    public final SearchPopInfo LJFF() {
        return (SearchPopInfo) this.c.getValue();
    }

    public C20855316cW(GeneralSearchTrigger trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.a = "common_lynx_pop";
        this.b = trigger;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 213));
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Object obj;
        String str;
        Map<String, Object> extra;
        Intrinsics.checkNotNullParameter(context, "context");
        if (LJFF() == null) {
            return false;
        }
        SearchPopInfo searchPopInfoLJFF = LJFF();
        String popName = null;
        Map<String, ? extends Object> map = null;
        if (searchPopInfoLJFF != null && (extra = searchPopInfoLJFF.getExtra()) != null) {
            obj = extra.get("schema");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        this.d = str;
        if (str != null && str.length() != 0) {
            SearchPopInfo searchPopInfoLJFF2 = LJFF();
            if (searchPopInfoLJFF2 != null) {
                map = searchPopInfoLJFF2.toMap();
            }
            this.e = map;
            return true;
        }
        SearchPopShowFailedEvent searchPopShowFailedEvent = new SearchPopShowFailedEvent();
        SearchPopInfo searchPopInfoLJFF3 = LJFF();
        if (searchPopInfoLJFF3 != null) {
            popName = searchPopInfoLJFF3.getPopName();
        }
        searchPopShowFailedEvent.LJJI("pop_name", popName);
        searchPopShowFailedEvent.LJJJJI(this.b.getTag());
        searchPopShowFailedEvent.LJJI("error_msg", "schema is empty");
        searchPopShowFailedEvent.post();
        return false;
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
        String popName;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        String str = this.d;
        if (str != null && str.length() != 0) {
            C1508530pFY.LIZ(context.LIZ, str, this.e, new InterfaceC1508510pFW() { // from class: X.16cX
                @Override // X.InterfaceC1508510pFW
                public final boolean LIZ() {
                    return true;
                }

                @Override // X.InterfaceC1508510pFW
                public final void onLoadSuccess() {
                }

                @Override // X.InterfaceC1508510pFW
                public final void onClose() {
                    String popName2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("popName=");
                    SearchPopInfo searchPopInfoLJFF = this.LIZ.LJFF();
                    if (searchPopInfoLJFF != null) {
                        popName2 = searchPopInfoLJFF.getPopName();
                    } else {
                        popName2 = null;
                    }
                    sb.append(popName2);
                    sb.append(": openSchemaWithSearchQueue dismiss");
                    C1181120gjT.LIZ("SearchPopupManager_onDismissed", StringBuilderCache.release(sb));
                    wrapper.LIZIZ();
                }

                @Override // X.InterfaceC1508510pFW
                public final void onOpen() {
                    String popName2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("popName=");
                    SearchPopInfo searchPopInfoLJFF = this.LIZ.LJFF();
                    String popName3 = null;
                    if (searchPopInfoLJFF != null) {
                        popName2 = searchPopInfoLJFF.getPopName();
                    } else {
                        popName2 = null;
                    }
                    sb.append(popName2);
                    sb.append(": openSchemaWithSearchQueue onOpen");
                    C1181120gjT.LIZ("SearchPopupManager_onShowed", StringBuilderCache.release(sb));
                    wrapper.LJ();
                    SearchPopShowEvent searchPopShowEvent = new SearchPopShowEvent();
                    String trigger = this.LIZ.b.getTag();
                    Intrinsics.checkNotNullParameter(trigger, "trigger");
                    searchPopShowEvent.LJJI("trigger", trigger);
                    SearchPopInfo searchPopInfoLJFF2 = this.LIZ.LJFF();
                    if (searchPopInfoLJFF2 != null) {
                        popName3 = searchPopInfoLJFF2.getPopName();
                    }
                    searchPopShowEvent.LJJI("pop_name", popName3);
                    searchPopShowEvent.post();
                }

                @Override // X.InterfaceC1508510pFW
                public final void onFailed(String str2) {
                    String popName2;
                    C20855316cW c20855316cW = this.LIZ;
                    C856600XcF c856600XcF = wrapper;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("popName=");
                    SearchPopInfo searchPopInfoLJFF = this.LIZ.LJFF();
                    if (searchPopInfoLJFF != null) {
                        popName2 = searchPopInfoLJFF.getPopName();
                    } else {
                        popName2 = null;
                    }
                    sb.append(popName2);
                    sb.append(": openSchemaWithSearchQueue onFailed, ");
                    sb.append(str2);
                    c20855316cW.LJI(c856600XcF, StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC1508510pFW
                public final void onLoadFailed(Throwable throwable) {
                    String popName2;
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    C20855316cW c20855316cW = this.LIZ;
                    C856600XcF c856600XcF = wrapper;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("popName=");
                    SearchPopInfo searchPopInfoLJFF = this.LIZ.LJFF();
                    if (searchPopInfoLJFF != null) {
                        popName2 = searchPopInfoLJFF.getPopName();
                    } else {
                        popName2 = null;
                    }
                    sb.append(popName2);
                    sb.append(": openSchemaWithSearchQueue onLoadFailed, ");
                    sb.append(throwable);
                    c20855316cW.LJI(c856600XcF, StringBuilderCache.release(sb));
                }
            });
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("popName=");
        SearchPopInfo searchPopInfoLJFF = LJFF();
        if (searchPopInfoLJFF != null) {
            popName = searchPopInfoLJFF.getPopName();
        } else {
            popName = null;
        }
        sb.append(popName);
        sb.append(": showPopView, url is empty");
        LJI(wrapper, StringBuilderCache.release(sb));
    }
}
