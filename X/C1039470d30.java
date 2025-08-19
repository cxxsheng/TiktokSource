package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d30, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039470d30 {
    public static boolean LIZ(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder.getItemViewType() < 0) {
            return holder instanceof C1039510d34;
        }
        return VHSharedDataComponent.LJIILL.contains(Integer.valueOf(holder.getItemViewType()));
    }

    public static boolean LIZIZ(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder.getItemViewType() < 0) {
            return holder instanceof C1039500d33;
        }
        return VHSharedDataComponent.LJIILJJIL.contains(Integer.valueOf(holder.getItemViewType()));
    }

    public static boolean LIZJ(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!LIZIZ(holder) && !LIZLLL(holder)) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder.getItemViewType() < 0) {
            return holder instanceof C1039480d31;
        }
        return VHSharedDataComponent.LJIILLIIL.contains(Integer.valueOf(holder.getItemViewType()));
    }

    public static boolean LJ(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder.getItemViewType() < 0) {
            return holder instanceof C1039520d35;
        }
        return VHSharedDataComponent.LJIJ.contains(Integer.valueOf(holder.getItemViewType()));
    }

    public static boolean LJFF(RecyclerView.ViewHolder holder) {
        boolean zContains;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!LIZ(holder)) {
            if (holder.getItemViewType() < 0) {
                zContains = holder instanceof C1039490d32;
            } else {
                zContains = VHSharedDataComponent.LJIIZILJ.contains(Integer.valueOf(holder.getItemViewType()));
            }
            if (!zContains && !LJ(holder)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
