package X;

import com.bytedance.android.gamecp.business.gamedetail.base.config.ImmediatePlayBtnConfig;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11jt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19627011jt implements InterfaceC19625111ja {
    @Override // X.InterfaceC19625111ja
    public final int LIZJ(ImmediatePlayBtnConfig.Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return R.drawable.__res_0x7f08221f;
    }

    @Override // X.InterfaceC19625111ja
    public final int LIZ(ImmediatePlayBtnConfig.Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == ImmediatePlayBtnConfig.Type.MiniGame) {
            return R.drawable.__res_0x7f0858d6;
        }
        return R.drawable.__res_0x7f0858c3;
    }

    @Override // X.InterfaceC19625111ja
    public final int LIZIZ(ImmediatePlayBtnConfig.Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == ImmediatePlayBtnConfig.Type.MiniGame) {
            return R.color.__res_0x7f060d1d;
        }
        return R.color.__res_0x7f060ce7;
    }
}
