package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.IMFormatBrandAdEnableSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MYF, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MYF extends C577040MdP<ShareAwemeContent> {
    @Override // X.C577040MdP
    public final int LJIIIZ() {
        if (C1732790v5G.LJIIIIZZ(this.LIZ)) {
            return 4;
        }
        return 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MYF(Message msg) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        return !IMFormatBrandAdEnableSetting.LIZ(C1723450uqC.LIZ().LJII(eachMsg.getConversationId()));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        CellInteract cellInteract;
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Object formatCellInteract = C1754270vdu.LJ().getFormatCellInteract(injectionAware, this.LIZ, this);
        if ((formatCellInteract instanceof CellInteract) && (cellInteract = (CellInteract) formatCellInteract) != null) {
            return cellInteract;
        }
        return new C579320Mh5(injectionAware, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    @Override // X.C577040MdP
    /* renamed from: LJIILJJIL, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C1746200vQt> LJIIJ(com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent r16) {
        /*
            r15 = this;
            r1 = r16
            com.bytedance.im.core.model.Message r0 = r15.LIZ
            boolean r0 = X.C1732790v5G.LJIIIIZZ(r0)
            r3 = 0
            if (r0 != 0) goto Lc
            return r3
        Lc:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent
            if (r0 == 0) goto L61
            com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent) r1
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r1.getCoverUrlV2()
            if (r0 == 0) goto L6f
            com.ss.android.ugc.aweme.base.model.UrlModel r2 = r0.copy()
        L1c:
            if (r2 == 0) goto L6f
            X.C0MYH.LIZ(r2)
            java.util.List r0 = r2.getUrlList()
            boolean r0 = X.C1748690vUu.LIZIZ(r0)
            if (r0 == 0) goto L6e
            X.0vQt r1 = new X.0vQt
            com.ss.android.ugc.aweme.im.internal.IAccessService r0 = X.C1754270vdu.LIZ()
            com.ss.android.ugc.aweme.im.service.IIMMainProxy r0 = r0.getProxy()
            boolean r7 = r0.userFrescoImPrivateCache()
            com.ss.android.ugc.aweme.im.internal.IAccessService r0 = X.C1754270vdu.LIZ()
            com.ss.android.ugc.aweme.im.service.IIMMainProxy r0 = r0.getProxy()
            boolean r8 = r0.userFrescoImEncryptCache()
            r11 = 0
            boolean r0 = r15.LIZIZ()
            if (r0 == 0) goto L5e
            java.lang.String r12 = "IMShareAwemeSend-preloadPicData"
        L4e:
            r14 = 7070(0x1b9e, float:9.907E-42)
            r4 = r3
            r5 = r3
            r6 = r3
            r9 = r3
            r10 = r3
            r13 = r3
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
            return r0
        L5e:
            java.lang.String r12 = "IMShareAwemeRecv-preloadPicData"
            goto L4e
        L61:
            if (r1 == 0) goto L6f
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r1.getCoverUrl()
            if (r0 == 0) goto L6f
            com.ss.android.ugc.aweme.base.model.UrlModel r2 = r0.copy()
            goto L1c
        L6e:
            return r3
        L6f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0MYF.LJIIJ(com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent):java.util.List");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MYF(Message msg, ShareAwemeContent shareAwemeContent) {
        super(msg, shareAwemeContent);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
