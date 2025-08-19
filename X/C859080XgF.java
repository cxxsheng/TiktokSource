package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.ies.ezlist.EzListConfig;
import com.ss.android.ugc.aweme.mate.obd.ui.holder.MateObdExpandAllHolder;
import com.ss.android.ugc.aweme.mate.obd.ui.holder.MateObdRecUserHolder;
import com.ss.android.ugc.aweme.mate.obd.ui.holder.MateObdSectionHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XgF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C859080XgF extends AbstractC850160XGp<InterfaceC778360UYl> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C859080XgF(LifecycleOwner lifecycleOwner) {
        super(new EzListConfig(null, new DiffUtil.ItemCallback<InterfaceC778360UYl>() { // from class: X.0XgG
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(InterfaceC778360UYl oldItem, InterfaceC778360UYl newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem, newItem);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(InterfaceC778360UYl oldItem, InterfaceC778360UYl newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem, newItem);
            }
        }, null, null, null, null, "ezlist_mate_obd", 61), lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        getTypePool().getRealPool().register(InterfaceC778360UYl.class, MateObdSectionHolder.class, new C0X20<InterfaceC778360UYl>() { // from class: X.0XgH
            @Override // X.C0X20
            public final boolean match(Object item) {
                Intrinsics.checkNotNullParameter(item, "item");
                return item instanceof C859250XgW;
            }
        });
        getTypePool().getRealPool().register(InterfaceC778360UYl.class, C0WAX.class, new C0X20<InterfaceC778360UYl>() { // from class: X.0XgI
            @Override // X.C0X20
            public final boolean match(Object item) {
                Intrinsics.checkNotNullParameter(item, "item");
                return item instanceof C784440Uj9;
            }
        });
        getTypePool().getRealPool().register(InterfaceC778360UYl.class, MateObdRecUserHolder.class, new C0X20<InterfaceC778360UYl>() { // from class: X.0XgJ
            @Override // X.C0X20
            public final boolean match(Object item) {
                Intrinsics.checkNotNullParameter(item, "item");
                return item instanceof C859470Xgs;
            }
        });
        getTypePool().getRealPool().register(InterfaceC778360UYl.class, MateObdExpandAllHolder.class, new C0X20<InterfaceC778360UYl>() { // from class: X.0XgK
            @Override // X.C0X20
            public final boolean match(Object item) {
                Intrinsics.checkNotNullParameter(item, "item");
                return item instanceof C778350UYk;
            }
        });
    }
}
