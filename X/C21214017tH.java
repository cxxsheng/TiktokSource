package X;

import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.resources.ResourceH265SuperModel;
import com.bytedance.android.live.core.resources.ResourceModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.17tH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C21214017tH implements InterfaceC21214417tL {
    @Override // X.InterfaceC21214417tL
    public final AbstractC21213517tC LIZ() {
        boolean zLIZIZ = C20470614wf.LIZIZ();
        boolean zBooleanValue = ((Boolean) C20470614wf.LJ.getValue(null, C20470614wf.LIZ[3])).booleanValue();
        if (zLIZIZ) {
            if (zBooleanValue) {
                return new AbstractC21213517tC() { // from class: X.17tD
                    @Override // X.InterfaceC21213017t7
                    public final boolean LIZIZ(IAssetsModel iAssetsModel) {
                        ResourceH265SuperModel h265SuperResourceModel;
                        String md5;
                        ResourceH265SuperModel h265SuperResourceModel2;
                        ResourceModel resourceModel;
                        List<String> listLIZ;
                        if (AbstractC21213517tC.LJI(iAssetsModel) || AbstractC21213517tC.LJII(iAssetsModel) || (iAssetsModel != null && iAssetsModel.getH265SuperResourceModel() != null && (h265SuperResourceModel = iAssetsModel.getH265SuperResourceModel()) != null && (md5 = h265SuperResourceModel.getMd5()) != null && md5.length() != 0 && (h265SuperResourceModel2 = iAssetsModel.getH265SuperResourceModel()) != null && (resourceModel = h265SuperResourceModel2.getResourceModel()) != null && (listLIZ = C17P7.LIZ(resourceModel)) != null && !listLIZ.isEmpty())) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC21213017t7
                    public final boolean LIZJ(IAssetsModel iAssetsModel) {
                        if (this.LIZIZ.getPrepareUrl()) {
                            C21128817fX c21128817fXLJFF = LJFF(iAssetsModel, 0);
                            InterfaceC1645930spA interfaceC1645930spALIZ = C1645910sp8.LIZ();
                            if (interfaceC1645930spALIZ != null && interfaceC1645930spALIZ.LJ(c21128817fXLJFF)) {
                                return true;
                            }
                            C21214117tI c21214117tILJ = LJ(iAssetsModel, 0);
                            InterfaceC1645930spA interfaceC1645930spALIZ2 = C1645910sp8.LIZ();
                            if (interfaceC1645930spALIZ2 != null && interfaceC1645930spALIZ2.LJ(c21214117tILJ)) {
                                return true;
                            }
                            C21128817fX c21128817fXLIZLLL = LIZLLL(iAssetsModel, 0);
                            InterfaceC1645930spA interfaceC1645930spALIZ3 = C1645910sp8.LIZ();
                            if (interfaceC1645930spALIZ3 != null && interfaceC1645930spALIZ3.LJ(c21128817fXLIZLLL)) {
                                return true;
                            }
                            return false;
                        }
                        ArrayList arrayList = new ArrayList();
                        C21128817fX c21128817fXLIZLLL2 = LIZLLL(iAssetsModel, 0);
                        if (c21128817fXLIZLLL2 != null) {
                            arrayList.add(c21128817fXLIZLLL2);
                        }
                        C21214117tI c21214117tILJ2 = LJ(iAssetsModel, 0);
                        if (c21214117tILJ2 != null) {
                            arrayList.add(c21214117tILJ2);
                        }
                        C21128817fX c21128817fXLJFF2 = LJFF(iAssetsModel, 0);
                        if (c21128817fXLJFF2 != null) {
                            arrayList.add(c21128817fXLJFF2);
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            C21215217tT c21215217tT = (C21215217tT) it.next();
                            InterfaceC1645930spA interfaceC1645930spALIZ4 = C1645910sp8.LIZ();
                            if (interfaceC1645930spALIZ4 != null && interfaceC1645930spALIZ4.LJ(c21215217tT)) {
                                return true;
                            }
                        }
                        return false;
                    }

                    @Override // X.InterfaceC21213017t7
                    public final C21128817fX LIZ(IAssetsModel iAssetsModel, int i) {
                        if (iAssetsModel != null && iAssetsModel.getResourceType() == 4 && this.LIZIZ.getChangeInitOrder()) {
                            C21128817fX c21128817fXLJFF = LJFF(iAssetsModel, i);
                            InterfaceC1645930spA interfaceC1645930spALIZ = C1645910sp8.LIZ();
                            if (interfaceC1645930spALIZ != null && interfaceC1645930spALIZ.LJ(c21128817fXLJFF)) {
                                return c21128817fXLJFF;
                            }
                            C21214117tI c21214117tILJ = LJ(iAssetsModel, i);
                            InterfaceC1645930spA interfaceC1645930spALIZ2 = C1645910sp8.LIZ();
                            if (interfaceC1645930spALIZ2 != null && interfaceC1645930spALIZ2.LJ(c21214117tILJ)) {
                                return c21214117tILJ;
                            }
                            C21128817fX c21128817fXLIZLLL = LIZLLL(iAssetsModel, i);
                            InterfaceC1645930spA interfaceC1645930spALIZ3 = C1645910sp8.LIZ();
                            if (interfaceC1645930spALIZ3 != null && interfaceC1645930spALIZ3.LJ(c21128817fXLIZLLL)) {
                                return c21128817fXLIZLLL;
                            }
                            if (c21128817fXLJFF != null) {
                                return c21128817fXLJFF;
                            }
                            if (c21214117tILJ != null) {
                                return c21214117tILJ;
                            }
                            return c21128817fXLIZLLL;
                        }
                        C21128817fX c21128817fXLJFF2 = LJFF(iAssetsModel, i);
                        InterfaceC1645930spA interfaceC1645930spALIZ4 = C1645910sp8.LIZ();
                        if (interfaceC1645930spALIZ4 != null && interfaceC1645930spALIZ4.LJ(c21128817fXLJFF2)) {
                            return c21128817fXLJFF2;
                        }
                        C21128817fX c21128817fXLIZLLL2 = LIZLLL(iAssetsModel, i);
                        InterfaceC1645930spA interfaceC1645930spALIZ5 = C1645910sp8.LIZ();
                        if (interfaceC1645930spALIZ5 != null && interfaceC1645930spALIZ5.LJ(c21128817fXLIZLLL2)) {
                            return c21128817fXLIZLLL2;
                        }
                        C21214117tI c21214117tILJ2 = LJ(iAssetsModel, i);
                        InterfaceC1645930spA interfaceC1645930spALIZ6 = C1645910sp8.LIZ();
                        if (interfaceC1645930spALIZ6 != null && interfaceC1645930spALIZ6.LJ(c21214117tILJ2)) {
                            return c21214117tILJ2;
                        }
                        if (c21128817fXLJFF2 != null) {
                            return c21128817fXLJFF2;
                        }
                        if (c21214117tILJ2 != null) {
                            return c21214117tILJ2;
                        }
                        return c21128817fXLIZLLL2;
                    }
                };
            }
            return new AbstractC21213517tC() { // from class: X.17tE
                @Override // X.InterfaceC21213017t7
                public final boolean LIZIZ(IAssetsModel iAssetsModel) {
                    if (!AbstractC21213517tC.LJI(iAssetsModel) && !AbstractC21213517tC.LJII(iAssetsModel)) {
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC21213017t7
                public final boolean LIZJ(IAssetsModel iAssetsModel) {
                    if (this.LIZIZ.getPrepareUrl()) {
                        C21214117tI c21214117tILJ = LJ(iAssetsModel, 0);
                        InterfaceC1645930spA interfaceC1645930spALIZ = C1645910sp8.LIZ();
                        if (interfaceC1645930spALIZ != null && interfaceC1645930spALIZ.LJ(c21214117tILJ)) {
                            return true;
                        }
                        C21128817fX c21128817fXLIZLLL = LIZLLL(iAssetsModel, 0);
                        InterfaceC1645930spA interfaceC1645930spALIZ2 = C1645910sp8.LIZ();
                        if (interfaceC1645930spALIZ2 != null && interfaceC1645930spALIZ2.LJ(c21128817fXLIZLLL)) {
                            return true;
                        }
                        return false;
                    }
                    ArrayList arrayList = new ArrayList();
                    C21128817fX c21128817fXLIZLLL2 = LIZLLL(iAssetsModel, 0);
                    if (c21128817fXLIZLLL2 != null) {
                        arrayList.add(c21128817fXLIZLLL2);
                    }
                    C21214117tI c21214117tILJ2 = LJ(iAssetsModel, 0);
                    if (c21214117tILJ2 != null) {
                        arrayList.add(c21214117tILJ2);
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C21215217tT c21215217tT = (C21215217tT) it.next();
                        InterfaceC1645930spA interfaceC1645930spALIZ3 = C1645910sp8.LIZ();
                        if (interfaceC1645930spALIZ3 != null && interfaceC1645930spALIZ3.LJ(c21215217tT)) {
                            return true;
                        }
                    }
                    return false;
                }

                @Override // X.InterfaceC21213017t7
                public final C21128817fX LIZ(IAssetsModel iAssetsModel, int i) {
                    C21214117tI c21214117tILJ;
                    C21214117tI c21214117tILJ2;
                    if (iAssetsModel != null && iAssetsModel.getResourceType() == 4 && this.LIZIZ.getChangeInitOrder()) {
                        if (iAssetsModel != null && iAssetsModel.getH265ResourceModel() != null && (c21214117tILJ2 = LJ(iAssetsModel, i)) != null) {
                            return c21214117tILJ2;
                        }
                        return LIZLLL(iAssetsModel, i);
                    }
                    C21128817fX c21128817fXLIZLLL = LIZLLL(iAssetsModel, i);
                    InterfaceC1645930spA interfaceC1645930spALIZ = C1645910sp8.LIZ();
                    if ((interfaceC1645930spALIZ == null || !interfaceC1645930spALIZ.LJ(c21128817fXLIZLLL)) && (c21214117tILJ = LJ(iAssetsModel, i)) != null) {
                        return c21214117tILJ;
                    }
                    return c21128817fXLIZLLL;
                }
            };
        }
        return new AbstractC21213517tC() { // from class: X.17tJ
            @Override // X.InterfaceC21213017t7
            public final boolean LIZIZ(IAssetsModel iAssetsModel) {
                return AbstractC21213517tC.LJI(iAssetsModel);
            }

            @Override // X.InterfaceC21213017t7
            public final boolean LIZJ(IAssetsModel iAssetsModel) {
                Boolean boolValueOf;
                C21128817fX c21128817fXLIZLLL = LIZLLL(iAssetsModel, 0);
                InterfaceC1645930spA interfaceC1645930spALIZ = C1645910sp8.LIZ();
                if (interfaceC1645930spALIZ == null || (boolValueOf = Boolean.valueOf(interfaceC1645930spALIZ.LJ(c21128817fXLIZLLL))) == null) {
                    return false;
                }
                return boolValueOf.booleanValue();
            }

            @Override // X.InterfaceC21213017t7
            public final C21128817fX LIZ(IAssetsModel iAssetsModel, int i) {
                return LIZLLL(iAssetsModel, i);
            }
        };
    }

    @Override // X.InterfaceC21214417tL
    public InterfaceC21216217td<String> LIZIZ(InterfaceC21216617th interfaceC21216617th) {
        return new C1HQJ(interfaceC21216617th);
    }

    @Override // X.InterfaceC21214417tL
    public final C21213817tF LIZJ(InterfaceC1641570si8 interfaceC1641570si8) {
        boolean z;
        C21213817tF c21213817tF = new C21213817tF(interfaceC1641570si8);
        int iIntValue = ((Number) C1640800sgt.LJ.getValue(null, C1640800sgt.LIZ[3])).intValue();
        if ((iIntValue & 2) == 2) {
            z = true;
        } else {
            z = false;
        }
        c21213817tF.d = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[create]-policy need sort :");
        sb.append(iIntValue);
        C21223317um.LIZ("AssetsDownloadPolicyFactory", StringBuilderCache.release(sb));
        return c21213817tF;
    }
}
