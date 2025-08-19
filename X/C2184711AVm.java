package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AVm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184711AVm implements InterfaceC1382030lxW {
    public final TextView a;
    public View.OnClickListener b;

    @Override // X.InterfaceC1382030lxW
    public final void LJIIIZ(int i, int i2) {
    }

    @Override // X.InterfaceC1382030lxW
    public final void setFollowStatus(int i) {
    }

    public final void LIZ() {
        View.OnClickListener onClickListener = this.b;
        if (onClickListener != null) {
            onClickListener.onClick(this.a);
        }
    }

    @Override // X.InterfaceC1382030lxW
    public final Context getContext() {
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // X.InterfaceC1382030lxW
    public final LifecycleOwner getLifeCycleOwner() {
        Activity activity = ViewUtils.getActivity(this.a);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (ComponentActivity) activity;
    }

    @Override // X.InterfaceC1382030lxW
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.b = onClickListener;
    }

    public C2184711AVm(TextView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
    }
}
