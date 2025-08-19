package X;

import X.C0FAC;
import X.C0FAJ;
import X.InterfaceC391000FEp;
import androidx.compose.runtime.saveable.SaveableHolder;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import androidx.compose.runtime.saveable.SaverKt;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* renamed from: X.0FAB, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FAB {
    public static final Object LIZ(final Object[] objArr, C0FAH c0fah, Function0 function0, C0F5S c0f5s, int i) {
        final Object objInvoke;
        Object objInvoke2;
        Object objLIZLLL;
        final C0FAH c0fah2 = c0fah;
        c0f5s.LJIILJJIL(441892779);
        if ((i & 2) != 0) {
            c0fah2 = SaverKt.LIZ;
            Intrinsics.checkNotNull(c0fah2, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.SaverKt.autoSaver, kotlin.Any>");
        }
        int iLIZ = C0F5V.LIZ(c0f5s);
        CharsKt.checkRadix(36);
        final String string = Integer.toString(iLIZ, 36);
        Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
        Intrinsics.checkNotNull(c0fah2, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>");
        final C0FAC c0fac = (C0FAC) c0f5s.LJIILLIIL(SaveableStateRegistryKt.LIZ);
        c0f5s.LJIILJJIL(-492369756);
        Object objLJII = c0f5s.LJII();
        C0F5S.LIZ.getClass();
        if (objLJII == C0F5X.LIZIZ) {
            if (c0fac == null || (objLIZLLL = c0fac.LIZLLL(string)) == null || (objInvoke2 = c0fah2.LIZIZ(objLIZLLL)) == null) {
                objInvoke2 = function0.invoke();
            }
            objLJII = new SaveableHolder(c0fah2, c0fac, string, objInvoke2, objArr);
            c0f5s.LJIILIIL(objLJII);
        }
        c0f5s.LJJIJIIJI();
        final SaveableHolder saveableHolder = (SaveableHolder) objLJII;
        if (!Arrays.equals(objArr, saveableHolder.e) || (objInvoke = saveableHolder.d) == null) {
            objInvoke = function0.invoke();
        }
        c0f5s.LJJIIZ(new Function0<Unit>() { // from class: androidx.compose.runtime.saveable.RememberSaveableKt$rememberSaveable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r4v0, types: [T, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                boolean z;
                SaveableHolder<Object> saveableHolder2 = saveableHolder;
                InterfaceC391000FEp interfaceC391000FEp = c0fah2;
                C0FAC c0fac2 = c0fac;
                String str = string;
                ?? r4 = objInvoke;
                Object[] objArr2 = objArr;
                boolean z2 = true;
                if (saveableHolder2.b != c0fac2) {
                    saveableHolder2.b = c0fac2;
                    z = true;
                } else {
                    z = false;
                }
                if (!Intrinsics.areEqual(saveableHolder2.c, str)) {
                    saveableHolder2.c = str;
                } else {
                    z2 = z;
                }
                saveableHolder2.a = interfaceC391000FEp;
                saveableHolder2.d = r4;
                saveableHolder2.e = objArr2;
                C0FAJ c0faj = saveableHolder2.f;
                if (c0faj != null && z2) {
                    c0faj.unregister();
                    saveableHolder2.f = null;
                    saveableHolder2.LJ();
                }
                return Unit.INSTANCE;
            }
        });
        c0f5s.LJJIJIIJI();
        return objInvoke;
    }
}
