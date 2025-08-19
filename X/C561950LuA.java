package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LuA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561950LuA extends CommonSettingTextBlock<C561950LuA> {
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
    public final void LJJIZ() {
        C1754270vdu.LJFF().LJJJJZI(LJIILJJIL().getContext(), this.f3733t, "group_manager");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C561950LuA(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }
}
