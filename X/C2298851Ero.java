package X;

import android.text.Spanned;
import android.view.View;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.ext.tables.TableRowSpan2;
import io.noties.markwon.ext.tables.TableTitle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.commonmark.ext.gfm.tables.TableBlock;
import org.commonmark.ext.gfm.tables.TableBody;
import org.commonmark.ext.gfm.tables.TableCell;
import org.commonmark.ext.gfm.tables.TableHead;
import org.commonmark.ext.gfm.tables.TableRow;
import org.commonmark.node.Node;

/* renamed from: X.1Ero, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2298851Ero extends AbstractMarkwonPlugin {
    public final C2298841Ern LIZ = new C2298841Ern(this);
    public final C2297401EpT LIZIZ;
    public final C2297361EpP LIZJ;

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void configureParser(C2300031Eti c2300031Eti) {
        c2300031Eti.LIZIZ(SetsKt__SetsJVMKt.setOf(new C2300061Etl()));
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void afterSetText(final TextView textView) {
        AbstractC2297431EpW[] abstractC2297431EpWArrLIZ = AbstractC2297961EqN.LIZ(textView);
        if (abstractC2297431EpWArrLIZ != null && abstractC2297431EpWArrLIZ.length > 0) {
            if (textView.getTag(R.id.qiz) == null) {
                View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: X.1EqO
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View view) {
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View view) {
                        AbstractC2297431EpW[] abstractC2297431EpWArrLIZ2 = AbstractC2297961EqN.LIZ(textView);
                        if (abstractC2297431EpWArrLIZ2 != null && abstractC2297431EpWArrLIZ2.length > 0) {
                            for (AbstractC2297431EpW abstractC2297431EpW : abstractC2297431EpWArrLIZ2) {
                                abstractC2297431EpW.a = null;
                            }
                        }
                        textView.removeOnAttachStateChangeListener(this);
                        textView.setTag(R.id.qiz, null);
                    }
                };
                textView.addOnAttachStateChangeListener(onAttachStateChangeListener);
                textView.setTag(R.id.qiz, onAttachStateChangeListener);
            }
            C2298991Es2 c2298991Es2 = new C2298991Es2(textView);
            for (AbstractC2297431EpW abstractC2297431EpW : abstractC2297431EpWArrLIZ) {
                abstractC2297431EpW.a = c2298991Es2;
            }
        }
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void configureVisitor(InterfaceC2298631ErS interfaceC2298631ErS) {
        final C2298841Ern c2298841Ern = this.LIZ;
        c2298841Ern.getClass();
        C2299781EtJ c2299781EtJ = (C2299781EtJ) interfaceC2298631ErS;
        c2299781EtJ.LIZ(TableBlock.class, new InterfaceC2299951Eta<TableBlock>() { // from class: X.1Erl
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                C2298841Ern c2298841Ern2 = c2298841Ern;
                ((ArrayList) c2298841Ern2.LIZ).clear();
                ((ArrayList) c2298841Ern2.LIZIZ).clear();
                c2298841Ern2.LIZJ = false;
                c2298841Ern2.LIZLLL = 0;
                interfaceC2299621Et3.LJJIIZ(node);
                C2298841Ern c2298841Ern3 = c2298841Ern;
                c2298841Ern3.getClass();
                int length = interfaceC2299621Et3.length();
                interfaceC2299621Et3.LJIILJJIL(node);
                C2297571Epk c2297571Epk = new C2297571Epk(0.0f);
                List list = CollectionsKt___CollectionsKt.toList(c2298841Ern3.LIZIZ);
                Iterator it = ((ArrayList) c2298841Ern3.LIZIZ).iterator();
                while (it.hasNext()) {
                    C1758490vki c1758490vki = (C1758490vki) it.next();
                    int length2 = interfaceC2299621Et3.length();
                    if (c2298841Ern3.LJ.LIZIZ.LJIIZILJ == 1) {
                        for (C2297411EpU c2297411EpU : c1758490vki.LIZIZ) {
                            int length3 = interfaceC2299621Et3.length();
                            C2299081EsB c2299081EsBBuilder = interfaceC2299621Et3.builder();
                            c2299081EsBBuilder.a.append(StringsKt__StringsJVMKt.replace$default(c2297411EpU.LJ.toString(), "\n", " ", false, 4, (Object) null));
                            c2299081EsBBuilder.LIZJ(" ");
                            c2297411EpU.LIZ = length3;
                            c2297411EpU.LIZIZ = interfaceC2299621Et3.length() - 1;
                        }
                    } else {
                        interfaceC2299621Et3.builder().LIZJ("|");
                        for (C2297411EpU c2297411EpU2 : c1758490vki.LIZIZ) {
                            int length4 = interfaceC2299621Et3.length();
                            C2299081EsB c2299081EsBBuilder2 = interfaceC2299621Et3.builder();
                            c2299081EsBBuilder2.a.append(" ");
                            c2299081EsBBuilder2.a.append(StringsKt__StringsJVMKt.replace$default(c2297411EpU2.LJ.toString(), "\n", " ", false, 4, (Object) null));
                            c2299081EsBBuilder2.LIZJ(" |");
                            c2297411EpU2.LIZ = length4;
                            c2297411EpU2.LIZIZ = interfaceC2299621Et3.length() - 1;
                        }
                    }
                    interfaceC2299621Et3.LJIJ();
                    C2298851Ero c2298851Ero = c2298841Ern3.LJ;
                    interfaceC2299621Et3.LJI(length2, new TableRowSpan2(c2298851Ero.LIZIZ, c2298851Ero.LIZJ, list, c1758490vki, c2297571Epk));
                }
                interfaceC2299621Et3.LJI(length, c2297571Epk);
                interfaceC2299621Et3.LJI(length, new C2299011Es4());
                interfaceC2299621Et3.LJIL(node);
                C2298841Ern c2298841Ern4 = c2298841Ern;
                ((ArrayList) c2298841Ern4.LIZ).clear();
                ((ArrayList) c2298841Ern4.LIZIZ).clear();
                c2298841Ern4.LIZJ = false;
                c2298841Ern4.LIZLLL = 0;
            }
        });
        c2299781EtJ.LIZ(TableTitle.class, new InterfaceC2299951Eta<TableTitle>() { // from class: X.1Erv
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                interfaceC2299621Et3.LJIILJJIL(node);
            }
        });
        c2299781EtJ.LIZ(TableBody.class, new InterfaceC2299951Eta<TableBody>() { // from class: X.1Erw
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                interfaceC2299621Et3.LJIILJJIL(node);
            }
        });
        c2299781EtJ.LIZ(TableRow.class, new InterfaceC2299951Eta<TableRow>() { // from class: X.1Erm
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                C2298841Ern c2298841Ern2 = c2298841Ern;
                c2298841Ern2.getClass();
                interfaceC2299621Et3.LJIILJJIL(node);
                ((ArrayList) c2298841Ern2.LIZIZ).add(new C1758490vki(c2298841Ern2.LIZLLL, CollectionsKt___CollectionsKt.toList(c2298841Ern2.LIZ), c2298841Ern2.LIZJ));
                c2298841Ern2.LIZLLL++;
                ((ArrayList) c2298841Ern2.LIZ).clear();
            }
        });
        c2299781EtJ.LIZ(TableHead.class, new InterfaceC2299951Eta<TableHead>() { // from class: X.1Eru
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                c2298841Ern.LIZJ = true;
                interfaceC2299621Et3.LJIILJJIL(node);
                c2298841Ern.LIZJ = false;
            }
        });
        c2299781EtJ.LIZ(TableCell.class, new InterfaceC2299951Eta<TableCell>() { // from class: X.1Erp
            /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
            @Override // X.InterfaceC2299951Eta
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(org.commonmark.node.Node r7, X.InterfaceC2299621Et3 r8) {
                /*
                    r6 = this;
                    org.commonmark.ext.gfm.tables.TableCell r7 = (org.commonmark.ext.gfm.tables.TableCell) r7
                    int r5 = r8.length()
                    r8.LJIILJJIL(r7)
                    X.1Ern r0 = r1
                    java.util.List<X.1EpU> r4 = r0.LIZ
                    X.1EpU r3 = new X.1EpU
                    org.commonmark.ext.gfm.tables.TableCell$Alignment r0 = r7.LJ
                    if (r0 == 0) goto L21
                    int[] r1 = X.C2328641Fyl.LIZ
                    int r0 = r0.ordinal()
                    r0 = r1[r0]
                    r2 = 1
                    if (r0 == r2) goto L22
                    r2 = 2
                    if (r0 == r2) goto L22
                L21:
                    r2 = 0
                L22:
                    X.1EsB r0 = r8.builder()
                    X.1EsE r1 = r0.LJ(r5)
                    java.lang.String r0 = "visitor.builder().removeFromEnd(length)"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    r3.<init>(r2, r1)
                    java.util.ArrayList r4 = (java.util.ArrayList) r4
                    r4.add(r3)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2298861Erp.LIZ(org.commonmark.node.Node, X.1Et3):void");
            }
        });
    }

    public C2298851Ero(C2297401EpT c2297401EpT, C2297361EpP c2297361EpP) {
        this.LIZIZ = c2297401EpT;
        this.LIZJ = c2297361EpP;
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void beforeSetText(TextView textView, Spanned spanned) {
        AbstractC2297431EpW[] abstractC2297431EpWArrLIZ = AbstractC2297961EqN.LIZ(textView);
        if (abstractC2297431EpWArrLIZ != null && abstractC2297431EpWArrLIZ.length > 0) {
            for (AbstractC2297431EpW abstractC2297431EpW : abstractC2297431EpWArrLIZ) {
                abstractC2297431EpW.a = null;
            }
        }
    }
}
