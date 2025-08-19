package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.coremedia.iso.boxes.MetaBox;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1Fx5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2327601Fx5 extends AbstractC2327801FxP {
    public static final Set<String> LJIIIZ = Collections.unmodifiableSet(new HashSet(Arrays.asList("a", "abbr", "acronym", "b", "bdo", "big", "br", "button", "cite", "code", "dfn", "em", "i", "img", "input", "kbd", "label", "map", "object", "q", "samp", "script", "select", "small", "span", "strong", "sub", "sup", "textarea", "time", "tt", "var")));
    public static final Set<String> LJIIJ = Collections.unmodifiableSet(new HashSet(Arrays.asList("area", "base", "br", "col", "embed", "hr", "img", "input", "keygen", "link", MetaBox.TYPE, "param", "source", "track", "wbr")));
    public static final Set<String> LJIIJJI = Collections.unmodifiableSet(new HashSet(Arrays.asList("address", UGCMonitor.TYPE_ARTICLE, "aside", "blockquote", "canvas", "dd", "div", "dl", "dt", "fieldset", "figcaption", "figure", "footer", "form", "h1", "h2", "h3", "h4", "h5", "h6", "header", "hgroup", "hr", "li", "main", "nav", "noscript", "ol", "output", "p", "pre", "section", "table", "tfoot", "ul", UGCMonitor.TYPE_VIDEO)));
    public final C2327521Fwx LIZ;
    public final Map<String, AbstractC2327651FxA> LIZIZ;
    public final AbstractC2327781FxN LIZJ;
    public final Set<String> LIZLLL;
    public final Set<String> LJ;
    public final List<C2327641Fx9> LJFF = new ArrayList(0);
    public C2327611Fx6 LJI = new C2327611Fx6("", 0, Collections.emptyMap(), null);
    public boolean LJII;
    public boolean LJIIIIZZ;

    public static Map<String, String> LIZ(C2327841FxT c2327841FxT) {
        C2272321Dq7 c2272321Dq7 = c2327841FxT.LJIIIZ;
        int i = c2272321Dq7.a;
        if (i > 0) {
            HashMap map = new HashMap(i);
            C2272331Dq8 c2272331Dq8 = new C2272331Dq8(c2272321Dq7);
            while (c2272331Dq8.hasNext()) {
                C2272311Dq6 c2272311Dq6 = (C2272311Dq6) c2272331Dq8.next();
                map.put(c2272311Dq6.a.toLowerCase(Locale.US), c2272311Dq6.b);
            }
            return Collections.unmodifiableMap(map);
        }
        return Collections.emptyMap();
    }

    public final void LIZIZ(C2299081EsB c2299081EsB, AbstractC2327671FxC abstractC2327671FxC) {
        CharSequence charSequenceLIZIZ;
        AbstractC2327651FxA abstractC2327651FxA = this.LIZIZ.get(abstractC2327671FxC.LIZ);
        if (abstractC2327651FxA != null && (charSequenceLIZIZ = abstractC2327651FxA.LIZIZ(abstractC2327671FxC, this.LIZ)) != null && charSequenceLIZIZ != abstractC2327671FxC.LJ) {
            c2299081EsB.LJ(abstractC2327671FxC.LIZIZ);
            c2299081EsB.LIZIZ(charSequenceLIZIZ);
        }
        if (abstractC2327671FxC.LIZIZ == c2299081EsB.length()) {
            this.LIZ.getClass();
            String strLIZ = C2327521Fwx.LIZ(abstractC2327671FxC);
            if (strLIZ != null && strLIZ.length() > 0) {
                try {
                    c2299081EsB.append(strLIZ);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public C2327601Fx5(C2327521Fwx c2327521Fwx, Map map, C2327771FxM c2327771FxM, Set set, Set set2) {
        this.LIZ = c2327521Fwx;
        this.LIZIZ = map;
        this.LIZJ = c2327771FxM;
        this.LIZLLL = set;
        this.LJ = set2;
    }
}
