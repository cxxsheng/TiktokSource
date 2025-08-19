package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v5i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1733070v5i extends ExViewStub {
    public DuxTextView a;
    public DuxTextView b;
    public DuxTextView c;
    public DuxTextView d;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d19bc;
    }

    public C1733070v5i(ViewStub viewStub) {
        super(viewStub);
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.a = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tv_title);
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id._3fo_res_0x7f0abf3c);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tv_score);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id._14u_res_0x7f0ab699);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0054 A[PHI: r1 r6 r7
      0x0054: PHI (r1v6 int) = (r1v18 int), (r1v19 int) binds: [B:34:0x0052, B:32:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x0054: PHI (r6v0 java.util.List) = (r6v7 java.util.List), (r6v8 java.util.List) binds: [B:34:0x0052, B:32:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x0054: PHI (r7v1 int) = (r7v8 int), (r7v9 int) binds: [B:34:0x0052, B:32:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e A[PHI: r1 r6 r7
      0x005e: PHI (r1v17 int) = (r1v6 int), (r1v18 int) binds: [B:36:0x005c, B:34:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x005e: PHI (r6v6 java.util.List) = (r6v0 java.util.List), (r6v7 java.util.List) binds: [B:36:0x005c, B:34:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x005e: PHI (r7v7 int) = (r7v1 int), (r7v8 int) binds: [B:36:0x005c, B:34:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065 A[PHI: r1 r6 r7
      0x0065: PHI (r1v16 int) = (r1v6 int), (r1v17 int) binds: [B:36:0x005c, B:38:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x0065: PHI (r6v5 java.util.List) = (r6v0 java.util.List), (r6v6 java.util.List) binds: [B:36:0x005c, B:38:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x0065: PHI (r7v6 int) = (r7v1 int), (r7v7 int) binds: [B:36:0x005c, B:38:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0069 A[PHI: r1 r6 r7
      0x0069: PHI (r1v7 int) = (r1v16 int), (r1v17 int) binds: [B:40:0x0067, B:38:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x0069: PHI (r6v1 java.util.List) = (r6v5 java.util.List), (r6v6 java.util.List) binds: [B:40:0x0067, B:38:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x0069: PHI (r7v2 int) = (r7v6 int), (r7v7 int) binds: [B:40:0x0067, B:38:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0070 A[PHI: r1 r6 r7
      0x0070: PHI (r1v15 int) = (r1v7 int), (r1v16 int) binds: [B:42:0x006e, B:40:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x0070: PHI (r6v4 java.util.List) = (r6v1 java.util.List), (r6v5 java.util.List) binds: [B:42:0x006e, B:40:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x0070: PHI (r7v5 int) = (r7v2 int), (r7v6 int) binds: [B:42:0x006e, B:40:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074 A[PHI: r1 r6 r7
      0x0074: PHI (r1v14 int) = (r1v7 int), (r1v15 int) binds: [B:42:0x006e, B:44:0x0072] A[DONT_GENERATE, DONT_INLINE]
      0x0074: PHI (r6v3 java.util.List) = (r6v1 java.util.List), (r6v4 java.util.List) binds: [B:42:0x006e, B:44:0x0072] A[DONT_GENERATE, DONT_INLINE]
      0x0074: PHI (r7v4 int) = (r7v2 int), (r7v5 int) binds: [B:42:0x006e, B:44:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent.LongVideoInfo r10) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1733070v5i.LIZJ(com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent$LongVideoInfo):void");
    }
}
