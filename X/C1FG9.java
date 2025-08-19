package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectAdapter;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectViewHolderNew;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FG9, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FG9 implements C1FG5 {
    public final /* synthetic */ ReadTextEffectAdapter a;

    public C1FG9(ReadTextEffectAdapter readTextEffectAdapter) {
        this.a = readTextEffectAdapter;
    }

    @Override // X.C1FG5
    public final void LIZ(int i, View view) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        if (-1 == i) {
            return;
        }
        ReadTextEffectAdapter readTextEffectAdapter = this.a;
        readTextEffectAdapter.getClass();
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ReadText] ReadTextEffectAdapter: doClick ");
        sb.append(i);
        C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
        if (i < 1 && i >= 0) {
            readTextEffectAdapter.i = 0;
            VideoEditPageMobHelper.LJLIL(readTextEffectAdapter.d.LIZIZ(), readTextEffectAdapter.d.LIZ(), readTextEffectAdapter.c, readTextEffectAdapter.b);
            C1G59.LJIILIIL(c1776250wDM, "[ReadText] ReadTextEffectAdapter: updateReadingStates");
            RecyclerView recyclerView = readTextEffectAdapter.h;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(0);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            if (viewHolderFindViewHolderForAdapterPosition instanceof C1FGA) {
                C1FGA c1fga = (C1FGA) viewHolderFindViewHolderForAdapterPosition;
                c1fga.getClass();
                if (c1fga.a == 4) {
                    c1fga.a = 1;
                }
            } else if (viewHolderFindViewHolderForAdapterPosition instanceof ReadTextEffectViewHolderNew) {
                ReadTextEffectViewHolderNew readTextEffectViewHolderNew = (ReadTextEffectViewHolderNew) viewHolderFindViewHolderForAdapterPosition;
                if (readTextEffectAdapter.i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                readTextEffectViewHolderNew.j2(z);
                if (readTextEffectViewHolderNew.f == 4) {
                    readTextEffectViewHolderNew.h2(1);
                }
            } else {
                readTextEffectAdapter.notifyItemChanged(0);
            }
            ReadTextViewModel readTextViewModel = readTextEffectAdapter.e;
            if (readTextViewModel != null) {
                readTextViewModel.cl1(new C693630R2o<>(new C963890b56(Integer.valueOf(i), null, null, null)));
            }
        }
    }
}
