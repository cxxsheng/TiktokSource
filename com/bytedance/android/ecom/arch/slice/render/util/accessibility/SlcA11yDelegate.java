package com.bytedance.android.ecom.arch.slice.render.util.accessibility;

import X.AccessibilityManagerAccessibilityStateChangeListenerC1897200zMR;
import X.C0DZ4;
import X.C1897160zMN;
import X.C1CWG;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityRecordCompat;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewGroupManager;
import com.bytedance.android.ecom.arch.slice.render.util.accessibility.SlcA11yDelegate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS181S0101000_37;
import kotlin.jvm.internal.ALambdaS63S0001000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class SlcA11yDelegate extends AccessibilityDelegateCompat implements Comparator<BaseSlcViewManager<?>> {
    public static final Rect j = new Rect(UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    public BaseSlcViewManager<?> e;
    public boolean f;
    public final View h;
    public final BaseSlcViewManager<?> i;
    public final C1897160zMN a = new C1CWG() { // from class: X.0zMN
        @Override // X.C1CWG
        public final AccessibilityNodeInfoCompat createAccessibilityNodeInfo(int i) {
            try {
                Rect rect = SlcA11yDelegate.j;
                if (i == -1) {
                    return AccessibilityNodeInfoCompat.obtain(this.LIZ.createNodeForHost());
                }
                return AccessibilityNodeInfoCompat.obtain(this.LIZ.createNodeForChild(i));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.uti.acc9.SlcA11yDelegate$SlcA11yNodeProvider", "caccnodi", "java/lang/Exception", ProfileManager.VERSION);
                SlcDebug.ensureNotReachHere(e, null);
                return AccessibilityNodeInfoCompat.obtain();
            }
        }

        @Override // X.C1CWG
        public final List<AccessibilityNodeInfoCompat> findAccessibilityNodeInfosByText(String str, int i) {
            BaseSlcViewManager baseSlcViewManager;
            ArrayList arrayList = new ArrayList();
            if (str != null && str.length() != 0) {
                Locale locale = Locale.getDefault();
                if (str != null) {
                    String lowerCase = str.toLowerCase(locale);
                    Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    Rect rect = SlcA11yDelegate.j;
                    if (i == -1) {
                        int size = this.LIZ.b.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            BaseSlcViewManager baseSlcViewManager2 = (BaseSlcViewManager) CollectionsKt___CollectionsKt.getOrNull(this.LIZ.b, i2);
                            if (baseSlcViewManager2 != null) {
                                String strLJ = baseSlcViewManager2.LJ();
                                if (strLJ.length() != 0) {
                                    String lowerCase2 = strLJ.toLowerCase(Locale.getDefault());
                                    Intrinsics.checkExpressionValueIsNotNull(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
                                    if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) lowerCase, false, 2, (Object) null)) {
                                        arrayList.add(createAccessibilityNodeInfo(i2));
                                    }
                                }
                            }
                        }
                    } else if (i > -1 && i < this.LIZ.b.size() && (baseSlcViewManager = (BaseSlcViewManager) CollectionsKt___CollectionsKt.getOrNull(this.LIZ.b, i)) != null) {
                        String strLJ2 = baseSlcViewManager.LJ();
                        if (strLJ2.length() != 0) {
                            String lowerCase3 = strLJ2.toLowerCase(Locale.getDefault());
                            Intrinsics.checkExpressionValueIsNotNull(lowerCase3, "(this as java.lang.String).toLowerCase(locale)");
                            if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) lowerCase, false, 2, (Object) null)) {
                                arrayList.add(createAccessibilityNodeInfo(i));
                            }
                        }
                    }
                    return arrayList;
                }
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            return arrayList;
        }

        @Override // X.C1CWG
        public final boolean performAction(int i, int i2, Bundle bundle) {
            BaseSlcViewManager baseSlcViewManager;
            SlcA11yDelegate slcA11yDelegate = this.LIZ;
            slcA11yDelegate.getClass();
            if (AccessibilityManagerAccessibilityStateChangeListenerC1897200zMR.LIZLLL.LIZJ(slcA11yDelegate.h.getContext())) {
                if (i == -1) {
                    return ViewCompat.performAccessibilityAction(slcA11yDelegate.h, i2, bundle);
                }
                if (i2 != 16 && i2 != 32) {
                    if (i2 != 64) {
                        if (i2 != 128) {
                            if (i2 == 16908342 && (baseSlcViewManager = (BaseSlcViewManager) CollectionsKt___CollectionsKt.getOrNull(slcA11yDelegate.b, i)) != null) {
                                return baseSlcViewManager.getView().performAccessibilityAction(i2, bundle);
                            }
                            return false;
                        }
                        return slcA11yDelegate.clearAccessibilityFocus(i);
                    }
                    int i3 = slcA11yDelegate.c;
                    if (i3 != i) {
                        if (i3 != Integer.MIN_VALUE) {
                            slcA11yDelegate.clearAccessibilityFocus(i3);
                        }
                        slcA11yDelegate.c = i;
                        slcA11yDelegate.h.invalidate();
                        slcA11yDelegate.LJ(i, 32768, null);
                        return true;
                    }
                    return false;
                }
                BaseSlcViewManager baseSlcViewManager2 = (BaseSlcViewManager) CollectionsKt___CollectionsKt.getOrNull(slcA11yDelegate.b, i);
                if (baseSlcViewManager2 != null) {
                    if (i2 == 16) {
                        baseSlcViewManager2.getView().performClick();
                        return true;
                    }
                    baseSlcViewManager2.getView().performLongClick();
                    return true;
                }
                return false;
            }
            return false;
        }
    };
    public final ArrayList<BaseSlcViewManager<?>> b = new ArrayList<>();
    public int c = Integer.MIN_VALUE;
    public int d = Integer.MIN_VALUE;
    public int g = 1;

    public final AccessibilityNodeInfoCompat createNodeForHost() {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatObtain = AccessibilityNodeInfoCompat.obtain(this.h);
        ViewCompat.onInitializeAccessibilityNodeInfo(this.h, accessibilityNodeInfoCompatObtain);
        LIZLLL(this.b);
        int childCount = accessibilityNodeInfoCompatObtain.getChildCount();
        if (childCount > 0 && this.b.size() > 0) {
            SlcDebug.assertNotPossible(null, new ALambdaS181S0101000_37(this, childCount, 1));
        }
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            accessibilityNodeInfoCompatObtain.addChild(this.h, i);
        }
        BaseSlcViewManager<?> baseSlcViewManager = this.i;
        String strLJFF = baseSlcViewManager.LJFF();
        accessibilityNodeInfoCompatObtain.setText(strLJFF);
        accessibilityNodeInfoCompatObtain.setContentDescription(strLJFF);
        if (!baseSlcViewManager.l) {
            baseSlcViewManager.LIZJ();
        }
        String strLIZIZ = AccessibilityManagerAccessibilityStateChangeListenerC1897200zMR.LIZIZ(C0DZ4.LJIILL(baseSlcViewManager.i));
        if (strLIZIZ != null || (strLIZIZ = baseSlcViewManager.LJI()) != null) {
            accessibilityNodeInfoCompatObtain.setClassName(strLIZIZ);
        }
        return accessibilityNodeInfoCompatObtain;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final C1CWG getAccessibilityNodeProvider(View view) {
        return this.a;
    }

    public final boolean clearAccessibilityFocus(int i) {
        if (this.c == i) {
            this.c = Integer.MIN_VALUE;
            this.h.invalidate();
            LIZLLL(this.b);
            LJ(i, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP, null);
            return true;
        }
        return false;
    }

    public final void LIZLLL(ArrayList<BaseSlcViewManager<?>> arrayList) {
        if (!this.h.isDirty()) {
            arrayList.clear();
            LIZ(this.i, arrayList);
            try {
                try {
                    Collections.sort(arrayList, this);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.uti.acc9.SlcA11yDelegate", "getVisibleVirtualViews", "java/lang/Exception", ProfileManager.VERSION);
                    this.g = 2;
                    Collections.sort(arrayList, this);
                }
            } finally {
                this.g = 1;
            }
        }
    }

    public final AccessibilityNodeInfoCompat createNodeForChild(int i) {
        LIZLLL(this.b);
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatObtain = AccessibilityNodeInfoCompat.obtain();
        if (i != -1 && i < this.b.size()) {
            BaseSlcViewManager<?> baseSlcViewManager = (BaseSlcViewManager) CollectionsKt___CollectionsKt.getOrNull(this.b, i);
            if (baseSlcViewManager != null) {
                SlcElement element = baseSlcViewManager.getElement();
                if (element != null && element.getType() != null) {
                    LIZIZ(i, baseSlcViewManager, accessibilityNodeInfoCompatObtain);
                    return accessibilityNodeInfoCompatObtain;
                }
                SlcDebug.assertNotPossible(null, new ALambdaS63S0001000_4(i, 3));
                return accessibilityNodeInfoCompatObtain;
            }
            SlcDebug.assertNotPossible(null, new ALambdaS63S0001000_4(i, 4));
            return accessibilityNodeInfoCompatObtain;
        }
        SlcDebug.assertNotPossible(null, new ALambdaS181S0101000_37(this, i, 0));
        return accessibilityNodeInfoCompatObtain;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchHoverEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            int r1 = r8.getAction()
            r0 = 7
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = 0
            r3 = 0
            r5 = 1
            if (r1 == r0) goto L30
            r0 = 9
            if (r1 == r0) goto L30
            r0 = 10
            if (r1 == r0) goto L15
            return r3
        L15:
            int r0 = r7.d
            if (r0 == r4) goto L2f
            boolean r0 = r7.f
            if (r0 == 0) goto L2b
            com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager<?> r0 = r7.e
            if (r0 == 0) goto L24
            r0.LIZIZ(r8)
        L24:
            r7.d = r4
            r7.e = r2
            r7.f = r3
            return r5
        L2b:
            r7.LJFF(r4, r2, r3)
            return r5
        L2f:
            return r3
        L30:
            com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager<?> r0 = r7.i
            java.lang.Boolean r1 = r0.LJIIJ()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L89
            com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager<?> r0 = r7.i
            X.0z38 r6 = r0.LIZIZ(r8)
            if (r6 == 0) goto L5f
            boolean r0 = r6.LIZIZ
            if (r0 != r5) goto L5d
            com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager<?> r2 = r6.LIZ
            r1 = -2
        L4f:
            if (r6 == 0) goto L8b
            boolean r0 = r6.LIZIZ
            if (r0 != r5) goto L8b
            r0 = 1
        L56:
            r7.LJFF(r1, r2, r0)
            if (r1 == r4) goto L5c
            r3 = 1
        L5c:
            return r3
        L5d:
            com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager<?> r2 = r6.LIZ
        L5f:
            java.util.ArrayList<com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager<?>> r0 = r7.b
            r7.LIZLLL(r0)
            if (r2 == 0) goto L87
            java.util.ArrayList<com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager<?>> r0 = r7.b
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L87
            java.util.ArrayList<com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager<?>> r0 = r7.b
            int r0 = r0.size()
            int r1 = r0 + (-1)
        L76:
            if (r1 < 0) goto L87
            java.util.ArrayList<com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager<?>> r0 = r7.b
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r1)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L4f
            int r1 = r1 + (-1)
            goto L76
        L87:
            r1 = -1
            goto L4f
        L89:
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
        L8b:
            r0 = 0
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.util.accessibility.SlcA11yDelegate.dispatchHoverEvent(android.view.MotionEvent):boolean");
    }

    public static Rect LIZJ(BaseSlcViewManager baseSlcViewManager, Rect rect) {
        if (rect == null) {
            rect = new Rect();
        }
        baseSlcViewManager.getView().getGlobalVisibleRect(rect);
        return rect;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0zMN] */
    public SlcA11yDelegate(View view, BaseSlcViewManager<?> baseSlcViewManager) {
        this.h = view;
        this.i = baseSlcViewManager;
        view.setFocusable(true);
        if (ViewCompat.getImportantForAccessibility(view) == 0) {
            ViewCompat.setImportantForAccessibility(view, 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(BaseSlcViewManager baseSlcViewManager, ArrayList arrayList) {
        if (!Intrinsics.areEqual(baseSlcViewManager.LJIIJ(), Boolean.TRUE)) {
            if (baseSlcViewManager.LJII()) {
                arrayList.add(baseSlcViewManager);
            }
            if (baseSlcViewManager instanceof ISlcViewGroupManager) {
                ISlcViewGroupManager iSlcViewGroupManager = (ISlcViewGroupManager) baseSlcViewManager;
                int childCount = iSlcViewGroupManager.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    BaseSlcViewManager<?> childAt = iSlcViewGroupManager.getChildAt(i);
                    if (childAt != null) {
                        LIZ(childAt, arrayList);
                    }
                }
            }
        }
    }

    @Override // java.util.Comparator
    public final int compare(BaseSlcViewManager<?> baseSlcViewManager, BaseSlcViewManager<?> baseSlcViewManager2) {
        Rect rectLIZJ = LIZJ(baseSlcViewManager, null);
        Rect rectLIZJ2 = LIZJ(baseSlcViewManager2, null);
        if (this.g == 1) {
            if (rectLIZJ.bottom <= rectLIZJ2.top) {
                return -1;
            }
            if (rectLIZJ.top >= rectLIZJ2.bottom) {
                return 1;
            }
        }
        int i = rectLIZJ.left - rectLIZJ2.left;
        if (i != 0) {
            return i;
        }
        int i2 = rectLIZJ.top - rectLIZJ2.top;
        if (i2 != 0) {
            return i2;
        }
        int iHeight = rectLIZJ2.height() - rectLIZJ.height();
        if (iHeight != 0) {
            return iHeight;
        }
        int iWidth = rectLIZJ2.width() - rectLIZJ.width();
        if (iWidth != 0) {
            return iWidth;
        }
        return 0;
    }

    public final void LJFF(int i, BaseSlcViewManager<?> baseSlcViewManager, boolean z) {
        int i2 = this.d;
        if (i2 == i) {
            return;
        }
        BaseSlcViewManager<?> baseSlcViewManager2 = this.e;
        boolean z2 = this.f;
        this.d = i;
        this.e = baseSlcViewManager;
        this.f = z;
        if (!z) {
            LJ(i, 128, baseSlcViewManager);
        }
        if (!z2) {
            LJ(i2, 256, baseSlcViewManager2);
        }
    }

    public final boolean LJ(int i, int i2, BaseSlcViewManager<?> baseSlcViewManager) {
        ViewParent parent;
        AccessibilityEvent accessibilityEventObtain;
        Object orNull;
        if (i == Integer.MIN_VALUE || (parent = this.h.getParent()) == null) {
            return false;
        }
        if (i == -1) {
            accessibilityEventObtain = AccessibilityEvent.obtain(i2);
            this.h.onInitializeAccessibilityEvent(accessibilityEventObtain);
            BaseSlcViewManager<?> baseSlcViewManager2 = this.i;
            String strLJFF = baseSlcViewManager2.LJFF();
            accessibilityEventObtain.getText().add(strLJFF);
            accessibilityEventObtain.setContentDescription(strLJFF);
            if (!baseSlcViewManager2.l) {
                baseSlcViewManager2.LIZJ();
            }
            String strLIZIZ = AccessibilityManagerAccessibilityStateChangeListenerC1897200zMR.LIZIZ(C0DZ4.LJIILL(baseSlcViewManager2.i));
            if (strLIZIZ != null || (strLIZIZ = baseSlcViewManager2.LJI()) != null) {
                accessibilityEventObtain.setClassName(strLIZIZ);
            }
        } else {
            accessibilityEventObtain = AccessibilityEvent.obtain(i2);
            if (baseSlcViewManager != null) {
                orNull = baseSlcViewManager;
            } else {
                orNull = CollectionsKt___CollectionsKt.getOrNull(this.b, i);
            }
            if (orNull != null) {
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompatLIZIZ = LIZIZ(i, baseSlcViewManager, null);
                accessibilityEventObtain.getText().add(accessibilityNodeInfoCompatLIZIZ.getText());
                accessibilityEventObtain.setContentDescription(accessibilityNodeInfoCompatLIZIZ.getContentDescription());
                accessibilityEventObtain.setScrollable(accessibilityNodeInfoCompatLIZIZ.isScrollable());
                accessibilityEventObtain.setPassword(accessibilityNodeInfoCompatLIZIZ.isPassword());
                accessibilityEventObtain.setEnabled(accessibilityNodeInfoCompatLIZIZ.isEnabled());
                accessibilityEventObtain.setChecked(accessibilityNodeInfoCompatLIZIZ.isChecked());
                accessibilityEventObtain.setClassName(accessibilityNodeInfoCompatLIZIZ.getClassName());
                AccessibilityRecordCompat.setSource(accessibilityEventObtain, this.h, i);
                accessibilityEventObtain.setPackageName(this.h.getContext().getPackageName());
            } else {
                SlcDebug.assertNotPossible(null, new ALambdaS63S0001000_4(i, 2));
            }
        }
        return parent.requestSendAccessibilityEvent(this.h, accessibilityEventObtain);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v51, types: [android.view.View] */
    public final AccessibilityNodeInfoCompat LIZIZ(int i, BaseSlcViewManager<?> baseSlcViewManager, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        boolean z;
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatObtain = accessibilityNodeInfoCompat;
        if (accessibilityNodeInfoCompat == null) {
            accessibilityNodeInfoCompatObtain = AccessibilityNodeInfoCompat.obtain();
        }
        if (i != -1 && i < this.b.size()) {
            accessibilityNodeInfoCompatObtain.setEnabled(true);
            accessibilityNodeInfoCompatObtain.setFocusable(true);
            accessibilityNodeInfoCompatObtain.setClassName(this.h.getClass().getName());
            Rect rect = j;
            accessibilityNodeInfoCompatObtain.setBoundsInParent(rect);
            accessibilityNodeInfoCompatObtain.setBoundsInScreen(rect);
            accessibilityNodeInfoCompatObtain.setParent(this.h);
            accessibilityNodeInfoCompatObtain.setSource(this.h, i);
            accessibilityNodeInfoCompatObtain.setPackageName(this.h.getContext().getPackageName());
            if (baseSlcViewManager == null) {
                baseSlcViewManager = (BaseSlcViewManager) CollectionsKt___CollectionsKt.getOrNull(this.b, i);
            }
            if (baseSlcViewManager != null) {
                String strLJFF = baseSlcViewManager.LJFF();
                accessibilityNodeInfoCompatObtain.setText(strLJFF);
                accessibilityNodeInfoCompatObtain.setContentDescription(strLJFF);
                if (!baseSlcViewManager.l) {
                    baseSlcViewManager.LIZJ();
                }
                String strLIZIZ = AccessibilityManagerAccessibilityStateChangeListenerC1897200zMR.LIZIZ(C0DZ4.LJIILL(baseSlcViewManager.i));
                if (strLIZIZ != null || (strLIZIZ = baseSlcViewManager.LJI()) != null) {
                    accessibilityNodeInfoCompatObtain.setClassName(strLIZIZ);
                }
                if (baseSlcViewManager.C2 != null && (!baseSlcViewManager.a.getEvalAction(r1, null, null).getDisable())) {
                    accessibilityNodeInfoCompatObtain.setClickable(true);
                    accessibilityNodeInfoCompatObtain.addAction(16);
                }
                if (baseSlcViewManager.G2 != null && (!baseSlcViewManager.a.getEvalAction(r1, null, null).getDisable())) {
                    accessibilityNodeInfoCompatObtain.setLongClickable(true);
                    accessibilityNodeInfoCompatObtain.addAction(32);
                }
                BaseSlcViewGroupManager<?> parent = baseSlcViewManager.getParent();
                Rect rect2 = new Rect();
                while (true) {
                    if (parent != null) {
                        if (parent.LJII()) {
                            accessibilityNodeInfoCompatObtain.setParent(parent.getView());
                            LIZJ(parent, rect2);
                            break;
                        }
                        parent = parent.getParent();
                    } else {
                        this.h.getGlobalVisibleRect(rect2);
                        break;
                    }
                }
                Rect rectLIZJ = LIZJ(baseSlcViewManager, null);
                int i2 = rectLIZJ.left;
                int i3 = rect2.left;
                int i4 = rectLIZJ.top;
                int i5 = rect2.top;
                accessibilityNodeInfoCompatObtain.setBoundsInParent(new Rect(i2 - i3, i4 - i5, rectLIZJ.right - i3, rectLIZJ.bottom - i5));
                accessibilityNodeInfoCompatObtain.setBoundsInScreen(rectLIZJ);
                if (!rectLIZJ.isEmpty() && this.h.getWindowVisibility() == 0) {
                    Object parent2 = this.h.getParent();
                    while (true) {
                        if (parent2 instanceof View) {
                            View view = (View) parent2;
                            if (view.getAlpha() <= 0 || view.getVisibility() != 0) {
                                break;
                            }
                            parent2 = view.getParent();
                        } else if (parent2 != null) {
                            z = true;
                        }
                    }
                    z = false;
                    accessibilityNodeInfoCompatObtain.setVisibleToUser(z);
                } else {
                    z = false;
                    accessibilityNodeInfoCompatObtain.setVisibleToUser(z);
                }
            }
            if (accessibilityNodeInfoCompatObtain.getText() == null && accessibilityNodeInfoCompatObtain.getContentDescription() == null) {
                SlcDebug.assertNotPossible(null, AFLambdaS335S0000000_37.get$arr$(52));
            }
            int actions = accessibilityNodeInfoCompatObtain.getActions();
            if ((actions & 64) != 0) {
                SlcDebug.assertNotPossible(null, AFLambdaS335S0000000_37.get$arr$(53));
            }
            if ((actions & 128) != 0) {
                SlcDebug.assertNotPossible(null, AFLambdaS335S0000000_37.get$arr$(54));
            }
            if (this.c == i) {
                accessibilityNodeInfoCompatObtain.setAccessibilityFocused(true);
                accessibilityNodeInfoCompatObtain.addAction(128);
                return accessibilityNodeInfoCompatObtain;
            }
            accessibilityNodeInfoCompatObtain.setAccessibilityFocused(false);
            accessibilityNodeInfoCompatObtain.addAction(64);
            return accessibilityNodeInfoCompatObtain;
        }
        SlcDebug.assertNotPossible(null, AFLambdaS335S0000000_37.get$arr$(51));
        return accessibilityNodeInfoCompatObtain;
    }
}
