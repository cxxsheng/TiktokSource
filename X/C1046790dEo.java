package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dEo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046790dEo implements InterfaceC1035380cwP {
    public final FragmentActivity a;
    public final Fragment b;
    public final C1043750d9u c;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    @Override // X.InterfaceC1035380cwP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(X.C1035370cwO r10) {
        /*
            r9 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            androidx.fragment.app.Fragment r2 = r9.b
            if (r2 != 0) goto Ld
            androidx.fragment.app.FragmentActivity r2 = r9.a
            if (r2 == 0) goto L36
        Ld:
            X.0d9u r0 = r9.c
            X.0dJD r0 = r0.G
            if (r0 == 0) goto L45
            com.ss.android.ugc.aweme.comment.input.InputContent r0 = r0.Na()
            if (r0 == 0) goto L45
            boolean r1 = r0.LIZIZ()
            r0 = 1
            if (r1 != r0) goto L45
        L20:
            java.lang.String r1 = "pic_cmt_inflow"
            if (r0 == 0) goto L37
            r3 = 0
            r4 = 0
            java.lang.String r6 = "image_feed_publish_click"
            X.0d9u r0 = r9.c
            X.0dJD r7 = r0.G
            kotlin.jvm.internal.ALambdaS152S1200000_24 r8 = new kotlin.jvm.internal.ALambdaS152S1200000_24
            r0 = 0
            r8.<init>(r2, r1, r10, r0)
            r5 = r4
            com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManagerExtKt.LJI(r3, r4, r5, r6, r7, r8)
        L36:
            return
        L37:
            java.lang.Class<X.0dGB> r0 = X.InterfaceC1047640dGB.class
            X.0WaA r0 = X.C1056400dUJ.LIZ(r0, r2)
            X.0dGB r0 = (X.InterfaceC1047640dGB) r0
            if (r0 == 0) goto L36
            r0.DL0(r1, r10)
            return
        L45:
            r0 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1046790dEo.LJIIIZ(X.0cwO):void");
    }

    public C1046790dEo(FragmentActivity activity, Fragment fragment) {
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = fragment;
        if (fragment != null) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.c = c1043750d9uLIZIZ;
    }
}
