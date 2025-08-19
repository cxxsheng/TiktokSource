package X;

import android.view.View;
import com.ss.android.ugc.gamora.editor.sticker.read.categorypanel.ReadTextPageRecyclerViewAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FGC, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FGC implements C1FG5 {
    public final /* synthetic */ ReadTextPageRecyclerViewAdapter a;

    public C1FGC(ReadTextPageRecyclerViewAdapter readTextPageRecyclerViewAdapter) {
        this.a = readTextPageRecyclerViewAdapter;
    }

    @Override // X.C1FG5
    public final void LIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (-1 == i) {
            return;
        }
        this.a.LLLLIL(i, true);
    }
}
