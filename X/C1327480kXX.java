package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager;
import com.ss.android.ugc.aweme.profile.guide.flow.ProfileTabGuideFillManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kXX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327480kXX implements InterfaceC1327330kXI {
    public final String LIZ;
    public String LIZIZ = "";

    @Override // X.InterfaceC1327330kXI
    public final String getEnterFrom() {
        return "personal_homepage";
    }

    @Override // X.InterfaceC1327330kXI
    public final String getEnterMethod() {
        return "homepage_task_card";
    }

    @Override // X.InterfaceC1327330kXI
    public final String LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1327330kXI
    public final String getTag() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1327330kXI
    public final AbsGuideFillFlowManager LIZIZ() {
        return new ProfileTabGuideFillManager(this);
    }

    @Override // X.InterfaceC1327330kXI
    public final void LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public C1327480kXX(String str) {
        this.LIZ = str;
    }

    @Override // X.InterfaceC1327330kXI
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.LIZJ() == null) {
            return false;
        }
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        Intrinsics.checkNotNull(fragmentActivityLIZJ);
        c565630M0g.getClass();
        return Intrinsics.areEqual(C565630M0g.LIZ(fragmentActivityLIZJ).j, "USER");
    }
}
