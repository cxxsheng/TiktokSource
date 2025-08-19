package X;

import android.os.Bundle;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import java.io.Serializable;

/* renamed from: X.0VEZ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VEZ extends AbstractC798530VEa<C792850Uwi, VideoAbstractSections> {
    public static final /* synthetic */ int k = 0;
    public C792850Uwi g;
    public TextView h;
    public RecyclerView j;

    @Override // X.AbstractC798530VEa, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/visual_speech/ui/VisualSpeechAbstractTextFragment";
    }

    @Override // X.AbstractC798530VEa, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VisualSpeechAbstractTextFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Aweme aweme = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("aweme");
        } else {
            serializable = null;
        }
        if (serializable instanceof Aweme) {
            aweme = (Aweme) serializable;
        }
        this.d = aweme;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0075, code lost:
    
        if (r6 == 0) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r12, android.view.ViewGroup r13, android.os.Bundle r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VEZ.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
