package X;

import android.view.View;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y8v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C873620Y8v implements InterfaceC871950Y2k {
    public final View a;
    public View.OnClickListener b;

    @Override // X.InterfaceC871950Y2k
    public final void LIZ() {
    }

    @Override // X.InterfaceC871950Y2k
    public final void LIZJ() {
        View.OnClickListener onClickListener = this.b;
        if (onClickListener != null) {
            onClickListener.onClick(this.a);
        }
    }

    public C873620Y8v(SearchVideoView searchVideoView) {
        this.a = searchVideoView;
    }

    @Override // X.InterfaceC871950Y2k
    public final void LIZIZ(C0Y88 param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }
}
