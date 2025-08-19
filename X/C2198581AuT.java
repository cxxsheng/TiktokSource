package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.view.LyricViewType;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.view.viewholder.LyricView;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.theme.LongLyricsTheme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AuT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2198581AuT extends AbstractC2198681Aud<AbstractC2198771Aum, AbstractC2198851Auu> {
    public final LongLyricsTheme b;
    public InterfaceC675090QTg c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C2198581AuT(LongLyricsTheme mLyricsTheme) {
        Intrinsics.checkNotNullParameter(mLyricsTheme, "mLyricsTheme");
        this.b = mLyricsTheme;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == LyricViewType.LYRIC_VIEW.ordinal()) {
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C2198571AuS c2198571AuS = new C2198571AuS(new LyricView(context));
            c2198571AuS.a.setListener(this.c);
            LongLyricsTheme lyricsTheme = this.b;
            Intrinsics.checkNotNullParameter(lyricsTheme, "lyricsTheme");
            c2198571AuS.a.setLyricsTheme(lyricsTheme);
            return c2198571AuS;
        }
        if (i != LyricViewType.TOP_PLACEHOLDER_VIEW.ordinal() && i != LyricViewType.BOTTOM_PLACEHOLDER_VIEW.ordinal()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Wrong short lyric view type: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C2198671Auc c2198671Auc = new C2198671Auc(new C675070QTe(context2));
        c2198671Auc.a.setListener(this.c);
        return c2198671Auc;
    }
}
