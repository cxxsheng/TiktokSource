package X;

import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ErN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381860ErN extends AbstractC381960ErX implements InterfaceC381970ErY {
    public static final /* synthetic */ int LIZJ = 0;
    public boolean LIZIZ;

    @Override // X.AbstractC382070Eri
    public final String LIZIZ() {
        return "";
    }

    @Override // X.InterfaceC381970ErY
    public final List<ApiTable> LIZ() {
        ApiTable.Companion.getClass();
        List<ApiTable> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(ApiTable.Mate, ApiTable.BasicUserV2);
        if (this.LIZIZ) {
            listMutableListOf.add(ApiTable.CloseFriend);
        }
        return listMutableListOf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C381860ErN(String key) {
        super(key);
        Intrinsics.checkNotNullParameter(key, "key");
    }
}
