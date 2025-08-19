package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImNewDoShineDefaultTextChangeSwitchSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MYy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C574650MYy extends C577040MdP<StoryVideoContent> {
    public static final /* synthetic */ int LJII = 0;

    @Override // X.C577040MdP
    public final int LJIIIZ() {
        return 4;
    }

    @Override // X.C577040MdP, X.C0MXR
    public final Object LJ() {
        StoryVideoContent storyVideoContent = (StoryVideoContent) super.LJ();
        if (storyVideoContent != null) {
            C0MZ2.LIZ(storyVideoContent, this.LIZ);
            return storyVideoContent;
        }
        return null;
    }

    @Override // X.C577040MdP
    /* renamed from: LJIILIIL */
    public final BaseContent LJ() {
        StoryVideoContent storyVideoContent = (StoryVideoContent) super.LJ();
        if (storyVideoContent != null) {
            C0MZ2.LIZ(storyVideoContent, this.LIZ);
            return storyVideoContent;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C574650MYy(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        return new C0MZ0(injectionAware, this);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (30 != eachMsg.getMsgType()) {
            return false;
        }
        StoryVideoContent storyVideoContent = (StoryVideoContent) CommonExtKt.LJJJZ(eachMsg, StoryVideoContent.class, true);
        if (C1736770vBg.LJIIJJI(eachMsg) && (!ImNewDoShineDefaultTextChangeSwitchSetting.LIZ() || storyVideoContent == null || !storyVideoContent.isFromGallery())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0079  */
    @Override // X.C577040MdP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List LJIIJ(com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r19) {
        /*
            r18 = this;
            r4 = r19
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent r4 = (com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent) r4
            r6 = 0
            if (r4 == 0) goto L78
            r5 = r18
            com.bytedance.im.core.model.Message r0 = r5.LIZ
            boolean r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJLL(r0)
            if (r0 != 0) goto L78
            com.bytedance.im.core.model.Message r0 = r5.LIZ
            r12 = 0
            boolean r0 = X.C574620MYv.LIZJ(r0, r12)
            if (r0 == 0) goto L7b
            com.bytedance.im.core.model.Message r1 = r5.LIZ
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent$Companion r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent.Companion
            r0.updateContentLocal(r4, r1)
            com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r0 = r4.getPoster()
            java.lang.String r3 = "medium"
            if (r0 == 0) goto L79
            boolean r0 = r0.hasUrlList(r3)
            r2 = 1
            if (r0 != r2) goto L79
        L35:
            com.bytedance.im.core.model.Message r1 = r5.LIZ
            r0 = 6
            boolean r0 = X.C0MGX.LJI(r1, r6, r12, r0)
            if (r0 != 0) goto L40
            if (r2 == 0) goto L78
        L40:
            X.0vQt r2 = new X.0vQt
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r4.getDisplayPoster(r3)
            java.lang.String r0 = r4.getLocalPoster()
            com.ss.android.ugc.aweme.base.model.UrlModel r3 = X.C0MGX.LJ(r1, r0)
            r4 = 0
            com.ss.android.ugc.aweme.im.internal.IAccessService r0 = X.C1754270vdu.LIZ()
            com.ss.android.ugc.aweme.im.service.IIMMainProxy r0 = r0.getProxy()
            boolean r8 = r0.userFrescoImPrivateCache()
            com.ss.android.ugc.aweme.im.internal.IAccessService r0 = X.C1754270vdu.LIZ()
            com.ss.android.ugc.aweme.im.service.IIMMainProxy r0 = r0.getProxy()
            boolean r9 = r0.userFrescoImEncryptCache()
            java.lang.String r10 = "normal"
            r15 = 7966(0x1f1e, float:1.1163E-41)
            r5 = r4
            r6 = r4
            r7 = r4
            r11 = r4
            r13 = r4
            r14 = r4
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            java.util.List r6 = kotlin.collections.CollectionsKt.listOf(r2)
        L78:
            return r6
        L79:
            r2 = 0
            goto L35
        L7b:
            X.0vQt r4 = new X.0vQt
            java.lang.String r0 = ""
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = X.C0MGX.LJ(r6, r0)
            r10 = 0
            java.lang.String r12 = "default"
            r17 = 8062(0x1f7e, float:1.1297E-41)
            r7 = r6
            r8 = r6
            r9 = r6
            r11 = r10
            r13 = r6
            r14 = r10
            r15 = r6
            r16 = r6
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            java.util.List r6 = kotlin.collections.CollectionsKt.listOf(r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C574650MYy.LJIIJ(com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent):java.util.List");
    }
}
