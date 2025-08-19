package X;

import android.view.KeyEvent;
import android.view.View;
import android.view.autofill.AutofillId;
import androidx.collection.RenamedSimpleArrayMap;
import com.ss.android.ugc.aweme.R;
import java.util.Objects;

/* renamed from: X.1Eg2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2291551Eg2 {
    public static CharSequence LIZIZ(View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static boolean LIZJ(View view) {
        return view.isAccessibilityHeading();
    }

    public static boolean LIZLLL(View view) {
        return view.isScreenReaderFocusable();
    }

    public static void LJII(View view, boolean z) {
        view.setAccessibilityHeading(z);
    }

    public static void LJIIIIZZ(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void LJIIIZ(View view, AutofillId autofillId) {
        view.setAutofillId(autofillId);
    }

    public static void LJIIJ(View view, boolean z) {
        view.setScreenReaderFocusable(z);
    }

    public static <T> T LJI(View view, int i) {
        return (T) view.requireViewById(i);
    }

    public static void LJFF(View view, InterfaceC2291711EgI interfaceC2291711EgI) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        RenamedSimpleArrayMap renamedSimpleArrayMap = (RenamedSimpleArrayMap) view.getTag(R.id.zzu);
        if (renamedSimpleArrayMap != null && (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) renamedSimpleArrayMap.get(interfaceC2291711EgI)) != null) {
            view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }
    }

    public static void LIZ(View view, final InterfaceC2291711EgI interfaceC2291711EgI) {
        RenamedSimpleArrayMap renamedSimpleArrayMap = (RenamedSimpleArrayMap) view.getTag(R.id.zzu);
        if (renamedSimpleArrayMap == null) {
            renamedSimpleArrayMap = new RenamedSimpleArrayMap();
            view.setTag(R.id.zzu, renamedSimpleArrayMap);
        }
        Objects.requireNonNull(interfaceC2291711EgI);
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener = new View.OnUnhandledKeyEventListener() { // from class: X.1EgH
            @Override // android.view.View.OnUnhandledKeyEventListener
            public final boolean onUnhandledKeyEvent(View view2, KeyEvent keyEvent) {
                return interfaceC2291711EgI.LIZ();
            }
        };
        renamedSimpleArrayMap.put(interfaceC2291711EgI, onUnhandledKeyEventListener);
        view.addOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }
}
