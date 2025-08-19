package X;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Goc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C431110Goc extends Fragment implements SceneInterface {
    public final Function1<Pair<Boolean, ? extends List<? extends MediaModel>>, Unit> c;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/live/livehostimpl/SelectMediaDelegate$ProxyFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SelectMediaDelegate$ProxyFragment";
    }

    public C431110Goc() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C431110Goc(Function1<? super Pair<Boolean, ? extends List<? extends MediaModel>>, Unit> function1) {
        this.c = function1;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (i == 114514 && intent != null) {
            Object parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_choose_media_data");
            Function1<Pair<Boolean, ? extends List<? extends MediaModel>>, Unit> function1 = this.c;
            if (function1 != null) {
                Boolean bool = Boolean.TRUE;
                if (parcelableArrayListExtra == null) {
                    parcelableArrayListExtra = CollectionsKt__CollectionsKt.emptyList();
                }
                function1.invoke(TuplesKt.to(bool, parcelableArrayListExtra));
            }
        } else {
            Function1<Pair<Boolean, ? extends List<? extends MediaModel>>, Unit> function12 = this.c;
            if (function12 != null) {
                function12.invoke(TuplesKt.to(Boolean.FALSE, CollectionsKt__CollectionsKt.emptyList()));
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
