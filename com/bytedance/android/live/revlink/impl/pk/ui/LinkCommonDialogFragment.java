package com.bytedance.android.live.revlink.impl.pk.ui;

import X.C1615580s2D;
import X.C20884316hC;
import Y.AObjectS39S0000000_32;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class LinkCommonDialogFragment extends LiveDialogFragment {
    public final Lazy isAnimOptEnable$delegate = LazyKt__LazyJVMKt.lazy(new AObjectS39S0000000_32(45));

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/pk/ui/LinkCommonDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LinkCommonDialogFragment";
    }

    public int getStyleRes() {
        return R.style.__res_0x7f120c0d;
    }

    private final boolean isAnimOptEnable() {
        return ((Boolean) this.isAnimOptEnable$delegate.getValue()).booleanValue();
    }

    public static final boolean isAnimOptEnable_delegate$lambda$0() {
        C1615580s2D.LIZ.getClass();
        return C1615580s2D.LIZLLL.LIZ();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!isAnimOptEnable() || (!C20884316hC.LIZ() && !C20884316hC.LIZIZ())) {
            setStyle(1, getStyleRes());
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        Intrinsics.checkNotNull(dialog);
        Window window = dialog.getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setLayout(-1, -1);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(48);
        }
    }
}
