package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C0i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310850C0i extends C0C1L {
    public final LinkScreenCastType LJFF;
    public final C0C23 LJI;

    @Override // X.C0C1L
    public final int LIZLLL() {
        return 0;
    }

    @Override // X.C0C1L
    public final String LJIIIZ() {
        String str;
        C0C23 c0c23 = this.LJI;
        if (c0c23 == null || (str = c0c23.LIZJ) == null) {
            return "";
        }
        return str;
    }

    @Override // X.C0C1L
    public final void LIZ(HSImageView icon) {
        String str;
        Intrinsics.checkNotNullParameter(icon, "icon");
        String[] strArr = new String[1];
        C0C23 c0c23 = this.LJI;
        if (c0c23 != null) {
            str = c0c23.LIZIZ;
        } else {
            str = null;
        }
        strArr[0] = str;
        ImageUtil.LJIIL(icon, IImageModel.CC.genBy("", CollectionsKt__CollectionsKt.arrayListOf(strArr)));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024 A[PHI: r1
      0x0024: PHI (r1v3 java.lang.String) = (r1v1 java.lang.String), (r1v4 java.lang.String) binds: [B:12:0x0022, B:10:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C0C1L
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(android.view.View r6) {
        /*
            r5 = this;
            java.lang.String r0 = "v"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.bytedance.android.live.liveinteract.model.LinkScreenCastType r1 = r5.LJFF
            X.0C23 r0 = r5.LJI
            java.lang.String r4 = ""
            if (r0 == 0) goto L11
            java.lang.String r0 = r0.LIZ
            if (r0 != 0) goto L12
        L11:
            r0 = r4
        L12:
            X.C0CHC.LIZIZ(r1, r0)
            X.0C0w r3 = r5.LIZ
            com.bytedance.android.live.liveinteract.model.LinkScreenCastType r2 = r5.LJFF
            X.0C23 r0 = r5.LJI
            if (r0 == 0) goto L21
            java.lang.String r1 = r0.LIZ
            if (r1 != 0) goto L24
        L21:
            r1 = r4
            if (r0 == 0) goto L29
        L24:
            java.lang.String r0 = r0.LIZJ
            if (r0 == 0) goto L29
            r4 = r0
        L29:
            r3.openProgramPanel(r2, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C310850C0i.LJIIJ(android.view.View):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C310850C0i(LinkScreenCastType linkCastType, C0C23 c0c23, InterfaceC310990C0w action) {
        super(action);
        Intrinsics.checkNotNullParameter(linkCastType, "linkCastType");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LJFF = linkCastType;
        this.LJI = c0c23;
    }
}
