package X;

import android.content.Context;
import androidx.collection.RenamedLruCache;
import com.bytedance.android.ec.model.response.RitTagUI;
import com.bytedance.android.shopping.widget.rittag.RitTagViewFactory$elementGenerators$1;
import com.bytedance.android.shopping.widget.rittag.RitTagViewFactory$elementGenerators$2;
import com.bytedance.android.shopping.widget.rittag.RitTagViewFactory$elementGenerators$3;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS476S0000000_14;
import kotlin.jvm.internal.ALambdaS1001S0100000_14;

/* renamed from: X.0Nrx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611540Nrx {
    public static final RenamedLruCache<Integer, C611540Nrx> LJ = new RenamedLruCache<>(20);
    public final int LIZ = 14;
    public final int LIZIZ = 10;
    public final Map<RitTagUI.RitTagUIItem.UIItemType, Function1<Context, InterfaceC611630Ns6>> LIZJ;
    public final Map<RitTagUI.RitTagUIItem.UIItemType, Function3<InterfaceC611630Ns6, RitTagUI.RitTagUIItem, RitTagUI, Unit>> LIZLLL;

    public C611540Nrx() {
        RitTagUI.RitTagUIItem.UIItemType uIItemType = RitTagUI.RitTagUIItem.UIItemType.TEXT;
        RitTagUI.RitTagUIItem.UIItemType uIItemType2 = RitTagUI.RitTagUIItem.UIItemType.IMAGE;
        RitTagUI.RitTagUIItem.UIItemType uIItemType3 = RitTagUI.RitTagUIItem.UIItemType.SPLIT;
        this.LIZJ = MapsKt__MapsKt.mapOf(TuplesKt.to(uIItemType, RitTagViewFactory$elementGenerators$1.INSTANCE), TuplesKt.to(uIItemType2, RitTagViewFactory$elementGenerators$2.INSTANCE), TuplesKt.to(uIItemType3, RitTagViewFactory$elementGenerators$3.INSTANCE));
        this.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to(uIItemType, new ALambdaS1001S0100000_14(this, 17)), TuplesKt.to(uIItemType2, new ALambdaS1001S0100000_14(this, 18)), TuplesKt.to(uIItemType3, AFLambdaS476S0000000_14.get$arr$(4)));
    }
}
