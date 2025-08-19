package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.impl.super_resolution.SmartSuperResolutionV2Config;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.130n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199830130n extends SmartService implements InterfaceC19961812wn {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f4035m = 0;
    public boolean e;
    public SmartSuperResolutionV2Config f;
    public SmartService g;
    public int h;
    public boolean i;
    public final long j;
    public String k;
    public long l;

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) {
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        return false;
    }

    public C199830130n() {
        super("smart_super_resolution_predict_v2");
        this.j = 500L;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartService smartService;
        if (this.i || (smartService = this.g) == null) {
            return null;
        }
        return smartService.LJII();
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData runSync(SmartInputData smartInputData) {
        SmartSuperResolutionV2Config smartSuperResolutionV2Config;
        SmartService smartService;
        Object obj;
        String nickname;
        Object obj2;
        Aweme awemeLIZ;
        User author;
        int i;
        if (!enable() || (smartSuperResolutionV2Config = this.f) == null || (smartService = this.g) == null || smartInputData == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i2 = smartSuperResolutionV2Config.skipCount;
        if (i2 > 0 && (i = this.h) < i2) {
            this.h = i + 1;
            return null;
        }
        PortraitFilterConfig filters = smartSuperResolutionV2Config.getFilters();
        if (filters != null) {
            PortraitFilterConfig.Companion.getClass();
            if (!C1760140vnN.LIZ(filters)) {
                this.i = true;
                return null;
            }
            this.i = false;
        }
        Map<String, Object> map = smartInputData.LJ;
        if (map != null) {
            obj = ((HashMap) map).get("source_id");
        } else {
            obj = null;
        }
        String str = (String) obj;
        if (map != null) {
            ((HashMap) map).get("video_width");
            ((HashMap) map).get("video_height");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("authorName:");
        Aweme awemeLIZ2 = C19948912ui.LIZ(str);
        if (awemeLIZ2 != null && (author = awemeLIZ2.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (Intrinsics.areEqual(this.k, str) && jCurrentTimeMillis2 - this.l < this.j) {
            SmartService smartService2 = this.g;
            if (smartService2 == null) {
                return null;
            }
            return smartService2.LJII();
        }
        if (map != null && (obj2 = ((HashMap) map).get("source_id")) != null && (awemeLIZ = C19948912ui.LIZ(obj2.toString())) != null) {
            smartInputData.LJII = awemeLIZ;
        }
        SmartOutputData smartOutputDataRunSync = smartService.runSync(smartInputData);
        this.k = str;
        this.l = System.currentTimeMillis();
        if (C20011013Bh.LIZ) {
            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("runSync end cost:");
            sb2.append(jCurrentTimeMillis3);
            sb2.append(" extInputs:");
            sb2.append(smartInputData);
            sb2.append("  result:");
            sb2.append(smartOutputDataRunSync);
            StringBuilderCache.release(sb2);
        }
        return smartOutputDataRunSync;
    }
}
