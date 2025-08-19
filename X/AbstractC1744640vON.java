package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vON, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1744640vON implements InterfaceC1745050vP2 {
    public final C1744610vOK LIZ;
    public C1744790vOc LIZIZ;
    public InterfaceC1745080vP5 LIZJ;

    public final void LIZIZ() {
        C1737400vCh c1737400vCh;
        C1744610vOK c1744610vOK = this.LIZ;
        C1745040vP1 c1745040vP1 = c1744610vOK.LIZJ;
        if (c1745040vP1 == null) {
            IMLog2.LJIIJ(IMModuleTag.NEW_IM_MEDIA_SEND, "checkFinish mediaResultParams == null", null);
            return;
        }
        C1737420vCj c1737420vCj = c1744610vOK.LIZIZ;
        if (c1737420vCj instanceof C1737400vCh) {
            c1737400vCh = (C1737400vCh) c1737420vCj;
        } else {
            c1737400vCh = null;
        }
        C1744620vOL c1744620vOL = c1745040vP1.LIZIZ;
        C1744830vOg c1744830vOg = c1745040vP1.LIZ;
        if (c1744620vOL != null && c1744830vOg != null) {
            if (!c1744830vOg.LIZ) {
                IMLog2.LJIIJ(IMModuleTag.NEW_IM_MEDIA_SEND, "checkFinish !isUploadSuc", null);
                LIZJ();
                return;
            }
            if (c1737400vCh != null && c1737400vCh.LIZ) {
                if (!Intrinsics.areEqual(c1744620vOL.LIZIZ, Boolean.TRUE) && !Intrinsics.areEqual(c1744620vOL.LIZIZ, Boolean.FALSE)) {
                    IMLog2.LJIIJ(IMModuleTag.NEW_IM_MEDIA_SEND, "doLastStep isSendOrAddSuc not finish", null);
                    return;
                } else {
                    LIZJ();
                    return;
                }
            }
            if (c1744620vOL.LIZIZ != null) {
                LIZJ();
                return;
            } else {
                IMLog2.LJIIJ(IMModuleTag.NEW_IM_MEDIA_SEND, "doLastStep isSendOrAddSuc, uploadResultParams not finish", null);
                return;
            }
        }
        IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkFinish not finish ");
        sb.append(c1744620vOL);
        sb.append(" uploadResultParams ");
        sb.append(c1744830vOg);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:162|64|(1:66)|69|(15:73|(1:75)|76|80|(1:82)(1:83)|166|84|(2:86|(3:154|88|(14:156|90|158|91|(1:93)(1:95)|94|160|96|(4:98|(1:100)(1:101)|102|(1:104))|105|(1:107)(1:108)|109|(2:111|113)(1:112)|114)))|129|(1:151)(1:133)|134|(1:136)|(4:(1:143)(1:150)|144|(1:146)|147)|148|149)(1:72)|77|(1:79)(1:76)|80|(0)(0)|166|84|(0)|129|(2:131|151)(0)|134|(0)|(6:138|140|(0)(0)|144|(0)|147)|148|149) */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0241, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:131:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0177 A[Catch: Exception -> 0x0243, TryCatch #6 {Exception -> 0x0243, blocks: (B:62:0x0143, B:69:0x015b, B:77:0x0171, B:80:0x0179, B:82:0x0187, B:79:0x0177), top: B:164:0x0143 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0187 A[Catch: Exception -> 0x0243, TryCatch #6 {Exception -> 0x0243, blocks: (B:62:0x0143, B:69:0x015b, B:77:0x0171, B:80:0x0179, B:82:0x0187, B:79:0x0177), top: B:164:0x0143 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0191 A[Catch: Exception -> 0x0241, TryCatch #7 {Exception -> 0x0241, blocks: (B:84:0x018b, B:86:0x0191), top: B:166:0x018b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 705
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1744640vON.LIZJ():void");
    }

    public AbstractC1744640vON(C1744610vOK uploadContext) {
        Intrinsics.checkNotNullParameter(uploadContext, "uploadContext");
        this.LIZ = uploadContext;
    }

    public final void LIZLLL(C1744620vOL messageSendResultParams) {
        Intrinsics.checkNotNullParameter(messageSendResultParams, "messageSendResultParams");
        C1744610vOK c1744610vOK = this.LIZ;
        C1745040vP1 c1745040vP1 = c1744610vOK.LIZJ;
        if (c1745040vP1 == null) {
            c1745040vP1 = new C1745040vP1();
        }
        c1745040vP1.LIZIZ = messageSendResultParams;
        c1744610vOK.LIZJ = c1745040vP1;
        IMLog2.LJIIJ(IMModuleTag.NEW_IM_MEDIA_SEND, "AbsMediaUploadSendMessage onMessageHandleFinish", null);
        LIZIZ();
    }
}
