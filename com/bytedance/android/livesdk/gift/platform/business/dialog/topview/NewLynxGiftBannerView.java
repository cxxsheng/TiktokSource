package com.bytedance.android.livesdk.gift.platform.business.dialog.topview;

import X.AbstractC1642150sj4;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1640980shB;
import X.C1641780siT;
import X.C1644670sn8;
import X.C1644680sn9;
import X.C1650630swk;
import X.C17MI;
import X.C17NE;
import X.C2005707me;
import X.C20936016pX;
import X.C21223317um;
import X.C406200FpX;
import X.C658270Pl8;
import X.InterfaceC1639920sfT;
import X.InterfaceC20867216eR;
import android.content.Context;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftExtraWrapper;
import com.bytedance.android.livesdk.gift.model.IGiftResultData;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class NewLynxGiftBannerView extends AbstractC1642150sj4 {
    public long LJI;
    public C17MI LJII;

    @Override // X.InterfaceC1642410sjU
    public final void LIZJ() {
        C2005707me.LIZ(0L, false, new ALambdaS863S0100000_32(this, 134), 7);
    }

    @Override // X.AbstractC1642150sj4
    public final void LIZLLL() throws JSONException {
        String bannerScheme;
        Long lValueOf;
        IGift iGift = this.LJ;
        if (iGift != null) {
            bannerScheme = iGift.getBannerScheme();
        } else {
            bannerScheme = null;
        }
        IGift iGift2 = this.LJ;
        if (iGift2 != null) {
            lValueOf = Long.valueOf(iGift2.getId());
        } else {
            lValueOf = null;
        }
        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("uri", String.valueOf(bannerScheme)), TuplesKt.to("gift_id", String.valueOf(lValueOf)));
        JSONObject jSONObject = new JSONObject();
        if (mapMapOf != null && !mapMapOf.isEmpty()) {
            for (Map.Entry<String, String> entry : mapMapOf.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                try {
                    jSONObject.put(key, value);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.gi.uti.lyn116", "safpu", "org/json/JSONException", ProfileManager.VERSION);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    C21223317um.LIZJ(4, "BindBoxTracing", message, null);
                }
            }
        }
        C1640980shB c1640980shB = new C1640980shB();
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        c1641780siT.LIZ(EventModule.GIFT);
        c1641780siT.LIZJ(0);
        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZJ);
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next);
            Object obj = jSONObject.get(next);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            c406200FpX.LIZ(next, obj);
        }
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi("ttlive_lynx_gift_banner_click", c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttlive_lynx_gift_banner_click");
        sb.append(' ');
        sb.append(mapMapOf);
        C21223317um.LIZ("ttlive_gift_lynx_banner", StringBuilderCache.release(sb));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMapOf);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_lynx_gift_banner_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            C1644670sn8.LJFF(new C1644680sn9(0L, 7));
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // X.AbstractC1642150sj4
    public final void LJ(long j) {
        Object objLJFF;
        GiftExtraInfo giftExtraInfoLJIIJ;
        Object objCreateFailure;
        C17NE<?> c17neM8;
        try {
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            Unit unit = null;
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftExtraRepo.class);
            } else {
                objLJFF = null;
            }
            GiftExtraRepo giftExtraRepo = (GiftExtraRepo) objLJFF;
            if (giftExtraRepo != null) {
                giftExtraInfoLJIIJ = giftExtraRepo.LJIIJ(j);
            } else {
                giftExtraInfoLJIIJ = null;
            }
            try {
                objCreateFailure = GsonHelper.get().toJson(giftExtraInfoLJIIJ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.bu.di.top.new59", "oexu", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = "{}";
            }
            String str = (String) objCreateFailure;
            C17MI c17mi = this.LJII;
            if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
                Intrinsics.checkNotNull(str);
                c17neM8.sendJsEvent("H5_updateBannerView", str);
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.li.gi.pla.bu.di.top.new59", "oexu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }

    @Override // X.AbstractC1642150sj4
    public final void LJFF(ISendGiftResult result) {
        Sequence sequenceAsSequence;
        Sequence sequenceMapNotNull;
        IGiftResultData iGiftResultData;
        C17NE<?> c17neM8;
        Intrinsics.checkNotNullParameter(result, "result");
        List<IGiftResultData> gifts = result.getGifts();
        GiftExtraInfo decoded = null;
        if (gifts != null && (sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(gifts)) != null && (sequenceMapNotNull = SequencesKt___SequencesKt.mapNotNull(sequenceAsSequence, AFLambdaS390S0000000_32.get$arr$(128))) != null && (iGiftResultData = (IGiftResultData) SequencesKt___SequencesKt.firstOrNull(sequenceMapNotNull)) != null) {
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("gift_banner", iGiftResultData.getGiftBanner());
            pairArr[1] = TuplesKt.to("gift_id", Long.valueOf(iGiftResultData.getGiftId()));
            IGiftExtraWrapper giftExtra = iGiftResultData.getGiftExtra();
            if (giftExtra != null) {
                decoded = giftExtra.getDecoded();
            }
            pairArr[2] = TuplesKt.to("gift_extra", decoded);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            C17MI c17mi = this.LJII;
            if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
                String json = GsonProtectorUtils.toJson(GsonHelper.get(), mapMutableMapOf);
                json.toString();
                c17neM8.sendJsEvent("H5_giftBannerStatusChange", json);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0217  */
    @Override // X.AbstractC1642150sj4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(X.C0AYD r13) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.topview.NewLynxGiftBannerView.LJI(X.0AYD):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewLynxGiftBannerView(Context context, DataCenter dataCenter) {
        super(R.layout.__res_0x7f0d3c35, context, dataCenter);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
    }
}
