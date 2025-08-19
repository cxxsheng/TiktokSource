package X;

import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.card.event.ECJs2NativeEvent;
import com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.feed.help.ECMallGulRefresh;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS139S1100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0Msk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C586550Msk {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final ECMallFeed LIZ;
    public volatile String LIZIZ;
    public volatile Long LIZJ;
    public volatile C587130Mtg LIZLLL;
    public volatile String LJ;
    public RunnableC586580Msn LJFF;
    public final C586570Msm LJI;
    public final C586560Msl LJII;

    public final void LIZ() {
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        ECMallGulRefresh eCMallGulRefreshLJIIL = this.LIZ.LJIIL();
        if (eCMallGulRefreshLJIIL != null) {
            eCMallGulRefreshLJIIL.LIZIZ();
        }
    }

    public final void LIZIZ(boolean z) {
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C587590MuQ.LIZIZ, "refresh from lynx, retry request");
        RunnableC586580Msn runnableC586580Msn = this.LJFF;
        if (runnableC586580Msn != null) {
            runnableC586580Msn.run();
        }
        if (z) {
            this.LJFF = null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0Msl, com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0Msm, com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber] */
    public C586550Msk(ECMallFeed feed, String sceneId) {
        Intrinsics.checkNotNullParameter(feed, "feed");
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        this.LIZ = feed;
        ?? r8 = new ECJsEventSubscriber() { // from class: X.0Msm
            @Override // com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber
            public void onReceiveJsEvent(ECJs2NativeEvent jsEvent) {
                Object obj;
                String str;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                Lazy lazy = ECMallLogUtil.LIZ;
                C587590MuQ c587590MuQ = C587590MuQ.LIZIZ;
                ECMallLogUtil.LIZLLL(c587590MuQ, "refresh from lynx, refresh event get");
                if (!Intrinsics.areEqual(jsEvent.LIZ, "mallRefreshFeedData")) {
                    return;
                }
                Map<String, Object> params = jsEvent.getParams();
                if (params != null) {
                    obj = params.get("id");
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                if (str == null || str.length() == 0 || !Intrinsics.areEqual(str, this.LIZ.LIZIZ)) {
                    this.LIZ.LIZ();
                }
                this.LIZ.LJ = str;
                C587130Mtg c587130Mtg = this.LIZ.LIZLLL;
                if (c587130Mtg != null) {
                    C586550Msk c586550Msk = this.LIZ;
                    c586550Msk.LIZ();
                    ECMallFeed eCMallFeed = c586550Msk.LIZ;
                    if (eCMallFeed.LJJJJIZL <= 0) {
                        eCMallFeed.LJJI(c587130Mtg, false, null, null);
                    }
                }
                if (this.LIZ.LJFF != null) {
                    ECMallLogUtil.LIZLLL(c587590MuQ, "refresh from lynx, retry by refresh");
                    this.LIZ.LIZIZ(false);
                }
            }
        };
        this.LJI = r8;
        ?? r1 = new ECJsEventSubscriber() { // from class: X.0Msl
            @Override // com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber
            public void onReceiveJsEvent(ECJs2NativeEvent jsEvent) {
                String str;
                Map map;
                Long l;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (!Intrinsics.areEqual(jsEvent.LIZ, "mallRequestFeedData")) {
                    return;
                }
                Lazy lazy = ECMallLogUtil.LIZ;
                C587590MuQ c587590MuQ = C587590MuQ.LIZIZ;
                ECMallLogUtil.LIZLLL(c587590MuQ, "refresh from lynx, request start");
                this.LIZ.LIZ();
                Map<String, Object> params = jsEvent.getParams();
                if (params != null) {
                    C586550Msk c586550Msk = this.LIZ;
                    Object obj = params.get("id");
                    if ((obj instanceof String) && (str = (String) obj) != null) {
                        Object obj2 = params.get("save_data_timeout");
                        if ((obj2 instanceof Long) && (l = (Long) obj2) != null) {
                            c586550Msk.LIZJ = Long.valueOf(l.longValue());
                        }
                        c586550Msk.LIZIZ = str;
                        Object obj3 = params.get("request_data");
                        if (TypeIntrinsics.isMutableMap(obj3) && (map = (Map) obj3) != null) {
                            map.put("is_filter_exempt", 1);
                            if (!c586550Msk.LIZ.LJIIIIZZ(new C586530Msi(map, new ALambdaS139S1100000_14(c586550Msk, str, 7), true), null, null)) {
                                ECMallLogUtil.LIZLLL(c587590MuQ, "refresh from lynx, need retry request");
                                c586550Msk.LJFF = new RunnableC586580Msn(c586550Msk, map, str);
                            }
                        }
                    }
                }
            }
        };
        this.LJII = r1;
        ECEventCenter.registerJsEventSubscriber$default("mallRequestFeedData", r1, sceneId, 0L, null, 24, null);
        ECEventCenter.registerJsEventSubscriber$default("mallRefreshFeedData", r8, sceneId, 0L, null, 24, null);
    }
}
