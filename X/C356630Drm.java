package X;

import X.C355810DqS;
import X.InterfaceC354840Dot;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Drm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C356630Drm<STATE extends InterfaceC354840Dot, PROPS extends C355810DqS> {
    public static final /* synthetic */ int LIZJ = 0;
    public final List<InterfaceC356840Ds7> LIZ;
    public final C356820Ds5 LIZIZ;

    public C356630Drm(C356660Drp<STATE, PROPS> bizModule) {
        Intrinsics.checkNotNullParameter(bizModule, "bizModule");
        ArrayList arrayList = new ArrayList();
        this.LIZ = arrayList;
        this.LIZIZ = new C356820Ds5();
        List<AbstractC356710Dru<STATE, PROPS>> list = bizModule.LIZIZ;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof InterfaceC356840Ds7) {
                arrayList2.add(obj);
            }
        }
        arrayList.addAll(arrayList2);
    }
}
