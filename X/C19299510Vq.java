package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Vq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19299510Vq implements C10VT {
    public final /* synthetic */ C19299410Vp a;

    @Override // X.C10VT
    public final String getEnterFrom() {
        return "friends_list";
    }

    @Override // X.C10VT
    public final boolean isProfileCancelFollowDialogFragment() {
        return false;
    }

    @Override // X.C10VT
    public final HashMap<String, String> getExtra() {
        return new HashMap<>();
    }

    @Override // X.C10VT
    public final LifecycleOwner getLifeCycleOwner() {
        return this.a.LIZ;
    }

    @Override // X.C10VT
    public final Fragment getWindowPartentFragment() {
        LifecycleOwner lifecycleOwner = this.a.LIZ;
        Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        return (Fragment) lifecycleOwner;
    }

    @Override // X.C10VT
    public final void onClickCallBack() {
        DuxPopover duxPopover = this.a.LJFF;
        if (duxPopover != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
    }

    @Override // X.C10VT
    public final FragmentActivity getWindowContext() {
        LifecycleOwner lifecycleOwner = this.a.LIZ;
        Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        FragmentActivity fragmentActivityRequireActivity = ((Fragment) lifecycleOwner).requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return fragmentActivityRequireActivity;
    }

    public C19299510Vq(C19299410Vp c19299410Vp) {
        this.a = c19299410Vp;
    }
}
