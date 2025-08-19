package X;

import android.app.Activity;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.infosticker.view.internal.main.ConstantWidthTextView;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0lNQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1359650lNQ {
    public final ViewGroup LIZ;
    public final Function0<InterfaceC1359580lNJ<InfoStickerEffect>> LIZIZ;
    public final View LIZJ;
    public final Activity LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final Function1<String, Unit> LJI;
    public final Function1<C1359700lNV, Unit> LJII;
    public final boolean LJIIIIZZ;
    public ViewGroup LJIIIZ;
    public EditText LJIIJ;
    public View LJIIJJI;
    public ConstantWidthTextView LJIIL;
    public int LJIILIIL;
    public final PublishSubject<C0D8K<String>> LJIILJJIL;
    public final PublishSubject<Boolean> LJIILL;
    public final PublishSubject<Unit> LJIILLIIL;
    public boolean LJIIZILJ;
    public final Lazy LJIJ;
    public final C1359700lNV LJIJI;
    public final C1359660lNR LJIJJ;
    public C1363400lTT LJIJJLI;
    public final C1359690lNU LJIL;

    public final InterfaceC1359580lNJ<InfoStickerEffect> LIZJ() {
        return (InterfaceC1359580lNJ) this.LJIJ.getValue();
    }

    public final void LIZLLL() {
        EditText editText = this.LJIIJ;
        if (editText != null) {
            C1365670lX8.LIZ(this.LIZ.getContext(), editText);
        }
    }

    public final Observable<Boolean> LJFF() {
        Observable<Boolean> observableHide = this.LJIILL.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public final void LIZ() {
        this.LJIILIIL = 2;
        ConstantWidthTextView constantWidthTextView = this.LJIIL;
        ConstantWidthTextView constantWidthTextView2 = null;
        if (constantWidthTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionButton");
            constantWidthTextView = null;
        }
        constantWidthTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getContext().getResources(), R.color.__res_0x7f061b73));
        ConstantWidthTextView constantWidthTextView3 = this.LJIIL;
        if (constantWidthTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionButton");
        } else {
            constantWidthTextView2 = constantWidthTextView3;
        }
        constantWidthTextView2.setText(R.string.__res_0x7f110cca);
    }

    public final void LIZIZ() {
        EditText editText = this.LJIIJ;
        View view = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchEditView");
            editText = null;
        }
        editText.setText("");
        LJII("");
        View view2 = this.LJIIJJI;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearQueryButton");
        } else {
            view = view2;
        }
        view.setVisibility(8);
        LIZJ().I7();
    }

    public final void LJ() {
        if (this.LJIIJ != null) {
            this.LJIIZILJ = false;
            LIZIZ();
            this.LIZJ.setVisibility(8);
            EditText editText = this.LJIIJ;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchEditView");
                editText = null;
            }
            C1365670lX8.LIZ(this.LIZ.getContext(), editText);
            EditText editText2 = this.LJIIJ;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchEditView");
                editText2 = null;
            }
            editText2.clearFocus();
            EditText editText3 = this.LJIIJ;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchEditView");
                editText3 = null;
            }
            editText3.setCursorVisible(false);
            C1363400lTT c1363400lTT = this.LJIJJLI;
            if (c1363400lTT != null) {
                c1363400lTT.LIZ();
            }
            this.LJIJJLI = null;
            getClass();
            this.LJIILL.onNext(Boolean.FALSE);
            LIZJ().Kg();
        }
    }

    public final void LJI() {
        if (this.LJIIZILJ) {
            return;
        }
        this.LJIIZILJ = true;
        this.LIZJ.setVisibility(0);
        getClass();
        LIZJ().loadData();
        EditText editText = this.LJIIJ;
        C1363400lTT c1363400lTT = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchEditView");
            editText = null;
        }
        TimonTransmit.android_view_View_post(editText, new Runnable() { // from class: X.0lNS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EditText editText2 = this.a.LJIIJ;
                EditText editText3 = null;
                if (editText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchEditView");
                    editText2 = null;
                }
                editText2.requestFocus();
                EditText editText4 = this.a.LJIIJ;
                if (editText4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchEditView");
                    editText4 = null;
                }
                editText4.setCursorVisible(true);
                EditText editText5 = this.a.LJIIJ;
                if (editText5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchEditView");
                } else {
                    editText3 = editText5;
                }
                C1365670lX8.LIZJ(this.a.LIZ.getContext(), editText3);
            }
        });
        Activity activity = this.LIZLLL;
        if (activity != null) {
            c1363400lTT = new C1363400lTT(activity, null, null);
        }
        this.LJIJJLI = c1363400lTT;
        C1363400lTT c1363400lTT2 = this.LJIJJLI;
        if (c1363400lTT2 != null) {
            c1363400lTT2.LIZIZ(this.LJIL);
        }
        this.LJIILL.onNext(Boolean.TRUE);
        LIZJ().Kg();
    }

    public final void LJII(String str) {
        LIZJ().q8(str);
        if (str != null && str.length() > 0) {
            this.LJI.invoke(str);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0lNV] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0lNR] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0lNU] */
    public C1359650lNQ(ViewGroup contentView, Function0 listViewProvider, View listViewContainer, Activity activity, String str, boolean z, Function1 onSearchClickListener, boolean z2) {
        int i;
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(listViewProvider, "listViewProvider");
        Intrinsics.checkNotNullParameter(listViewContainer, "listViewContainer");
        Intrinsics.checkNotNullParameter(onSearchClickListener, "onSearchClickListener");
        this.LIZ = contentView;
        this.LIZIZ = listViewProvider;
        this.LIZJ = listViewContainer;
        this.LIZLLL = activity;
        this.LJ = str;
        this.LJFF = z;
        this.LJI = onSearchClickListener;
        this.LJII = null;
        this.LJIIIIZZ = z2;
        PublishSubject<C0D8K<String>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJIILJJIL = publishSubjectCreate;
        PublishSubject<Boolean> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LJIILL = publishSubjectCreate2;
        PublishSubject<Unit> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.LJIILLIIL = publishSubjectCreate3;
        this.LJIJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS860S0100000_29(this, 1269));
        this.LJIJI = new Object() { // from class: X.0lNV
        };
        this.LJIJJ = new TextWatcher() { // from class: X.0lNR
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string;
                int i2;
                C1359650lNQ c1359650lNQ = this.a;
                ConstantWidthTextView constantWidthTextView = null;
                if (editable != null) {
                    string = editable.toString();
                } else {
                    string = null;
                }
                View view = c1359650lNQ.LJIIJJI;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clearQueryButton");
                    view = null;
                }
                if (string != null && string.length() != 0) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                view.setVisibility(i2);
                if (c1359650lNQ.LJFF) {
                    c1359650lNQ.LJIILJJIL.onNext(C0D8L.LIZ(string));
                    return;
                }
                if (string != null && string.length() != 0) {
                    c1359650lNQ.LJIILIIL = 1;
                    ConstantWidthTextView constantWidthTextView2 = c1359650lNQ.LJIIL;
                    if (constantWidthTextView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("actionButton");
                        constantWidthTextView2 = null;
                    }
                    constantWidthTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c1359650lNQ.LIZ.getContext().getResources(), R.color.__res_0x7f061c03));
                    ConstantWidthTextView constantWidthTextView3 = c1359650lNQ.LJIIL;
                    if (constantWidthTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("actionButton");
                    } else {
                        constantWidthTextView = constantWidthTextView3;
                    }
                    constantWidthTextView.setText(R.string.__res_0x7f1121ed);
                    return;
                }
                c1359650lNQ.LIZ();
            }
        };
        this.LJIL = new InterfaceC1363420lTV() { // from class: X.0lNU
            @Override // X.InterfaceC1363420lTV
            public final void keyBoardHide(int i2) {
            }

            @Override // X.InterfaceC1363420lTV
            public final void keyBoardModify(int i2) {
            }

            @Override // X.InterfaceC1363420lTV
            public final void keyBoardShow(int i2) {
            }
        };
        contentView.setVisibility(8);
        if (z) {
            i = 0;
        } else {
            i = 2;
        }
        this.LJIILIIL = i;
    }
}
