package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfScreenDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zd6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1907530zd6 {
    public final View LIZ;
    public final View LIZIZ;
    public Rect LIZJ;
    public final InterfaceC1907540zd7 LIZLLL;
    public final Window.Callback LJ;
    public int LJFF;
    public MotionEvent LJI;
    public final int LJII;
    public boolean LJIIIIZZ;

    public static boolean LIZ(MotionEvent motionEvent, View view) {
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
        int i = iArr[0];
        return new Rect(i, iArr[1], view.getWidth() + i, iArr[1] + view.getHeight()).contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
    }

    public C1907530zd6(NearbyHalfScreenDialog dialog, View view, View view2, Rect rect, Context context, NearbyHalfScreenDialog callback) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = view;
        this.LIZIZ = view2;
        this.LIZJ = rect;
        this.LIZLLL = callback;
        this.LJII = ViewConfiguration.get(context).getScaledTouchSlop();
        Window window = dialog.getWindow();
        if (window != null) {
            this.LJ = window.getCallback();
            window.setCallback(new Window.Callback() { // from class: X.0zd5
                @Override // android.view.Window.Callback
                public final void onAttachedToWindow() {
                    Window.Callback callback2 = this.a.LJ;
                    if (callback2 != null) {
                        callback2.onAttachedToWindow();
                    }
                }

                @Override // android.view.Window.Callback
                public final void onContentChanged() {
                    Window.Callback callback2 = this.a.LJ;
                    if (callback2 != null) {
                        callback2.onContentChanged();
                    }
                }

                @Override // android.view.Window.Callback
                public final void onDetachedFromWindow() {
                    Window.Callback callback2 = this.a.LJ;
                    if (callback2 != null) {
                        callback2.onDetachedFromWindow();
                    }
                }

                @Override // android.view.Window.Callback
                public final boolean onSearchRequested() {
                    Boolean boolValueOf;
                    Window.Callback callback2 = this.a.LJ;
                    if (callback2 != null) {
                        boolValueOf = Boolean.valueOf(callback2.onSearchRequested());
                    } else {
                        boolValueOf = null;
                    }
                    return C547560LSt.LIZLLL(boolValueOf, false);
                }

                @Override // android.view.Window.Callback
                public final void onActionModeFinished(ActionMode actionMode) {
                    Window.Callback callback2 = this.a.LJ;
                    if (callback2 != null) {
                        callback2.onActionModeFinished(actionMode);
                    }
                }

                @Override // android.view.Window.Callback
                public final void onActionModeStarted(ActionMode actionMode) {
                    Window.Callback callback2 = this.a.LJ;
                    if (callback2 != null) {
                        callback2.onActionModeStarted(actionMode);
                    }
                }

                @Override // android.view.Window.Callback
                public final View onCreatePanelView(int i) {
                    Window.Callback callback2 = this.a.LJ;
                    if (callback2 != null) {
                        return callback2.onCreatePanelView(i);
                    }
                    return null;
                }

                @Override // android.view.Window.Callback
                public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
                    Window.Callback callback2 = this.a.LJ;
                    if (callback2 != null) {
                        callback2.onWindowAttributesChanged(layoutParams);
                    }
                }

                @Override // android.view.Window.Callback
                public final void onWindowFocusChanged(boolean z) {
                    Window.Callback callback2 = this.a.LJ;
                    if (callback2 != null) {
                        callback2.onWindowFocusChanged(z);
                    }
                }

                @Override // android.view.Window.Callback
                public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback2) {
                    Window.Callback callback3 = this.a.LJ;
                    if (callback3 != null) {
                        return callback3.onWindowStartingActionMode(callback2);
                    }
                    return null;
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf;
                    Window.Callback callback2 = this.a.LJ;
                    if (callback2 != null) {
                        boolValueOf = Boolean.valueOf(callback2.dispatchGenericMotionEvent(motionEvent));
                    } else {
                        boolValueOf = null;
                    }
                    return C547560LSt.LIZLLL(boolValueOf, false);
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
                    Boolean boolValueOf;
                    Window.Callback callback2 = this.a.LJ;
                    if (callback2 != null) {
                        boolValueOf = Boolean.valueOf(callback2.dispatchKeyShortcutEvent(keyEvent));
                    } else {
                        boolValueOf = null;
                    }
                    return C547560LSt.LIZLLL(boolValueOf, false);
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
                    Boolean boolValueOf;
                    Window.Callback callback2 = this.a.LJ;
                    if (callback2 != null) {
                        boolValueOf = Boolean.valueOf(callback2.dispatchPopulateAccessibilityEvent(accessibilityEvent));
                    } else {
                        boolValueOf = null;
                    }
                    return C547560LSt.LIZLLL(boolValueOf, false);
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf;
                    Window.Callback callback2 = this.a.LJ;
                    if (callback2 != null) {
                        boolValueOf = Boolean.valueOf(callback2.dispatchTrackballEvent(motionEvent));
                    } else {
                        boolValueOf = null;
                    }
                    return C547560LSt.LIZLLL(boolValueOf, false);
                }

                @Override // android.view.Window.Callback
                public final boolean onSearchRequested(SearchEvent searchEvent) {
                    Boolean boolValueOf;
                    Window.Callback callback2 = this.a.LJ;
                    if (callback2 != null) {
                        boolValueOf = Boolean.valueOf(callback2.onSearchRequested(searchEvent));
                    } else {
                        boolValueOf = null;
                    }
                    return C547560LSt.LIZLLL(boolValueOf, false);
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
                    Boolean boolValueOf;
                    if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
                        this.a.LIZLLL.onBackKeyDown();
                    }
                    Window.Callback callback2 = this.a.LJ;
                    if (callback2 != null) {
                        boolValueOf = Boolean.valueOf(callback2.dispatchKeyEvent(keyEvent));
                    } else {
                        boolValueOf = null;
                    }
                    return C547560LSt.LIZLLL(boolValueOf, false);
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
                    Integer numValueOf;
                    Integer numValueOf2;
                    boolean z;
                    Boolean boolValueOf;
                    C1907530zd6 c1907530zd6 = this.a;
                    c1907530zd6.getClass();
                    Boolean boolValueOf2 = null;
                    if (motionEvent != null) {
                        numValueOf = Integer.valueOf(motionEvent.getAction());
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        if (numValueOf.intValue() == 0) {
                            if (C1907530zd6.LIZ(motionEvent, c1907530zd6.LIZ)) {
                                c1907530zd6.LJFF = 1;
                            } else {
                                Rect rect2 = c1907530zd6.LIZJ;
                                if (rect2 != null) {
                                    boolValueOf = Boolean.valueOf(rect2.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY()));
                                } else {
                                    boolValueOf = null;
                                }
                                if (C547560LSt.LIZLLL(boolValueOf, false)) {
                                    c1907530zd6.LJFF = 2;
                                } else if (C1907530zd6.LIZ(motionEvent, c1907530zd6.LIZIZ)) {
                                    c1907530zd6.LJFF = 3;
                                }
                            }
                            c1907530zd6.LJI = motionEvent;
                        } else if (numValueOf.intValue() == 2) {
                            MotionEvent motionEvent2 = c1907530zd6.LJI;
                            if (motionEvent2 != null) {
                                numValueOf2 = Integer.valueOf((int) motionEvent2.getRawY());
                            } else {
                                numValueOf2 = null;
                            }
                            if (Math.abs(C547560LSt.LIZIZ(0, numValueOf2) - ((int) motionEvent.getRawX())) >= c1907530zd6.LJII) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int i = c1907530zd6.LJFF;
                            if (i == 3 || i == 4) {
                                if (c1907530zd6.LJI != null && z && !c1907530zd6.LJIIIIZZ) {
                                    c1907530zd6.LIZLLL.onEffectAction("scroll");
                                    c1907530zd6.LJIIIIZZ = true;
                                }
                                c1907530zd6.LJFF = 4;
                            }
                        } else if (numValueOf.intValue() == 1) {
                            int i2 = c1907530zd6.LJFF;
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    if (i2 == 3 && !c1907530zd6.LJIIIIZZ) {
                                        c1907530zd6.LIZLLL.onEffectAction("click");
                                    }
                                } else {
                                    c1907530zd6.LIZLLL.onCLickHighLightArea();
                                }
                            } else {
                                c1907530zd6.LIZLLL.onClickCloseBtn();
                            }
                        }
                    }
                    Window.Callback callback2 = this.a.LJ;
                    if (callback2 != null) {
                        boolValueOf2 = Boolean.valueOf(callback2.dispatchTouchEvent(motionEvent));
                    }
                    return C547560LSt.LIZLLL(boolValueOf2, false);
                }

                @Override // android.view.Window.Callback
                public final void onPanelClosed(int i, Menu menu) {
                    Intrinsics.checkNotNullParameter(menu, "menu");
                    Window.Callback callback2 = this.a.LJ;
                    if (callback2 != null) {
                        callback2.onPanelClosed(i, menu);
                    }
                }

                @Override // android.view.Window.Callback
                public final boolean onCreatePanelMenu(int i, Menu menu) {
                    Boolean boolValueOf;
                    Intrinsics.checkNotNullParameter(menu, "menu");
                    Window.Callback callback2 = this.a.LJ;
                    if (callback2 != null) {
                        boolValueOf = Boolean.valueOf(callback2.onCreatePanelMenu(i, menu));
                    } else {
                        boolValueOf = null;
                    }
                    return C547560LSt.LIZLLL(boolValueOf, false);
                }

                @Override // android.view.Window.Callback
                public final boolean onMenuItemSelected(int i, MenuItem item) {
                    Boolean boolValueOf;
                    Intrinsics.checkNotNullParameter(item, "item");
                    Window.Callback callback2 = this.a.LJ;
                    if (callback2 != null) {
                        boolValueOf = Boolean.valueOf(callback2.onMenuItemSelected(i, item));
                    } else {
                        boolValueOf = null;
                    }
                    return C547560LSt.LIZLLL(boolValueOf, false);
                }

                @Override // android.view.Window.Callback
                public final boolean onMenuOpened(int i, Menu menu) {
                    Boolean boolValueOf;
                    Intrinsics.checkNotNullParameter(menu, "menu");
                    Window.Callback callback2 = this.a.LJ;
                    if (callback2 != null) {
                        boolValueOf = Boolean.valueOf(callback2.onMenuOpened(i, menu));
                    } else {
                        boolValueOf = null;
                    }
                    return C547560LSt.LIZLLL(boolValueOf, false);
                }

                @Override // android.view.Window.Callback
                public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback2, int i) {
                    Window.Callback callback3 = this.a.LJ;
                    if (callback3 != null) {
                        return callback3.onWindowStartingActionMode(callback2, i);
                    }
                    return null;
                }

                @Override // android.view.Window.Callback
                public final boolean onPreparePanel(int i, View view3, Menu menu) {
                    Boolean boolValueOf;
                    Intrinsics.checkNotNullParameter(menu, "menu");
                    Window.Callback callback2 = this.a.LJ;
                    if (callback2 != null) {
                        boolValueOf = Boolean.valueOf(callback2.onPreparePanel(i, view3, menu));
                    } else {
                        boolValueOf = null;
                    }
                    return C547560LSt.LIZLLL(boolValueOf, false);
                }
            });
        }
    }
}
