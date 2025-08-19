package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.component.svg.UISvg;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1GZY, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1GZY implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ UISvg a;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.mSVG == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalidateDrawableAsync(), options:");
        sb.append(this.a.mOptions.toString());
        sb.append("width:");
        sb.append(this.a.getWidth());
        sb.append("height:");
        sb.append(this.a.getHeight());
        sb.append("svg hashCode:");
        sb.append(this.a.mSVG.hashCode());
        sb.append(" ui-svg hashCode:");
        sb.append(this.a);
        LLog.i("lynx_UISvg", StringBuilderCache.release(sb));
        final C2338601GZj c2338601GZj = new C2338601GZj(this.a.mSVG, this.a.mOptions, this.a.mSvgResourceManager);
        UIThreadUtils.runOnUiThread(new Runnable() { // from class: X.1GZd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((C834320WhP) this.b.a.mView).setImageDrawable(c2338601GZj);
                this.b.a.invalidate();
            }
        });
    }

    public C1GZY(UISvg uISvg) {
        this.a = uISvg;
    }
}
