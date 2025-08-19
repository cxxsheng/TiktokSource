package X;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05od, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1508405od extends Fragment implements SceneInterface {
    public final HashMap<Integer, List<InterfaceC1508505oe>> c = new HashMap<>();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/tools/music/avoidonresult/AvoidOnResultFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AvoidOnResultFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Set<Integer> setKeySet = this.c.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            this.c.remove(it.next());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        List<InterfaceC1508505oe> list = this.c.get(Integer.valueOf(i));
        if (list != null && !list.isEmpty()) {
            InterfaceC1508505oe interfaceC1508505oeRemove = list.remove(list.size() - 1);
            if (list.isEmpty()) {
                this.c.remove(Integer.valueOf(i));
            }
            if (interfaceC1508505oeRemove != null) {
                interfaceC1508505oeRemove.LIZ();
            }
        } else {
            this.c.remove(Integer.valueOf(i));
        }
        SceneContextTracker.pop(zPush);
    }
}
