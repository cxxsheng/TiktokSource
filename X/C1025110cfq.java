package X;

import android.app.Activity;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.dot.FTDHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cfq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1025110cfq {
    public static LifecycleOwner LIZ;
    public static LifecycleOwner LIZIZ;

    public static InterfaceC1025030cfi LIZIZ() {
        InterfaceC1025030cfi interfaceC1025030cfi;
        LifecycleOwner lifecycleOwner = LIZIZ;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            interfaceC1025030cfi = (InterfaceC1025030cfi) C788130Up6.LJFF(InterfaceC1025030cfi.class, lifecycleOwner);
        } else {
            interfaceC1025030cfi = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IFeedFamiliarFragmentAbility result = ");
        sb.append(interfaceC1025030cfi);
        StringBuilderCache.release(sb);
        return interfaceC1025030cfi;
    }

    public static InterfaceC1023790cdi LIZJ() {
        InterfaceC1023790cdi interfaceC1023790cdi;
        LifecycleOwner lifecycleOwner = LIZIZ;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            interfaceC1023790cdi = (InterfaceC1023790cdi) C788130Up6.LJFF(InterfaceC1023790cdi.class, lifecycleOwner);
        } else {
            interfaceC1023790cdi = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFamiliarFeedDataAbility result = ");
        sb.append(interfaceC1023790cdi);
        StringBuilderCache.release(sb);
        return interfaceC1023790cdi;
    }

    public static InterfaceC1024630cf4 LIZLLL() {
        InterfaceC1024630cf4 interfaceC1024630cf4;
        LifecycleOwner lifecycleOwner = LIZIZ;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            interfaceC1024630cf4 = (InterfaceC1024630cf4) C788130Up6.LJFF(InterfaceC1024630cf4.class, lifecycleOwner);
        } else {
            interfaceC1024630cf4 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IFamiliarFeedPanelAbility result = ");
        sb.append(interfaceC1024630cf4);
        StringBuilderCache.release(sb);
        return interfaceC1024630cf4;
    }

    public static InterfaceC1657920t8V LJ() {
        InterfaceC1657920t8V interfaceC1657920t8V;
        LifecycleOwner lifecycleOwner = LIZIZ;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            interfaceC1657920t8V = (InterfaceC1657920t8V) C788130Up6.LJFF(InterfaceC1657920t8V.class, lifecycleOwner);
        } else {
            interfaceC1657920t8V = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IFamiliarPullExtendAbility result = ");
        sb.append(interfaceC1657920t8V);
        StringBuilderCache.release(sb);
        return interfaceC1657920t8V;
    }

    public static InterfaceC1025070cfm LJI() {
        InterfaceC1025070cfm interfaceC1025070cfm;
        LifecycleOwner lifecycleOwner = LIZIZ;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            interfaceC1025070cfm = (InterfaceC1025070cfm) C788130Up6.LJFF(InterfaceC1025070cfm.class, lifecycleOwner);
        } else {
            interfaceC1025070cfm = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IFamiliarTopBarAbility result = ");
        sb.append(interfaceC1025070cfm);
        StringBuilderCache.release(sb);
        return interfaceC1025070cfm;
    }

    public static InterfaceC2248271CsQ LJFF() {
        InterfaceC2253771D3c interfaceC2253771D3c;
        ComponentActivity componentActivity;
        Activity mainActivity = ActivityStack.getMainActivity();
        FTDHelper fTDHelperCc1 = null;
        if ((mainActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) mainActivity) != null) {
            C788130Up6.LIZ.getClass();
            interfaceC2253771D3c = (InterfaceC2253771D3c) C788130Up6.LJFF(InterfaceC2253771D3c.class, componentActivity);
        } else {
            interfaceC2253771D3c = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IFamiliarTabAbility result = ");
        sb.append(interfaceC2253771D3c);
        StringBuilderCache.release(sb);
        if (interfaceC2253771D3c != null) {
            fTDHelperCc1 = interfaceC2253771D3c.cc1();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IFamiliarTabDotProcessAbility result = ");
        sb2.append(fTDHelperCc1);
        StringBuilderCache.release(sb2);
        return fTDHelperCc1;
    }

    public static void LJII(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setFeedLifecycleOwner: ");
        sb.append(lifecycleOwner);
        StringBuilderCache.release(sb);
        LIZIZ = lifecycleOwner;
    }

    public static void LIZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearFeedLifecycleOwner: ");
        sb.append(lifecycleOwner);
        StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(LIZIZ, lifecycleOwner)) {
            LIZIZ = null;
        }
        C788130Up6.LIZ.getClass();
        C788130Up6.LJIIJJI(lifecycleOwner);
    }
}
