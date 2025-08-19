package X;

import android.content.Context;
import android.os.SystemClock;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BiW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C299930BiW extends AbstractC316090CKm implements InterfaceC316110CKo {
    @Override // X.InterfaceC316110CKo
    public final void LJI(Context context, final OperateType operateType, int i, final InterfaceC299950BiY interfaceC299950BiY) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(operateType, "operateType");
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList = new ArrayList();
        arrayList.add(C0CP9.LIZ(operateType, i));
        arrayList.add(new C1GK9(context, operateType, i));
        arrayList.add(new C1I66(context, operateType, i));
        arrayList.add(new C1GKM(context));
        arrayList.add(new C1GK3(context, operateType, i));
        arrayList.add(new C1I65(context, operateType, i));
        arrayList.add(new C0CP7(context, operateType));
        C0CJY.LIZ(arrayList).LIZIZ(new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.0BiX
            @Override // X.InterfaceC315710CJa
            public final void LIZ(BaseCheckException exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                InterfaceC299950BiY interfaceC299950BiY2 = interfaceC299950BiY;
                if (interfaceC299950BiY2 != null) {
                    interfaceC299950BiY2.LLLLL(SystemClock.elapsedRealtime() - jElapsedRealtime, operateType, exception);
                }
            }

            @Override // X.InterfaceC315710CJa
            public final void onResult(LinkCheckResult linkCheckResult) {
                InterfaceC299950BiY interfaceC299950BiY2 = interfaceC299950BiY;
                if (interfaceC299950BiY2 != null) {
                    interfaceC299950BiY2.LLLLLLLLL(SystemClock.elapsedRealtime() - jElapsedRealtime, operateType);
                }
            }
        });
    }
}
