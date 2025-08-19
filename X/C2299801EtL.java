package X;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.noties.markwon.Markwon;
import io.noties.markwon.MarkwonPlugin;
import io.noties.markwon.SetMarkdownCallback;
import io.noties.markwon.core.CoreProps;
import io.noties.markwon.inject.IInjectParser;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.commonmark.node.Node;

/* renamed from: X.1EtL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2299801EtL extends Markwon {
    public final TextView.BufferType LIZ;
    public final C2328751Fyw LIZIZ;
    public final IInjectParser LIZJ;
    public final AbstractC2422201JlH LIZLLL;
    public final List<MarkwonPlugin> LJ;
    public final boolean LJFF;

    @Override // io.noties.markwon.Markwon
    public final C2299111EsE LIZIZ(Node node) {
        return LJFF(node, null, null);
    }

    @Override // io.noties.markwon.Markwon
    public final Spanned LJ(String str) {
        return LJI(null, str);
    }

    @Override // io.noties.markwon.Markwon
    public final Node LIZ(String str) {
        Iterator<MarkwonPlugin> it = this.LJ.iterator();
        while (it.hasNext()) {
            str = it.next().processMarkdown(str);
        }
        if (this.LIZJ != null) {
            if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                return this.LIZJ.parseMarkdown(str);
            }
            if (this.LIZJ.supportMultiThread()) {
                return this.LIZJ.parseMarkdown(str);
            }
            return this.LIZIZ.LIZ(str);
        }
        return this.LIZIZ.LIZ(str);
    }

    @Override // io.noties.markwon.Markwon
    public final void setParsedMarkdown(TextView textView, Spanned spanned) {
        setParsedMarkdown(textView, spanned, null);
    }

    @Override // io.noties.markwon.Markwon
    public final void LIZLLL(TextView textView, String str) {
        setParsedMarkdown(textView, LJI(textView, str), null);
    }

    public final Spanned LJI(TextView textView, String str) {
        C2299111EsE c2299111EsELJFF = LJFF(LIZ(str), textView, null);
        if (TextUtils.isEmpty(c2299111EsELJFF) && this.LJFF && !TextUtils.isEmpty(str)) {
            return new SpannableStringBuilder(str);
        }
        return c2299111EsELJFF;
    }

    @Override // io.noties.markwon.Markwon
    public final C2299111EsE LIZJ(Node node, CharSequence charSequence, InterfaceC500790Jdi interfaceC500790Jdi) {
        Iterator<MarkwonPlugin> it = this.LJ.iterator();
        while (it.hasNext()) {
            it.next().beforeRender(charSequence, node);
        }
        C2299691EtA c2299691EtALIZ = this.LIZLLL.LIZ();
        c2299691EtALIZ.LIZIZ.LIZJ(CoreProps.LJIIIZ, new HashMap());
        node.LIZ(c2299691EtALIZ);
        Iterator<MarkwonPlugin> it2 = this.LJ.iterator();
        while (it2.hasNext()) {
            it2.next().afterRender(charSequence, node, c2299691EtALIZ);
        }
        interfaceC500790Jdi.LIZ(CoreProps.LJIIIZ.get(c2299691EtALIZ.LIZIZ));
        return c2299691EtALIZ.LIZJ.LJII();
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Object] */
    public final C2299111EsE LJFF(Node node, TextView textView, C500810Jdk c500810Jdk) {
        Iterator<MarkwonPlugin> it = this.LJ.iterator();
        while (it.hasNext()) {
            it.next().beforeRender(textView, node);
        }
        C2299691EtA c2299691EtALIZ = this.LIZLLL.LIZ();
        if (c500810Jdk != null) {
            c2299691EtALIZ.LIZIZ.LIZJ(CoreProps.LJIIIZ, new HashMap());
        }
        node.LIZ(c2299691EtALIZ);
        Iterator<MarkwonPlugin> it2 = this.LJ.iterator();
        while (it2.hasNext()) {
            it2.next().afterRender(textView, node, c2299691EtALIZ);
        }
        if (c500810Jdk != null) {
            c500810Jdk.LIZ.element = CoreProps.LJIIIZ.get(c2299691EtALIZ.LIZIZ);
        }
        return c2299691EtALIZ.LIZJ.LJII();
    }

    @Override // io.noties.markwon.Markwon
    public final void setParsedMarkdown(TextView textView, Spanned spanned, SetMarkdownCallback setMarkdownCallback) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<MarkwonPlugin> it = this.LJ.iterator();
        while (it.hasNext()) {
            it.next().beforeSetText(textView, spanned);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        textView.setText(spanned, this.LIZ);
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        Iterator<MarkwonPlugin> it2 = this.LJ.iterator();
        while (it2.hasNext()) {
            it2.next().afterSetText(textView);
        }
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        if (setMarkdownCallback != null) {
            setMarkdownCallback.handle(jCurrentTimeMillis2 - jCurrentTimeMillis, jCurrentTimeMillis3 - jCurrentTimeMillis2, jCurrentTimeMillis4 - jCurrentTimeMillis3);
        }
    }

    public C2299801EtL(TextView.BufferType bufferType, C2328751Fyw c2328751Fyw, C2299791EtK c2299791EtK, List list, boolean z, IInjectParser iInjectParser) {
        this.LIZ = bufferType;
        this.LIZIZ = c2328751Fyw;
        this.LIZLLL = c2299791EtK;
        this.LJ = list;
        this.LJFF = z;
        this.LIZJ = iInjectParser;
    }
}
