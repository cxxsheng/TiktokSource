package X;

import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0qpu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569510qpu {
    @JvmStatic
    public static final boolean LIZ(AdLynxContainerModel adLynxContainerModel) {
        if (adLynxContainerModel == null || adLynxContainerModel.getSceneType() != 4 || adLynxContainerModel.getLynxType() != 13) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZIZ(com.ss.android.ugc.aweme.feed.model.AwemeRawAd r6) {
        /*
            r5 = 0
            if (r6 != 0) goto L4
            return r5
        L4:
            java.util.List r0 = r6.getAdLynxContainerModel()
            r4 = 0
            if (r0 == 0) goto L32
            java.util.Iterator r3 = r0.iterator()
        Lf:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L25
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel r0 = (com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel) r0
            int r1 = r0.getLynxType()
            r0 = 13
            if (r1 != r0) goto Lf
            r4 = r2
        L25:
            com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel r4 = (com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel) r4
            if (r4 == 0) goto L32
            int r1 = r4.getSceneType()
            r0 = 4
            if (r1 != r0) goto L32
        L30:
            r5 = 1
        L31:
            return r5
        L32:
            java.lang.String r1 = r6.getPageFrom()
            java.lang.String r0 = "interactive_AI_page"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L31
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1569510qpu.LIZIZ(com.ss.android.ugc.aweme.feed.model.AwemeRawAd):boolean");
    }

    @JvmStatic
    public static final boolean LIZJ(AwemeRawAd awemeRawAd) {
        if (awemeRawAd == null) {
            return false;
        }
        List<AdLynxContainerModel> adLynxContainerModel = awemeRawAd.getAdLynxContainerModel();
        Object obj = null;
        if (adLynxContainerModel == null) {
            return false;
        }
        Iterator<T> it = adLynxContainerModel.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((AdLynxContainerModel) next).getLynxType() == 13) {
                obj = next;
                break;
            }
        }
        AdLynxContainerModel adLynxContainerModel2 = (AdLynxContainerModel) obj;
        if (adLynxContainerModel2 == null || adLynxContainerModel2.getSceneType() != 4) {
            return false;
        }
        return true;
    }
}
