package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogServiceProviderImpl;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS103S0400000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0er5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108960er5 extends AbstractC1108950er4 {
    public final String LIZIZ;
    public final String LIZJ;
    public final Map<String, String> LIZLLL;
    public final String LJ;
    public final Boolean LJFF;
    public final String LJI;

    @Override // X.AbstractC1108950er4
    public final void LIZ(FragmentActivity activity, C1108920er1 c1108920er1, C856600XcF c856600XcF) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL();
        if (iLuckyDogServiceProviderLJIILJJIL != null) {
            iLuckyDogServiceProviderLJIILJJIL.LJII(new ALambdaS103S0400000_25(this, activity, c856600XcF, c1108920er1, 11));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1108960er5(int i, Boolean bool, String schema, String str, String str2, Map map) {
        super(i);
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZIZ = schema;
        this.LIZJ = str;
        this.LIZLLL = map;
        this.LJ = str2;
        this.LJFF = bool;
        this.LJI = "FePopup";
    }
}
