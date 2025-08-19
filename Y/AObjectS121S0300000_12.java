package Y;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.social.edit.EditComposerFilterParser;
import com.ss.android.ugc.aweme.social.modelparser.FilterParser;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class AObjectS121S0300000_12 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$0(AObjectS121S0300000_12 aObjectS121S0300000_12, Object obj) {
        List list = (List) obj;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS121S0300000_12.l0;
        T t2 = 0;
        t2 = 0;
        if (list != null) {
            EditComposerFilterParser editComposerFilterParser = (EditComposerFilterParser) aObjectS121S0300000_12.l2;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(String.valueOf(((FilterBean) next).getId()), editComposerFilterParser.LIZ)) {
                    t2 = next;
                    break;
                }
            }
        }
        objectRef.element = t2;
        Continuation continuation = (Continuation) aObjectS121S0300000_12.l1;
        Object obj2 = ((Ref.ObjectRef) aObjectS121S0300000_12.l0).element;
        Result.m1866constructorimpl(obj2);
        continuation.resumeWith(obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$1(AObjectS121S0300000_12 aObjectS121S0300000_12, Object obj) {
        List list = (List) obj;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS121S0300000_12.l0;
        T t2 = 0;
        t2 = 0;
        if (list != null) {
            FilterParser filterParser = (FilterParser) aObjectS121S0300000_12.l2;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(String.valueOf(((FilterBean) next).getId()), filterParser.LIZ)) {
                    t2 = next;
                    break;
                }
            }
        }
        objectRef.element = t2;
        Continuation continuation = (Continuation) aObjectS121S0300000_12.l1;
        Object obj2 = ((Ref.ObjectRef) aObjectS121S0300000_12.l0).element;
        Result.m1866constructorimpl(obj2);
        continuation.resumeWith(obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObjectS121S0300000_12(Object obj, Ref.ObjectRef<FilterBean> objectRef, Continuation<? super FilterBean> continuation, EditComposerFilterParser editComposerFilterParser) {
        this.$t = editComposerFilterParser;
        this.l0 = obj;
        this.l1 = objectRef;
        this.l2 = continuation;
    }
}
