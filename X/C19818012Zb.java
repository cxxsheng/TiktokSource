package X;

import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12Zb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19818012Zb {
    public static final C19818012Zb LIZ = new C19818012Zb();

    @JvmStatic
    public static final C19818112Zc LIZ(AwemeRawAd awemeRawAd, String tag, String label) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        return LIZIZ(tag, label, awemeRawAd, null, Boolean.FALSE, null);
    }

    @JvmStatic
    public static final C19818112Zc LIZIZ(String tag, String label, AwemeRawAd awemeRawAd, String str, Boolean bool, JSONObject jSONObject) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        if (awemeRawAd == null) {
            LIZ.getClass();
            return new C19818112Zc("", "", "", null, null, true);
        }
        Long creativeId = awemeRawAd.getCreativeId();
        if (creativeId != null) {
            creativeId.longValue();
            if (awemeRawAd.getGroupId() == null) {
                strValueOf = "0";
            } else {
                strValueOf = String.valueOf(awemeRawAd.getGroupId());
            }
            return LIZJ(tag, label, String.valueOf(awemeRawAd.getCreativeId()), awemeRawAd.getLogExtra(), strValueOf, str, bool, jSONObject);
        }
        LIZ.getClass();
        return new C19818112Zc("", "", "", null, null, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bd, code lost:
    
        if (r10.equals("realtime_click") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c4, code lost:
    
        if (r10.equals("click") != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c6, code lost:
    
        r0 = r6.getClickTrackUrlList();
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cc  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C19818112Zc LIZJ(java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.Boolean r15, org.json.JSONObject r16) {
        /*
            java.lang.String r0 = "tag"
            r6 = r9
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "label"
            r7 = r10
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "creativeId"
            r8 = r11
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r11 = 1
            r10 = r13
            r9 = r12
            X.12Zc r4 = X.C1570220qr3.LIZ(r6, r7, r8, r9, r10, r11)
            r4.LJIIIZ = r11
            r1 = r14
            if (r1 == 0) goto L23
            java.lang.String r0 = "category"
            r4.LIZLLL(r1, r0)
        L23:
            com.ss.android.ugc.aweme.framework.services.ServiceManager r1 = com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            java.lang.Class<com.ss.android.ugc.aweme.local_test.services.mobvisual.IMobVisualService> r0 = com.ss.android.ugc.aweme.local_test.services.mobvisual.IMobVisualService.class
            java.lang.Object r0 = r1.getService(r0)
            com.ss.android.ugc.aweme.local_test.services.mobvisual.IMobVisualService r0 = (com.ss.android.ugc.aweme.local_test.services.mobvisual.IMobVisualService) r0
            boolean r0 = r0.isEnabled()
            if (r0 == 0) goto L4a
            com.ss.android.ugc.aweme.framework.services.ServiceManager r1 = com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            java.lang.Class<com.ss.android.ugc.aweme.local_test.services.mobvisual.IMobVisualService> r0 = com.ss.android.ugc.aweme.local_test.services.mobvisual.IMobVisualService.class
            java.lang.Object r0 = r1.getService(r0)
            com.ss.android.ugc.aweme.local_test.services.mobvisual.IMobVisualService r0 = (com.ss.android.ugc.aweme.local_test.services.mobvisual.IMobVisualService) r0
            java.lang.String r1 = r0.getCurrentStackTrace()
            java.lang.String r0 = "mob_stacktrace"
            r4.LIZLLL(r1, r0)
        L4a:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.commercialize.ab.EnableLogInterceptorInThreadExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L5f
            com.ss.android.ugc.aweme.commercialize.log.IAdLogBasicService r0 = com.ss.android.ugc.aweme.commercialize.log.AdLogBasicService.LIZJ()
            r0.LIZIZ(r8, r4)
        L5f:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1 = r15
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9e
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r0 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJIIJJI(r8)
            if (r0 == 0) goto L9e
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r6 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r6 == 0) goto L9e
            X.12Zb r0 = X.C19818012Zb.LIZ
            r0.getClass()
            java.lang.String r5 = "realtime_click"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r5)
            java.lang.String r3 = "click"
            if (r0 != 0) goto Ld1
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r3)
            if (r0 != 0) goto Ld1
            r2 = r7
        L8e:
            int r0 = r7.hashCode()
            r1 = 0
            switch(r0) {
                case -1408181836: goto Lb9;
                case 3443508: goto Lac;
                case 3529469: goto L9f;
                case 94750088: goto Lc0;
                default: goto L96;
            }
        L96:
            r4.LJIIL = r2
            r4.LJIIJ = r1
            r0 = r16
            r4.LJIIJJI = r0
        L9e:
            return r4
        L9f:
            java.lang.String r0 = "show"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L96
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r6.getTrackUrlList()
            goto Lca
        Lac:
            java.lang.String r0 = "play"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L96
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r6.getPlayTrackUrlList()
            goto Lca
        Lb9:
            boolean r0 = r7.equals(r5)
            if (r0 != 0) goto Lc6
            goto L96
        Lc0:
            boolean r0 = r7.equals(r3)
            if (r0 == 0) goto L96
        Lc6:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r6.getClickTrackUrlList()
        Lca:
            if (r0 == 0) goto L96
            java.util.List r1 = r0.getUrlList()
            goto L96
        Ld1:
            r2 = r3
            goto L8e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19818012Zb.LIZJ(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Boolean, org.json.JSONObject):X.12Zc");
    }
}
