package X;

import android.content.Context;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryExtra;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0leL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1370140leL {
    public boolean isInDouyinRegion;

    public final void setIsInDouyinRegion(boolean z) {
        this.isInDouyinRegion = z;
    }

    public final void setIsInProperRegion(boolean z) {
        this.isInDouyinRegion = z;
    }

    public final boolean isCorrectRegion(BeautyCategoryExtra extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (this.isInDouyinRegion) {
            return extra.getRegionD();
        }
        return false;
    }

    public final String getShowBeautyToast(Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getResources().getString(R.string.__res_0x7f1181fd);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
