package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render.PublicGroupInviteMemberCellRender;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;

/* renamed from: X.0Ehs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C375970Ehs {
    public final AbstractC390690FDk LIZ;
    public final C0FDM LIZIZ;
    public final boolean LIZJ;
    public final SharedFlow<Unit> LIZLLL;
    public final InterfaceC375940Ehp LJ;

    public C375970Ehs() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C375970Ehs)) {
            return false;
        }
        C375970Ehs c375970Ehs = (C375970Ehs) obj;
        return Intrinsics.areEqual(this.LIZ, c375970Ehs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c375970Ehs.LIZIZ) && this.LIZJ == c375970Ehs.LIZJ && Intrinsics.areEqual(this.LIZLLL, c375970Ehs.LIZLLL) && Intrinsics.areEqual(this.LJ, c375970Ehs.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        SharedFlow<Unit> sharedFlow = this.LIZLLL;
        int iHashCode2 = (iHashCode + (sharedFlow == null ? 0 : sharedFlow.hashCode())) * 31;
        InterfaceC375940Ehp interfaceC375940Ehp = this.LJ;
        return iHashCode2 + (interfaceC375940Ehp != null ? interfaceC375940Ehp.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ListConfig(listMode=");
        sb.append(this.LIZ);
        sb.append(", cellRender=");
        sb.append(this.LIZIZ);
        sb.append(", showSectionInfo=");
        sb.append(this.LIZJ);
        sb.append(", refreshList=");
        sb.append(this.LIZLLL);
        sb.append(", prepareRender=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C375970Ehs(AbstractC390690FDk listMode, C0FDM cellRender, MutableSharedFlow mutableSharedFlow, PublicGroupInviteMemberCellRender publicGroupInviteMemberCellRender, int i) {
        boolean z;
        if ((i & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        mutableSharedFlow = (i & 8) != 0 ? null : mutableSharedFlow;
        publicGroupInviteMemberCellRender = (i & 16) != 0 ? null : publicGroupInviteMemberCellRender;
        Intrinsics.checkNotNullParameter(listMode, "listMode");
        Intrinsics.checkNotNullParameter(cellRender, "cellRender");
        this.LIZ = listMode;
        this.LIZIZ = cellRender;
        this.LIZJ = z;
        this.LIZLLL = mutableSharedFlow;
        this.LJ = publicGroupInviteMemberCellRender;
    }
}
