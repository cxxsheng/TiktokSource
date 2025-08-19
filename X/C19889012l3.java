package X;

import android.content.Context;
import com.ss.android.common.applog.AppLog;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.12l3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19889012l3 {
    public final List<InterfaceC21684819n1> LIZ;

    public C19889012l3() {
        ArrayList arrayList = new ArrayList();
        this.LIZ = arrayList;
        arrayList.add(new InterfaceC21684819n1() { // from class: X.12l2
            @Override // X.InterfaceC21684819n1
            public final void LIZ(Context context) {
                AppLog.onResume(context);
            }

            @Override // X.InterfaceC21684819n1
            public final void LIZJ(Context context) {
                AppLog.onPause(context);
            }

            @Override // X.InterfaceC21684819n1
            public final void onPause(Context context, String str, int i) {
                AppLog.onPause(context, str, i);
            }

            @Override // X.InterfaceC21684819n1
            public final void onResume(Context context, String str, int i) {
                AppLog.onResume(context, str, i);
            }
        });
    }
}
