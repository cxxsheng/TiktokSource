package com.bytedance.android.live.core.tetris.layer.core.descriptor;

import X.InterfaceC16002068f;
import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.template.loader.TemplateLoader;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public interface ContainerElementAttribute extends InterfaceC16002068f {

    /* renamed from: com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerElementAttribute$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static int $default$customizeContainerId(ContainerElementAttribute containerElementAttribute) {
            return -1;
        }

        public static ConstraintLayout $default$customizeContainerView(ContainerElementAttribute containerElementAttribute, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return null;
        }
    }

    int customizeContainerId();

    ConstraintLayout customizeContainerView(Context context);

    TemplateLoader<? extends LayerContext> getTemplateLoader();
}
