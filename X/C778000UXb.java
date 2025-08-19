package X;

import com.bytedance.android.shopping.commentv3.data.ComponentViewType;
import com.bytedance.android.shopping.commentv3.data.interfaces.CommentGroup;
import com.bytedance.android.shopping.commentv3.data.interfaces.CommentLynxComponent;
import com.bytedance.android.shopping.commentv3.data.interfaces.CommentNativeComponent;
import com.bytedance.android.shopping.commentv3.data.interfaces.CommentSliceComponent;
import com.bytedance.android.shopping.commentv3.data.interfaces.ICommentComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UXb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778000UXb {
    public static final List<ICommentComponent> LIZ(CommentGroup commentGroup) {
        CommentNativeComponent commentNativeComponent;
        Intrinsics.checkNotNullParameter(commentGroup, "<this>");
        ArrayList arrayList = new ArrayList();
        String viewType = commentGroup.getViewType();
        if (Intrinsics.areEqual(viewType, ComponentViewType.LYNX.getType())) {
            CommentLynxComponent lynx = commentGroup.getLynx();
            if (lynx != null) {
                arrayList.add(lynx);
            }
        } else if (Intrinsics.areEqual(viewType, ComponentViewType.SLICE.getType())) {
            List<CommentSliceComponent> slices = commentGroup.getSlices();
            if (slices != null) {
                Iterator<T> it = slices.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
        } else if (Intrinsics.areEqual(viewType, ComponentViewType.NATIVE.getType()) && (commentNativeComponent = commentGroup.getNative()) != null) {
            arrayList.add(commentNativeComponent);
            return arrayList;
        }
        return arrayList;
    }
}
