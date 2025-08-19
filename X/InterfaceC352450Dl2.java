package X;

import android.content.Context;
import com.bytedance.android.ec.model.order.IBuyNowQuery;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Dl2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public interface InterfaceC352450Dl2 {
    void LIZ(Context context, C350250DhU c350250DhU);

    void LIZIZ(Object obj);

    void LIZJ(Function1<? super C352510Dl8, Unit> function1);

    boolean LIZLLL();

    C352510Dl8 LJ();

    void LJFF(Context context, boolean z);

    Map<String, Object> LJI();

    void LJII(Function0<Unit> function0);

    C349570DgO LJIIIIZZ();

    boolean LJIIIZ();

    IBuyNowQuery getOrderSchema();

    C363220E5t getPageInfo();

    String getSourceBtmToken();

    void release();
}
