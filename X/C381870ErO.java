package X;

import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ErO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381870ErO extends AbstractC381960ErX implements InterfaceC381970ErY {
    public C382340Es9 LIZIZ;

    @Override // X.AbstractC382070Eri
    public final String LIZIZ() {
        return "";
    }

    @Override // X.InterfaceC381970ErY
    public final List<ApiTable> LIZ() {
        return CollectionsKt__CollectionsKt.mutableListOf(ApiTable.Follow, ApiTable.BasicUser);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C381870ErO(String key) {
        super(key);
        Intrinsics.checkNotNullParameter(key, "key");
    }
}
