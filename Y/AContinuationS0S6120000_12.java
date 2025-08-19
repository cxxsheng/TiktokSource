package Y;

import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class AContinuationS0S6120000_12 implements Continuation {
    public final int $t;
    public Object l6;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public String s4;
    public String s5;
    public boolean z7;
    public boolean z8;

    @Override // bolts.Continuation
    public final Object then(Task<String> task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS0S6120000_12 aContinuationS0S6120000_12, Task task) {
        boolean z = aContinuationS0S6120000_12.z7;
        String str = aContinuationS0S6120000_12.s0;
        boolean z2 = aContinuationS0S6120000_12.z8;
        String str2 = aContinuationS0S6120000_12.s1;
        String str3 = aContinuationS0S6120000_12.s2;
        String str4 = aContinuationS0S6120000_12.s3;
        String str5 = aContinuationS0S6120000_12.s4;
        Integer num = (Integer) aContinuationS0S6120000_12.l6;
        String str6 = aContinuationS0S6120000_12.s5;
        Intrinsics.checkNotNull(task);
        SearchAdvanceNetRequestPresenter.LJI(z, str, z2, str2, str3, str4, str5, num, str6, task);
        return null;
    }

    public static final Object then$1(AContinuationS0S6120000_12 aContinuationS0S6120000_12, Task task) {
        boolean z = aContinuationS0S6120000_12.z7;
        String str = aContinuationS0S6120000_12.s0;
        boolean z2 = aContinuationS0S6120000_12.z8;
        String str2 = aContinuationS0S6120000_12.s1;
        String str3 = aContinuationS0S6120000_12.s2;
        String str4 = aContinuationS0S6120000_12.s3;
        String str5 = aContinuationS0S6120000_12.s4;
        Integer num = (Integer) aContinuationS0S6120000_12.l6;
        String str6 = aContinuationS0S6120000_12.s5;
        Intrinsics.checkNotNull(task);
        SearchAdvanceNetRequestPresenter.LJI(z, str, z2, str2, str3, str4, str5, num, str6, task);
        return null;
    }

    public AContinuationS0S6120000_12(Integer num, String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, int i) {
        this.$t = i;
        this.z7 = z;
        this.s0 = str;
        this.z8 = z2;
        this.s1 = str2;
        this.s2 = str3;
        this.s3 = str4;
        this.s4 = str5;
        this.l6 = num;
        this.s5 = str6;
    }
}
