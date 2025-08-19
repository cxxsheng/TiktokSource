package X;

import Y.ACallableS405S0100000_18;
import Y.AContinuationS304S0200000_18;
import android.app.Application;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0TUR, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TUR extends C0TU4 {
    public final CreationData LJFF;
    public final String LJI;

    @Override // X.C0TU9
    public final String LIZ() {
        return "extract_brush_png";
    }

    @Override // X.C0TU4
    public final List<C0TRS> LIZIZ() {
        return new ArrayList();
    }

    @Override // X.C0TU4
    public final void LJI(C0TUA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        super.LJI(listener);
        if (!C0TU4.LIZJ()) {
            return;
        }
        Task.callInBackground(new ACallableS405S0100000_18(this, 12)).continueWith(new AContinuationS304S0200000_18(listener, this, 15));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0TUR(Application application, CreationData creationData) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LJFF = creationData;
        String newCoverEditDir = this.LIZIZ.LIZIZ;
        this.LJI = newCoverEditDir;
        Intrinsics.checkNotNullExpressionValue(newCoverEditDir, "newCoverEditDir");
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        if (!StringsKt__StringsJVMKt.endsWith$default(newCoverEditDir, separator, false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(newCoverEditDir);
            sb.append(separator);
            this.LJI = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LJI);
        sb2.append("new_brush_edit");
        String strRelease = StringBuilderCache.release(sb2);
        this.LJI = strRelease;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(separator);
        String strRelease2 = StringBuilderCache.release(sb3);
        this.LJI = strRelease2;
        new File(strRelease2).mkdirs();
    }
}
