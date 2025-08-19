package X;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import com.bytedance.locallife.tempo2.log.LogMonitor;
import com.bytedance.locallife.tempo2.node.FontFace;
import com.bytedance.locallife.tempo2.node.FontResource;
import com.bytedance.locallife.tempo2.view.css.Css;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.locallife.tempo2.view.holder.NodeTextHolder;
import com.bytedance.locallife.tempo2.widget.TempoUnit;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS88S1000000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ygo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1871390ygo extends C1872510yic {
    public final C1870180yer LJI;

    @Override // X.C1872510yic, X.AbstractC1870310yf4
    public final void LIZLLL() {
        super.LIZLLL();
        LJIIIZ("color", new InterfaceC1870020yeb() { // from class: X.0ygr
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                C1871390ygo c1871390ygo = this.LIZ;
                ALambdaS88S1000000_37 aLambdaS88S1000000_37 = new ALambdaS88S1000000_37(str, 33);
                c1871390ygo.getClass();
                C1871390ygo.LJIILIIL(holder, aLambdaS88S1000000_37);
            }
        }, null);
        LJIIIZ("font-size", new InterfaceC1870000yeZ() { // from class: X.0ygn
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Double d, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                C1871390ygo c1871390ygo = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(d, 314);
                c1871390ygo.getClass();
                C1871390ygo.LJIILIIL(holder, aLambdaS921S0100000_37);
            }
        }, new InterfaceC1869870yeM() { // from class: X.0yiU
            @Override // X.InterfaceC1869870yeM
            public final Object LIZIZ(C1869320ydT c1869320ydT, String str, Object obj) {
                double d;
                Intrinsics.checkNotNullParameter(c1869320ydT, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 1>");
                TempoUnit tempoUnitLIZIZ = C1872440yiV.LIZIZ(obj, AFLambdaS395S0000000_37.get$arr$(47));
                if (tempoUnitLIZIZ != null) {
                    d = tempoUnitLIZIZ.LIZ;
                } else {
                    d = 0.0d;
                }
                return Double.valueOf(d);
            }
        });
        LJIIIZ("text-align", new InterfaceC1870020yeb() { // from class: X.0ygu
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                KeyEvent.Callback callbackLJIILL = holder.LJIILL();
                if (callbackLJIILL instanceof InterfaceC1871460ygv) {
                    ((InterfaceC1871460ygv) callbackLJIILL).setTextAlign(str2);
                }
            }
        }, null);
        LJIIIZ("text-decoration", new InterfaceC1870020yeb() { // from class: X.0ygs
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                C1871390ygo c1871390ygo = this.LIZ;
                ALambdaS88S1000000_37 aLambdaS88S1000000_37 = new ALambdaS88S1000000_37(str, 34);
                c1871390ygo.getClass();
                C1871390ygo.LJIILIIL(holder, aLambdaS88S1000000_37);
            }
        }, null);
        LJIIIZ("text-overflow", new InterfaceC1870020yeb() { // from class: X.0ygw
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                KeyEvent.Callback callbackLJIILL = holder.LJIILL();
                if (callbackLJIILL instanceof InterfaceC1871460ygv) {
                    ((InterfaceC1871460ygv) callbackLJIILL).setTextOverFlow(str2);
                }
            }
        }, null);
        AbstractC1870310yf4.LJIIJ(this, new String[]{"font-family", "font-weight"}, new InterfaceC1870340yf7() { // from class: X.0ygi
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Object obj, NodeHolder holder) {
                String str;
                String str2;
                InterfaceC1871460ygv interfaceC1871460ygv;
                Css cssLIZIZ;
                Map<String, FontFace> fontFaceMap;
                FontFace fontFace;
                List<FontResource> src;
                FontResource fontResource;
                String url;
                List value = (List) obj;
                Intrinsics.checkNotNullParameter(value, "value");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Pair pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 0);
                LogMonitor logMonitor = null;
                if (pair != null) {
                    str = (String) pair.getFirst();
                } else {
                    str = null;
                }
                Pair pair2 = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 1);
                if (pair2 != null) {
                    str2 = (String) pair2.getFirst();
                } else {
                    str2 = null;
                }
                if (str != null && str.length() != 0) {
                    KeyEvent.Callback callbackLJIILL = holder.LJIILL();
                    if ((callbackLJIILL instanceof InterfaceC1871460ygv) && (cssLIZIZ = C1869800yeF.LIZIZ(holder)) != null && (fontFaceMap = cssLIZIZ.getFontFaceMap()) != null && (fontFace = fontFaceMap.get(str)) != null && (src = fontFace.getSrc()) != null && (fontResource = (FontResource) CollectionsKt___CollectionsKt.getOrNull(src, 0)) != null && (url = fontResource.getUrl()) != null && url.length() != 0) {
                        InterfaceC1871460ygv interfaceC1871460ygv2 = (InterfaceC1871460ygv) callbackLJIILL;
                        if (interfaceC1871460ygv2 != null) {
                            C1869320ydT c1869320ydT = holder.LJFF;
                            if (c1869320ydT != null) {
                                logMonitor = c1869320ydT.LJIIIIZZ;
                            }
                            interfaceC1871460ygv2.LJIILL(url, logMonitor);
                            return;
                        }
                        return;
                    }
                } else {
                    KeyEvent.Callback callbackLJIILL2 = holder.LJIILL();
                    if ((callbackLJIILL2 instanceof InterfaceC1871460ygv) && (interfaceC1871460ygv = (InterfaceC1871460ygv) callbackLJIILL2) != null) {
                        interfaceC1871460ygv.setTypeface(null);
                    }
                }
                this.LIZ.getClass();
                C1871390ygo.LJIILIIL(holder, new ALambdaS88S1000000_37(str2, 36));
            }
        });
        AbstractC1870310yf4.LJII(this, "enable-font-scaling", new InterfaceC1869990yeY() { // from class: X.0ygq
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Boolean bool, NodeHolder holder) {
                boolean zBooleanValue;
                Boolean bool2 = bool;
                Intrinsics.checkNotNullParameter(holder, "holder");
                KeyEvent.Callback callbackLJIILL = holder.LJIILL();
                if (callbackLJIILL instanceof InterfaceC1871460ygv) {
                    InterfaceC1871460ygv interfaceC1871460ygv = (InterfaceC1871460ygv) callbackLJIILL;
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    interfaceC1871460ygv.LJIILJJIL(zBooleanValue);
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "text", new InterfaceC1870020yeb() { // from class: X.0ygt
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                C1871390ygo c1871390ygo = this.LIZ;
                ALambdaS88S1000000_37 aLambdaS88S1000000_37 = new ALambdaS88S1000000_37(str, 35);
                c1871390ygo.getClass();
                C1871390ygo.LJIILIIL(holder, aLambdaS88S1000000_37);
            }
        });
        AbstractC1870310yf4.LJII(this, "text-maxline", new InterfaceC1870010yea() { // from class: X.0ygp
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Integer num, NodeHolder holder) {
                int iIntValue;
                Integer num2 = num;
                Intrinsics.checkNotNullParameter(holder, "holder");
                KeyEvent.Callback callbackLJIILL = holder.LJIILL();
                if (callbackLJIILL instanceof InterfaceC1871460ygv) {
                    InterfaceC1871460ygv interfaceC1871460ygv = (InterfaceC1871460ygv) callbackLJIILL;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = UserPublishActiveness.INVALID_VALUE;
                    }
                    interfaceC1871460ygv.setMaxLines(iIntValue);
                }
            }
        });
    }

    @Override // X.AbstractC1870310yf4
    public final NodeHolder LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new NodeTextHolder(context, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1871390ygo(String name, C1870180yer textOptions) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(textOptions, "textOptions");
        this.LJI = textOptions;
    }

    public static void LJIILIIL(NodeHolder nodeHolder, Function1 function1) {
        View viewLJIILL = nodeHolder.LJIILL();
        if ((viewLJIILL instanceof InterfaceC1871460ygv) && viewLJIILL != null && (nodeHolder instanceof NodeTextHolder) && !Intrinsics.areEqual(nodeHolder.LIZIZ.LIZ, "rich-text")) {
            function1.invoke(viewLJIILL);
        }
    }
}
