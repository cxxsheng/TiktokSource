package androidx.appcompat.widget;

import X.AbstractC2232491CJg;
import X.C1CJB;
import X.C1CJG;
import X.C1CJJ;
import X.C1CJK;
import X.C1CJL;
import X.C1CK6;
import X.C1CK7;
import X.C1CK8;
import X.C1CK9;
import X.C1CKA;
import X.C1CKB;
import X.C1CKF;
import X.C2232511CJi;
import X.C2232541CJl;
import X.C840080Wqh;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuPresenter;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public final class ActionMenuPresenter extends C1CKA {
    public C840080Wqh j;
    public Drawable k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5052m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public final SparseBooleanArray s;

    /* renamed from: t, reason: collision with root package name */
    public C1CK7 f5053t;
    public C1CK6 u;
    public C1CK8 v;
    public C2232511CJi w;
    public final C1CK9 x;
    public int y;

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: X.1CKE
            @Override // android.os.Parcelable.Creator
            public final ActionMenuPresenter.SavedState[] newArray(int i) {
                return new ActionMenuPresenter.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final ActionMenuPresenter.SavedState createFromParcel(Parcel parcel) {
                return new ActionMenuPresenter.SavedState(parcel);
            }
        };
        public int a;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public SavedState() {
        }

        public SavedState(Parcel parcel) {
            this.a = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
        }
    }

    public final boolean LIZJ() {
        C1CK7 c1ck7 = this.f5053t;
        if (c1ck7 != null && c1ck7.LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.C1CJN
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.a = this.y;
        return savedState;
    }

    public final boolean LIZIZ() {
        Object obj;
        C1CK8 c1ck8 = this.v;
        if (c1ck8 != null && (obj = this.h) != null) {
            TimonTransmit.android_view_View_removeCallbacks((View) obj, c1ck8);
            this.v = null;
            return true;
        }
        C1CK7 c1ck7 = this.f5053t;
        if (c1ck7 != null) {
            if (c1ck7.LIZIZ()) {
                c1ck7.LJIIIZ.dismiss();
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.1CK8, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.1CK7] */
    public final boolean LIZLLL() {
        C1CJJ c1cjj;
        if (this.f5052m && !LIZJ() && (c1cjj = this.c) != null && this.h != null && this.v == null && !c1cjj.getNonActionItems().isEmpty()) {
            final Context context = this.b;
            final C1CJJ c1cjj2 = this.c;
            final C840080Wqh c840080Wqh = this.j;
            final ?? r3 = new C2232541CJl(context, c1cjj2, c840080Wqh) { // from class: X.1CK7
                @Override // X.C2232541CJl
                public final void LIZJ() {
                    C1CJJ c1cjj3 = this.LJIIL.c;
                    if (c1cjj3 != null) {
                        c1cjj3.close();
                    }
                    this.LJIIL.f5053t = null;
                    super.LIZJ();
                }

                {
                    this.LJI = 8388613;
                    C1CK9 c1ck9 = this.LJIIL.x;
                    this.LJIIIIZZ = c1ck9;
                    AbstractC2232491CJg abstractC2232491CJg = this.LJIIIZ;
                    if (abstractC2232491CJg != null) {
                        abstractC2232491CJg.setCallback(c1ck9);
                    }
                }
            };
            ?? r1 = new Runnable(r3) { // from class: X.1CK8
                public CallbackRunnable _d_p;
                public final C1CK7 a;

                @Override // java.lang.Runnable
                public final void run() {
                    C1CJJ c1cjj3 = this.b.c;
                    if (c1cjj3 != null) {
                        c1cjj3.changeMenuMode();
                    }
                    View view = (View) this.b.h;
                    if (view != null && view.getWindowToken() != null) {
                        C1CK7 c1ck7 = this.a;
                        if (!c1ck7.LIZIZ()) {
                            if (c1ck7.LJFF != null) {
                                c1ck7.LIZLLL(0, 0, false, false);
                                this.b.f5053t = this.a;
                            }
                        } else {
                            this.b.f5053t = this.a;
                        }
                    }
                    this.b.v = null;
                }

                {
                    this.a = r3;
                }
            };
            this.v = r1;
            TimonTransmit.android_view_View_post((View) this.h, r1);
            return true;
        }
        return false;
    }

    @Override // X.C1CJN
    public final boolean flagActionItems() {
        int size;
        ArrayList<C1CJK> visibleItems;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        C1CJJ c1cjj = this.c;
        if (c1cjj != null) {
            visibleItems = c1cjj.getVisibleItems();
            size = visibleItems.size();
        } else {
            size = 0;
            visibleItems = null;
        }
        int i2 = this.q;
        int i3 = this.p;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) this.h;
        int i4 = 0;
        boolean z4 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 2;
            z = true;
            if (i4 >= size) {
                break;
            }
            C1CJK c1cjk = visibleItems.get(i4);
            int i7 = c1cjk.LJJI;
            if ((i7 & 2) == 2) {
                i5++;
            } else if ((i7 & 1) == 1) {
                i6++;
            } else {
                z4 = true;
            }
            if (this.r && c1cjk.LJJIIJ) {
                i2 = 0;
            }
            i4++;
        }
        if (this.f5052m && (z4 || i6 + i5 > i2)) {
            i2--;
        }
        int i8 = i2 - i5;
        SparseBooleanArray sparseBooleanArray = this.s;
        sparseBooleanArray.clear();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            C1CJK c1cjk2 = visibleItems.get(i9);
            int i11 = c1cjk2.LJJI;
            if ((i11 & 2) == i) {
                View viewLIZ = LIZ(c1cjk2, null, viewGroup);
                viewLIZ.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewLIZ.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                int i12 = c1cjk2.LIZIZ;
                if (i12 != 0) {
                    sparseBooleanArray.put(i12, z);
                }
                c1cjk2.LJI(z);
            } else if ((i11 & 1) == z) {
                int i13 = c1cjk2.LIZIZ;
                boolean z5 = sparseBooleanArray.get(i13);
                if ((i8 > 0 || z5) && i3 > 0) {
                    z2 = true;
                    if (1 != 0) {
                        View viewLIZ2 = LIZ(c1cjk2, null, viewGroup);
                        viewLIZ2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewLIZ2.getMeasuredWidth();
                        i3 -= measuredWidth2;
                        if (i10 == 0) {
                            i10 = measuredWidth2;
                        }
                        if (i3 + i10 > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z2 = true & z3;
                        if (z2 && i13 != 0) {
                            sparseBooleanArray.put(i13, true);
                        }
                        i8--;
                        c1cjk2.LJI(z2);
                    }
                } else {
                    z2 = false;
                }
                if (z5) {
                    sparseBooleanArray.put(i13, false);
                    for (int i14 = 0; i14 < i9; i14++) {
                        C1CJK c1cjk3 = visibleItems.get(i14);
                        if (c1cjk3.LIZIZ == i13) {
                            if ((c1cjk3.LJJ & 32) == 32) {
                                i8++;
                            }
                            c1cjk3.LJI(false);
                        }
                    }
                }
                if (z2) {
                    i8--;
                }
                c1cjk2.LJI(z2);
            } else {
                c1cjk2.LJI(false);
            }
            i9++;
            i = 2;
            z = true;
        }
        return z;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1CK9] */
    public ActionMenuPresenter(Context context) {
        super(context);
        this.s = new SparseBooleanArray();
        this.x = new C1CJG() { // from class: X.1CK9
            @Override // X.C1CJG
            public final boolean LIZ(C1CJJ c1cjj) {
                ActionMenuPresenter actionMenuPresenter = this.a;
                if (c1cjj == actionMenuPresenter.c) {
                    return false;
                }
                actionMenuPresenter.y = ((C1CJL) c1cjj).getItem().getItemId();
                C1CJG c1cjg = this.a.e;
                if (c1cjg == null) {
                    return false;
                }
                return c1cjg.LIZ(c1cjj);
            }

            @Override // X.C1CJG
            public final void onCloseMenu(C1CJJ c1cjj, boolean z) {
                if (c1cjj instanceof C1CJL) {
                    c1cjj.getRootMenu().close(false);
                }
                C1CJG c1cjg = this.a.e;
                if (c1cjg != null) {
                    c1cjg.onCloseMenu(c1cjj, z);
                }
            }
        };
    }

    @Override // X.C1CJN
    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof SavedState) && (i = ((SavedState) parcelable).a) > 0 && (menuItemFindItem = this.c.findItem(i)) != null) {
            onSubMenuSelected((C1CJL) menuItemFindItem.getSubMenu());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.1CJl, X.1CK6] */
    @Override // X.C1CJN
    public final boolean onSubMenuSelected(final C1CJL c1cjl) {
        boolean z;
        if (!c1cjl.hasVisibleItems()) {
            return false;
        }
        C1CJL c1cjl2 = c1cjl;
        while (c1cjl2.getParentMenu() != this.c) {
            c1cjl2 = (C1CJL) c1cjl2.getParentMenu();
        }
        MenuItem item = c1cjl2.getItem();
        ViewGroup viewGroup = (ViewGroup) this.h;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                final View childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof C1CJB) && ((C1CJB) childAt).getItemData() == item) {
                    if (childAt != 0) {
                        this.y = c1cjl.getItem().getItemId();
                        int size = c1cjl.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                MenuItem item2 = c1cjl.getItem(i2);
                                if (item2.isVisible() && item2.getIcon() != null) {
                                    z = true;
                                    break;
                                }
                                i2++;
                            } else {
                                z = false;
                                break;
                            }
                        }
                        final Context context = this.b;
                        ?? r1 = new C2232541CJl(context, c1cjl, childAt) { // from class: X.1CK6
                            @Override // X.C2232541CJl
                            public final void LIZJ() {
                                ActionMenuPresenter actionMenuPresenter = this.LJIIL;
                                actionMenuPresenter.u = null;
                                actionMenuPresenter.y = 0;
                                super.LIZJ();
                            }

                            {
                                if ((((C1CJK) c1cjl.getItem()).LJJ & 32) != 32) {
                                    View view = this.LJIIL.j;
                                    this.LJFF = view == null ? (View) this.LJIIL.h : view;
                                }
                                C1CK9 c1ck9 = this.LJIIL.x;
                                this.LJIIIIZZ = c1ck9;
                                AbstractC2232491CJg abstractC2232491CJg = this.LJIIIZ;
                                if (abstractC2232491CJg != null) {
                                    abstractC2232491CJg.setCallback(c1ck9);
                                }
                            }
                        };
                        this.u = r1;
                        r1.LJII = z;
                        AbstractC2232491CJg abstractC2232491CJg = r1.LJIIIZ;
                        if (abstractC2232491CJg != null) {
                            abstractC2232491CJg.LIZLLL(z);
                        }
                        C1CK6 c1ck6 = this.u;
                        if (!c1ck6.LIZIZ()) {
                            if (c1ck6.LJFF == null) {
                                throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                            }
                            c1ck6.LIZLLL(0, 0, false, false);
                        }
                        C1CJG c1cjg = this.e;
                        if (c1cjg != null) {
                            c1cjg.LIZ(c1cjl);
                        }
                        return true;
                    }
                } else {
                    i++;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1CJN
    public final void updateMenuView(boolean z) {
        int size;
        int i;
        C1CJK itemData;
        ViewGroup viewGroup = (ViewGroup) this.h;
        ArrayList<C1CJK> nonActionItems = null;
        if (viewGroup != null) {
            C1CJJ c1cjj = this.c;
            if (c1cjj != null) {
                c1cjj.flagActionItems();
                ArrayList<C1CJK> visibleItems = this.c.getVisibleItems();
                int size2 = visibleItems.size();
                i = 0;
                for (int i2 = 0; i2 < size2; i2++) {
                    C1CJK c1cjk = visibleItems.get(i2);
                    if ((c1cjk.LJJ & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        if (childAt instanceof C1CJB) {
                            itemData = ((C1CJB) childAt).getItemData();
                        } else {
                            itemData = null;
                        }
                        View viewLIZ = LIZ(c1cjk, childAt, viewGroup);
                        if (c1cjk != itemData) {
                            viewLIZ.setPressed(false);
                            viewLIZ.jumpDrawablesToCurrentState();
                        }
                        if (viewLIZ != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewLIZ.getParent();
                            if (viewGroup2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, viewLIZ);
                            }
                            ((ViewGroup) this.h).addView(viewLIZ, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.j) {
                    i++;
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup, i);
                }
            }
        }
        ((View) this.h).requestLayout();
        C1CJJ c1cjj2 = this.c;
        if (c1cjj2 != null) {
            ArrayList<C1CJK> actionItems = c1cjj2.getActionItems();
            int size3 = actionItems.size();
            for (int i3 = 0; i3 < size3; i3++) {
                actionItems.get(i3);
            }
        }
        C1CJJ c1cjj3 = this.c;
        if (c1cjj3 != null) {
            nonActionItems = c1cjj3.getNonActionItems();
        }
        if (this.f5052m && nonActionItems != null && ((size = nonActionItems.size()) != 1 ? size > 0 : (!nonActionItems.get(0).LJJIIJ))) {
            if (this.j == null) {
                this.j = new C840080Wqh(this, this.a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.j.getParent();
            if (viewGroup3 != this.h) {
                if (viewGroup3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, this.j);
                }
                ViewGroup viewGroup4 = (ViewGroup) this.h;
                C840080Wqh c840080Wqh = this.j;
                viewGroup4.getClass();
                C1CKB c1ckb = new C1CKB();
                ((LinearLayout.LayoutParams) c1ckb).gravity = 16;
                c1ckb.LIZ = true;
                viewGroup4.addView(c840080Wqh, c1ckb);
            }
        } else {
            C840080Wqh c840080Wqh2 = this.j;
            if (c840080Wqh2 != null) {
                Object parent = c840080Wqh2.getParent();
                Object obj = this.h;
                if (parent == obj) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) obj, this.j);
                }
            }
        }
        ((ActionMenuView) this.h).setOverflowReserved(this.f5052m);
    }

    @Override // X.C1CJN
    public final void onCloseMenu(C1CJJ c1cjj, boolean z) {
        LIZIZ();
        C1CK6 c1ck6 = this.u;
        if (c1ck6 != null && c1ck6.LIZIZ()) {
            c1ck6.LJIIIZ.dismiss();
        }
        C1CJG c1cjg = this.e;
        if (c1cjg != null) {
            c1cjg.onCloseMenu(c1cjj, z);
        }
    }

    @Override // X.C1CJN
    public final void initForMenu(Context context, C1CJJ c1cjj) {
        this.b = context;
        LayoutInflater.from(context);
        this.c = c1cjj;
        Resources resources = context.getResources();
        C1CKF c1ckf = new C1CKF(context);
        if (!this.n) {
            this.f5052m = true;
        }
        this.o = context.getResources().getDisplayMetrics().widthPixels / 2;
        this.q = c1ckf.LIZ();
        int measuredWidth = this.o;
        if (this.f5052m) {
            if (this.j == null) {
                C840080Wqh c840080Wqh = new C840080Wqh(this, this.a);
                this.j = c840080Wqh;
                if (this.l) {
                    c840080Wqh.setImageDrawable(this.k);
                    this.k = null;
                    this.l = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.j.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.j.getMeasuredWidth();
        } else {
            this.j = null;
        }
        this.p = measuredWidth;
        resources.getDisplayMetrics();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v3, types: [X.1CJB] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    public final View LIZ(C1CJK c1cjk, View view, ViewGroup viewGroup) {
        ActionMenuItemView actionMenuItemView;
        View actionView = c1cjk.getActionView();
        int i = 0;
        if (actionView == null || c1cjk.LJ()) {
            if (view instanceof C1CJB) {
                actionMenuItemView = (C1CJB) view;
            } else {
                actionMenuItemView = (C1CJB) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.d, this.g, viewGroup, false);
            }
            actionMenuItemView.initialize(c1cjk, 0);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker((ActionMenuView) this.h);
            if (this.w == null) {
                this.w = new C2232511CJi(this);
            }
            actionMenuItemView2.setPopupCallback(this.w);
            actionView = actionMenuItemView;
        }
        if (c1cjk.LJJIIJ) {
            i = 8;
        }
        actionView.setVisibility(i);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!((LinearLayoutCompat) viewGroup).checkLayoutParams(layoutParams)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(actionView, ActionMenuView.LIZJ(layoutParams));
        }
        return actionView;
    }
}
