package X;

import android.database.Cursor;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.Mode;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.helper.MediaChooseHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M6T, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class C0M6T<VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {
    public Cursor a;
    public int b;
    public Mode c = Mode.ALL;

    public abstract int LLLLJI(Cursor cursor);

    public abstract void LLLLLILLIL(VH vh, Cursor cursor, int i);

    public C0M6T() {
        setHasStableIds(true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecyclerViewCursorAdapter swapCursor c = ");
        sb.append((Object) null);
        MediaChooseHelper.LIZIZ(StringBuilderCache.release(sb));
        LLLLLJIL(null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        Cursor cursor = this.a;
        if (cursor == null || cursor.isClosed()) {
            return 0;
        }
        Cursor cursor2 = this.a;
        if (!(cursor2 instanceof C567240M6l)) {
            return cursor2.getCount();
        }
        Mode mode = this.c;
        if (mode == Mode.ALL) {
            return ((C567240M6l) cursor2).f;
        }
        if (mode == Mode.VIDEO_ONLY) {
            return ((C567240M6l) cursor2).d;
        }
        C567240M6l c567240M6l = (C567240M6l) cursor2;
        return c567240M6l.f - c567240M6l.d;
    }

    public void LLLLL(Cursor cursor) {
        this.b = cursor.getColumnIndexOrThrow("_id");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        LLLLLIL(LLLLIL(i));
        return this.a.getLong(this.b);
    }

    public final void LLLLLJIL(Cursor cursor) {
        if (cursor == this.a) {
            return;
        }
        if (cursor != null && !cursor.isClosed()) {
            this.a = cursor;
            LLLLL(cursor);
        } else {
            this.a = null;
            this.b = -1;
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (this.a.moveToPosition(LLLLIL(i))) {
            return LLLLJI(this.a);
        }
        throw new IllegalStateException("Cannot move cursor!");
    }

    public final int LLLLIL(int i) {
        Cursor cursor = this.a;
        if (!(cursor instanceof C567240M6l)) {
            return i;
        }
        C567240M6l c567240M6l = (C567240M6l) cursor;
        Mode mode = this.c;
        c567240M6l.getClass();
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (mode == Mode.ALL) {
            return c567240M6l.c[i];
        }
        int[] iArr = c567240M6l.b;
        if (iArr != null) {
            if (mode == Mode.VIDEO_ONLY) {
                return iArr[i];
            }
            return iArr[(c567240M6l.f - i) - 1];
        }
        return 0;
    }

    public final void LLLLLIL(int i) {
        Cursor cursor = this.a;
        if (cursor != null && !cursor.isClosed()) {
            if (this.a.moveToPosition(i)) {
                return;
            } else {
                throw new IllegalStateException("Cannot move cursor!");
            }
        }
        throw new IllegalStateException("Bad cursor!");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(VH vh, int i) {
        LLLLLIL(LLLLIL(i));
        LLLLLILLIL(vh, this.a, i);
    }
}
