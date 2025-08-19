package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.creativex.mediaimport.repository.api.IFolderItem;
import com.bytedance.creativex.mediaimport.repository.api.IGroupItem;
import com.bytedance.creativex.mediaimport.view.internal.viewmodel.BaseMediaSelectAllViewModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M9q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568070M9q extends BaseMediaSelectAllViewModel<InterfaceC568000M9j, IFolderItem> {
    public final Function1<InterfaceC568000M9j, C567520M7n> LJII;

    @Override // com.bytedance.creativex.mediaimport.view.internal.viewmodel.BaseMediaSelectAllViewModel
    public final List<InterfaceC568000M9j> LJFF(IFolderItem iFolderItem, InterfaceC546960LQl categoryType) {
        List<InterfaceC568000M9j> listNw;
        IFolderItem folder = iFolderItem;
        Intrinsics.checkNotNullParameter(folder, "folder");
        Intrinsics.checkNotNullParameter(categoryType, "categoryType");
        IGroupItem iGroupItem = (IGroupItem) CollectionsKt___CollectionsKt.firstOrNull((List) folder.B4(categoryType, null));
        if (iGroupItem == null || (listNw = iGroupItem.nw()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listNw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C568070M9q(LifecycleOwner lifecycleOwner, Function1 folderKeyProvider, C568050M9o c568050M9o, Function2 function2) {
        super(lifecycleOwner, c568050M9o, function2);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(folderKeyProvider, "folderKeyProvider");
        this.LJII = folderKeyProvider;
    }
}
