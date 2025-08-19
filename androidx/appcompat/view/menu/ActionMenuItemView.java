package androidx.appcompat.view.menu;

import X.C0XNL;
import X.C1CJ4;
import X.C1CJB;
import X.C1CJI;
import X.C1CJK;
import X.C1CKH;
import X.C1CKK;
import X.C2232501CJh;
import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.TooltipCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes43.dex */
public class ActionMenuItemView extends AppCompatTextView implements C1CJB, View.OnClickListener, C1CKH {
    public C1CJK a;
    public CharSequence b;
    public Drawable c;
    public C1CJ4 d;
    public C2232501CJh e;
    public C1CJI f;
    public boolean g;
    public boolean h;
    public final int i;
    public int j;
    public final int k;

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    @Override // X.C1CJB
    public C1CJK getItemData() {
        return this.a;
    }

    @Override // X.C1CKH
    public final boolean LJII() {
        return LJIJJLI();
    }

    public final boolean LJIJJLI() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // X.C1CKH
    public final boolean LJI() {
        if (LJIJJLI() && this.a.getIcon() == null) {
            return true;
        }
        return false;
    }

    public final boolean LJIL() {
        Configuration configuration = getContext().getResources().getConfiguration();
        if (configuration.screenWidthDp < 480 && configuration.orientation != 2) {
            return false;
        }
        return true;
    }

    public final void LJJ() {
        CharSequence charSequence;
        CharSequence charSequence2;
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.b);
        if (this.c != null && ((this.a.LJJI & 4) != 4 || (!this.g && !this.h))) {
            z = false;
        }
        boolean z3 = z2 & z;
        CharSequence charSequence3 = null;
        if (z3) {
            charSequence = this.b;
        } else {
            charSequence = null;
        }
        setText(charSequence);
        CharSequence charSequence4 = this.a.LJIILLIIL;
        if (TextUtils.isEmpty(charSequence4)) {
            if (z3) {
                charSequence2 = null;
            } else {
                charSequence2 = this.a.LJ;
            }
            setContentDescription(charSequence2);
        } else {
            setContentDescription(charSequence4);
        }
        CharSequence charSequence5 = this.a.LJIIZILJ;
        if (TextUtils.isEmpty(charSequence5)) {
            if (!z3) {
                charSequence3 = this.a.LJ;
            }
            TooltipCompat.setTooltipText(this, charSequence3);
            return;
        }
        TooltipCompat.setTooltipText(this, charSequence5);
    }

    public void setItemInvoker(C1CJ4 c1cj4) {
        this.d = c1cj4;
    }

    public void setPopupCallback(C1CJI c1cji) {
        this.f = c1cji;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    public void setTitle(CharSequence charSequence) {
        this.b = charSequence;
        LJJ();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.g = LJIL();
        LJJ();
    }

    public void setExpandedFormat(boolean z) {
        if (this.h != z) {
            this.h = z;
            C1CJK c1cjk = this.a;
            if (c1cjk != null) {
                c1cjk.LJIILIIL.onItemActionRequestChanged(c1cjk);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIJJ(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            LJIJJ(this, view);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        C2232501CJh c2232501CJh;
        if (this.a.hasSubMenu() && (c2232501CJh = this.e) != null && c2232501CJh.onTouch(this, motionEvent)) {
            zOnTouchEvent = true;
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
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

    public void setIcon(Drawable drawable) {
        this.c = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.k;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        LJJ();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.1CJh] */
    @Override // X.C1CJB
    public final void initialize(C1CJK c1cjk, int i) {
        int i2;
        this.a = c1cjk;
        setIcon(c1cjk.getIcon());
        setTitle(c1cjk.getTitleCondensed());
        setId(c1cjk.LIZ);
        if (c1cjk.isVisible()) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        setVisibility(i2);
        setEnabled(c1cjk.isEnabled());
        if (c1cjk.hasSubMenu() && this.e == null) {
            this.e = new C1CKK() { // from class: X.1CJh
                @Override // X.C1CKK
                public final C1CK5 LIZIZ() {
                    C1CK6 c1ck6;
                    C1CJI c1cji = this.j.f;
                    if (c1cji == null || (c1ck6 = ((C2232511CJi) c1cji).LIZ.u) == null) {
                        return null;
                    }
                    return c1ck6.LIZ();
                }

                @Override // X.C1CKK
                public final boolean LIZJ() {
                    C1CK5 c1ck5LIZIZ;
                    ActionMenuItemView actionMenuItemView = this.j;
                    C1CJ4 c1cj4 = actionMenuItemView.d;
                    if (c1cj4 == null || !c1cj4.LIZ(actionMenuItemView.a) || (c1ck5LIZIZ = LIZIZ()) == null || !c1ck5LIZIZ.isShowing()) {
                        return false;
                    }
                    return true;
                }

                {
                    super(this.j);
                }
            };
        }
    }

    public static void LJIJJ(ActionMenuItemView actionMenuItemView, View view) {
        String simpleName;
        C1CJ4 c1cj4 = actionMenuItemView.d;
        if (c1cj4 != null) {
            c1cj4.LIZ(actionMenuItemView.a);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(actionMenuItemView.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
            }
        } catch (Exception unused) {
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int iMin;
        int i3;
        boolean zLJIJJLI = LJIJJLI();
        if (zLJIJJLI && (i3 = this.j) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        if (mode == Integer.MIN_VALUE) {
            iMin = Math.min(size, this.i);
        } else {
            iMin = this.i;
        }
        if (mode != 1073741824 && this.i > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i2);
        }
        if (!zLJIJJLI && this.c != null) {
            super.setPadding((getMeasuredWidth() - this.c.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.g = LJIL();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.minWidth}, 0, 0);
        this.i = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.k = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, this);
        this.j = -1;
        setSaveEnabled(false);
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.j = i;
        super.setPadding(i, i2, i3, i4);
    }
}
