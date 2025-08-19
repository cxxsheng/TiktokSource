package X;

import androidx.recyclerview.widget.DiffUtil;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntBannerItemType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09IO, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09IO {
    public static final C09IP LIZ = new DiffUtil.ItemCallback<EntItemStruct>() { // from class: X.09IP
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areContentsTheSame(EntItemStruct oldItem, EntItemStruct newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areItemsTheSame(EntItemStruct entItemStruct, EntItemStruct entItemStruct2) {
            EntItemStruct oldItem = entItemStruct;
            EntItemStruct newItem = entItemStruct2;
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            EntBannerItemType entBannerItemTypeLIZIZ = C09IL.LIZIZ(oldItem);
            EntBannerItemType entBannerItemType = EntBannerItemType.HISTORY_MORE;
            if (entBannerItemTypeLIZIZ != entBannerItemType && C09IL.LIZIZ(newItem) != entBannerItemType && C09IL.LIZIZ(oldItem) == C09IL.LIZIZ(newItem) && Intrinsics.areEqual(C09IL.LIZ(oldItem), C09IL.LIZ(newItem))) {
                return true;
            }
            return false;
        }
    };
}
