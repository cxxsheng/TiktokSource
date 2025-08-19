package X;

import android.content.res.Resources;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M93, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M93 {
    public static C0M98 LIZ() throws Resources.NotFoundException {
        String name = C0M9X.LIZ().getResources().getString(R.string.__res_0x7f118c7e);
        Intrinsics.checkNotNullParameter(name, "name");
        return new C0M98(name, BuiltInMaterialType.ALL);
    }

    public static C0M98 LIZIZ() throws Resources.NotFoundException {
        String name = C0M9X.LIZ().getResources().getString(R.string.__res_0x7f118c7f);
        Intrinsics.checkNotNullParameter(name, "name");
        return new C0M98(name, BuiltInMaterialType.IMAGE);
    }

    public static C0M98 LIZJ() throws Resources.NotFoundException {
        String name = C0M9X.LIZ().getResources().getString(R.string.__res_0x7f118c80);
        Intrinsics.checkNotNullParameter(name, "name");
        return new C0M98(name, BuiltInMaterialType.VIDEO);
    }
}
