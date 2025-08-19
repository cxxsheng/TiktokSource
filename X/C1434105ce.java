package X;

import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.root.group.creategroup.CreateNewGroupInputBottomSheetDialog;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05ce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1434105ce {
    public static void LIZ(FragmentActivity fragmentActivity, String str, String str2, String str3, String str4, String str5, String str6, boolean z, HashMap map, Function1 function1) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        if (fragmentActivity.getSupportFragmentManager().findFragmentByTag("CreateNewGroupInputBottomSheetDialog") == null) {
            CreateNewGroupInputBottomSheetDialog createNewGroupInputBottomSheetDialog = new CreateNewGroupInputBottomSheetDialog();
            Bundle bundle = new Bundle();
            bundle.putString("KEY_ENTER_FROM", str);
            bundle.putString("key_enter_method", str2);
            bundle.putBoolean("KEY_NEED_ENTER_CHAT", z);
            bundle.putSerializable("KEY_MOB_EXTRA", map);
            bundle.putString("KEY_HINT", str3);
            bundle.putString("key_positive_btn_des", str4);
            bundle.putString("key_negative_btn_des", str5);
            bundle.putString("key_group_create_source", str6);
            createNewGroupInputBottomSheetDialog.setArguments(bundle);
            createNewGroupInputBottomSheetDialog.setCallback(function1);
            createNewGroupInputBottomSheetDialog.show(fragmentActivity.getSupportFragmentManager(), "CreateNewGroupInputBottomSheetDialog");
            return;
        }
        Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("CreateNewGroupInputBottomSheetDialog");
        Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
        DialogFragment dialogFragment = (DialogFragment) fragmentFindFragmentByTag;
        if (dialogFragment.isVisible() || dialogFragment.isAdded()) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("KEY_ENTER_FROM", str);
        bundle2.putString("key_enter_method", str2);
        bundle2.putBoolean("KEY_NEED_ENTER_CHAT", z);
        bundle2.putSerializable("KEY_MOB_EXTRA", map);
        bundle2.putString("KEY_HINT", str3);
        bundle2.putString("key_positive_btn_des", str4);
        bundle2.putString("key_negative_btn_des", str5);
        bundle2.putString("key_group_create_source", str6);
        dialogFragment.setArguments(bundle2);
        dialogFragment.show(fragmentActivity.getSupportFragmentManager(), "CreateNewGroupInputBottomSheetDialog");
    }
}
