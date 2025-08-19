package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.group.impl.common.ui.dialog.permission.GroupPermissionBottomSheetDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.095c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23565095c {
    public static void LIZ(FragmentActivity activity, FragmentManager fm, AbstractC399120Fe7 controller) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(controller, "controller");
        GroupPermissionBottomSheetDialog groupPermissionBottomSheetDialog = new GroupPermissionBottomSheetDialog();
        String key = String.valueOf(groupPermissionBottomSheetDialog.hashCode());
        Bundle bundle = new Bundle();
        bundle.putString("key_params", key);
        groupPermissionBottomSheetDialog.setArguments(bundle);
        C23566095d c23566095d = (C23566095d) ViewModelProviders.of(activity).get(C23566095d.class);
        c23566095d.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        c23566095d.a.put(key, controller);
        groupPermissionBottomSheetDialog.show(fm, "GroupSelectBottomSheetDialog");
    }
}
