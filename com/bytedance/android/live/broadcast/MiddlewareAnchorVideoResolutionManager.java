package com.bytedance.android.live.broadcast;

import com.bytedance.android.live.broadcast.api.model.IMiddlewareAnchorVideoResolutionManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes34.dex */
public class MiddlewareAnchorVideoResolutionManager implements IMiddlewareAnchorVideoResolutionManager {
    public static volatile MiddlewareAnchorVideoResolutionManager b;
    public final NextLiveData<String> a = new NextLiveData<>();

    public static MiddlewareAnchorVideoResolutionManager LIZIZ() {
        if (b == null) {
            synchronized (MiddlewareAnchorVideoResolutionManager.class) {
                if (b == null) {
                    b = new MiddlewareAnchorVideoResolutionManager();
                }
            }
        }
        return b;
    }

    @Override // com.bytedance.android.live.broadcast.api.model.IMiddlewareAnchorVideoResolutionManager
    public final NextLiveData<String> LLILII() {
        return this.a;
    }

    @Override // com.bytedance.android.live.broadcast.api.model.IMiddlewareAnchorVideoResolutionManager
    public final String getCurrentResolution() {
        List listSplit$default;
        String str;
        String value = this.a.getValue();
        if (value == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) value, new String[]{" "}, false, 0, 6, (Object) null)) == null || (str = (String) listSplit$default.get(0)) == null) {
            return "";
        }
        return str;
    }
}
