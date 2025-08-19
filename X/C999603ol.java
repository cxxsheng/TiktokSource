package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.tab.ui.bottom.MainBottomTabViewNew;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03ol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C999603ol implements InterfaceC918303be {
    public final MainBottomTabViewNew a;
    public final Map<String, C951803h3> b;
    public String c;
    public final C999503ok d;

    @Override // X.InterfaceC918303be
    public final boolean KK0() {
        C951803h3 c951803h3 = this.a.e;
        if (c951803h3 != null && c951803h3.LIZJ != null) {
            return true;
        }
        return false;
    }

    public final void LIZ() {
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateBottomTabCoverViewReal currentSelectTabId: ");
        sb.append(this.c);
        c2207811BMi.LIZLLL("HomepageBottomTabCoverManager", StringBuilderCache.release(sb));
        String str = this.c;
        if (str == null) {
            return;
        }
        C951803h3 c951803h3 = (C951803h3) ((LinkedHashMap) this.b).get(str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateBottomTabCoverViewReal currentSelectTabId: ");
        sb2.append(this.c);
        sb2.append(", config: ");
        sb2.append(c951803h3);
        c2207811BMi.LIZLLL("HomepageBottomTabCoverManager", StringBuilderCache.release(sb2));
        this.a.LJIILIIL(c951803h3);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.03ok] */
    public C999603ol(MainBottomTabViewNew bottomTabView) {
        Intrinsics.checkNotNullParameter(bottomTabView, "bottomTabView");
        this.a = bottomTabView;
        this.b = new LinkedHashMap();
        this.d = new InterfaceC1234520i7b() { // from class: X.03ok
            /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x007f  */
            @Override // X.InterfaceC1234520i7b
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJLLLLLL(java.lang.String r6, X.C14ED r7) {
                /*
                    r5 = this;
                    java.lang.String r0 = "tabId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "otherTabChangeInfo"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    X.03ol r4 = r5.a
                    java.lang.String r1 = r7.LIZLLL
                    java.lang.String r0 = "root"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    java.lang.String r1 = "homepage_home"
                    r3 = 0
                    if (r0 != 0) goto L58
                    com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
                    if (r0 == 0) goto L56
                    java.lang.String r0 = r0.currentShowTab()
                L23:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                    if (r0 != 0) goto L58
                    com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
                    if (r0 == 0) goto L7f
                    java.lang.String r6 = r0.currentShowTab()
                L33:
                    r4.c = r6
                    X.1BMi r2 = X.C2207811BMi.LIZIZ
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "onChange currentSelectTabId: "
                    r1.append(r0)
                    X.03ol r0 = r5.a
                    java.lang.String r0 = r0.c
                    r1.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "HomepageBottomTabCoverManager"
                    r2.LIZLLL(r0, r1)
                    X.03ol r0 = r5.a
                    r0.LIZ()
                    return
                L56:
                    r0 = r3
                    goto L23
                L58:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
                    r2 = 1
                    if (r0 == 0) goto L6a
                    com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
                    if (r0 == 0) goto L7f
                    java.lang.String r6 = r0.currentShowTab(r2)
                    goto L33
                L6a:
                    java.lang.String r0 = "homepage_hot_container"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
                    if (r0 == 0) goto L33
                    com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
                    if (r1 == 0) goto L7f
                    int r0 = r7.LIZ
                    java.lang.String r6 = r1.getTabId(r0, r2)
                    goto L33
                L7f:
                    r6 = r3
                    goto L33
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C999503ok.LJLLLLLL(java.lang.String, X.14ED):void");
            }
        };
    }

    @Override // X.InterfaceC918303be
    public final void KY(C951803h3 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChange config: ");
        sb.append(config);
        c2207811BMi.LIZLLL("HomepageBottomTabCoverManager", StringBuilderCache.release(sb));
        this.b.put(config.LIZIZ, config);
        LIZ();
    }
}
