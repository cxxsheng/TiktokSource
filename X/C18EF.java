package X;

import com.ss.android.ugc.aweme.feed.bottombtn.framework.model.FeedBottomBtnBizModuleContainer;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18EF, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18EF {
    public final ConcurrentHashMap<String, FeedBottomBtnBizModuleContainer> LIZ = new ConcurrentHashMap<>();

    public final FeedBottomBtnBizModuleContainer LIZ(String btnName, Function0<FeedBottomBtnBizModuleContainer> defaultValue) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        FeedBottomBtnBizModuleContainer feedBottomBtnBizModuleContainer = this.LIZ.get(btnName);
        if (feedBottomBtnBizModuleContainer == null) {
            FeedBottomBtnBizModuleContainer feedBottomBtnBizModuleContainerInvoke = defaultValue.invoke();
            this.LIZ.put(btnName, feedBottomBtnBizModuleContainerInvoke);
            return feedBottomBtnBizModuleContainerInvoke;
        }
        return feedBottomBtnBizModuleContainer;
    }
}
