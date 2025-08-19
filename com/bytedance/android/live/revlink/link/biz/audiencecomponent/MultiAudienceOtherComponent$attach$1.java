package com.bytedance.android.live.revlink.link.biz.audiencecomponent;

import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiAudienceOtherComponent$attach$1 extends FunctionReferenceImpl implements Function2<List<? extends IAnchorLinkUser>, Integer, Unit> {
    public MultiAudienceOtherComponent$attach$1(Object obj) {
        super(2, obj, MultiAudienceOtherComponent.class, "onOnlineListChange", "onOnlineListChange(Ljava/util/List;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends IAnchorLinkUser> list, Integer num) {
        invoke(list, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(java.util.List<? extends com.bytedance.android.livesdk.link.model.IAnchorLinkUser> r12, int r13) {
        /*
            r11 = this;
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.Object r7 = r11.receiver
            com.bytedance.android.live.revlink.link.biz.audiencecomponent.MultiAudienceOtherComponent r7 = (com.bytedance.android.live.revlink.link.biz.audiencecomponent.MultiAudienceOtherComponent) r7
            r7.getClass()
            int r0 = r12.size()
            r7.k = r0
            X.16fl r1 = X.C20900316jm.LJIILL(r7)
            int r0 = r7.k
            r1.LJFF = r0
            boolean r0 = r7.l
            if (r0 == 0) goto La4
            X.16id r0 = r7.c
            X.04Zt r6 = r0.Al0()
            X.16fl r5 = X.C20900316jm.LJIILL(r7)
            X.16f9 r0 = X.C20900316jm.LJJJI(r7)
            r4 = 0
            if (r0 == 0) goto L7b
            X.16f6 r9 = r0.LIZIZ
        L31:
            r3 = 0
            if (r9 == 0) goto Le3
            X.16k1 r0 = r5.LIZ
            if (r0 == 0) goto L79
            X.16fq r0 = r0.j2()
            if (r0 == 0) goto L79
            X.06ep r0 = r0.al1()
            if (r0 == 0) goto L79
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2 r0 = (com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2) r0
        L4a:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            if (r0 == 0) goto L7d
            java.util.List<com.bytedance.android.livesdk.link.model.IAnchorLinkUser> r0 = r0.LJ
            if (r0 == 0) goto L7d
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            java.util.Iterator r2 = r0.iterator()
        L5b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r2.next()
            com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo r0 = (com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L5b
            long r0 = X.C0AYN.LIZ(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r8.add(r0)
            goto L5b
        L79:
            r0 = r4
            goto L4a
        L7b:
            r9 = r4
            goto L31
        L7d:
            boolean r0 = r9 instanceof X.C20871216f5
            if (r0 == 0) goto La5
            java.lang.String r0 = "transform"
        L83:
            r6.setValue(r0)
            X.16fl r0 = X.C20900316jm.LJIILL(r7)
            boolean r0 = r0.LIZLLL
            if (r0 != 0) goto La2
            X.16fl r2 = X.C20900316jm.LJIILL(r7)
            X.16id r0 = r7.c
            X.04Zt r0 = r0.Al0()
            java.lang.Object r1 = r0.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r0 = 7
            r2.LIZIZ(r0, r4, r1)
        La2:
            r7.l = r3
        La4:
            return
        La5:
            java.util.Iterator r10 = r8.iterator()
        La9:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto Le6
            java.lang.Object r0 = r10.next()
            java.lang.Number r0 = (java.lang.Number) r0
            long r8 = r0.longValue()
            r1 = 0
            int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r0 <= 0) goto La9
            X.16k1 r0 = r5.LIZ
            if (r0 == 0) goto Ld2
            X.16ge r0 = r0.LLLLZLL()
            if (r0 == 0) goto Ld2
            long r1 = r0.LIZLLL()
            int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r0 != 0) goto Ld2
            goto La9
        Ld2:
            java.lang.String r1 = java.lang.String.valueOf(r8)
            java.lang.String r0 = X.C20875416fl.LIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La9
            java.lang.String r0 = "link_guide"
            goto L83
        Le3:
            r5.getClass()
        Le6:
            java.lang.String r0 = "normal"
            goto L83
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.audiencecomponent.MultiAudienceOtherComponent$attach$1.invoke(java.util.List, int):void");
    }
}
