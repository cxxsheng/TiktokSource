package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.livesdk.chatroom.ui.framework.base.FunctionType;
import com.bytedance.android.livesdk.chatroom.ui.framework.base.SceneType;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.065j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15928065j {
    public final Function1<SceneType, LayerDescriptor<? extends LayerContext>> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C15928065j(Function1<? super SceneType, ? extends LayerDescriptor<? extends LayerContext>> creator, FunctionType functionType) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        Intrinsics.checkNotNullParameter(functionType, "functionType");
        this.LIZ = creator;
    }
}
