package androidx.appcompat.widget;

import X.C0XNL;
import X.C1900050zR2;
import X.C1CE9;
import X.C1CEC;
import X.C1CEH;
import X.C2232211CIe;
import X.C2233111CLq;
import X.InterfaceC2232271CIk;
import X.InterfaceC2232281CIl;
import X.InterfaceC2232301CIn;
import X.InterfaceC2232721CKd;
import X.RunnableC1900060zR3;
import X.RunnableC2232251CIi;
import Y.ACListenerS83S0100000_47;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.ViewUtils;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public class SearchView extends LinearLayoutCompat implements InterfaceC2232721CKd {

    /* renamed from: O, reason: collision with root package name */
    public static final C2232211CIe f5054O;
    public boolean A;
    public CharSequence B;
    public boolean C;
    public boolean D;
    public int E;
    public boolean F;
    public CharSequence G;
    public boolean H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public SearchableInfo f5055J;
    public Bundle K;
    public final RunnableC2232251CIi L;
    public final C1CEH M;
    public final WeakHashMap<String, Drawable.ConstantState> N;
    public final SearchAutoComplete a;
    public final View b;
    public final View c;
    public final View d;
    public final ImageView e;
    public final ImageView f;
    public final ImageView g;
    public final ImageView h;
    public final View i;
    public C1900050zR2 j;
    public final Rect k;
    public final Rect l;

    /* renamed from: m, reason: collision with root package name */
    public final int[] f5056m;
    public final int[] n;
    public final ImageView o;
    public final Drawable p;
    public final int q;
    public final int r;
    public final Intent s;

    /* renamed from: t, reason: collision with root package name */
    public final Intent f5057t;
    public final CharSequence u;
    public View.OnFocusChangeListener v;
    public View.OnClickListener w;
    public boolean x;
    public boolean y;
    public C1CEC z;

    public void setOnCloseListener(InterfaceC2232271CIk interfaceC2232271CIk) {
    }

    public void setOnQueryTextListener(InterfaceC2232281CIl interfaceC2232281CIl) {
    }

    public void setOnSuggestionListener(InterfaceC2232301CIn interfaceC2232301CIn) {
    }

    public int getMaxWidth() {
        return this.E;
    }

    public int getSuggestionCommitIconResId() {
        return this.r;
    }

    public int getSuggestionRowLayout() {
        return this.q;
    }

    public C1CEC getSuggestionsAdapter() {
        return this.z;
    }

    public int getImeOptions() {
        return this.a.getImeOptions();
    }

    public int getInputType() {
        return this.a.getInputType();
    }

    public CharSequence getQuery() {
        return this.a.getText();
    }

    public static class SearchAutoComplete extends C2233111CLq {
        public int d;
        public SearchView e;
        public boolean f;
        public final RunnableC1900060zR3 g;

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            if (this.d > 0 && !super.enoughToFilter()) {
                return false;
            }
            return true;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i = configuration.screenWidthDp;
            int i2 = configuration.screenHeightDp;
            if (i >= 960) {
                if (i2 >= 720 && configuration.orientation == 2) {
                    return 256;
                }
                return 192;
            }
            if (i < 600) {
                return BalanceExecutionNormalLow.ID;
            }
            return 192;
        }

        public final void LIZ() {
            if (Build.VERSION.SDK_INT >= 29) {
                setInputMethodMode(1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            C2232211CIe c2232211CIe = SearchView.f5054O;
            c2232211CIe.getClass();
            C2232211CIe.LIZ();
            Method method = c2232211CIe.LIZJ;
            if (method == null) {
                return;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this, new Object[]{Boolean.TRUE});
            } catch (Exception unused) {
            }
        }

        public void setSearchView(SearchView searchView) {
            this.e = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i) {
            super.setThreshold(i);
            this.d = i;
        }

        @Override // X.C2233111CLq, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f) {
                TimonTransmit.android_view_View_removeCallbacks(this, this.g);
                TimonTransmit.android_view_View_post(this, this.g);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // X.C2233111CLq, android.widget.TextView, android.view.View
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

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z) {
            super.onWindowFocusChanged(z);
            if (z && this.e.hasFocus() && getVisibility() == 0) {
                this.f = true;
                Context context = getContext();
                C2232211CIe c2232211CIe = SearchView.f5054O;
                if (context.getResources().getConfiguration().orientation == 2) {
                    LIZ();
                }
            }
        }

        public void setImeVisibility(boolean z) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z) {
                this.f = false;
                TimonTransmit.android_view_View_removeCallbacks(this, this.g);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (inputMethodManager.isActive(this)) {
                    this.f = false;
                    TimonTransmit.android_view_View_removeCallbacks(this, this.g);
                    inputMethodManager.showSoftInput(this, 0);
                    return;
                }
                this.f = true;
            }
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [X.0zR3] */
        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            super(context, attributeSet, 0);
            this.g = new Runnable() { // from class: X.0zR3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SearchView.SearchAutoComplete searchAutoComplete = this.a;
                    if (searchAutoComplete.f) {
                        ((InputMethodManager) searchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchAutoComplete, 0);
                        searchAutoComplete.f = false;
                    }
                }
            };
            this.d = getThreshold();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i, KeyEvent keyEvent) {
            if (i == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.e.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z, int i, Rect rect) {
            super.onFocusChanged(z, i, rect);
            SearchView searchView = this.e;
            searchView.LJIILJJIL(searchView.y);
            TimonTransmit.android_view_View_post(searchView, searchView.L);
            if (searchView.a.hasFocus()) {
                searchView.LIZLLL();
            }
        }
    }

    static {
        C2232211CIe c2232211CIe;
        if (Build.VERSION.SDK_INT < 29) {
            c2232211CIe = new C2232211CIe();
        } else {
            c2232211CIe = null;
        }
        f5054O = c2232211CIe;
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0700bb);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0700bc);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.L);
        TimonTransmit.android_view_View_post(this, this.M);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.y;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.D = true;
        super.clearFocus();
        this.a.clearFocus();
        this.a.setImeVisibility(false);
        this.D = false;
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.B;
        if (charSequence == null) {
            SearchableInfo searchableInfo = this.f5055J;
            if (searchableInfo != null && searchableInfo.getHintId() != 0) {
                return getContext().getText(this.f5055J.getHintId());
            }
            return this.u;
        }
        return charSequence;
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.1CIm
            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SearchView.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new SearchView.SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final SearchView.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SearchView.SavedState(parcel, classLoader);
            }
        };
        public boolean a;

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchView.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" isIconified=");
            sb.append(this.a);
            sb.append("}");
            return StringBuilderCache.release(sb);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Boolean.valueOf(this.a));
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    public final void LIZLLL() {
        if (Build.VERSION.SDK_INT >= 29) {
            this.a.refreshAutoCompleteResults();
            return;
        }
        C2232211CIe c2232211CIe = f5054O;
        SearchAutoComplete searchAutoComplete = this.a;
        c2232211CIe.getClass();
        C2232211CIe.LIZ();
        Method method = c2232211CIe.LIZ;
        if (method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, searchAutoComplete, new Object[0]);
            } catch (Exception unused) {
            }
        }
        C2232211CIe c2232211CIe2 = f5054O;
        SearchAutoComplete searchAutoComplete2 = this.a;
        c2232211CIe2.getClass();
        C2232211CIe.LIZ();
        Method method2 = c2232211CIe2.LIZIZ;
        if (method2 == null) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, searchAutoComplete2, new Object[0]);
        } catch (Exception unused2) {
        }
    }

    public final void LJ() {
        if (TextUtils.isEmpty(this.a.getText())) {
            if (this.x) {
                clearFocus();
                LJIILJJIL(true);
                return;
            }
            return;
        }
        this.a.setText("");
        this.a.requestFocus();
        this.a.setImeVisibility(true);
    }

    public final void LJIIIIZZ() {
        Editable text = this.a.getText();
        if (text != null && TextUtils.getTrimmedLength(text) > 0) {
            if (this.f5055J != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(getContext(), LIZIZ("android.intent.action.SEARCH", null, null, text.toString()));
            }
            this.a.setImeVisibility(false);
            this.a.dismissDropDown();
        }
    }

    public final void LJIIIZ() {
        int[] iArr;
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.a.getText());
        int i = 0;
        if (!z2 && (!this.x || this.H)) {
            z = false;
        }
        ImageView imageView = this.g;
        if (!z) {
            i = 8;
        }
        imageView.setVisibility(i);
        Drawable drawable = this.g.getDrawable();
        if (drawable != null) {
            if (z2) {
                iArr = ViewGroup.ENABLED_STATE_SET;
            } else {
                iArr = ViewGroup.EMPTY_STATE_SET;
            }
            drawable.setState(iArr);
        }
    }

    public final void LJIIJ() {
        int[] iArr;
        if (this.a.hasFocus()) {
            iArr = ViewGroup.FOCUSED_STATE_SET;
        } else {
            iArr = ViewGroup.EMPTY_STATE_SET;
        }
        Drawable background = this.c.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.d.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public final void LJIIJJI() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.a;
        if (queryHint == null) {
            queryHint = "";
        }
        if (this.x && this.p != null) {
            int textSize = (int) (searchAutoComplete.getTextSize() * 1.25d);
            this.p.setBounds(0, 0, textSize, textSize);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
            spannableStringBuilder.setSpan(new ImageSpan(this.p), 1, 2, 33);
            spannableStringBuilder.append(queryHint);
            queryHint = spannableStringBuilder;
        }
        searchAutoComplete.setHint(queryHint);
    }

    public final void LJIIL() {
        int i = 0;
        if ((!this.A && !this.F) || this.y || (this.f.getVisibility() != 0 && this.h.getVisibility() != 0)) {
            i = 8;
        }
        this.d.setVisibility(i);
    }

    @Override // X.InterfaceC2232721CKd
    public final void onActionViewCollapsed() {
        this.a.setText("");
        SearchAutoComplete searchAutoComplete = this.a;
        searchAutoComplete.setSelection(searchAutoComplete.length());
        this.G = "";
        clearFocus();
        LJIILJJIL(true);
        this.a.setImeOptions(this.I);
        this.H = false;
    }

    @Override // X.InterfaceC2232721CKd
    public final void onActionViewExpanded() {
        if (this.H) {
            return;
        }
        this.H = true;
        int imeOptions = this.a.getImeOptions();
        this.I = imeOptions;
        this.a.setImeOptions(imeOptions | a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
        this.a.setText("");
        setIconified(false);
    }

    public final void LJII(CharSequence charSequence) {
        setQuery(charSequence);
    }

    public void setAppSearchData(Bundle bundle) {
        this.K = bundle;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.v = onFocusChangeListener;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.w = onClickListener;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    public void setImeOptions(int i) {
        this.a.setImeOptions(i);
    }

    public void setInputType(int i) {
        this.a.setInputType(i);
    }

    public void setMaxWidth(int i) {
        this.E = i;
        requestLayout();
    }

    public void setQueryHint(CharSequence charSequence) {
        this.B = charSequence;
        LJIIJJI();
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.A = z;
        LJIILJJIL(this.y);
    }

    public void setSuggestionsAdapter(C1CEC c1cec) {
        this.z = c1cec;
        this.a.setAdapter(c1cec);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        TimonTransmit.android_view_View_post(this, this.L);
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.x == z) {
            return;
        }
        this.x = z;
        LJIILJJIL(z);
        LJIIJJI();
    }

    private void setQuery(CharSequence charSequence) {
        int length;
        this.a.setText(charSequence);
        SearchAutoComplete searchAutoComplete = this.a;
        if (TextUtils.isEmpty(charSequence)) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        searchAutoComplete.setSelection(length);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(boolean r3) {
        /*
            r2 = this;
            boolean r0 = r2.A
            if (r0 == 0) goto L1b
            r1 = 0
            boolean r0 = r2.y
            if (r0 != 0) goto L1b
            boolean r0 = r2.hasFocus()
            if (r0 == 0) goto L1b
            if (r3 != 0) goto L15
            boolean r0 = r2.F
            if (r0 != 0) goto L1b
        L15:
            android.widget.ImageView r0 = r2.f
            r0.setVisibility(r1)
            return
        L1b:
            r1 = 8
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SearchView.LJIILIIL(boolean):void");
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        LJIILJJIL(savedState.a);
        requestLayout();
    }

    public void setIconified(boolean z) {
        if (z) {
            LJ();
            return;
        }
        LJIILJJIL(false);
        this.a.requestFocus();
        this.a.setImeVisibility(true);
        View.OnClickListener onClickListener = this.w;
        if (onClickListener == null) {
            return;
        }
        onClickListener.onClick(this);
    }

    public void setQueryRefinementEnabled(boolean z) {
        int i;
        this.C = z;
        C1CEC c1cec = this.z;
        if (c1cec instanceof C1CE9) {
            C1CE9 c1ce9 = (C1CE9) c1cec;
            if (z) {
                i = 2;
            } else {
                i = 1;
            }
            c1ce9.p = i;
        }
    }

    public final void LJI(int i) {
        Editable text = this.a.getText();
        Cursor cursor = this.z.c;
        if (cursor != null) {
            if (cursor.moveToPosition(i)) {
                CharSequence charSequenceLIZLLL = this.z.LIZLLL(cursor);
                if (charSequenceLIZLLL != null) {
                    setQuery(charSequenceLIZLLL);
                    return;
                } else {
                    setQuery(text);
                    return;
                }
            }
            setQuery(text);
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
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

    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(int r8) {
        /*
            r7 = this;
            X.1CEC r0 = r7.z
            android.database.Cursor r5 = r0.c
            if (r5 == 0) goto L74
            boolean r0 = r5.moveToPosition(r8)
            if (r0 == 0) goto L74
            r4 = 0
            java.lang.String r0 = "suggest_intent_action"
            java.lang.String r6 = X.C1CE9.LJII(r5, r0)     // Catch: java.lang.RuntimeException -> L67
            if (r6 != 0) goto L1f
            android.app.SearchableInfo r0 = r7.f5055J     // Catch: java.lang.RuntimeException -> L67
            java.lang.String r6 = r0.getSuggestIntentAction()     // Catch: java.lang.RuntimeException -> L67
            if (r6 != 0) goto L1f
            java.lang.String r6 = "android.intent.action.SEARCH"
        L1f:
            java.lang.String r0 = "suggest_intent_data"
            java.lang.String r3 = X.C1CE9.LJII(r5, r0)     // Catch: java.lang.RuntimeException -> L67
            if (r3 != 0) goto L2f
            android.app.SearchableInfo r0 = r7.f5055J     // Catch: java.lang.RuntimeException -> L67
            java.lang.String r3 = r0.getSuggestIntentData()     // Catch: java.lang.RuntimeException -> L67
            if (r3 == 0) goto L50
        L2f:
            java.lang.String r0 = "suggest_intent_data_id"
            java.lang.String r2 = X.C1CE9.LJII(r5, r0)     // Catch: java.lang.RuntimeException -> L67
            if (r2 == 0) goto L52
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.RuntimeException -> L67
            r1.append(r3)     // Catch: java.lang.RuntimeException -> L67
            java.lang.String r0 = "/"
            r1.append(r0)     // Catch: java.lang.RuntimeException -> L67
            java.lang.String r0 = android.net.Uri.encode(r2)     // Catch: java.lang.RuntimeException -> L67
            r1.append(r0)     // Catch: java.lang.RuntimeException -> L67
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.RuntimeException -> L67
            if (r3 != 0) goto L52
        L50:
            r2 = r4
            goto L56
        L52:
            android.net.Uri r2 = android.net.Uri.parse(r3)     // Catch: java.lang.RuntimeException -> L67
        L56:
            java.lang.String r0 = "suggest_intent_query"
            java.lang.String r1 = X.C1CE9.LJII(r5, r0)     // Catch: java.lang.RuntimeException -> L67
            java.lang.String r0 = "suggest_intent_extra_data"
            java.lang.String r0 = X.C1CE9.LJII(r5, r0)     // Catch: java.lang.RuntimeException -> L67
            android.content.Intent r4 = r7.LIZIZ(r6, r2, r0, r1)     // Catch: java.lang.RuntimeException -> L67
            goto L6b
        L67:
            r5.getPosition()     // Catch: java.lang.RuntimeException -> L6b
            goto L74
        L6b:
            if (r4 == 0) goto L74
            android.content.Context r0 = r7.getContext()     // Catch: java.lang.RuntimeException -> L74
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r0, r4)     // Catch: java.lang.RuntimeException -> L74
        L74:
            androidx.appcompat.widget.SearchView$SearchAutoComplete r1 = r7.a
            r0 = 0
            r1.setImeVisibility(r0)
            androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r7.a
            r0.dismissDropDown()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SearchView.LJFF(int):void");
    }

    public final void LJIILJJIL(boolean z) {
        int i;
        int i2;
        int i3;
        this.y = z;
        int i4 = 0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        boolean z2 = !TextUtils.isEmpty(this.a.getText());
        this.e.setVisibility(i);
        LJIILIIL(z2);
        View view = this.b;
        if (z) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        view.setVisibility(i2);
        if (this.o.getDrawable() != null && !this.x) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        this.o.setVisibility(i3);
        LJIIIZ();
        boolean z3 = !z2;
        if (this.F && !this.y && z3) {
            this.f.setVisibility(8);
        } else {
            i4 = 8;
        }
        this.h.setVisibility(i4);
        LJIIL();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setSearchableInfo(android.app.SearchableInfo r7) {
        /*
            r6 = this;
            r6.f5055J = r7
            r2 = 1
            r3 = 65536(0x10000, float:9.18355E-41)
            r4 = 0
            if (r7 == 0) goto L6c
            androidx.appcompat.widget.SearchView$SearchAutoComplete r1 = r6.a
            int r0 = r7.getSuggestThreshold()
            r1.setThreshold(r0)
            androidx.appcompat.widget.SearchView$SearchAutoComplete r1 = r6.a
            android.app.SearchableInfo r0 = r6.f5055J
            int r0 = r0.getImeOptions()
            r1.setImeOptions(r0)
            android.app.SearchableInfo r0 = r6.f5055J
            int r1 = r0.getInputType()
            r0 = r1 & 15
            if (r0 != r2) goto L36
            r0 = -65537(0xfffffffffffeffff, float:NaN)
            r1 = r1 & r0
            android.app.SearchableInfo r0 = r6.f5055J
            java.lang.String r0 = r0.getSuggestAuthority()
            if (r0 == 0) goto L36
            r1 = r1 | r3
            r0 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 | r0
        L36:
            androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r6.a
            r0.setInputType(r1)
            X.1CEC r0 = r6.z
            if (r0 == 0) goto L42
            r0.LIZJ(r4)
        L42:
            android.app.SearchableInfo r0 = r6.f5055J
            java.lang.String r0 = r0.getSuggestAuthority()
            if (r0 == 0) goto L69
            X.1CE9 r5 = new X.1CE9
            android.content.Context r4 = r6.getContext()
            android.app.SearchableInfo r1 = r6.f5055J
            java.util.WeakHashMap<java.lang.String, android.graphics.drawable.Drawable$ConstantState> r0 = r6.N
            r5.<init>(r4, r6, r1, r0)
            r6.z = r5
            androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r6.a
            r0.setAdapter(r5)
            X.1CEC r1 = r6.z
            X.1CE9 r1 = (X.C1CE9) r1
            boolean r0 = r6.C
            if (r0 == 0) goto Lae
            r0 = 2
        L67:
            r1.p = r0
        L69:
            r6.LJIIJJI()
        L6c:
            android.app.SearchableInfo r0 = r6.f5055J
            if (r0 == 0) goto Lac
            boolean r0 = r0.getVoiceSearchEnabled()
            if (r0 == 0) goto Lac
            android.app.SearchableInfo r0 = r6.f5055J
            boolean r0 = r0.getVoiceSearchLaunchWebSearch()
            if (r0 == 0) goto La1
            android.content.Intent r1 = r6.s
        L80:
            if (r1 == 0) goto Lac
            android.content.Context r0 = r6.getContext()
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            android.content.pm.ResolveInfo r0 = r0.resolveActivity(r1, r3)
            if (r0 == 0) goto Lac
        L90:
            r6.F = r2
            if (r2 == 0) goto L9b
            androidx.appcompat.widget.SearchView$SearchAutoComplete r1 = r6.a
            java.lang.String r0 = "nm"
            r1.setPrivateImeOptions(r0)
        L9b:
            boolean r0 = r6.y
            r6.LJIILJJIL(r0)
            return
        La1:
            android.app.SearchableInfo r0 = r6.f5055J
            boolean r0 = r0.getVoiceSearchLaunchRecognizer()
            if (r0 == 0) goto Lac
            android.content.Intent r1 = r6.f5057t
            goto L80
        Lac:
            r2 = 0
            goto L90
        Lae:
            r0 = 1
            goto L67
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SearchView.setSearchableInfo(android.app.SearchableInfo):void");
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.__res_0x7f040be8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        if (this.D || !isFocusable()) {
            return false;
        }
        if (!this.y) {
            boolean zRequestFocus = this.a.requestFocus(i, rect);
            if (zRequestFocus) {
                LJIILJJIL(false);
            }
            return zRequestFocus;
        }
        return super.requestFocus(i, rect);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.y) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode == 1073741824 && (i3 = this.E) > 0) {
                    size = Math.min(i3, size);
                }
            } else {
                size = this.E;
                if (size <= 0) {
                    size = getPreferredWidth();
                }
            }
        } else {
            int i4 = this.E;
            size = i4 > 0 ? Math.min(i4, size) : Math.min(getPreferredWidth(), size);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 0) {
                size2 = getPreferredHeight();
            }
        } else {
            size2 = Math.min(getPreferredHeight(), size2);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    public final Intent LIZJ(Intent intent, SearchableInfo searchableInfo) {
        String string;
        String string2;
        String string3;
        int voiceMaxResults;
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(getContext(), 0, intent2, 1073741824);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.K;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        if (searchableInfo.getVoiceLanguageModeId() != 0) {
            string = resources.getString(searchableInfo.getVoiceLanguageModeId());
        } else {
            string = "free_form";
        }
        String strFlattenToShortString = null;
        if (searchableInfo.getVoicePromptTextId() != 0) {
            string2 = resources.getString(searchableInfo.getVoicePromptTextId());
        } else {
            string2 = null;
        }
        if (searchableInfo.getVoiceLanguageId() != 0) {
            string3 = resources.getString(searchableInfo.getVoiceLanguageId());
        } else {
            string3 = null;
        }
        if (searchableInfo.getVoiceMaxResults() != 0) {
            voiceMaxResults = searchableInfo.getVoiceMaxResults();
        } else {
            voiceMaxResults = 1;
        }
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        if (searchActivity != null) {
            strFlattenToShortString = searchActivity.flattenToShortString();
        }
        intent3.putExtra("calling_package", strFlattenToShortString);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1CIi] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1CEH] */
    public SearchView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        this.k = new Rect();
        this.l = new Rect();
        this.f5056m = new int[2];
        this.n = new int[2];
        this.L = new Runnable() { // from class: X.1CIi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIJ();
            }
        };
        this.M = new Runnable() { // from class: X.1CEH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1CEC c1cec = this.a.z;
                if (c1cec instanceof C1CE9) {
                    c1cec.LIZJ(null);
                }
            }
        };
        this.N = new WeakHashMap<>();
        ACListenerS83S0100000_47 aCListenerS83S0100000_47 = new ACListenerS83S0100000_47(this, 0);
        View.OnKeyListener onKeyListener = new View.OnKeyListener() { // from class: X.1CIb
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                int length;
                SearchView searchView = this.a;
                if (searchView.f5055J == null) {
                    return false;
                }
                if (searchView.a.isPopupShowing() && this.a.a.getListSelection() != -1) {
                    SearchView searchView2 = this.a;
                    if (searchView2.f5055J == null || searchView2.z == null || keyEvent.getAction() != 0 || !keyEvent.hasNoModifiers()) {
                        return false;
                    }
                    if (i2 != 66 && i2 != 84 && i2 != 61) {
                        if (i2 != 21) {
                            if (i2 == 22) {
                                length = searchView2.a.length();
                            } else {
                                if (i2 != 19) {
                                    return false;
                                }
                                searchView2.a.getListSelection();
                                return false;
                            }
                        } else {
                            length = 0;
                        }
                        searchView2.a.setSelection(length);
                        searchView2.a.setListSelection(0);
                        searchView2.a.clearListSelection();
                        searchView2.a.LIZ();
                    } else {
                        searchView2.LJFF(searchView2.a.getListSelection());
                    }
                    return true;
                }
                if (TextUtils.getTrimmedLength(this.a.a.getText()) == 0 || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i2 != 66) {
                    return false;
                }
                view.cancelLongPress();
                SearchView searchView3 = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(searchView3.getContext(), searchView3.LIZIZ("android.intent.action.SEARCH", null, null, searchView3.a.getText().toString()));
                return true;
            }
        };
        TextView.OnEditorActionListener onEditorActionListener = new TextView.OnEditorActionListener() { // from class: X.1CIh
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                this.a.LJIIIIZZ();
                return true;
            }
        };
        AdapterView.OnItemClickListener onItemClickListener = new AdapterView.OnItemClickListener() { // from class: X.1CIg
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                this.a.LJFF(i2);
            }
        };
        AdapterView.OnItemSelectedListener onItemSelectedListener = new AdapterView.OnItemSelectedListener() { // from class: X.1CIf
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public final void onNothingSelected(AdapterView<?> adapterView) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public final void onItemSelected(AdapterView<?> adapterView, View view, int i2, long j) {
                this.a.LJI(i2);
            }
        };
        TextWatcher textWatcher = new TextWatcher() { // from class: X.1CIc
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                SearchView searchView = this.a;
                Editable text = searchView.a.getText();
                searchView.G = text;
                boolean z = !TextUtils.isEmpty(text);
                searchView.LJIILIIL(z);
                boolean z2 = !z;
                int i5 = 8;
                if (searchView.F && !searchView.y && z2) {
                    searchView.f.setVisibility(8);
                    i5 = 0;
                }
                searchView.h.setVisibility(i5);
                searchView.LJIIIZ();
                searchView.LJIIL();
                charSequence.toString();
            }
        };
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, new int[]{android.R.attr.focusable, android.R.attr.maxWidth, android.R.attr.inputType, android.R.attr.imeOptions, R.attr.__res_0x7f0403b1, R.attr.__res_0x7f040403, R.attr.__res_0x7f0404c9, R.attr.__res_0x7f0405e2, R.attr.__res_0x7f04061a, R.attr.__res_0x7f0406a7, R.attr.__res_0x7f040a88, R.attr.__res_0x7f040a89, R.attr.__res_0x7f040be6, R.attr.__res_0x7f040be7, R.attr.__res_0x7f040c37, R.attr.__res_0x7f040d23, R.attr.__res_0x7f040d29, R.attr.__res_0x7f040efa}, i, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), tintTypedArrayObtainStyledAttributes.getResourceId(7, R.layout.__res_0x7f0d0005), this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fw);
        this.a = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fr);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fv);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hj);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fp);
        this.e = imageView;
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fs);
        this.f = imageView2;
        ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fq);
        this.g = imageView3;
        ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fx);
        this.h = imageView4;
        ImageView imageView5 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ft);
        this.o = imageView5;
        ViewCompat.setBackground(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, tintTypedArrayObtainStyledAttributes.getDrawable(10));
        ViewCompat.setBackground(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, tintTypedArrayObtainStyledAttributes.getDrawable(15));
        imageView.setImageDrawable(tintTypedArrayObtainStyledAttributes.getDrawable(13));
        imageView2.setImageDrawable(tintTypedArrayObtainStyledAttributes.getDrawable(8));
        imageView3.setImageDrawable(tintTypedArrayObtainStyledAttributes.getDrawable(4));
        imageView4.setImageDrawable(tintTypedArrayObtainStyledAttributes.getDrawable(17));
        imageView5.setImageDrawable(tintTypedArrayObtainStyledAttributes.getDrawable(13));
        this.p = tintTypedArrayObtainStyledAttributes.getDrawable(12);
        TooltipCompat.setTooltipText(imageView, getResources().getString(R.string.__res_0x7f110005));
        this.q = tintTypedArrayObtainStyledAttributes.getResourceId(16, R.layout.__res_0x7f0d0004);
        this.r = tintTypedArrayObtainStyledAttributes.getResourceId(5, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, aCListenerS83S0100000_47);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, aCListenerS83S0100000_47);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, aCListenerS83S0100000_47);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, aCListenerS83S0100000_47);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(searchAutoComplete, aCListenerS83S0100000_47);
        searchAutoComplete.addTextChangedListener(textWatcher);
        searchAutoComplete.setOnEditorActionListener(onEditorActionListener);
        searchAutoComplete.setOnItemClickListener(onItemClickListener);
        searchAutoComplete.setOnItemSelectedListener(onItemSelectedListener);
        searchAutoComplete.setOnKeyListener(onKeyListener);
        searchAutoComplete.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.1CIj
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                SearchView searchView = this.a;
                View.OnFocusChangeListener onFocusChangeListener = searchView.v;
                if (onFocusChangeListener != null) {
                    onFocusChangeListener.onFocusChange(searchView, z);
                }
            }
        });
        setIconifiedByDefault(tintTypedArrayObtainStyledAttributes.getBoolean(9, true));
        int dimensionPixelSize = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.u = tintTypedArrayObtainStyledAttributes.getText(6);
        this.B = tintTypedArrayObtainStyledAttributes.getText(11);
        int i2 = tintTypedArrayObtainStyledAttributes.getInt(3, -1);
        if (i2 != -1) {
            setImeOptions(i2);
        }
        int i3 = tintTypedArrayObtainStyledAttributes.getInt(2, -1);
        if (i3 != -1) {
            setInputType(i3);
        }
        setFocusable(tintTypedArrayObtainStyledAttributes.getBoolean(0, true));
        tintTypedArrayObtainStyledAttributes.recycle();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.s = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f5057t = intent2;
        intent2.addFlags(268435456);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, searchAutoComplete.getDropDownAnchor());
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.1CId
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
                    int dimensionPixelSize2;
                    int i12;
                    SearchView searchView = this.a;
                    if (searchView.i.getWidth() > 1) {
                        Resources resources = searchView.getContext().getResources();
                        int paddingLeft = searchView.c.getPaddingLeft();
                        Rect rect = new Rect();
                        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(searchView);
                        if (searchView.x) {
                            dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.__res_0x7f070013) + resources.getDimensionPixelSize(R.dimen.__res_0x7f070022);
                        } else {
                            dimensionPixelSize2 = 0;
                        }
                        searchView.a.getDropDownBackground().getPadding(rect);
                        if (zIsLayoutRtl) {
                            i12 = -rect.left;
                        } else {
                            i12 = paddingLeft - (rect.left + dimensionPixelSize2);
                        }
                        searchView.a.setDropDownHorizontalOffset(i12);
                        searchView.a.setDropDownWidth((((searchView.i.getWidth() + rect.left) + rect.right) + dimensionPixelSize2) - paddingLeft);
                    }
                }
            });
        }
        LJIILJJIL(this.x);
        LJIIJJI();
    }

    public final Intent LIZIZ(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.G);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.K;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.f5055J.getSearchActivity());
        return intent;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            SearchAutoComplete searchAutoComplete = this.a;
            Rect rect = this.k;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(searchAutoComplete, this.f5056m);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this, this.n);
            int[] iArr = this.f5056m;
            int i5 = iArr[1];
            int[] iArr2 = this.n;
            int i6 = i5 - iArr2[1];
            int i7 = iArr[0] - iArr2[0];
            rect.set(i7, i6, searchAutoComplete.getWidth() + i7, searchAutoComplete.getHeight() + i6);
            Rect rect2 = this.l;
            Rect rect3 = this.k;
            rect2.set(rect3.left, 0, rect3.right, i4 - i2);
            C1900050zR2 c1900050zR2 = this.j;
            if (c1900050zR2 == null) {
                C1900050zR2 c1900050zR22 = new C1900050zR2(this.l, this.k, this.a);
                this.j = c1900050zR22;
                setTouchDelegate(c1900050zR22);
                return;
            }
            Rect rect4 = this.l;
            Rect rect5 = this.k;
            c1900050zR2.LIZIZ.set(rect4);
            c1900050zR2.LIZLLL.set(rect4);
            Rect rect6 = c1900050zR2.LIZLLL;
            int i8 = -c1900050zR2.LJ;
            rect6.inset(i8, i8);
            c1900050zR2.LIZJ.set(rect5);
        }
    }
}
