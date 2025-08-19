package X;

import android.os.Bundle;
import com.bytedance.android.livelite.LiveLiteFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0As5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280380As5 extends LiveLiteFragment {
    @Override // com.bytedance.android.livelite.LiveLiteFragment, X.C280470AsE, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livelite/SimpleLiveLiteFragment";
    }

    @Override // com.bytedance.android.livelite.LiveLiteFragment, X.C280470AsE, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SimpleLiveLiteFragment";
    }

    @Override // com.bytedance.android.livelite.LiveLiteFragment
    public final void wV(Function1<? super Long, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        onSuccess.invoke(Long.valueOf(arguments.getLong("LiveLiteFragment_room_id")));
    }
}
