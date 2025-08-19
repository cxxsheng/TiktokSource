package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16qq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20944116qq {
    public final InterfaceC20901816k1 LIZ;
    public final AbstractC20945716r6 LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final String LJI;
    public final boolean LJII;
    public int LJIIIIZZ;
    public final Set<String> LJIIIZ;
    public int LJIIJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConnectProcess{role=");
        sb.append(this.LIZIZ.LIZ);
        sb.append(", fromSingle=");
        sb.append(this.LJ);
        sb.append(", oppoSingle=");
        sb.append(this.LJFF);
        sb.append(", waitFrame=");
        sb.append(this.LJIIJ);
        sb.append(", expectFrames=");
        sb.append(this.LJIIIZ);
        sb.append(", connectID=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(String frame) {
        C20903816kL c20903816kLN;
        Intrinsics.checkNotNullParameter(frame, "frame");
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        String strLJ = null;
        if (interfaceC20901816k1 != null && (c20903816kLN = interfaceC20901816k1.N()) != null) {
            strLJ = c20903816kLN.LJ();
        }
        if (Intrinsics.areEqual(frame, strLJ)) {
            return;
        }
        this.LJIIIZ.add(frame);
        this.LJIIJ = this.LJIIIZ.size();
    }

    public final void LIZIZ(List<? extends IAnchorLinkUser> list) {
        String idString;
        String interactId;
        C20880916ge c20880916geLLLLZLL;
        if (list != null) {
            for (IAnchorLinkUser iAnchorLinkUser : list) {
                IBaseUser user = iAnchorLinkUser.getUser();
                String strLJ = null;
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
                if (interfaceC20901816k1 != null && (c20880916geLLLLZLL = interfaceC20901816k1.LLLLZLL()) != null) {
                    strLJ = c20880916geLLLLZLL.LJ();
                }
                if (!Intrinsics.areEqual(idString, strLJ) && (interactId = iAnchorLinkUser.getInteractId()) != null) {
                    this.LJIIIZ.add(interactId);
                }
            }
        }
        this.LJIIIZ.remove("");
        this.LJIIJ = this.LJIIIZ.size();
    }

    public /* synthetic */ C20944116qq(InterfaceC20901816k1 interfaceC20901816k1, AbstractC20945716r6 abstractC20945716r6, long j, String str, boolean z, boolean z2, String str2) {
        this(interfaceC20901816k1, abstractC20945716r6, j, str, z, z2, str2, false);
    }

    public C20944116qq(InterfaceC20901816k1 interfaceC20901816k1, AbstractC20945716r6 role, long j, String connectID, boolean z, boolean z2, String bindID, boolean z3) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(connectID, "connectID");
        Intrinsics.checkNotNullParameter(bindID, "bindID");
        this.LIZ = interfaceC20901816k1;
        this.LIZIZ = role;
        this.LIZJ = j;
        this.LIZLLL = connectID;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = bindID;
        this.LJII = z3;
        this.LJIIIZ = new LinkedHashSet();
    }
}
