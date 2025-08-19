package X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.collection.RenamedLruCache;
import com.bytedance.ies.ugc.aweme.evil.node.FontFace;
import com.bytedance.ies.ugc.aweme.evil.node.FontResource;
import com.bytedance.ies.ugc.aweme.evil.tree.Css;
import com.bytedance.ies.ugc.aweme.evil.view.EvilTextView;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.bytedance.ies.ugc.aweme.evil.widget.EvilViewWidget;
import com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS88S1000000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yhi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1871950yhi extends EvilViewWidget {
    @Override // com.bytedance.ies.ugc.aweme.evil.widget.EvilViewWidget, X.AbstractC1868520ycB
    public final void LIZLLL() {
        super.LIZLLL();
        LJIIIIZZ("color", new InterfaceC1868480yc7() { // from class: X.0yhn
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                C1871950yhi c1871950yhi = this.LIZ;
                ALambdaS88S1000000_37 aLambdaS88S1000000_37 = new ALambdaS88S1000000_37(str, 12);
                c1871950yhi.getClass();
                C1871950yhi.LJIIJ(holder, aLambdaS88S1000000_37);
            }
        }, null);
        LJIIIIZZ("font-size", new InterfaceC1868470yc6() { // from class: X.0yhl
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Double d, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                C1871950yhi c1871950yhi = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(d, 220);
                c1871950yhi.getClass();
                C1871950yhi.LJIIJ(holder, aLambdaS921S0100000_37);
            }
        }, new InterfaceC1868440yc3() { // from class: X.0yi7
            @Override // X.InterfaceC1868440yc3
            public final Object call(String str, Object obj) {
                double d;
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                TempoUnit tempoUnitLIZIZ = C1872210yi8.LIZIZ(obj, AFLambdaS395S0000000_37.get$arr$(27));
                if (tempoUnitLIZIZ != null) {
                    d = tempoUnitLIZIZ.LIZ;
                } else {
                    d = 0.0d;
                }
                return Double.valueOf(d);
            }
        });
        AbstractC1868520ycB.LJI(this, "enable-font-scaling", new InterfaceC1868460yc5() { // from class: X.0yhm
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Boolean bool, NodeHolder holder) {
                boolean zBooleanValue;
                Boolean bool2 = bool;
                Intrinsics.checkNotNullParameter(holder, "holder");
                View viewLJIL = holder.LJIL();
                if (viewLJIL instanceof EvilTextView) {
                    EvilTextView evilTextView = (EvilTextView) viewLJIL;
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    evilTextView.c = zBooleanValue;
                    evilTextView.LJIL();
                }
            }
        });
        LJIIIIZZ("text-align", new InterfaceC1868480yc7() { // from class: X.0yhj
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                View viewLJIL = holder.LJIL();
                if (viewLJIL instanceof TextView) {
                    if (str2 != null) {
                        int iHashCode = str2.hashCode();
                        if (iHashCode != -1364013995) {
                            if (iHashCode != 3317767) {
                                if (iHashCode == 108511772 && str2.equals("right")) {
                                    ((TextView) viewLJIL).setGravity(8388613);
                                    return;
                                }
                            } else if (str2.equals("left")) {
                                ((TextView) viewLJIL).setGravity(8388611);
                                return;
                            }
                        } else if (str2.equals("center")) {
                            ((TextView) viewLJIL).setGravity(17);
                            return;
                        }
                    }
                    ((TextView) viewLJIL).setGravity(8388611);
                }
            }
        }, null);
        LJIIIIZZ("text-decoration", new InterfaceC1868480yc7() { // from class: X.0yho
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                C1871950yhi c1871950yhi = this.LIZ;
                ALambdaS88S1000000_37 aLambdaS88S1000000_37 = new ALambdaS88S1000000_37(str, 13);
                c1871950yhi.getClass();
                C1871950yhi.LJIIJ(holder, aLambdaS88S1000000_37);
            }
        }, null);
        LJIIIIZZ("text-overflow", new InterfaceC1868480yc7() { // from class: X.0ykn
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                TextUtils.TruncateAt truncateAt;
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                View viewLJIL = holder.LJIL();
                if (viewLJIL instanceof TextView) {
                    TextView textView = (TextView) viewLJIL;
                    if (str2 != null && str2.hashCode() == 188702929 && str2.equals("ellipsis")) {
                        truncateAt = TextUtils.TruncateAt.END;
                    } else {
                        truncateAt = null;
                    }
                    textView.setEllipsize(truncateAt);
                }
            }
        }, null);
        LJIIIZ(new String[]{"font-family", "font-weight"}, new InterfaceC1868500yc9() { // from class: X.0ydH
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Object obj, NodeHolder holder) throws NoSuchAlgorithmException {
                String str;
                C1868280ybn c1868280ybn;
                Css css;
                Map<String, FontFace> fontFaceMap;
                FontFace fontFace;
                List<FontResource> src;
                FontResource fontResource;
                String url;
                List value = (List) obj;
                Intrinsics.checkNotNullParameter(value, "value");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Pair pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 0);
                String str2 = null;
                if (pair != null) {
                    str = (String) pair.getFirst();
                } else {
                    str = null;
                }
                Pair pair2 = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 1);
                if (pair2 != null) {
                    str2 = (String) pair2.getFirst();
                }
                if (str != null && str.length() != 0) {
                    View viewLJIL = holder.LJIL();
                    if ((viewLJIL instanceof TextView) && (c1868280ybn = holder.LJFF().LJ) != null && (css = c1868280ybn.getCss()) != null && (fontFaceMap = css.getFontFaceMap()) != null && (fontFace = fontFaceMap.get(str)) != null && (src = fontFace.getSrc()) != null && (fontResource = (FontResource) CollectionsKt___CollectionsKt.getOrNull(src, 0)) != null && (url = fontResource.getUrl()) != null) {
                        RenamedLruCache<String, Typeface> renamedLruCache = C838570WoG.LIZ;
                        Context context = viewLJIL.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "view.context");
                        C838570WoG.LIZ(context, url, holder.LJFF().LJIIL, new C838580WoH(viewLJIL));
                        return;
                    }
                }
                this.LIZ.getClass();
                C1871950yhi.LJIIJ(holder, new ALambdaS88S1000000_37(str2, 15));
            }
        }, null);
        AbstractC1868520ycB.LJI(this, "text", new InterfaceC1868480yc7() { // from class: X.0yhp
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                C1871950yhi c1871950yhi = this.LIZ;
                ALambdaS88S1000000_37 aLambdaS88S1000000_37 = new ALambdaS88S1000000_37(str, 14);
                c1871950yhi.getClass();
                C1871950yhi.LJIIJ(holder, aLambdaS88S1000000_37);
            }
        });
        AbstractC1868520ycB.LJI(this, "text-maxline", new InterfaceC1868350ybu() { // from class: X.0yhk
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Integer num, NodeHolder holder) {
                int iIntValue;
                Integer num2 = num;
                Intrinsics.checkNotNullParameter(holder, "holder");
                View viewLJIL = holder.LJIL();
                if (viewLJIL instanceof TextView) {
                    TextView textView = (TextView) viewLJIL;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = UserPublishActiveness.INVALID_VALUE;
                    }
                    textView.setMaxLines(iIntValue);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1871950yhi(String name) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Override // X.AbstractC1868520ycB
    public final NodeHolder LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1871850yhY(context, this);
    }

    public static void LJIIJ(NodeHolder nodeHolder, Function1 function1) {
        View viewLJIL = nodeHolder.LJIL();
        if ((viewLJIL instanceof EvilTextView) && viewLJIL != null) {
            if (!(nodeHolder instanceof C1871850yhY)) {
                nodeHolder = null;
            }
            C1871850yhY c1871850yhY = (C1871850yhY) nodeHolder;
            if (c1871850yhY != null && c1871850yhY.LJIIJJI == null) {
                function1.invoke(viewLJIL);
            }
        }
    }
}
