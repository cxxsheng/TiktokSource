package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vfa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1755310vfa extends AbstractC1755130vfI<C1755310vfa> implements InterfaceC1832330xfo {
    @Override // X.AbstractC1755130vfI
    public final void LJJIIZI() {
    }

    @Override // X.AbstractC1755130vfI
    public final int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d16ef;
    }

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1832330xfo
    public final void LJIIJ(int i) {
        LJJIIJ(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1755310vfa(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.AbstractC1755130vfI, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        View viewLJIIZILJ = super.LJIIZILJ(context, layoutConfig);
        Map<String, String> map = this.s.LJFF;
        if (map != null) {
            str = map.get("disable_padding");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            IMViewExtKt.LJFF(viewLJIIZILJ, 0);
        }
        return viewLJIIZILJ;
    }
}
