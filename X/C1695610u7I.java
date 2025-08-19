package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u7I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695610u7I {
    public final Aweme LIZ;
    public final Map<String, String> LIZIZ;
    public final Map<String, String> LIZJ = MapsKt__MapsKt.mapOf(TuplesKt.to("from_group_item_panytype", "ce_item_pany_type"), TuplesKt.to("from_group_item_succtype", "ce_item_succ_type"));
    public final Map<String, String> LIZLLL;

    public final List<String> LIZLLL() {
        return CollectionsKt__CollectionsKt.mutableListOf("from_group_id", "feed_group_id", "from_ce_item_id", "is_barge_in_playlet", "from_group_type", "from_group_item_index", "from_group_item_panytype", "from_group_item_succtype", "from_group_id", "is_natural_slide", "from_group_material_type", "long_video_from_album_id", "from_group_content_subtype", "native_playlet_trigger_reqid", "native_playlet_trigger_cid", "playlet_origin_ad_id", "biz_param");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map LJI() {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1695610u7I.LJI():java.util.Map");
    }

    public final void LIZJ(String str) {
        Aweme aweme;
        HashMap<String, String> mobParams;
        String str2;
        Aweme aweme2 = this.LIZ;
        if ((aweme2 == null || (mobParams = aweme2.getMobParams()) == null || (str2 = mobParams.get("is_natural_slide")) == null || str2.length() == 0) && (aweme = this.LIZ) != null) {
            aweme.appendMobParam("is_natural_slide", str);
        }
    }

    public final String LIZIZ(String str, String str2) {
        HashMap<String, String> mobParams;
        String str3;
        Aweme aweme = this.LIZ;
        if (aweme != null && (mobParams = aweme.getMobParams()) != null && (str3 = mobParams.get(str)) != null) {
            return str3;
        }
        return str2;
    }

    public C1695610u7I(Aweme aweme, Map<String, String> map) {
        this.LIZ = aweme;
        this.LIZIZ = map;
        this.LIZLLL = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r1 = r3.hashCode()
            r0 = 696898704(0x2989d490, float:6.120896E-14)
            if (r1 == r0) goto L4e
            r0 = 726831056(0x2b528fd0, float:7.4806567E-13)
            if (r1 == r0) goto L2a
            r0 = 1607021660(0x5fc9345c, float:2.8996629E19)
            if (r1 != r0) goto L20
            java.lang.String r0 = "feed_group_id"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L33
        L20:
            if (r4 == 0) goto L29
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LIZ
            if (r0 == 0) goto L29
            r0.appendMobParam(r3, r4)
        L29:
            return
        L2a:
            java.lang.String r0 = "from_group_id"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L33
            goto L20
        L33:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LIZ
            if (r0 == 0) goto L46
            boolean r1 = r0.isCopyRightLongVideo()
            r0 = 1
            if (r1 != r0) goto L46
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LIZ
            if (r0 == 0) goto L29
            r0.setLongVideoFromGroupId(r4)
            return
        L46:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LIZ
            if (r0 == 0) goto L29
            r0.setPlayletFromGroupId(r4)
            return
        L4e:
            java.lang.String r0 = "is_barge_in_playlet"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L20
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LIZ
            if (r0 == 0) goto L29
            r0.setIsBargeInPlaylet(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1695610u7I.LJFF(java.lang.String, java.lang.String):void");
    }

    public final void LJ(String str, String str2, Map map) {
        String strLIZIZ = LIZIZ(str, str2);
        if (strLIZIZ != null && strLIZIZ.length() > 0) {
            map.put(str, strLIZIZ);
        }
    }

    public final boolean LIZ(InterfaceC1697150u9m interfaceC1697150u9m, String eventType, String key) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(key, "key");
        boolean z = false;
        if (Intrinsics.areEqual(eventType, "playlet_center_page_stream") && Intrinsics.areEqual(key, "from_group_item_index")) {
            return false;
        }
        if (!Intrinsics.areEqual(key, "from_group_id") && !Intrinsics.areEqual(key, "feed_group_id") && !Intrinsics.areEqual(key, "from_ce_item_id") && !Intrinsics.areEqual(key, "from_group_type") && !Intrinsics.areEqual(key, "from_group_item_panytype") && !Intrinsics.areEqual(key, "from_group_item_succtype") && !Intrinsics.areEqual(key, "from_group_material_type") && !Intrinsics.areEqual(key, "from_group_item_index") && !Intrinsics.areEqual(key, "is_natural_slide") && !Intrinsics.areEqual(key, "long_video_from_album_id") && !Intrinsics.areEqual(key, "from_group_content_subtype") && !Intrinsics.areEqual(key, "native_playlet_trigger_reqid") && !Intrinsics.areEqual(key, "native_playlet_trigger_cid") && !Intrinsics.areEqual(key, "playlet_origin_ad_id") && !Intrinsics.areEqual(key, "biz_param")) {
            if (!Intrinsics.areEqual(key, "is_barge_in_playlet") || ((interfaceC1697150u9m != null && interfaceC1697150u9m.LJIILLIIL()) || Intrinsics.areEqual(eventType, "playlet_center_page_stream"))) {
                return false;
            }
            return true;
        }
        if (interfaceC1697150u9m != null && interfaceC1697150u9m.LJIILLIIL()) {
            z = true;
        }
        return !z;
    }
}
