package Y;

import X.C0DMV;
import X.C20569915Ug;
import X.C330200CqF;
import X.InterfaceC20696215rx;
import X.InterfaceC330220CqH;
import android.content.Context;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.closefriends.moment.dialog.CloseFriendShareCommandDialog;
import com.ss.android.ugc.aweme.interaction.clonex.dialog.CloneXShareDialog;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes38.dex */
public class ACallableS34S1200000_42 implements Callable {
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
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS34S1200000_42 aCallableS34S1200000_42) {
        ((InterfaceC20696215rx) aCallableS34S1200000_42.l1).LIZ(aCallableS34S1200000_42.s0);
        ((CloseFriendShareCommandDialog) aCallableS34S1200000_42.l2).isSaving = false;
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS34S1200000_42 aCallableS34S1200000_42) {
        ((InterfaceC20696215rx) aCallableS34S1200000_42.l1).LIZ(aCallableS34S1200000_42.s0);
        ((CloneXShareDialog) aCallableS34S1200000_42.l2).isSaving = false;
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS34S1200000_42 aCallableS34S1200000_42) {
        String productId;
        C20569915Ug c20569915Ug = new C20569915Ug(aCallableS34S1200000_42.s0);
        CommentParams commentParams = (CommentParams) aCallableS34S1200000_42.l2;
        if (commentParams != null) {
            productId = commentParams.getProductId();
        } else {
            productId = null;
        }
        c20569915Ug.b = productId;
        C0DMV.LIZ(c20569915Ug, (Context) aCallableS34S1200000_42.l1);
        c20569915Ug.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c20569915Ug.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c20569915Ug;
    }

    public ACallableS34S1200000_42(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }
}
