package X;

import android.text.TextUtils;
import android.widget.TextView;
import com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicEntranceScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qxu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC691670Qxu implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InfiniMusicEntranceScene a;

    public RunnableC691670Qxu(InfiniMusicEntranceScene infiniMusicEntranceScene) {
        this.a = infiniMusicEntranceScene;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        TextUtils.TruncateAt truncateAt;
        TextUtils.TruncateAt truncateAt2 = this.a.getUiStates().getState().LIZ;
        TextView textView = null;
        if (truncateAt2 != null) {
            TextView textView2 = this.a.a;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvChooseMusic");
            } else {
                textView = textView2;
            }
            textView.setEllipsize(truncateAt2);
            return;
        }
        if (this.a.getUiStates().getState().LIZIZ.peekContent() != null) {
            z = true;
        } else {
            z = false;
        }
        TextView textView3 = this.a.a;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvChooseMusic");
        } else {
            textView = textView3;
        }
        if (z) {
            truncateAt = TextUtils.TruncateAt.END;
        } else {
            truncateAt = TextUtils.TruncateAt.MIDDLE;
        }
        textView.setEllipsize(truncateAt);
    }
}
