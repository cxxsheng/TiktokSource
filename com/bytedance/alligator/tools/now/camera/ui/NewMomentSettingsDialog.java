package com.bytedance.alligator.tools.now.camera.ui;

import X.C0WZM;
import X.C1373670lk2;
import X.C1771850w6G;
import X.C1773520w8x;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class NewMomentSettingsDialog extends BottomSheetDialogFragment {
    public static final C1773520w8x Companion = new Object() { // from class: X.0w8x
    };
    public final List<C0WZM> settingsItems = new ArrayList();

    public final List<C0WZM> getSettingsItems() {
        return this.settingsItems;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        try {
            super.dismiss();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.ui.new35", "dis", "java/lang/IllegalStateException", ProfileManager.VERSION);
            C1771850w6G.LJFF(e);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f1204e0);
    }

    public final DialogFragment show(FragmentManager fragmentManager) {
        try {
            if (!isAdded() && fragmentManager != null) {
                show(fragmentManager, "NewMomentSettingsDialog");
                return this;
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.ui.new35", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
            C1771850w6G.LJFF(e);
        }
        return this;
    }

    public final void initView(View parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.xzx);
        try {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            for (C0WZM c0wzm : this.settingsItems) {
                Intrinsics.checkNotNull(layoutInflaterFrom);
                Intrinsics.checkNotNull(viewGroup);
                View viewLIZ = c0wzm.LIZ(layoutInflaterFrom, viewGroup);
                viewGroup.addView(viewLIZ);
                c0wzm.LIZIZ(viewLIZ);
            }
        } catch (AssertionError e) {
            CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.ui.new35", "inv", "java/lang/AssertionError", ProfileManager.VERSION);
            C1771850w6G.LJFF(e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View viewFindViewById;
        BottomSheetBehavior bottomSheetBehaviorFrom;
        View viewFindViewById2;
        String string;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById2 = dialog.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
            Context context = viewFindViewById2.getContext();
            if (context == null || (string = context.getString(R.string.__res_0x7f1114ac)) == null) {
                Context context2 = viewFindViewById2.getContext();
                if (context2 != null) {
                    string = context2.getString(R.string.__res_0x7f1114ac);
                } else {
                    string = null;
                }
            }
            viewFindViewById2.setContentDescription(string);
            viewFindViewById2.setImportantForAccessibility(1);
            C1373670lk2.LIZLLL(viewFindViewById2, new ALambdaS866S0100000_35(this, 67));
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (viewFindViewById = dialog2.findViewById(R.id.ehu)) != null && (bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById)) != null) {
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0w9G
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View p0, int i) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    if (i == 5) {
                        this.LIZ.dismiss();
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0b98, viewGroup, false);
    }
}
