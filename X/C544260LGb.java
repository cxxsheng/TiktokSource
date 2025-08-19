package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.openplatform.manager.StageType;
import com.ss.android.ugc.aweme.openplatform.share.ShareMobExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LGb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544260LGb extends C0LGZ {
    public volatile boolean LIZ;

    @Override // X.C0LGZ, X.InterfaceC544500LGz
    public final void LJIIIIZZ(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        shareData.LJFF().LJIIL();
        LJIIJ(shareData);
        C535900KtF.LIZ("ShareMetricCallback", "onStart");
    }

    public static void LJIIJ(C0LFF c0lff) {
        try {
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("params_for_special", "uc_login");
            ShareContext shareContextLJII = c0lff.LJII();
            if (shareContextLJII != null) {
                Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
                ShareMobExtKt.LIZ(shareContextLJII, eventJsonBuilderNewBuilder, c0lff.LJIL);
            }
            c0lff.LJFF().LJIILL(eventJsonBuilderNewBuilder.build());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.sha.cal1.ShareMetricCallback", "umet3p", "java/lang/Exception", ProfileManager.VERSION);
            C535900KtF.LIZLLL("ShareMetricCallback", e);
        }
    }

    @Override // X.C0LGZ, X.InterfaceC544500LGz
    public final void LIZ(C0LFF shareData, String stageName) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Intrinsics.checkNotNullParameter(stageName, "stageName");
        shareData.LJFF().LJ(stageName);
    }

    @Override // X.C0LGZ, X.InterfaceC544500LGz
    public final void LIZLLL(C0LFF shareData, String stageName, StageType type) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Intrinsics.checkNotNullParameter(stageName, "stageName");
        Intrinsics.checkNotNullParameter(type, "type");
        shareData.LJFF().LJIILIIL(stageName, type);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e2  */
    @Override // X.C0LGZ, X.InterfaceC544500LGz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(X.C0LFF r15, boolean r16, java.lang.String r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C544260LGb.LJIIIZ(X.0LFF, boolean, java.lang.String):void");
    }
}
