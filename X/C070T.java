package X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.live.base.model.user.IBaseUser;

/* renamed from: X.070T, reason: invalid class name */
/* loaded from: classes34.dex */
public interface C070T {
    C18341070e LIZ(Activity activity, String str, String str2, IBaseUser iBaseUser, long j, boolean z);

    void LIZIZ(IBaseUser iBaseUser, boolean z);

    C070W LIZJ();

    boolean LIZLLL(Integer num, String str);

    void showManagePoiDialog(Context context, boolean z, long j, DialogInterface.OnDismissListener onDismissListener);

    void showPoiInfoDialogForAudience(Context context, String str, String str2, String str3);
}
