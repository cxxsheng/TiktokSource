package X;

import android.view.View;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.DialogSmsLoginInputPhoneFragmentV2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0V8l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797080V8l implements InterfaceC19840012d9 {
    public final /* synthetic */ DialogSmsLoginInputPhoneFragmentV2 LIZ;

    public C797080V8l(DialogSmsLoginInputPhoneFragmentV2 dialogSmsLoginInputPhoneFragmentV2) {
        this.LIZ = dialogSmsLoginInputPhoneFragmentV2;
    }

    @Override // X.InterfaceC19840012d9
    public final void LIZ(int i) {
        if (this.LIZ.getView() == null) {
            return;
        }
        int screenHeight = UIUtils.getScreenHeight(this.LIZ.getContext());
        View view = this.LIZ.getView();
        Intrinsics.checkNotNull(view);
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i, (screenHeight - view.getHeight()) - DuxUnitExtensionKt.dp2px(100));
        View view2 = this.LIZ.getView();
        if (view2 != null) {
            view2.setTranslationY(-iCoerceAtMost);
        }
    }
}
