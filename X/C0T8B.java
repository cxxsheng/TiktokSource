package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T8B, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T8B extends C0T8A implements InterfaceC745740T6z {

    @SerializedName("pack_info")
    public final List<C0TQU> LJ;

    @SerializedName("edit_action_info")
    public final C0T8H LJFF;

    @Override // X.InterfaceC745740T6z
    public final List<C0TQU> LIZ() {
        return this.LJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0T8B(String creationId, C0TQM c0tqm, List<C0TQU> packInfo, C0T8H editActionInfo) {
        super(creationId, "edit_action", c0tqm);
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(packInfo, "packInfo");
        Intrinsics.checkNotNullParameter(editActionInfo, "editActionInfo");
        this.LJ = packInfo;
        this.LJFF = editActionInfo;
    }
}
