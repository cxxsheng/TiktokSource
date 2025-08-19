package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uTN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1709300uTN implements InterfaceC784180Uij {
    public final String LIZ = "format_owner_id";
    public final String LIZIZ = "format_id";
    public final String LIZJ = "enter_from";
    public final String LIZLLL = "enter_method";
    public final String LJ = "chat_id";
    public FormatPlayServiceLogic LJFF;

    public boolean LIZIZ(Context context, Bundle bundle, String str) {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LIZJ() {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic r0 = r7.LJFF
            r6 = 0
            if (r0 == 0) goto Lb3
            X.0uWg r5 = r0.e
            if (r5 == 0) goto Lb4
            X.04Zy r0 = r5.kl1()
            if (r0 == 0) goto Lb4
            java.lang.Object r3 = r0.getValue()
            com.ss.android.ugc.aweme.im.format.model.FormatRoom r3 = (com.ss.android.ugc.aweme.im.format.model.FormatRoom) r3
        L15:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.lang.String r2 = r7.LIZ
            if (r3 == 0) goto La2
            com.ss.android.ugc.aweme.im.format.model.Owner r0 = r3.getOwner()
            if (r0 == 0) goto La2
            long r0 = r0.getUserId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L2c:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r4.put(r2, r0)
            java.lang.String r2 = r7.LIZIZ
            if (r3 == 0) goto L95
            com.ss.android.ugc.aweme.im.format.model.FormatRoom$FormatUser r0 = r3.getFormatInfo()
            if (r0 == 0) goto L95
            long r0 = r0.getFormatId()
            java.lang.Long r6 = java.lang.Long.valueOf(r0)
        L45:
            java.lang.String r0 = java.lang.String.valueOf(r6)
            r4.put(r2, r0)
            java.lang.String r1 = r7.LIZJ
            java.lang.String r3 = ""
            if (r5 == 0) goto L5e
            X.06eo r0 = r5.fl1()
            if (r0 == 0) goto L5e
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L5f
        L5e:
            r0 = r3
        L5f:
            r4.put(r1, r0)
            java.lang.String r1 = r7.LIZLLL
            if (r5 == 0) goto L72
            X.06eo r0 = r5.gl1()
            if (r0 == 0) goto L72
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L73
        L72:
            r0 = r3
        L73:
            r4.put(r1, r0)
            java.lang.String r2 = r7.LJ
            if (r5 == 0) goto L91
            X.04Zy r0 = r5.dl1()
            if (r0 == 0) goto L91
            java.lang.Object r1 = r0.getValue()
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L91
            java.lang.String r0 = "session_id"
            java.lang.Object r0 = r1.get(r0)
            if (r0 == 0) goto L91
            r3 = r0
        L91:
            r4.put(r2, r3)
            return r4
        L95:
            if (r5 == 0) goto L45
            X.04Zt r0 = r5.il1()
            if (r0 == 0) goto L45
            java.lang.Object r6 = r0.getValue()
            goto L45
        La2:
            if (r5 == 0) goto Lb0
            X.06eo r0 = r5.jl1()
            if (r0 == 0) goto Lb0
            java.lang.Object r0 = r0.getValue()
            goto L2c
        Lb0:
            r0 = r6
            goto L2c
        Lb3:
            r5 = r6
        Lb4:
            r3 = r6
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1709300uTN.LIZJ():java.util.Map");
    }

    public static Uri LIZLLL(Uri uri, String queryParameterName) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(queryParameterName, "queryParameterName");
        if (!uri.isHierarchical()) {
            return uri;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkNotNullExpressionValue(builderClearQuery, "clearQuery(...)");
        for (String str : uri.getQueryParameterNames()) {
            if (!Intrinsics.areEqual(str, queryParameterName)) {
                Iterator<String> it = uri.getQueryParameters(str).iterator();
                while (it.hasNext()) {
                    builderClearQuery.appendQueryParameter(str, it.next());
                }
            }
        }
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    @Override // X.InterfaceC784180Uij
    public final boolean LIZ(Context context, Bundle bundle, String url) {
        FormatPlayServiceLogic formatPlayServiceLogic;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context != null) {
            formatPlayServiceLogic = (FormatPlayServiceLogic) RipsDslKt.getRipsService(context, FormatPlayServiceLogic.class, RipsScene.ChatRoom);
        } else {
            formatPlayServiceLogic = null;
        }
        this.LJFF = formatPlayServiceLogic;
        return LIZIZ(context, bundle, url);
    }
}
