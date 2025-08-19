package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MkN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581360MkN extends C577040MdP<SystemContent> {
    @Override // X.C577040MdP, X.C0MXR, X.InterfaceC1702790uIs
    public final boolean LIZIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final int LJIIIIZZ() {
        return 3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C581360MkN(Message msg) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100069)) {
            return new C0MV7(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    @Override // X.C0MXR, X.InterfaceC573180MTh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(com.bytedance.im.core.model.Message r6) {
        /*
            r5 = this;
            java.lang.String r0 = "eachMsg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r6.getMsgType()
            r3 = 1
            if (r0 != r3) goto L3a
            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent> r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent.class
            java.lang.Object r2 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJZ(r6, r0, r3)
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r2 = (com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent) r2
            int r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMCFNoticeFrequencyTextExp.LIZ()
            if (r0 == r3) goto L2f
            int r1 = com.ss.android.ugc.aweme.im.sdk.abtest.IMCFNoticeFrequencyTextExp.LIZ()
            r0 = 2
            if (r1 == r0) goto L2f
            int r1 = com.ss.android.ugc.aweme.im.sdk.abtest.IMCFNoticeFrequencyTextExp.LIZ()
            r0 = 3
            if (r1 == r0) goto L2f
            int r1 = com.ss.android.ugc.aweme.im.sdk.abtest.IMCFNoticeFrequencyTextExp.LIZ()
            r0 = 4
            if (r1 != r0) goto L3a
        L2f:
            if (r2 == 0) goto L3a
            int r1 = r2.getType()
            r0 = 152(0x98, float:2.13E-43)
            if (r1 != r0) goto L3a
        L39:
            return r3
        L3a:
            X.15Nv r0 = X.C20553215Nv.LIZIZ
            X.0MkO r0 = r0.LJIIIZ()
            boolean r0 = r0.LIZLLL(r6)
            if (r0 != 0) goto L39
            int r0 = r6.getMsgType()
            r4 = 0
            if (r0 != r3) goto L78
            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent> r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent.class
            java.lang.Object r2 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJZ(r6, r0, r3)
            com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent r2 = (com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent) r2
            java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent.StyleType.FULL_ACTION
            if (r2 == 0) goto L76
            java.lang.String r0 = r2.getStyle()
        L5d:
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L78
            if (r2 == 0) goto L78
            int r1 = r2.getType()
            r0 = 196(0xc4, float:2.75E-43)
            if (r1 == r0) goto L39
            int r1 = r2.getType()
            r0 = 249(0xf9, float:3.49E-43)
            if (r1 != r0) goto L78
            return r3
        L76:
            r0 = r4
            goto L5d
        L78:
            int r0 = r6.getMsgType()
            if (r0 != r3) goto L91
            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent> r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJZ(r6, r0, r3)
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent) r0
            if (r0 == 0) goto L91
            int r1 = r0.getType()
            r0 = 206(0xce, float:2.89E-43)
            if (r1 != r0) goto L91
            return r3
        L91:
            int r0 = r6.getMsgType()
            if (r0 != r3) goto Lba
            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent> r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJZ(r6, r0, r3)
            com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent) r0
            if (r0 == 0) goto La5
            java.lang.String r4 = r0.getStyle()
        La5:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r4)
            if (r0 == 0) goto Lba
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.IMDynamicNoticeCardSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lba
            return r3
        Lba:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C581360MkN.LIZ(com.bytedance.im.core.model.Message):boolean");
    }
}
