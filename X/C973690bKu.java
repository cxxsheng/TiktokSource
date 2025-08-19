package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.locallife.aweme.groupon.container.impl.model.ditoprotocol.GrouponNode;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bKu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973690bKu implements ByteXGenericLifecycleObserver {
    public final C973750bL0 a;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final Map<String, GrouponNode> LIZ() {
        return this.a.LIZIZ();
    }

    public final C973810bL6 LIZIZ() {
        return this.a.LIZJ();
    }

    public C973690bKu(C973750bL0 currentPageModel) {
        Map<String, Object> mapLIZIZ;
        Object obj;
        Integer num;
        C973810bL6 c973810bL6LIZJ;
        Map<String, Object> mapLIZIZ2;
        Map<String, Object> mapLIZIZ3;
        Object obj2;
        Integer num2;
        C973810bL6 c973810bL6LIZJ2;
        Map<String, Object> mapLIZIZ4;
        Intrinsics.checkNotNullParameter(currentPageModel, "currentPageModel");
        this.a = currentPageModel;
        C973810bL6 c973810bL6LIZJ3 = currentPageModel.LIZJ();
        if (c973810bL6LIZJ3 != null && (mapLIZIZ3 = c973810bL6LIZJ3.LIZIZ()) != null && (obj2 = mapLIZIZ3.get("has_more")) != null && (num2 = NumberOperationKt.toInt(obj2)) != null && num2.intValue() == -1 && (c973810bL6LIZJ2 = currentPageModel.LIZJ()) != null && (mapLIZIZ4 = c973810bL6LIZJ2.LIZIZ()) != null) {
            mapLIZIZ4.remove("has_more");
        }
        C973810bL6 c973810bL6LIZJ4 = currentPageModel.LIZJ();
        if (c973810bL6LIZJ4 != null && (mapLIZIZ = c973810bL6LIZJ4.LIZIZ()) != null && (obj = mapLIZIZ.get("feed_start_position")) != null && (num = NumberOperationKt.toInt(obj)) != null && num.intValue() == -1 && (c973810bL6LIZJ = currentPageModel.LIZJ()) != null && (mapLIZIZ2 = c973810bL6LIZJ.LIZIZ()) != null) {
            mapLIZIZ2.remove("feed_start_position");
        }
    }
}
