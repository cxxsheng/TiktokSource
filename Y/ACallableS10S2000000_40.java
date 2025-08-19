package Y;

import X.C434801fr;
import com.ss.android.ugc.aweme.miniluna.LunaApiService;
import com.ss.android.ugc.aweme.socialnotice.cache.NoticeListCacheManager;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class ACallableS10S2000000_40 implements Callable {
    public final int $t;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS10S2000000_40 aCallableS10S2000000_40) {
        return LunaApiService.LIZLLL().LIZJ(10, null, aCallableS10S2000000_40.s0, aCallableS10S2000000_40.s1);
    }

    public static final Object call$1(ACallableS10S2000000_40 aCallableS10S2000000_40) {
        Lazy lazy = NoticeListCacheManager.LIZ;
        String[] stringArray = C434801fr.LIZ("notice_list_operation_record", true).getStringArray(aCallableS10S2000000_40.s0, new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        List mutableList = ArraysKt___ArraysKt.toMutableList(stringArray);
        mutableList.add(aCallableS10S2000000_40.s1);
        C434801fr.LIZ("notice_list_operation_record", true).storeStringArray(aCallableS10S2000000_40.s0, (String[]) mutableList.toArray(new String[0]));
        return Unit.INSTANCE;
    }

    public ACallableS10S2000000_40(String str, int i) {
        this.$t = i;
        this.s0 = "deleted_notice";
        this.s1 = str;
    }

    public ACallableS10S2000000_40(String str, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
