package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.shopping.anchorv3.commentv2.CommentPreloadHelper;
import com.bytedance.android.shopping.anchorv4.containers.page.PdContext;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cvo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333650Cvo extends AbstractC333690Cvs implements InterfaceC333760Cvz {
    public final PdContext c;
    public int d;
    public String e;
    public final AnchorV4VM f;
    public final MutableLiveData<Boolean> g;

    @Override // X.InterfaceC333760Cvz
    public final MutableLiveData LJJJJZI() {
        return this.g;
    }

    @Override // X.AbstractC333690Cvs, X.InterfaceC333860Cw9
    public final void onDestroy() {
        clearDisposable();
        if (C0DSK.LIZ()) {
            Lazy lazy = CommentPreloadHelper.LIZ;
            CommentPreloadHelper.LIZJ(this.d, this.c.LIZ);
        }
    }

    @Override // X.InterfaceC333760Cvz
    public final void closeComment() {
        if (Intrinsics.areEqual(this.g.getValue(), Boolean.TRUE)) {
            PdContext pdContext = this.c;
            if (C20563815Rx.LIZIZ(pdContext.LIZ, pdContext.LJ)) {
                C328450CnQ.LIZ.getClass();
                if (BusinessSample.LJFF()) {
                    this.f.tm1().LIZJ();
                    this.f.ll1().LIZ();
                }
                this.g.setValue(Boolean.FALSE);
            }
        }
    }

    public C333650Cvo(PdContext pdContext) {
        Intrinsics.checkNotNullParameter(pdContext, "pdContext");
        this.c = pdContext;
        this.e = "";
        this.f = pdContext.LIZJ;
        this.g = new MutableLiveData<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fa A[PHI: r13 r14 r19
      0x00fa: PHI (r13v2 boolean) = (r13v0 boolean), (r13v3 boolean) binds: [B:119:0x0291, B:41:0x00f9] A[DONT_GENERATE, DONT_INLINE]
      0x00fa: PHI (r14v3 java.lang.String) = (r14v1 java.lang.String), (r14v4 java.lang.String) binds: [B:119:0x0291, B:41:0x00f9] A[DONT_GENERATE, DONT_INLINE]
      0x00fa: PHI (r19v3 java.lang.String) = (r19v1 java.lang.String), (r19v4 java.lang.String) binds: [B:119:0x0291, B:41:0x00f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x022c  */
    @Override // X.InterfaceC333760Cvz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void openComment(com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem r37, int r38, java.lang.Integer r39, java.util.Map<java.lang.String, ? extends java.lang.Object> r40) {
        /*
            Method dump skipped, instructions count: 727
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C333650Cvo.openComment(com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem, int, java.lang.Integer, java.util.Map):void");
    }
}
