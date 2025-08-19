package com.bytedance.android.live.liveinteract.plantform.dynamicframe.model;

import X.C665270PwQ;
import com.bytedance.android.live.liveinteract.linkbase.api.SeatItemId;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class GiftIconElementInfo extends C665270PwQ {

    @SerializedName("score")
    public final String LJ;

    @SerializedName("target_score")
    public final long LJFF;

    @SerializedName("icon_url")
    public final String LJI;

    @SerializedName("background_color")
    public final String LJII;

    @SerializedName("style_type")
    public final int LJIIIIZZ;

    @SerializedName("quick_interact")
    public ILinkMicQuickInteract LJIIIZ;

    public final ILinkMicQuickInteract LJI() {
        return this.LJIIIZ;
    }

    public final String LJII() {
        return this.LJ;
    }

    @Override // X.C665270PwQ
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append(", score = ");
        sb.append(this.LJ);
        sb.append(", iconUrl = ");
        sb.append(this.LJI);
        sb.append(", backgroundColor = ");
        sb.append(this.LJII);
        sb.append(", styleType = ");
        sb.append(this.LJIIIIZZ);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00cc  */
    @Override // X.C665270PwQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJ(X.C665270PwQ r8) {
        /*
            r7 = this;
            boolean r0 = super.LJ(r8)
            r6 = 0
            if (r0 != 0) goto L8
            return r6
        L8:
            r0 = 1
            if (r7 != r8) goto Lc
            return r0
        Lc:
            if (r8 == 0) goto Lc1
            java.lang.Class<com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.GiftIconElementInfo> r1 = com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.GiftIconElementInfo.class
            java.lang.Class r0 = r8.getClass()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lc1
            com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.GiftIconElementInfo r8 = (com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.GiftIconElementInfo) r8
            com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract r0 = r7.LJIIIZ
            r2 = 0
            if (r0 == 0) goto Ld1
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getSendGiftUser()
            if (r0 == 0) goto Ld1
            java.lang.String r1 = r0.getIdString()
        L2b:
            com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract r0 = r8.LJIIIZ
            if (r0 == 0) goto Lce
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getSendGiftUser()
            if (r0 == 0) goto Lce
            java.lang.String r0 = r0.getIdString()
        L39:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lcc
            com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract r0 = r7.LJIIIZ
            if (r0 == 0) goto Lca
            long r0 = r0.getInteractCarouselDuration()
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
        L4b:
            com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract r0 = r8.LJIIIZ
            if (r0 == 0) goto Lc8
            long r0 = r0.getInteractCarouselDuration()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L57:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto Lcc
            com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract r0 = r7.LJIIIZ
            if (r0 == 0) goto Lc6
            java.lang.CharSequence r1 = r0.getInteractContent()
        L65:
            com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract r0 = r8.LJIIIZ
            if (r0 == 0) goto Lc4
            java.lang.CharSequence r0 = r0.getInteractContent()
        L6d:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lcc
            com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract r0 = r7.LJIIIZ
            if (r0 == 0) goto Lc2
            java.lang.String r1 = r0.getToUsedID()
        L7b:
            com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract r0 = r8.LJIIIZ
            if (r0 == 0) goto L83
            java.lang.String r2 = r0.getToUsedID()
        L83:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 == 0) goto Lcc
            r5 = 1
        L8a:
            java.lang.String r1 = r7.LJ
            java.lang.String r0 = r8.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lc1
            long r3 = r7.LJFF
            long r1 = r8.LJFF
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto Lc1
            java.lang.String r1 = r7.LJI
            java.lang.String r0 = r8.LJI
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lc1
            java.lang.String r1 = r7.LJII
            java.lang.String r0 = r8.LJII
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lc1
            int r1 = r7.LJIIIIZZ
            int r0 = r8.LJIIIIZZ
            if (r1 != r0) goto Lc1
            long r3 = r7.LJFF
            long r1 = r8.LJFF
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto Lc1
            if (r5 == 0) goto Lc1
            r6 = 1
        Lc1:
            return r6
        Lc2:
            r1 = r2
            goto L7b
        Lc4:
            r0 = r2
            goto L6d
        Lc6:
            r1 = r2
            goto L65
        Lc8:
            r0 = r2
            goto L57
        Lca:
            r3 = r2
            goto L4b
        Lcc:
            r5 = 0
            goto L8a
        Lce:
            r0 = r2
            goto L39
        Ld1:
            r1 = r2
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.GiftIconElementInfo.LJ(X.0PwQ):boolean");
    }

    public GiftIconElementInfo(String str, long j, String str2, String str3, int i, ILinkMicQuickInteract iLinkMicQuickInteract) {
        super(SeatItemId.UNKNOWN, 0, "", -1);
        this.LJ = str;
        this.LJFF = j;
        this.LJI = str2;
        this.LJII = str3;
        this.LJIIIIZZ = i;
        this.LJIIIZ = iLinkMicQuickInteract;
    }
}
