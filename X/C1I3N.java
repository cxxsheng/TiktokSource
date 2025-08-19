package X;

import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I3N, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I3N implements C1I34 {
    public final /* synthetic */ C1I3J LIZ;

    @Override // X.C1I34
    public final void onCancel() {
    }

    public C1I3N(C1I3J c1i3j) {
        this.LIZ = c1i3j;
    }

    @Override // X.C1I34
    public final void LIZIZ(C1I3C c1i3c) {
        C1I3J c1i3j = this.LIZ;
        c1i3j.getClass();
        String mVideoId = c1i3c.LIZ;
        Intrinsics.checkNotNullExpressionValue(mVideoId, "mVideoId");
        c1i3j.LIZ(mVideoId);
        C1I3J.LJIIJJI(c1i3j, c1i3c);
    }

    @Override // X.C1I34
    public final void LIZJ(C1I3C c1i3c) {
        C1I3J c1i3j = this.LIZ;
        c1i3j.getClass();
        String mVideoId = c1i3c.LIZ;
        Intrinsics.checkNotNullExpressionValue(mVideoId, "mVideoId");
        c1i3j.LIZ(mVideoId);
        C1I3J.LJIIJJI(c1i3j, c1i3c);
    }

    @Override // X.C1I34
    public final void LIZLLL(C1I3C c1i3c) {
        C1I3J c1i3j = this.LIZ;
        c1i3j.getClass();
        String mVideoId = c1i3c.LIZ;
        Intrinsics.checkNotNullExpressionValue(mVideoId, "mVideoId");
        c1i3j.LIZ(mVideoId);
        C1I3J.LJIIJJI(c1i3j, c1i3c);
    }

    @Override // X.C1I34
    public final void LJ(C1I3C c1i3c, int i) {
        C1I3J c1i3j = this.LIZ;
        c1i3j.getClass();
        if (i == 32) {
            UIToastUtil.showTextToast$default(UIToastUtil.LIZ, c1i3j.LJ, R.string.__res_0x7f11b2c8, 0, false, false, 28, (Object) null);
        } else {
            UIToastUtil.showTextToast$default(UIToastUtil.LIZ, c1i3j.LJ, R.string.__res_0x7f11b2c4, 0, false, false, 28, (Object) null);
        }
        String mVideoId = c1i3c.LIZ;
        Intrinsics.checkNotNullExpressionValue(mVideoId, "mVideoId");
        c1i3j.LIZ(mVideoId);
        C1I3J.LJIIJJI(c1i3j, c1i3c);
    }

    @Override // X.C1I34
    public final void LIZ(C1I3C c1i3c, float f) {
        C1I3V c1i3v;
        C1I3J c1i3j = this.LIZ;
        C1I3O c1i3o = c1i3j.LJII.get(c1i3c.LIZ);
        if (c1i3o != null && (c1i3v = c1i3o.LIZIZ) != null) {
            c1i3v.LIZ = f;
        }
        C1I3J.LJIIJJI(c1i3j, c1i3c);
        String mVideoId = c1i3c.LIZ;
        Intrinsics.checkNotNullExpressionValue(mVideoId, "mVideoId");
        C1I3O c1i3o2 = c1i3j.LJII.get(mVideoId);
        if (c1i3o2 != null) {
            ArrayList arrayList = (ArrayList) c1i3o2.LJ;
            if (arrayList.isEmpty()) {
                arrayList.add(1);
            }
            c1i3o2.LJFF++;
        }
    }
}
