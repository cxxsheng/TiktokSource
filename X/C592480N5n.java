package X;

import android.content.Context;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.TabList;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.TabListBffData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N5n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592480N5n {
    public final C592500N5p LIZ;

    public C592480N5n(C592500N5p viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
    }

    public static int LIZ(Context context) {
        int iIntValue;
        TabList lynxData;
        Integer defaultTabHeaderHeight;
        Intrinsics.checkNotNullParameter(context, "context");
        TabListBffData tabListBffData = C592530N5s.LIZJ;
        if (tabListBffData != null && (lynxData = tabListBffData.getLynxData()) != null && (defaultTabHeaderHeight = lynxData.getDefaultTabHeaderHeight()) != null) {
            iIntValue = defaultTabHeaderHeight.intValue();
        } else {
            iIntValue = 0;
        }
        return ECDensityUtil.INSTANCE.getDp(Integer.valueOf(iIntValue)) + UIUtils.getStatusBarHeight(context);
    }
}
