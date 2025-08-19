package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0bNv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975560bNv implements C1BPF {
    public static final C975560bNv LIZ = new C975560bNv();

    @Override // X.C1BPF
    public final void onResult(boolean z) {
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Bottom2TabReplace] onLoginOrOutHotSwitchListener isHotSwitch ");
        sb.append(z);
        c806920VeJ.LIZLLL("TabEdit", StringBuilderCache.release(sb));
        int i = !z ? 1 : 0;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("error_code", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hp_tab_reload_after_account_change", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.edit.mob.Bottom2TabReplaceCheckHelper", "com.ss.android.ugc.aweme.homepage.edit.mob.Bottom2TabReplaceCheckHelper", "checkAfterAccountSwitch", "(II)V", ProfileManager.VERSION);
    }
}
