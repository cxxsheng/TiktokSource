package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0dgf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064060dgf {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(String str) {
        if (str != null && str.length() != 0 && str.length() <= IMProxy.get().getGroupService().LJIJJLI()) {
            return false;
        }
        return true;
    }

    public static String LIZIZ(User user) {
        String remarkName;
        String nickname;
        String remarkName2;
        if (user != null) {
            remarkName = user.getRemarkName();
        } else {
            remarkName = null;
        }
        if (!TextUtils.isEmpty(remarkName)) {
            if (user != null && (remarkName2 = user.getRemarkName()) != null) {
                return remarkName2;
            }
        } else if (user != null && (nickname = user.getNickname()) != null) {
            return nickname;
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.im.service.model.ShareParams LIZ(X.C1063190dfG r14) {
        /*
            com.ss.android.ugc.aweme.share.ShareService r0 = com.ss.android.ugc.aweme.share.ShareServiceImpl.LIZIZ()
            android.content.Context r1 = r14.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r14.LIZLLL
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r3 = 0
            java.lang.String r4 = ""
            java.lang.String r5 = ""
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r11 = r0.parseAweme(r1, r2, r3, r4, r5)
            java.lang.String r10 = r14.LJ
            com.ss.android.ugc.aweme.social.at.MentionEditText$MentionSpan[] r9 = r14.LJFF
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.group.api.exp.IMComment2GroupEnableTextRichInfo.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L82
            if (r10 == 0) goto L82
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            if (r9 == 0) goto L82
            int r0 = r9.length
            if (r0 == 0) goto L82
            int r7 = r9.length
            r6 = 0
        L37:
            if (r6 >= r7) goto L83
            r12 = r9[r6]
            com.ss.android.ugc.aweme.model.TextExtraStruct r0 = r12.d
            if (r0 == 0) goto L82
            int r2 = r0.getStart()
            com.ss.android.ugc.aweme.model.TextExtraStruct r0 = r12.d
            if (r0 == 0) goto L82
            int r0 = r0.getEnd()
            int r13 = r0 + 1
            if (r2 < 0) goto L82
            if (r13 < 0) goto L82
            if (r2 >= r13) goto L82
            int r0 = r10.length()
            if (r13 > r0) goto L82
            int r0 = r13 + (-1)
            char r1 = r10.charAt(r0)
            r0 = 32
            if (r1 != r0) goto L82
            com.bytedance.im.core.model.CommentMentionInfo r5 = new com.bytedance.im.core.model.CommentMentionInfo
            r5.<init>()
            com.bytedance.im.core.model.Range r4 = new com.bytedance.im.core.model.Range
            long r2 = (long) r2
            long r0 = (long) r13
            r4.<init>(r2, r0)
            r5.setRange(r4)
            java.lang.String r0 = r12.a
            r5.setUid(r0)
            java.lang.String r0 = r12.b
            r5.setText(r0)
            r8.add(r5)
            int r6 = r6 + 1
            goto L37
        L82:
            r8 = 0
        L83:
            boolean r0 = X.C1748690vUu.LIZIZ(r8)
            if (r0 == 0) goto L9d
            android.os.Bundle r1 = r11.getExtras()
            java.lang.String r0 = "key_comment_mention_info"
            com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt.put(r1, r0, r8)
            android.os.Bundle r2 = r11.getExtras()
            java.lang.String r1 = "key_comment_mention_need_rich_text"
            java.lang.String r0 = "1"
            com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt.put(r2, r1, r0)
        L9d:
            android.os.Bundle r2 = r11.getExtras()
            java.lang.String r1 = r14.LIZIZ
            java.lang.String r0 = "enter_from"
            com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt.put(r2, r0, r1)
            android.os.Bundle r2 = r11.getExtras()
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = "mention_to_group"
            com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt.put(r2, r1, r0)
            X.0xvy r1 = new X.0xvy
            r1.<init>()
            r1.LIZJ = r11
            java.lang.String r0 = r14.LJ
            r1.LJ = r0
            com.ss.android.ugc.aweme.im.service.model.ShareParams r0 = r1.LIZ()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1064060dgf.LIZ(X.0dfG):com.ss.android.ugc.aweme.im.service.model.ShareParams");
    }

    public static void LIZLLL(C1055690dTA c1055690dTA, boolean z) {
        if (c1055690dTA != null) {
            c1055690dTA.LJIIL(z);
        }
        InterfaceC1049550dJG.LLZLLIL.getClass();
        InterfaceC1049550dJG interfaceC1049550dJGLIZ = C1036370cy0.LIZ(c1055690dTA);
        if (interfaceC1049550dJGLIZ != null) {
            interfaceC1049550dJGLIZ.openKeyboard(true, 300L, true);
        }
    }
}
