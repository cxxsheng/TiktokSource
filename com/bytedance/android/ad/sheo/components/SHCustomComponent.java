package com.bytedance.android.ad.sheo.components;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ad.sheo.CustomViewProvider;
import com.bytedance.android.ad.sheo.SHComponent;
import com.bytedance.android.ad.sheo.SHEngine;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SHCustomComponent extends SHComponent<View> {
    @Override // com.bytedance.android.ad.sheo.SHComponent
    public View createView() {
        View viewProvideView;
        String str = getStringProperties()[23];
        String str2 = getStringProperties()[9];
        CustomViewProvider customViewProvider$sheo_core_release = getEngine().getCustomViewProvider$sheo_core_release();
        if (customViewProvider$sheo_core_release != null && (viewProvideView = customViewProvider$sheo_core_release.provideView(str, str2)) != null) {
            return viewProvideView;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("宿主未注入类型为");
        sb.append(str);
        sb.append("的组件");
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public void renderSelf() {
        super.renderSelf();
        CustomViewProvider customViewProvider$sheo_core_release = getEngine().getCustomViewProvider$sheo_core_release();
        if (customViewProvider$sheo_core_release != null) {
            customViewProvider$sheo_core_release.onViewCreated(getMView(), getStringProperties()[23], getWidth(), getHeight());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHCustomComponent(Context context, SHEngine engine) {
        super(context, engine);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(engine, "engine");
    }
}
