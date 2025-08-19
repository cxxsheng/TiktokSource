package X;

import X.C03B7;
import X.InterfaceC549570LaC;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.detail.ultra.config.MobConfig$1;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LzW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565270LzW {
    public final boolean LIZ;
    public final Function1<InterfaceC549570LaC, AnalysisStayTimeFragmentComponent.IEvent> LIZIZ;
    public final Function4<InterfaceC549570LaC, C03B7, Aweme, IFeedViewHolder, Unit> LIZJ;

    public C565270LzW(boolean z, Function1 function1, Function4 appendParamsForViewHolder, int i) {
        z = (i & 1) != 0 ? false : z;
        function1 = (i & 2) != 0 ? null : function1;
        appendParamsForViewHolder = (i & 4) != 0 ? (MobConfig$1) new Function4<InterfaceC549570LaC, C03B7, Aweme, IFeedViewHolder, Unit>() { // from class: com.ss.android.ugc.aweme.detail.ultra.config.MobConfig$1
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC549570LaC interfaceC549570LaC, C03B7 c03b7, Aweme aweme, IFeedViewHolder iFeedViewHolder) {
                Intrinsics.checkNotNullParameter(interfaceC549570LaC, "<unused var>");
                Intrinsics.checkNotNullParameter(c03b7, "<unused var>");
                Intrinsics.checkNotNullParameter(iFeedViewHolder, "<unused var>");
                return Unit.INSTANCE;
            }
        } : appendParamsForViewHolder;
        Intrinsics.checkNotNullParameter(appendParamsForViewHolder, "appendParamsForViewHolder");
        this.LIZ = z;
        this.LIZIZ = function1;
        this.LIZJ = appendParamsForViewHolder;
    }
}
