package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedVideoAbstractSectionRealModule;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UuY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791510UuY {
    public static View LIZ(Context context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        X2CBaseInflate x2CBaseInflate = (X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class);
        if (FeedVideoAbstractSectionRealModule.c) {
            i = R.layout.__res_0x7f0d09dc;
        } else {
            i = R.layout.__res_0x7f0d09da;
        }
        View view = x2CBaseInflate.getView(context, i);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZIZ(com.ss.android.ugc.aweme.kiwi.model.QModel r5) {
        /*
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
            r2 = 0
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r5 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r5
            if (r5 == 0) goto L56
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
        Ld:
            boolean r0 = X.C21629519e6.LJJJIL(r0)
            r4 = 0
            if (r0 != 0) goto L52
            if (r5 == 0) goto L50
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
        L1a:
            boolean r0 = X.C0W41.LIZ(r0)
            if (r0 == 0) goto L52
            X.1IUN r1 = X.C1IUN.LIZJ
            if (r5 == 0) goto L4e
            java.lang.String r0 = r5.getEventType()
        L28:
            boolean r0 = r1.d(r0)
            if (r0 == 0) goto L52
            if (r5 == 0) goto L34
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r5.getAweme()
        L34:
            boolean r0 = X.C798550VEc.LIZ(r2)
            if (r0 == 0) goto L52
            r3 = 0
        L3b:
            if (r5 == 0) goto L4d
            X.0kJT r2 = r5.mDataCenter
            if (r2 == 0) goto L4d
            if (r3 != 0) goto L44
            r4 = 1
        L44:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
            java.lang.String r0 = "key_video_section_show_or_hide"
            r2.bl1(r1, r0)
        L4d:
            return r3
        L4e:
            r0 = r2
            goto L28
        L50:
            r0 = r2
            goto L1a
        L52:
            r3 = 8
            goto L3b
        L55:
            r5 = r2
        L56:
            r0 = r2
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C791510UuY.LIZIZ(com.ss.android.ugc.aweme.kiwi.model.QModel):int");
    }
}
