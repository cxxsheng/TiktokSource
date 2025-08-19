package X;

import com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine;
import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bgu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2215651Bgu {
    public final C2215641Bgt LIZ;

    public C2215651Bgu(C2215641Bgt c2215641Bgt) {
        this.LIZ = c2215641Bgt;
    }

    public final boolean LIZIZ(IDragonPage iDragonPage) {
        boolean z;
        int i;
        C2215661Bgv c2215661Bgv = this.LIZ.LIZJ;
        if (c2215661Bgv != null && c2215661Bgv.LIZ) {
            z = true;
        } else {
            z = false;
        }
        Iterator<IDragonLine> it = iDragonPage.getLineList().iterator();
        while (it.hasNext()) {
            IDragonLine next = it.next();
            if (next instanceof AbsMarkingLine) {
                AbsMarkingLine absMarkingLine = (AbsMarkingLine) next;
                if (absMarkingLine.isSupportEndpoint() && z) {
                    if (c2215661Bgv == null) {
                        Intrinsics.throwNpe();
                    }
                    i = c2215661Bgv.LIZIZ;
                } else {
                    i = this.LIZ.LIZ;
                }
                if (absMarkingLine.getParentParagraph().getId() != i) {
                    continue;
                } else if (absMarkingLine.isSupportEndpoint() && z) {
                    if (c2215661Bgv == null) {
                        Intrinsics.throwNpe();
                    }
                    if (absMarkingLine.containsEndpoint(c2215661Bgv)) {
                        return true;
                    }
                } else if (this.LIZ.LIZIZ >= absMarkingLine.getStartOffsetInParagraph() && this.LIZ.LIZIZ <= absMarkingLine.getEndOffsetInParagraph()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final IDragonPage LIZ(List<? extends IDragonPage> list, boolean z) {
        boolean z2;
        int i;
        C2215661Bgv c2215661Bgv = this.LIZ.LIZJ;
        if (c2215661Bgv != null && c2215661Bgv.LIZ) {
            z2 = true;
        } else {
            z2 = false;
        }
        IDragonPage iDragonPage = null;
        for (IDragonPage iDragonPage2 : list) {
            Iterator<IDragonLine> it = iDragonPage2.getLineList().iterator();
            while (it.hasNext()) {
                IDragonLine next = it.next();
                if (next instanceof AbsMarkingLine) {
                    AbsMarkingLine absMarkingLine = (AbsMarkingLine) next;
                    if (absMarkingLine.isSupportEndpoint() && z2) {
                        if (c2215661Bgv == null) {
                            Intrinsics.throwNpe();
                        }
                        i = c2215661Bgv.LIZIZ;
                    } else {
                        i = this.LIZ.LIZ;
                    }
                    if (absMarkingLine.getParentParagraph().getId() == i) {
                        if (absMarkingLine.isSupportEndpoint() && z2) {
                            if (c2215661Bgv == null) {
                                Intrinsics.throwNpe();
                            }
                            if (absMarkingLine.containsEndpoint(c2215661Bgv)) {
                                return iDragonPage2;
                            }
                        } else if (this.LIZ.LIZIZ >= absMarkingLine.getStartOffsetInParagraph() && this.LIZ.LIZIZ <= absMarkingLine.getEndOffsetInParagraph()) {
                            return iDragonPage2;
                        }
                        iDragonPage = iDragonPage2;
                    } else if (!z && iDragonPage != null) {
                        return iDragonPage;
                    }
                }
            }
        }
        return null;
    }
}
