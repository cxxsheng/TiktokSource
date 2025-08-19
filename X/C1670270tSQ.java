package X;

import android.os.CountDownTimer;
import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tSQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1670270tSQ extends ViewModel {
    public CountDownTimerC1670290tSS a;
    public Aweme e;
    public final Map<String, Boolean> b = new LinkedHashMap();
    public final Map<String, Boolean> c = new LinkedHashMap();
    public final Map<String, C1654470t2w> d = new LinkedHashMap();
    public String f = "";

    public static boolean cl1(Aweme aweme) {
        String spuCardLynxUrl;
        PoiStruct poiStruct;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        if (aweme != null && (poiStruct = aweme.getPoiStruct()) != null && (poiExtJsonStruct = poiStruct.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null) {
            spuCardLynxUrl = poiItemExtStruct.getSpuCardLynxUrl();
        } else {
            spuCardLynxUrl = null;
        }
        return !TextUtils.isEmpty(spuCardLynxUrl);
    }

    public final void Yk1(Aweme aweme) {
        String aid;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            Map<String, Boolean> map = this.b;
            Boolean bool = Boolean.FALSE;
            map.put(aid, bool);
            this.c.put(aid, bool);
            this.d.put(aid, new C1654470t2w(0));
        }
    }

    public final void al1(Aweme aweme, boolean z) {
        String aid;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            this.b.put(aid, Boolean.TRUE);
            this.c.put(aid, Boolean.valueOf(z));
        }
    }

    public static boolean bl1(Aweme aweme, String eventType) {
        String str;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (aweme == null) {
            return false;
        }
        if (!PoiServiceImpl.LLJJJJLIIL().LJLIIL(aweme, eventType, false) && !PoiServiceImpl.LLJJJJLIIL().LLIIJLIL(aweme, eventType, false) && !PoiServiceImpl.LLJJJJLIIL().LJJJZ(aweme, eventType)) {
            return false;
        }
        PoiStruct poiStruct = aweme.getPoiStruct();
        if (poiStruct != null) {
            str = poiStruct.poiId;
        } else {
            str = null;
        }
        if (C1036190cxi.LIZIZ(str)) {
            return false;
        }
        return true;
    }

    public final void dl1(Aweme aweme, Boolean bool, Boolean bool2) {
        String aid;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            C1654470t2w c1654470t2w = (C1654470t2w) ((LinkedHashMap) this.d).get(aid);
            if (c1654470t2w == null) {
                c1654470t2w = new C1654470t2w(0);
            }
            if (bool != null) {
                c1654470t2w.LIZ = bool.booleanValue();
            }
            if (bool2 != null) {
                c1654470t2w.LIZIZ = bool2.booleanValue();
            }
            this.d.put(aid, c1654470t2w);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0tSS, android.os.CountDownTimer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0tSS, android.os.CountDownTimer, java.lang.Object] */
    public final void Zk1(Aweme aweme, String eventType, final InterfaceC1670280tSR listener) {
        final long spuCardExtendTime;
        String aid;
        PoiStruct poiStruct;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e = aweme;
        this.f = eventType;
        CountDownTimerC1670290tSS countDownTimerC1670290tSS = this.a;
        if (countDownTimerC1670290tSS != null) {
            countDownTimerC1670290tSS.cancel();
        }
        if (aweme != null && (poiStruct = aweme.getPoiStruct()) != null && (poiExtJsonStruct = poiStruct.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null) {
            spuCardExtendTime = poiItemExtStruct.getSpuCardExtendTime();
        } else {
            spuCardExtendTime = 5000;
        }
        if (cl1(aweme)) {
            ?? r2 = new CountDownTimer(spuCardExtendTime, listener) { // from class: X.0tSS
                public final InterfaceC1670280tSR LIZ;
                public AsyncContext _async_context;

                @Override // android.os.CountDownTimer
                public final void onTick(long j) {
                }

                @Override // android.os.CountDownTimer
                public final void onFinish() {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        this.LIZ.LIZIZ();
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    this.LIZ = listener;
                }
            };
            this.a = r2;
            CallbackContextCarrier.captureAndSet(r2);
            r2.start();
        } else if (bl1(aweme, eventType)) {
            final long j = 1000;
            ?? r22 = new CountDownTimer(j, listener) { // from class: X.0tSS
                public final InterfaceC1670280tSR LIZ;
                public AsyncContext _async_context;

                @Override // android.os.CountDownTimer
                public final void onTick(long j2) {
                }

                @Override // android.os.CountDownTimer
                public final void onFinish() {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        this.LIZ.LIZIZ();
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    this.LIZ = listener;
                }
            };
            this.a = r22;
            CallbackContextCarrier.captureAndSet(r22);
            r22.start();
        }
        Map<String, Boolean> map = this.c;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        if (Intrinsics.areEqual(((LinkedHashMap) map).get(aid), Boolean.TRUE)) {
            listener.LIZ();
        }
    }
}
