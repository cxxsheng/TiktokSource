package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.android.rifle.initializer.depend.global.IRifleViewPreloadDepend;
import com.ss.android.ugc.aweme.commercialize.service.RifleAdPreloadServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03oI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C996703oI implements IRifleViewPreloadDepend {
    @Override // com.bytedance.ies.android.rifle.initializer.depend.global.IRifleViewPreloadDepend
    public final View getView(Context context, int i, ViewGroup viewGroup, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof Activity) {
            return RifleAdPreloadServiceImpl.LJ().LIZ((Activity) context, i, viewGroup, z);
        }
        return null;
    }
}
