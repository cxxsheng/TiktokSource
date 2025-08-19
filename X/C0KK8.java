package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.CommentEditOutData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KK8, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KK8 {
    public final FragmentActivity LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function1<CommentEditOutData, Unit> LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewEditParams(activity=");
        sb.append(this.LIZ);
        sb.append(", imagePath='");
        sb.append(this.LIZIZ);
        sb.append("', liveVideoPath=");
        sb.append(this.LIZJ);
        sb.append(", enterEditCallback=");
        sb.append(this.LIZLLL);
        sb.append(", editCallback=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0KK8(FragmentActivity activity, String imagePath, String str, Function0<Unit> enterEditCallback, Function1<? super CommentEditOutData, Unit> editCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(enterEditCallback, "enterEditCallback");
        Intrinsics.checkNotNullParameter(editCallback, "editCallback");
        this.LIZ = activity;
        this.LIZIZ = imagePath;
        this.LIZJ = str;
        this.LIZLLL = enterEditCallback;
        this.LJ = editCallback;
    }
}
