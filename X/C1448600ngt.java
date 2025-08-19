package X;

import android.content.Context;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ngt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1448600ngt {
    public final Context LIZ;

    public C1448600ngt(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    public final String LIZ(CategoryNode category) {
        boolean z;
        Intrinsics.checkNotNullParameter(category, "category");
        List<String> list = category.categoryAppAndroid;
        if (list != null) {
            for (String packageName : list) {
                Intrinsics.checkNotNull(packageName);
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                boolean z2 = true;
                boolean z3 = false;
                if (StringsKt__StringsKt.trim((CharSequence) packageName).toString().length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(this.LIZ.getPackageManager(), packageName, 1);
                    } catch (PackageManager.NameNotFoundException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.cat.api.ins19", "isins3", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                        z2 = false;
                    }
                    z3 = z2;
                }
                if (z3) {
                    return packageName;
                }
            }
            return null;
        }
        return null;
    }
}
