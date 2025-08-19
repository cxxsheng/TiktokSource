package X;

import android.content.Context;
import android.content.res.Resources;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.repository.api.IMediaItem;
import com.ss.android.ugc.aweme.R;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M7o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567530M7o implements InterfaceC567820M8r {
    public final List<C0GRD> LIZ;
    public final C567520M7n LIZIZ;

    @Override // X.InterfaceC567550M7q
    public final Comparator<C567520M7n> getComparator() {
        return null;
    }

    @Override // X.InterfaceC567820M8r
    public final List<C0GRD> LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC567550M7q
    public final List<C567520M7n> LIZJ(InterfaceC568000M9j item) {
        C567520M7n c567520M7n;
        IMediaItem iMediaItem;
        Intrinsics.checkNotNullParameter(item, "item");
        if ((item instanceof IMediaItem) && (iMediaItem = (IMediaItem) item) != null) {
            c567520M7n = new C567520M7n(C0M9E.LIZIZ(iMediaItem), C0M9E.LIZIZ(iMediaItem));
        } else {
            c567520M7n = new C567520M7n(item.getPath(), item.getPath());
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C567520M7n[]{this.LIZIZ, c567520M7n});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C567530M7o(Context context, List<? extends C0GRD> sourceTypesInFolder) throws Resources.NotFoundException {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sourceTypesInFolder, "sourceTypesInFolder");
        this.LIZ = sourceTypesInFolder;
        if (sourceTypesInFolder.contains(BuiltInMaterialType.ALL)) {
            i = R.string.__res_0x7f118c7b;
        } else if (!sourceTypesInFolder.contains(BuiltInMaterialType.IMAGE) && sourceTypesInFolder.contains(BuiltInMaterialType.VIDEO)) {
            i = R.string.__res_0x7f118c7d;
        } else {
            i = R.string.__res_0x7f118c7c;
        }
        String string = context.getResources().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.LIZIZ = new C567520M7n(string, "creativex:DEFAULT_ENTIRE_FOLDER");
    }
}
