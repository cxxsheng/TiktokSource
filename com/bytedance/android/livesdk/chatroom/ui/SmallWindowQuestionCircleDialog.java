package com.bytedance.android.livesdk.chatroom.ui;

import X.C1469670oEs;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.livesdk.config.ENABLE_SCENE_LIVE_FLOAT_WINDOW_PLAY;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SmallWindowQuestionCircleDialog extends CommonStandardBottomDialog {
    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3ab5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallWindowQuestionCircleDialog(Context context) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewFindViewById = findViewById(R.id.p8j);
        String str = C1469670oEs.LIZ;
        if (ENABLE_SCENE_LIVE_FLOAT_WINDOW_PLAY.INSTANCE.getValue().booleanValue()) {
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
        } else {
            if (viewFindViewById == null) {
                return;
            }
            viewFindViewById.setVisibility(8);
        }
    }
}
