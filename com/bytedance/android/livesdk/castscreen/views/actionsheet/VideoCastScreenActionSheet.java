package com.bytedance.android.livesdk.castscreen.views.actionsheet;

import X.C1408105Wi;
import X.C1408205Wj;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes23.dex */
public final class VideoCastScreenActionSheet extends CastScreenActionSheet {
    @Override // com.bytedance.android.livesdk.castscreen.views.actionsheet.CastScreenActionSheet
    public C1408105Wi getAdapter() {
        return new C1408205Wj(this);
    }

    @Override // com.bytedance.android.livesdk.castscreen.views.actionsheet.CastScreenActionSheet
    public int getLayoutId() {
        if (PadConfigUtils.LIZJ()) {
            PadConfigUtils.LIZJ();
        } else if (!isVertical()) {
            return R.layout.__res_0x7f0d38c5;
        }
        return super.getLayoutId();
    }
}
