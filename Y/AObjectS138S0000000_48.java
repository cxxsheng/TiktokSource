package Y;

import X.C1064503zE;
import X.C2242211Cie;
import X.C2252361Cz1;
import X.C2262271DZu;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.main.PrivacyPolicyDialog;
import com.ss.android.ugc.aweme.memories.cloudAlbum.CloudAlbumManager;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileState;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.aweme.paas.CallScope;
import java.util.Objects;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class AObjectS138S0000000_48 implements Function1 {
    public final int $t;

    public static final Object invoke$1(AObjectS138S0000000_48 aObjectS138S0000000_48, Object obj) {
        return PrivacyPolicyDialog.lambda$static$2((CallScope) obj);
    }

    public static final Object invoke$2(AObjectS138S0000000_48 aObjectS138S0000000_48, Object obj) {
        return PrivacyPolicyDialog.lambda$static$5((CallScope) obj);
    }

    public static final Object invoke$3(AObjectS138S0000000_48 aObjectS138S0000000_48, Object obj) {
        return null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public AObjectS138S0000000_48(int i) {
        this.$t = i;
    }

    public static final Object invoke$5(AObjectS138S0000000_48 aObjectS138S0000000_48, Object obj) {
        ((ISearchService) obj).LLLLILI();
        return null;
    }

    public static final Object invoke$10(AObjectS138S0000000_48 aObjectS138S0000000_48, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(1, new AObjectS50S0000000_48(16));
        return callScope.onDefault(new AObjectS50S0000000_48(17));
    }

    public static final Object invoke$4(AObjectS138S0000000_48 aObjectS138S0000000_48, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(5, new AObjectS50S0000000_48(8));
        callScope.onDefault(new AObjectS50S0000000_48(9));
        return callScope.getCallResult();
    }

    public static final Object invoke$8(AObjectS138S0000000_48 aObjectS138S0000000_48, Object obj) {
        int i = C2262271DZu.v1;
        if (TextUtils.equals("from_main", ((ProfileState) obj).getFrom())) {
            CloudAlbumManager.LIZ.getClass();
            CloudAlbumManager.LIZ();
            return null;
        }
        return null;
    }

    public static final Object invoke$9(AObjectS138S0000000_48 aObjectS138S0000000_48, Object obj) {
        boolean z;
        C2242211Cie c2242211Cie = (C2242211Cie) obj;
        if (c2242211Cie != null && c2242211Cie.LJ() == 33) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$0(AObjectS138S0000000_48 aObjectS138S0000000_48, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new AObjectS50S0000000_48(0));
        callScope.on(3, new AObjectS50S0000000_48(1));
        return callScope.onDefault(new AObjectS50S0000000_48(2));
    }

    public static final Object invoke$7(AObjectS138S0000000_48 aObjectS138S0000000_48, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new AObjectS50S0000000_48(13));
        callScope.on(6, new AObjectS50S0000000_48(14));
        C2252361Cz1 c2252361Cz1 = C2252361Cz1.LIZIZ;
        Objects.requireNonNull(c2252361Cz1);
        C1064503zE.LIZIZ(callScope, new AObjectS525S0100000_48(c2252361Cz1, 11));
        return callScope.onDefault(new AObjectS50S0000000_48(15));
    }

    public static final Object invoke$6(AObjectS138S0000000_48 aObjectS138S0000000_48, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new AObjectS50S0000000_48(10));
        callScope.on(4, new AObjectS47S0000000_44(20));
        callScope.on(5, new AObjectS47S0000000_44(21));
        callScope.on(6, new AObjectS50S0000000_48(11));
        C2252361Cz1 c2252361Cz1 = C2252361Cz1.LIZIZ;
        Objects.requireNonNull(c2252361Cz1);
        C1064503zE.LIZIZ(callScope, new AObjectS525S0100000_48(c2252361Cz1, 10));
        return callScope.onDefault(new AObjectS50S0000000_48(12));
    }
}
