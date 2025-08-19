package X;

import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;

/* renamed from: X.0Tiw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC758830Tiw implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ TitleEditorComponent a;

    public RunnableC758830Tiw(TitleEditorComponent titleEditorComponent) {
        this.a = titleEditorComponent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.setState(AFLambdaS375S0000000_18.get$arr$(126));
    }
}
