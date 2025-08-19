package X;

import android.net.Uri;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qmc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1567470qmc {
    public static final /* synthetic */ int LJ = 0;
    public final C146D LIZ;
    public long LIZIZ;
    public final C1567490qme LIZJ;
    public final C1567460qmb LIZLLL;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0qme] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0qmb] */
    public C1567470qmc(C146D dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.LIZ = dataProvider;
        this.LIZJ = new BaseUriLoadDelegate() { // from class: X.0qme
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.a.LIZIZ = System.currentTimeMillis();
                this.a.LIZ("preload_start", null);
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LIZ("preload_result", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 1), TuplesKt.to("duration", Long.valueOf(System.currentTimeMillis() - this.a.LIZIZ)), TuplesKt.to("err_code", 10), TuplesKt.to(MiPushCommandMessage.KEY_REASON, e.toString())));
            }
        };
        this.LIZLLL = new BaseLynxClientDelegate() { // from class: X.0qmb
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onLoadSuccess(IKitViewService iKitViewService) {
                this.a.LIZ("preload_result", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 0), TuplesKt.to("duration", Long.valueOf(System.currentTimeMillis() - this.a.LIZIZ))));
                this.a.getClass();
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onLoadFailed(IKitViewService iKitViewService, String str) {
                C1567470qmc c1567470qmc = this.a;
                Pair[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("result", 1);
                pairArr[1] = TuplesKt.to("duration", Long.valueOf(System.currentTimeMillis() - this.a.LIZIZ));
                pairArr[2] = TuplesKt.to("err_code", 11);
                if (str == null) {
                    str = "";
                }
                pairArr[3] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, str);
                c1567470qmc.LIZ("preload_result", MapsKt__MapsKt.mutableMapOf(pairArr));
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onReceivedError(IKitViewService iKitViewService, String str) {
                C1567470qmc c1567470qmc = this.a;
                Pair[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("result", 1);
                pairArr[1] = TuplesKt.to("duration", Long.valueOf(System.currentTimeMillis() - this.a.LIZIZ));
                pairArr[2] = TuplesKt.to("err_code", 12);
                if (str == null) {
                    str = "";
                }
                pairArr[3] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, str);
                c1567470qmc.LIZ("preload_result", MapsKt__MapsKt.mutableMapOf(pairArr));
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a A[PHI: r5
      0x002a: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:13:0x0028, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r11, java.util.Map<java.lang.String, java.lang.Object> r12) {
        /*
            r10 = this;
            X.146D r0 = r10.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            r6 = 0
            if (r0 == 0) goto L6c
            java.lang.String r1 = r0.getAid()
        Ld:
            X.146D r0 = r10.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
        L19:
            X.0qvP r2 = new X.0qvP
            java.lang.String r3 = "draw_ad"
            java.lang.String r8 = ""
            if (r0 == 0) goto L27
            java.lang.String r5 = r0.getCreativeIdStr()
            if (r5 != 0) goto L2a
        L27:
            r5 = r8
            if (r0 == 0) goto L2e
        L2a:
            java.lang.String r6 = r0.getLogExtra()
        L2e:
            if (r0 == 0) goto L3c
            java.lang.Long r0 = r0.getGroupId()
            if (r0 == 0) goto L3c
            java.lang.String r7 = r0.toString()
            if (r7 != 0) goto L3d
        L3c:
            r7 = r8
        L3d:
            com.ss.android.ugc.aweme.commercialize.service.IFeedAdTraceLogService r0 = com.ss.android.ugc.aweme.commercialize.log.FeedAdTraceLogServiceImpl.LJ()
            if (r0 == 0) goto L4a
            java.lang.String r0 = r0.LIZIZ(r1)
            if (r0 == 0) goto L4a
            r8 = r0
        L4a:
            java.lang.String r9 = "phone_number_page_lynx"
            r4 = r11
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            X.0qr1 r1 = X.C1572940qvR.LIZ(r2)
            java.lang.String r0 = "feed"
            r1.LJI = r0
            r0 = 40001(0x9c41, float:5.6053E-41)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.LIZLLL = r0
            X.12Zc r0 = r1.LJIILIIL
            r0.LIZ(r12)
            r1.LIZIZ()
            return
        L6a:
            r0 = r6
            goto L19
        L6c:
            r1 = r6
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1567470qmc.LIZ(java.lang.String, java.util.Map):void");
    }
}
