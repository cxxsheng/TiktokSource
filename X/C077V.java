package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.077V, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C077V {
    public final String LIZ;
    public final List<ToolbarButton> LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public List<? extends ToolbarButton> LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C077V(String title, List<? extends ToolbarButton> possibles, int i, int i2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(possibles, "possibles");
        this.LIZ = title;
        this.LIZIZ = possibles;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = CollectionsKt__CollectionsKt.emptyList();
    }
}
