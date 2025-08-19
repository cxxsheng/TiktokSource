package X;

import com.ss.android.ugc.aweme.poi.anchor.IEvent;
import com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiViewModelV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cnG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1029710cnG extends IEvent {
    public static final /* synthetic */ int LJII = 0;
    public final PoiViewModelV2 LJI;

    public C1029710cnG(PoiViewModelV2 vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.LJI = vm;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r8, java.lang.String r9, java.lang.String r10) {
        /*
            r7 = this;
            if (r8 == 0) goto Lc5
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r8)
            if (r0 == 0) goto Lc5
            java.lang.Long r0 = r0.getCreativeId()
            if (r0 == 0) goto Lc5
            r0.longValue()
            com.ss.ugc.aweme.CommonAnchorStruct r0 = r8.commonAnchor
            java.lang.String r6 = "anchor_type"
            java.lang.String r5 = ""
            if (r0 == 0) goto Lca
            com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r0 = r0.basicInfo
            if (r0 == 0) goto Lca
            java.lang.String r1 = r0.tracerInfo
            if (r1 == 0) goto Lca
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L2e
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r4 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r0, r6)     // Catch: java.lang.Throwable -> L2e
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L2e
            goto L41
        L2e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.p.an.v2.p.poi167"
            java.lang.String r2 = "senadm"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r4)
        L41:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
            if (r0 == 0) goto Lc8
            r4 = r5
        L48:
            com.ss.android.ugc.aweme.commercialize.log.IAdLogService r2 = com.ss.android.ugc.aweme.commercialize.log.AdLogService.LJI()
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r8)
            java.lang.String r0 = "anchor"
            r3 = 0
            X.12Zc r2 = r2.LJ(r0, r1, r9, r3)
            java.lang.String r0 = "enter_from"
            r2.LIZJ(r10, r0)
            java.lang.String r1 = r8.getAuthorUid()
            if (r1 != 0) goto L63
            r1 = r5
        L63:
            java.lang.String r0 = "author_id"
            r2.LIZJ(r1, r0)
            com.ss.ugc.aweme.CommonAnchorStruct r0 = r8.commonAnchor
            if (r0 == 0) goto L74
            com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r0 = r0.basicInfo
            if (r0 == 0) goto L74
            java.lang.String r1 = r0.id
            if (r1 != 0) goto L75
        L74:
            r1 = r5
        L75:
            java.lang.String r0 = "anchor_id"
            r2.LIZJ(r1, r0)
            java.lang.String r0 = r8.getGroupId()
            if (r0 == 0) goto L81
            r5 = r0
        L81:
            java.lang.String r0 = "group_id"
            r2.LIZJ(r5, r0)
            r2.LIZJ(r4, r6)
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r8)
            if (r0 == 0) goto Lc6
            int r0 = r0.getStock_type()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L97:
            java.lang.String r0 = "stock_type"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r8)
            if (r0 == 0) goto Lac
            com.ss.android.ugc.aweme.commercialize.model.AdEventData r0 = r0.getAdEventData()
            if (r0 == 0) goto Lac
            java.lang.String r3 = r0.getHardtosoft()
        Lac:
            java.lang.String r0 = "hardtosoft"
            r2.LIZJ(r3, r0)
            r0 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "cardcomment"
            r2.LIZJ(r1, r0)
            java.lang.String r1 = "refer"
            java.lang.String r0 = "feed_anchor_ad"
            r2.LIZLLL(r0, r1)
            r2.LJIIIZ()
        Lc5:
            return
        Lc6:
            r1 = r3
            goto L97
        Lc8:
            if (r4 != 0) goto L48
        Lca:
            r4 = r5
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1029710cnG.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String):void");
    }
}
