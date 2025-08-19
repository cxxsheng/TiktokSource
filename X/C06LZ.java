package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.GlobalElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.layout.IConstraintWidgetService;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06LZ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06LZ implements C06L6, InterfaceC1634706Lm {
    public final Map<C1632506Kq, HashSet<Element<?>>> LIZ = new LinkedHashMap();
    public final Map<ElementType, Element<?>> LIZIZ = new LinkedHashMap();
    public final Map<C1632506Kq, Set<C06LX>> LIZJ = new LinkedHashMap();
    public final Map<View, C1633906Le> LIZLLL = new LinkedHashMap();
    public final Map<ElementType, HashSet<Element<?>>> LJ = new LinkedHashMap();

    @Override // X.C06L6
    public final boolean LIZJ(C1632506Kq layer) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(layer, "layer");
        HashSet hashSet = (HashSet) ((LinkedHashMap) this.LIZ).get(layer);
        if (hashSet != null && (numValueOf = Integer.valueOf(hashSet.size())) != null && numValueOf.intValue() > 0) {
            return true;
        }
        return false;
    }

    @Override // X.C06L6
    public final boolean LJFF(C1632506Kq layer) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(layer, "layer");
        Set set = (Set) ((LinkedHashMap) this.LIZJ).get(layer);
        if (set != null && (numValueOf = Integer.valueOf(set.size())) != null && numValueOf.intValue() > 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1634706Lm
    public final void LIZLLL(C1632506Kq layer) {
        IConstraintWidgetService iConstraintWidgetService;
        C1633906Le viewWidget;
        ViewParent parent;
        Intrinsics.checkNotNullParameter(layer, "layer");
        HashSet hashSet = (HashSet) ((LinkedHashMap) this.LIZ).get(layer);
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                Element element = (Element) it.next();
                View view = element.c;
                if (view != null && (iConstraintWidgetService = (IConstraintWidgetService) ServiceManager.getService(IConstraintWidgetService.class)) != null && (viewWidget = iConstraintWidgetService.getViewWidget(layer, view)) != null) {
                    C1633906Le c1633906Le = (C1633906Le) ((LinkedHashMap) this.LIZLLL).get(view);
                    if (c1633906Le != null && (viewWidget.LIZ != c1633906Le.LIZ || viewWidget.LIZIZ != c1633906Le.LIZIZ || viewWidget.LIZJ != c1633906Le.LIZJ || viewWidget.LIZLLL != c1633906Le.LIZLLL)) {
                        HashSet hashSet2 = (HashSet) ((LinkedHashMap) this.LJ).get(element.e);
                        if (hashSet2 != null) {
                            Iterator it2 = hashSet2.iterator();
                            while (it2.hasNext()) {
                                View view2 = ((Element) it2.next()).c;
                                if (view2 != null) {
                                    view2.requestLayout();
                                }
                            }
                        }
                        View view3 = element.c;
                        if (view3 != null && (parent = view3.getParent()) != null) {
                            parent.requestLayout();
                        }
                    }
                    this.LIZLLL.put(view, viewWidget);
                }
            }
        }
    }

    @Override // X.InterfaceC1634706Lm
    public final void LIZIZ(C1632506Kq layer) {
        C1633906Le viewWidget;
        Intrinsics.checkNotNullParameter(layer, "layer");
        Set<C06LX> set = (Set) ((LinkedHashMap) this.LIZJ).get(layer);
        if (set != null) {
            for (C06LX c06lx : set) {
                View view = c06lx.LIZ.c;
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    int i = marginLayoutParams.leftMargin;
                    int i2 = marginLayoutParams.rightMargin;
                    int i3 = marginLayoutParams.topMargin;
                    int i4 = marginLayoutParams.bottomMargin;
                    for (ElementConstraint.Rule rule : c06lx.LIZIZ) {
                        if (rule.getAnchor().getAnchorType() instanceof GlobalElementType) {
                            Element element = (Element) ((LinkedHashMap) this.LIZIZ).get(rule.getAnchor().getAnchorType());
                            if (element == null) {
                                continue;
                            } else {
                                View view2 = element.c;
                                if (view2 == null) {
                                    return;
                                }
                                ViewParent parent = view2.getParent();
                                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.ViewLayer");
                                ConstraintLayout constraintLayout = (ConstraintLayout) parent;
                                IConstraintWidgetService iConstraintWidgetService = (IConstraintWidgetService) ServiceManager.getService(IConstraintWidgetService.class);
                                if (iConstraintWidgetService != null && (viewWidget = iConstraintWidgetService.getViewWidget(constraintLayout, view2)) != null) {
                                    int iLIZIZ = (int) C1621630sBy.LIZIZ(rule.LIZLLL);
                                    if (iLIZIZ < 0) {
                                        iLIZIZ = 0;
                                    }
                                    int i5 = rule.LIZ;
                                    if (i5 != 1) {
                                        if (i5 != 2) {
                                            if (i5 != 3) {
                                                if (i5 == 4) {
                                                    int i6 = rule.LIZJ;
                                                    if (i6 == 3) {
                                                        marginLayoutParams.bottomMargin = (constraintLayout.getMeasuredHeight() - viewWidget.LIZLLL) + view2.getHeight() + iLIZIZ;
                                                    } else if (i6 == 4) {
                                                        marginLayoutParams.bottomMargin = (constraintLayout.getMeasuredHeight() - viewWidget.LIZLLL) + iLIZIZ;
                                                    }
                                                }
                                            } else {
                                                int i7 = rule.LIZJ;
                                                if (i7 == 3) {
                                                    marginLayoutParams.topMargin = viewWidget.LIZJ + iLIZIZ;
                                                } else if (i7 == 4) {
                                                    int i8 = viewWidget.LIZJ;
                                                    marginLayoutParams.topMargin = i8 + (viewWidget.LIZLLL - i8) + iLIZIZ;
                                                }
                                            }
                                        } else {
                                            int i9 = rule.LIZJ;
                                            if (i9 == 1) {
                                                int measuredWidth = constraintLayout.getMeasuredWidth();
                                                int i10 = viewWidget.LIZIZ;
                                                marginLayoutParams.rightMargin = (measuredWidth - i10) + (i10 - viewWidget.LIZ) + iLIZIZ;
                                            } else if (i9 == 2) {
                                                marginLayoutParams.rightMargin = (constraintLayout.getMeasuredWidth() - viewWidget.LIZIZ) + iLIZIZ;
                                            }
                                        }
                                    } else {
                                        int i11 = rule.LIZJ;
                                        if (i11 == 1) {
                                            marginLayoutParams.leftMargin = viewWidget.LIZ + iLIZIZ;
                                        } else if (i11 == 2) {
                                            int i12 = viewWidget.LIZ;
                                            marginLayoutParams.leftMargin = i12 + (viewWidget.LIZIZ - i12) + iLIZIZ;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (marginLayoutParams.leftMargin != i || marginLayoutParams.rightMargin != i2 || marginLayoutParams.topMargin != i3 || marginLayoutParams.bottomMargin != i4) {
                        view.requestLayout();
                        layer.requestLayout();
                    }
                }
            }
        }
    }

    @Override // X.C06L6
    public final void LIZ(C1632506Kq layer, Element<?> element) {
        HashSet<Element<?>> hashSet;
        Intrinsics.checkNotNullParameter(layer, "layer");
        Intrinsics.checkNotNullParameter(element, "element");
        ElementType elementType = element.e;
        if (elementType instanceof GlobalElementType) {
            this.LIZIZ.put(elementType, element);
            if (this.LIZ.containsKey(layer)) {
                Object obj = ((LinkedHashMap) this.LIZ).get(layer);
                Intrinsics.checkNotNull(obj);
                hashSet = (HashSet) obj;
            } else {
                hashSet = new HashSet<>();
                this.LIZ.put(layer, hashSet);
            }
            hashSet.add(element);
        }
    }

    @Override // X.C06L6
    public final void LJ(C1632506Kq layer, C06LX dependency) {
        Set<C06LX> hashSet;
        HashSet<Element<?>> hashSet2;
        Intrinsics.checkNotNullParameter(layer, "layer");
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        if (this.LIZJ.containsKey(layer)) {
            Object obj = ((LinkedHashMap) this.LIZJ).get(layer);
            Intrinsics.checkNotNull(obj);
            hashSet = (Set) obj;
        } else {
            hashSet = new HashSet<>();
            this.LIZJ.put(layer, hashSet);
        }
        for (ElementConstraint.Rule rule : dependency.LIZIZ) {
            if (rule.LIZIZ.getAnchorType() instanceof GlobalElementType) {
                ElementType anchorType = rule.getAnchor().getAnchorType();
                Intrinsics.checkNotNull(anchorType, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.descriptor.GlobalElementType");
                if (this.LJ.containsKey(anchorType)) {
                    Object obj2 = ((LinkedHashMap) this.LJ).get(anchorType);
                    Intrinsics.checkNotNull(obj2);
                    hashSet2 = (HashSet) obj2;
                } else {
                    hashSet2 = new HashSet<>();
                    this.LJ.put(anchorType, hashSet2);
                }
                hashSet2.add(dependency.LIZ);
            }
        }
        hashSet.remove(dependency);
        hashSet.add(dependency);
    }

    @Override // X.C06L6
    public final void LJI(C1632506Kq layer, Element startElement) {
        Intrinsics.checkNotNullParameter(startElement, "startElement");
        Intrinsics.checkNotNullParameter(layer, "layer");
        Set set = (Set) ((LinkedHashMap) this.LIZJ).get(layer);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((C06LX) it.next()).LIZ, startElement)) {
                    it.remove();
                }
            }
        }
        if (startElement.e instanceof GlobalElementType) {
            HashSet hashSet = (HashSet) ((LinkedHashMap) this.LIZ).get(layer);
            if (hashSet != null) {
                hashSet.remove(startElement);
            }
            this.LIZIZ.remove(startElement.e);
            View view = startElement.c;
            if (view != null) {
                this.LIZLLL.remove(view);
            }
            this.LJ.remove(startElement.e);
        }
    }
}
