package X;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ui.task.ITask;

/* renamed from: X.0KoU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C532950KoU implements ITask, ByteXGenericLifecycleObserver {
    public final ShortVideoContext a;

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final boolean directlyRun() {
        return false;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final void run() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SourceStage:RecordScene:RenderSize] newValue: ");
        C2317371Fga.LJIILJJIL.LIZ();
        sb.append(C2382801I9j.LIZ);
        sb.append('*');
        C2317371Fga.LJIILJJIL.LIZ();
        sb.append(C2382801I9j.LIZIZ);
        C756600TfL.LIZLLL(StringBuilderCache.release(sb));
        ShortVideoContext shortVideoContext = this.a;
        if (shortVideoContext != null) {
            str = shortVideoContext.F;
        } else {
            str = null;
        }
        String str2 = C420520GUd.LIZ;
        TextUtils.isEmpty(str);
        C420520GUd.LIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(str, DraftResourceType.EFFECT_CAPTURED_PHOTO);
    }

    public C532950KoU(ShortVideoContext shortVideoContext) {
        this.a = shortVideoContext;
    }
}
