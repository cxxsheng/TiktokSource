package X;

import android.content.Context;
import com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncConfigKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uTa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709430uTa implements InterfaceC1709380uTV {
    public final InterfaceC1728110uxi a;
    public final boolean b;
    public final boolean c;
    public final Function1<SessionInfo, Boolean> d;
    public final Function3<Context, List<String>, SessionInfo, String> e;
    public final Function1<SessionInfo, Boolean> f;

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.a.LJI();
    }

    public C1709430uTa(InterfaceC1728110uxi ripsContext, Function1 enableMultiSelectReport, Function3 shareMergeTitle, Function1 canShowMsgPublish, int i) {
        boolean z;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = (i & 4) != 0;
        enableMultiSelectReport = (i & 8) != 0 ? AFLambdaS392S0000000_34.get$arr$(88) : enableMultiSelectReport;
        shareMergeTitle = (i & 16) != 0 ? MultiChooseFuncConfigKt.LIZ : shareMergeTitle;
        canShowMsgPublish = (i & 32) != 0 ? AFLambdaS392S0000000_34.get$arr$(89) : canShowMsgPublish;
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(enableMultiSelectReport, "enableMultiSelectReport");
        Intrinsics.checkNotNullParameter(shareMergeTitle, "shareMergeTitle");
        Intrinsics.checkNotNullParameter(canShowMsgPublish, "canShowMsgPublish");
        this.a = ripsContext;
        this.b = z;
        this.c = z2;
        this.d = enableMultiSelectReport;
        this.e = shareMergeTitle;
        this.f = canShowMsgPublish;
    }
}
