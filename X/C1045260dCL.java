package X;

import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dCL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045260dCL {
    public static final ConcurrentHashMap<String, WeakReference<AbstractC1045160dCB>> LIZ = new ConcurrentHashMap<>();

    public static void LIZ(CommentChangeEvent event) {
        AbstractC1045160dCB abstractC1045160dCB;
        WeakReference<AbstractC1045160dCB> weakReference;
        AbstractC1045160dCB abstractC1045160dCB2;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        if (str != null && (weakReference = LIZ.get(str)) != null && (abstractC1045160dCB2 = weakReference.get()) != null) {
            abstractC1045160dCB2.tY0(event);
        }
        for (Map.Entry<String, WeakReference<AbstractC1045160dCB>> entry : LIZ.entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), event.LIZ) && (abstractC1045160dCB = entry.getValue().get()) != null) {
                abstractC1045160dCB.tY0(event);
            }
        }
    }

    public static AbstractC1045160dCB LIZIZ(CommentRoot commentRoot) {
        Object next;
        CommentRoot<?> commentRootLJII;
        if (commentRoot == null) {
            return null;
        }
        Collection<WeakReference<AbstractC1045160dCB>> collectionValues = LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                AbstractC1045160dCB abstractC1045160dCB = (AbstractC1045160dCB) ((Reference) next).get();
                if (abstractC1045160dCB != null) {
                    commentRootLJII = abstractC1045160dCB.LJII();
                } else {
                    commentRootLJII = null;
                }
                if (Intrinsics.areEqual(commentRootLJII, commentRoot)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Reference reference = (Reference) next;
        if (reference == null) {
            return null;
        }
        return (AbstractC1045160dCB) reference.get();
    }
}
