package X;

import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene;

/* renamed from: X.0Qd7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC678780Qd7 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ EditTitlebarScene a;
    public final /* synthetic */ boolean b;

    public RunnableC678780Qd7(EditTitlebarScene editTitlebarScene, boolean z) {
        this.a = editTitlebarScene;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        if (SceneExtensionsKt.LIZIZ(this.a)) {
            return;
        }
        ImageView imageView = this.a.p;
        if (imageView != null) {
            if (this.b) {
                i = R.drawable.__res_0x7f0828c3;
            } else {
                i = R.drawable.__res_0x7f0828c2;
            }
            imageView.setImageResource(i);
        }
        EditTitlebarScene editTitlebarScene = this.a;
        TextView textView = editTitlebarScene.q;
        if (textView != null) {
            textView.setText(editTitlebarScene.getResources().getText(R.string.__res_0x7f114fab));
        }
    }
}
