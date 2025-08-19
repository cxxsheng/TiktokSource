package X;

import com.ss.android.ugc.aweme.openplatform.auth.RelationAuthFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15eA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20610715eA implements C05GI {
    public final /* synthetic */ RelationAuthFragment LIZ;

    @Override // X.C05GI
    public final void onCancel() {
        this.LIZ.onFinish();
        C05GI c05gi = this.LIZ.listener;
        if (c05gi != null) {
            c05gi.onCancel();
        }
    }

    @Override // X.C05GI
    public final void onConfirm() {
        this.LIZ.onFinish();
        C05GI c05gi = this.LIZ.listener;
        if (c05gi != null) {
            c05gi.onConfirm();
        }
    }

    public C20610715eA(RelationAuthFragment relationAuthFragment) {
        this.LIZ = relationAuthFragment;
    }

    @Override // X.C05GI
    public final void onFail(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.onFinish();
        C05GI c05gi = this.LIZ.listener;
        if (c05gi != null) {
            c05gi.onFail(i, msg);
        }
    }
}
