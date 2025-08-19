package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.PopupWindow;
import com.bytedance.android.ec.host.api.ui.IECStatusView;

/* renamed from: X.0O7N, reason: invalid class name */
/* loaded from: classes7.dex */
public interface C0O7N {
    Typeface getDuxFont(Context context, String str);

    IECStatusView getStatusView(Context context);

    PopupWindow showDuxPopover(Activity activity, View view, Bundle bundle);

    void showToast(Context context, String str, boolean z, boolean z2);
}
