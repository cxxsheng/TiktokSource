package com.bytedance.android.anniex.web.api;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.anniex.web.model.AnnieXWebModel;
import com.bytedance.ies.bullet.core.BulletEnv;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AnnieXWebModelBuilder {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;
    public Map<String, Object> LIZJ;

    public AnnieXWebModelBuilder() {
        this(null, null, null, 7, null);
    }

    public static AnnieXWebModel LIZIZ(AnnieXWebModelBuilder annieXWebModelBuilder, String url, Map map, int i) {
        boolean z;
        boolean z2;
        String enterFrom;
        Map map2 = map;
        if ((i & 8) != 0) {
            map2 = null;
        }
        if ((i & 16) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 32) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 64) != 0) {
            enterFrom = "AnnieXCard";
        } else {
            enterFrom = null;
        }
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "uri");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        MonitorManager monitorManager = MonitorManager.LIZ;
        String bid = annieXWebModelBuilder.LIZ;
        monitorManager.getClass();
        Intrinsics.checkNotNullParameter(bid, "bid");
        MonitorManager.LJJJJ(bid, string, "AnnieXCard");
        MonitorManager.LJJLI(uri, string);
        return annieXWebModelBuilder.LIZ(string, uri, null, map2, z, z2, enterFrom);
    }

    public AnnieXWebModelBuilder(Context context, String bid, Map globalProps, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            BulletEnv.Companion.getInstance().getApplication();
        }
        bid = (i & 2) != 0 ? "default_bid" : bid;
        globalProps = (i & 4) != 0 ? new LinkedHashMap() : globalProps;
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        this.LIZ = bid;
        this.LIZIZ = globalProps;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0077  */
    /* JADX WARN: Type inference failed for: r1v28, types: [T, android.net.Uri, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.anniex.web.model.AnnieXWebModel LIZ(final java.lang.String r24, android.net.Uri r25, com.bytedance.ies.bullet.service.schema.SchemaModelUnion r26, java.util.Map r27, boolean r28, boolean r29, java.lang.String r30) {
        /*
            Method dump skipped, instructions count: 685
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.web.api.AnnieXWebModelBuilder.LIZ(java.lang.String, android.net.Uri, com.bytedance.ies.bullet.service.schema.SchemaModelUnion, java.util.Map, boolean, boolean, java.lang.String):com.bytedance.android.anniex.web.model.AnnieXWebModel");
    }
}
