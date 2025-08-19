package Y;

import X.C397360FbH;
import X.C540660L2f;
import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel;
import com.ss.android.ugc.aweme.shortvideo.mob.CoverMobKt;
import java.io.File;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public class ACallableS18S1200000_8 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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

    public static final Object call$0(ACallableS18S1200000_8 aCallableS18S1200000_8) {
        boolean z;
        RelationMemberListViewModel relationMemberListViewModel = (RelationMemberListViewModel) aCallableS18S1200000_8.l1;
        if (!relationMemberListViewModel.W && relationMemberListViewModel.f != 28) {
            z = false;
        } else {
            z = true;
        }
        C397360FbH c397360FbHLJFF = C397360FbH.LJFF();
        List list = (List) aCallableS18S1200000_8.l2;
        String str = aCallableS18S1200000_8.s0;
        c397360FbHLJFF.getClass();
        return C397360FbH.LJI(str, list, z, false, false);
    }

    public static final Object call$1(ACallableS18S1200000_8 aCallableS18S1200000_8) {
        CoverMobKt.LIZ(aCallableS18S1200000_8.s0);
        Bitmap bitmap = (Bitmap) ((Function1) ((Ref.ObjectRef) aCallableS18S1200000_8.l1).element).invoke((Bitmap) aCallableS18S1200000_8.l2);
        C540660L2f.LJII(60, Bitmap.CompressFormat.PNG, bitmap, new File(aCallableS18S1200000_8.s0));
        C540660L2f.LJI((Bitmap) aCallableS18S1200000_8.l2);
        C540660L2f.LJI(bitmap);
        return 0;
    }

    public ACallableS18S1200000_8(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = obj2;
        this.l2 = obj;
    }
}
