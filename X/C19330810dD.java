package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ThirdApkUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10dD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19330810dD {
    public static List LIZ(Context context) {
        Drawable drawableLIZ;
        Drawable drawableLIZ2;
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        if (ThirdApkUtils.isAppInstall(context, "com.tencent.mm") && (drawableLIZ2 = C1877280yqJ.LIZ(context, R.drawable.__res_0x7f0815fc)) != null) {
            String string = context.getResources().getString(R.string.__res_0x7f111ea1);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            arrayList.add(new C0BH0(drawableLIZ2, "wechat", "com.tencent.mm", string));
        }
        if (ThirdApkUtils.isAppInstall(context, "com.tencent.mobileqq") && (drawableLIZ = C1877280yqJ.LIZ(context, R.drawable.__res_0x7f0815fb)) != null) {
            String string2 = context.getResources().getString(R.string.__res_0x7f111ea0);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            arrayList.add(new C0BH0(drawableLIZ, "qq", "com.tencent.mobileqq", string2));
        }
        return arrayList;
    }
}
