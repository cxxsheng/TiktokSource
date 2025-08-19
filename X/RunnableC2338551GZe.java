package X;

import com.lynx.component.svg.UISvg;
import com.lynx.serval.svg.SVGRender;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1GZe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class RunnableC2338551GZe implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ UISvg a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.mSVGRender = new SVGRender();
        this.a.mSVGRender.setResourceManager(new C2338561GZf(this));
    }

    public RunnableC2338551GZe(UISvg uISvg) {
        this.a = uISvg;
    }
}
