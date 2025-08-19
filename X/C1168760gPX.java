package X;

import Y.ACallableS121S0200000_26;
import android.app.Activity;
import bolts.Task;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.tasks.ThreadType;
import com.ss.android.ugc.aweme.search.tasks.When;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import kotlin.Unit;

/* renamed from: X.0gPX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168760gPX extends AbstractC1169740gR7<Unit> {
    public SearchEnterParam e;

    @Override // X.InterfaceCallableC1169830gRG
    public final String id() {
        return "SearchAnnieXCardTask";
    }

    @Override // X.InterfaceCallableC1169830gRG
    public final When LIZIZ() {
        return When.SEARCH_PAGE_BOOT_START;
    }

    @Override // X.InterfaceCallableC1169830gRG
    public final ThreadType thread() {
        return ThreadType.UI_THREAD;
    }

    @Override // X.AbstractC1169740gR7
    public final Unit LJFF() {
        Activity activity;
        SearchEnterParam searchEnterParam;
        InterfaceC1168880gPj interfaceC1168880gPj;
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq#AnnieXCardTask");
        }
        try {
            C1168910gPm c1168910gPm = this.a;
            if (c1168910gPm != null && (interfaceC1168880gPj = c1168910gPm.LIZ) != null) {
                activity = interfaceC1168880gPj.getActivity();
            } else {
                activity = null;
            }
            if ((activity instanceof SearchResultActivity) && (searchEnterParam = this.e) != null && C1168060gOP.LIZIZ(searchEnterParam).LJFF().LIZ) {
                Task.callInBackground(new ACallableS121S0200000_26(activity, searchEnterParam, 16));
            }
            return Unit.INSTANCE;
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq#AnnieXCardTask");
            }
        }
    }
}
