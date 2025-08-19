package X;

import android.util.LongSparseArray;
import com.bytedance.android.livesdk.interactivity.api.comment.CommentComponentType;
import com.bytedance.android.livesdk.interactivity.api.comment.data.InputDraftType;

/* renamed from: X.0r0U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576070r0U implements InterfaceC1575940r0H {
    public final LongSparseArray<C1576060r0T> LIZ;

    @Override // X.InterfaceC1575940r0H
    public final void onLoad() {
    }

    @Override // X.InterfaceC1575940r0H
    public final void onUnload() {
        this.LIZ.clear();
    }

    public C1576070r0U() {
        CommentComponentType commentComponentType = CommentComponentType.Draft;
        this.LIZ = new LongSparseArray<>();
    }

    public final C1576060r0T LIZ(long j) {
        InputDraftType inputDraftType;
        C1576060r0T c1576060r0T = this.LIZ.get(j);
        if (j > 0) {
            inputDraftType = InputDraftType.Channel;
        } else {
            inputDraftType = InputDraftType.Default;
        }
        if (c1576060r0T == null) {
            C1576060r0T c1576060r0T2 = new C1576060r0T("", inputDraftType, j);
            this.LIZ.put(j, c1576060r0T2);
            return c1576060r0T2;
        }
        return c1576060r0T;
    }
}
