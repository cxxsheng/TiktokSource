package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.ILivePlayFragmentCreatedEnv;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IToolbarHandler;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Oa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1131704Oa extends ViewModel implements ILivePlayFragmentCreatedEnv {
    public final HashMap<String, IToolbarHandler> a = new HashMap<>();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.clear();
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.ILivePlayFragmentCreatedEnv
    public final IToolbarHandler getToolbarHandler(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.a.get(key);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.ILivePlayFragmentCreatedEnv
    public final void registerToolbarHandler(String key, IToolbarHandler handler) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.a.put(key, handler);
    }
}
