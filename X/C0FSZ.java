package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FSZ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FSZ extends CommonSettingTextBlock<C0FSZ> {
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
    public final void LJJIZ() {
        C1754270vdu.LIZIZ().LJJI(LJJI(), this.f3733t, "chat_setting", 237, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        DuxTextView duxTextViewLJJIJLIJ;
        super.LJJIIZI();
        if (C1754270vdu.LIZIZ().LJLLJ() && (duxTextViewLJJIJLIJ = LJJIJLIJ()) != null) {
            duxTextViewLJJIJLIJ.setText(LJIILJJIL().getContext().getString(R.string.__res_0x7f113cac));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0FSZ(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }
}
