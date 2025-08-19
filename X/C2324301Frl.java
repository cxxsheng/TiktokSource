package X;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate.SystemWaitDelegate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Frl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324301Frl extends AbstractC2294651El2<C2325371FtU, C2324291Frk> {
    public final InterfaceC1094920eUR LIZ;

    @Override // X.AbstractC2294651El2
    public final boolean LIZIZ(int i) {
        return i == 11;
    }

    @Override // X.AbstractC2294651El2
    public final int LIZ(InterfaceC1101290eei data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return 11;
    }

    public C2324301Frl(SystemWaitDelegate ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LIZ = ability;
    }

    @Override // X.AbstractC2294651El2
    public final C2324291Frk LIZJ(ViewGroup parent) {
        Activity activity;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return new C2324291Frk(this, C19281310Oq.LIZIZ(activity, R.layout.__res_0x7f0d0778, context2, parent));
    }
}
