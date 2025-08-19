package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.openplatform.ui.AuthLoadingDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LK4, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LK4 extends Fragment implements SceneInterface {
    public static final /* synthetic */ int e = 0;
    public final Function1<C0LK4, Unit> c;
    public AuthLoadingDialog d;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/openplatform/ui/OpenContainerFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "OpenContainerFragment";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0LK4(Function1<? super C0LK4, Unit> createAction) {
        Intrinsics.checkNotNullParameter(createAction, "createAction");
        this.c = createAction;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.c.invoke(this);
    }
}
