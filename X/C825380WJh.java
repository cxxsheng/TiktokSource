package X;

import android.view.View;
import android.widget.AdapterView;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.timon.scenecontext.api.SceneInfoType;

/* renamed from: X.0WJh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C825380WJh implements AdapterView.OnItemClickListener {
    public final AdapterView.OnItemClickListener a;

    public C825380WJh(AdapterView.OnItemClickListener onItemClickListener) {
        this.a = onItemClickListener;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        if (this.a == null) {
            return;
        }
        if (view != null && C1254720ieB.LIZIZ) {
            boolean zPush = SceneContextTracker.push(view, "onClick", SceneInfoType.view.name());
            this.a.onItemClick(adapterView, view, i, j);
            SceneContextTracker.pop(zPush);
            return;
        }
        this.a.onItemClick(adapterView, view, i, j);
    }
}
