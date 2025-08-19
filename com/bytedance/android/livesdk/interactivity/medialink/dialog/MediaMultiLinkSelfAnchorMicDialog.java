package com.bytedance.android.livesdk.interactivity.medialink.dialog;

import X.C1621630sBy;
import X.C17IL;
import X.C17IO;
import X.C17IP;
import X.C21047817Ib;
import Y.ACListenerS12S0110000_43;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MediaMultiLinkSelfAnchorMicDialog extends CommonBottomDialog {
    public static final C17IP Companion = new Object() { // from class: X.17IP
    };
    public final String uid;

    private final String getButtonType(boolean z, boolean z2) {
        return !z ? "" : z2 ? "average" : "enlarge";
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3f58;
    }

    public final String getUid() {
        return this.uid;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        boolean z;
        boolean z2;
        View viewFindViewById;
        View viewFindViewById2;
        int i;
        int i2;
        super.onAttachedToWindow();
        C17IO.Z3.getClass();
        C17IO c17ioLIZ = C17IL.LIZ();
        if (c17ioLIZ != null && c17ioLIZ.LLLIL(this.uid)) {
            z = true;
        } else {
            z = false;
        }
        C17IO c17ioLIZ2 = C17IL.LIZ();
        if (c17ioLIZ2 != null && c17ioLIZ2.LLLLJI(this.uid)) {
            z2 = true;
        } else {
            z2 = false;
        }
        TextView textView = (TextView) findViewById(R.id._0_b_res_0x7f0ab157);
        if (textView != null) {
            if (z) {
                i2 = R.string.__res_0x7f11a619;
            } else {
                i2 = R.string.__res_0x7f11a61b;
            }
            textView.setText(C1621630sBy.LJJIII(i2));
        }
        TextView textView2 = (TextView) findViewById(R.id._0_a_res_0x7f0ab156);
        if (textView2 != null) {
            if (z2) {
                i = R.string.__res_0x7f11a618;
            } else {
                i = R.string.__res_0x7f11a61a;
            }
            textView2.setText(C1621630sBy.LJJIII(i));
        }
        if (C21047817Ib.LJ() && C21047817Ib.LJI() == 4 && (viewFindViewById2 = findViewById(R.id._0_a_res_0x7f0ab156)) != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(viewFindViewById2, true);
        }
        if (isSelfBtnValid(z2) && (viewFindViewById = findViewById(R.id._0_b_res_0x7f0ab157)) != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(viewFindViewById, true);
        }
        View viewFindViewById3 = findViewById(R.id._0_b_res_0x7f0ab157);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS12S0110000_43(this, z, 0));
        }
        View viewFindViewById4 = findViewById(R.id._0_a_res_0x7f0ab156);
        if (viewFindViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, new ACListenerS12S0110000_43(this, z2, 1));
        }
        View viewFindViewById5 = findViewById(R.id._1as_res_0x7f0ab1e0);
        if (viewFindViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById5, new ACListenerS40S0100000_2(this, 758));
        }
    }

    private final boolean isSelfBtnValid(boolean z) {
        if (C21047817Ib.LJI() != 4) {
            return false;
        }
        if (!C21047817Ib.LJ() || !z) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaMultiLinkSelfAnchorMicDialog(Context context, String uid) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.uid = uid;
    }
}
