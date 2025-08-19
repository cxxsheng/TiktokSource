package X;

import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideDialogFragmentHeaderView;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.header.AbsPushGuideHeaderBinder;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.header.CommonBinderKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15HE, reason: invalid class name */
/* loaded from: classes38.dex */
public class C15HE {
    public final List<String> LIZ;
    public final Lazy LIZIZ;
    public final Map<String, AbsPushGuideHeaderBinder> LIZJ;

    public final void LIZ(int i, String str) {
        Object next;
        AbsPushGuideHeaderBinder absPushGuideHeaderBinder = (AbsPushGuideHeaderBinder) ((LinkedHashMap) this.LIZJ).get(str);
        if (absPushGuideHeaderBinder == null) {
            Iterator it = ((LinkedHashMap) this.LIZJ).values().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof C15I8) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            absPushGuideHeaderBinder = (AbsPushGuideHeaderBinder) next;
            if (absPushGuideHeaderBinder == null) {
                return;
            }
        }
        absPushGuideHeaderBinder.LIZ(i);
    }

    public C15HE(PushGuideDialogFragmentHeaderView contentView, C15FB headerContext) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(headerContext, "headerContext");
        List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("all", "cancel", "only_friend", "only_message", "default");
        this.LIZ = listMutableListOf;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42((C15HF) headerContext, 378));
        this.LIZJ = new LinkedHashMap();
        for (String str : listMutableListOf) {
            AbsPushGuideHeaderBinder absPushGuideHeaderBinderLIZIZ = LIZIZ(str, contentView, headerContext);
            if (absPushGuideHeaderBinderLIZIZ != null) {
                this.LIZJ.put(str, absPushGuideHeaderBinderLIZIZ);
            }
        }
    }

    public AbsPushGuideHeaderBinder LIZIZ(String type, PushGuideDialogFragmentHeaderView contentView, C15FB headerContext) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(headerContext, "headerContext");
        return CommonBinderKt.LIZ(type, contentView, headerContext);
    }
}
