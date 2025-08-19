package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.ListMenuItemView;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;
import java.lang.reflect.Method;

/* renamed from: X.1CJ6, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CJ6 extends C2232531CJk implements C1CJ7 {
    public static final Method D;
    public C1CJ7 C;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                D = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
        }
    }

    @Override // X.C1CJ7
    public final void LIZ(C1CJJ c1cjj, C1CJK c1cjk) {
        C1CJ7 c1cj7 = this.C;
        if (c1cj7 != null) {
            c1cj7.LIZ(c1cjj, c1cjk);
        }
    }

    @Override // X.C1CJ7
    public final void LIZIZ(C1CJJ c1cjj, MenuItem menuItem) {
        C1CJ7 c1cj7 = this.C;
        if (c1cj7 != null) {
            c1cj7.LIZIZ(c1cjj, menuItem);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1CJ0, X.1CJ5] */
    @Override // X.C2232531CJk
    public final C1CJ0 LIZJ(final Context context, final boolean z) {
        ?? r0 = new C1CJ0(context, z) { // from class: X.1CJ5
            public final int n;
            public final int o;
            public C1CJ7 p;
            public C1CJK q;

            public void setHoverListener(C1CJ7 c1cj7) {
                this.p = c1cj7;
            }

            @Override // X.C1CJ0, android.widget.AbsListView
            public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
                super.setSelector(drawable);
            }

            @Override // X.C1CJ0, android.widget.AbsListView, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                        }
                    } catch (Exception unused) {
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // X.C1CJ0, android.view.View
            public final boolean onHoverEvent(MotionEvent motionEvent) {
                C1CJA c1cja;
                int headersCount;
                C1CJK c1cjkLIZJ;
                int iPointToPosition;
                int i;
                if (this.p != null) {
                    ListAdapter adapter = getAdapter();
                    if (adapter instanceof HeaderViewListAdapter) {
                        HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                        headersCount = headerViewListAdapter.getHeadersCount();
                        c1cja = (C1CJA) headerViewListAdapter.getWrappedAdapter();
                    } else {
                        c1cja = (C1CJA) adapter;
                        headersCount = 0;
                    }
                    if (motionEvent.getAction() != 10 && (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i = iPointToPosition - headersCount) >= 0 && i < c1cja.getCount()) {
                        c1cjkLIZJ = c1cja.LIZJ(i);
                    } else {
                        c1cjkLIZJ = null;
                    }
                    C1CJK c1cjk = this.q;
                    if (c1cjk != c1cjkLIZJ) {
                        C1CJJ c1cjj = c1cja.a;
                        if (c1cjk != null) {
                            this.p.LIZIZ(c1cjj, c1cjk);
                        }
                        this.q = c1cjkLIZJ;
                        if (c1cjkLIZJ != null) {
                            this.p.LIZ(c1cjj, c1cjkLIZJ);
                        }
                    }
                }
                return super.onHoverEvent(motionEvent);
            }

            {
                super(context, z);
                if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                    this.n = 21;
                    this.o = 22;
                } else {
                    this.n = 22;
                    this.o = 21;
                }
            }

            @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                C1CJA c1cja;
                ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
                if (listMenuItemView != null) {
                    if (i == this.n) {
                        if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                            performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                        }
                        return true;
                    }
                    if (i == this.o) {
                        setSelection(-1);
                        ListAdapter adapter = getAdapter();
                        if (adapter instanceof HeaderViewListAdapter) {
                            c1cja = (C1CJA) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                        } else {
                            c1cja = (C1CJA) adapter;
                        }
                        c1cja.a.close(false);
                        return true;
                    }
                }
                return super.onKeyDown(i, keyEvent);
            }
        };
        r0.setHoverListener(this);
        return r0;
    }

    public C1CJ6(Context context, int i, int i2) {
        super(context, null, i, i2);
    }
}
