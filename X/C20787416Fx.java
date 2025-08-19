package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.miniapp_api.model.event.MpCommonEvent;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* renamed from: X.16Fx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20787416Fx {
    public static final C20787416Fx LIZ = new C20787416Fx();

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void closeGoodsDetailPage(C1001440c3f pdpCloseEvent) {
        Intrinsics.checkNotNullParameter(pdpCloseEvent, "pdpCloseEvent");
        Iterator<InterfaceC20787516Fy> it = C16G0.LIZ.iterator();
        while (it.hasNext()) {
            InterfaceC20787516Fy next = it.next();
            if (next != null) {
                next.wn(pdpCloseEvent);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDitoStatusBarAdjustEvent(C16G1 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<InterfaceC20787516Fy> it = C16G0.LIZ.iterator();
        while (it.hasNext()) {
            InterfaceC20787516Fy next = it.next();
            if (next != null) {
                next.kd();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C998530byy event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<InterfaceC20787516Fy> it = C16G0.LIZ.iterator();
        while (it.hasNext()) {
            InterfaceC20787516Fy next = it.next();
            if (next != null) {
                next.L8();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onImShareDialogEvent(C0USS event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<InterfaceC20787516Fy> it = C16G0.LIZ.iterator();
        while (it.hasNext()) {
            InterfaceC20787516Fy next = it.next();
            if (next != null) {
                next.onImShareDialogEvent(event.LIZ);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJoinMemberStatusChangeEvent(C779302uK event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<InterfaceC20787516Fy> it = C16G0.LIZ.iterator();
        while (it.hasNext()) {
            InterfaceC20787516Fy next = it.next();
            if (next != null) {
                next.BJ();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void collectEvent(C20744015zf poiCollectEvent) {
        Intrinsics.checkNotNullParameter(poiCollectEvent, "poiCollectEvent");
        Iterator<InterfaceC20787516Fy> it = C16G0.LIZ.iterator();
        while (it.hasNext()) {
            InterfaceC20787516Fy next = it.next();
            if (next != null) {
                next.onCollectEvent(poiCollectEvent.LIZIZ.poiId, poiCollectEvent.LIZ, poiCollectEvent.LJ, poiCollectEvent.LJFF, poiCollectEvent.LJI, poiCollectEvent.LIZLLL);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAwemeVideoEvent(C21629419e5 event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Object obj = event.LIZIZ;
        if (obj instanceof String) {
            aid = (String) obj;
        } else if (obj instanceof Aweme) {
            aid = ((Aweme) obj).getAid();
        } else {
            aid = null;
        }
        Iterator<InterfaceC20787516Fy> it = C16G0.LIZ.iterator();
        while (it.hasNext()) {
            InterfaceC20787516Fy next = it.next();
            if (next != null) {
                next.onAwemeVideoEvent(event.LIZ, aid, event);
            }
        }
    }

    @Subscribe
    public final void onEvent(MpCommonEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String message = event.getMessage();
        if (message == null) {
            message = "empty message";
        }
        Iterator<InterfaceC20787516Fy> it = C16G0.LIZ.iterator();
        while (it.hasNext()) {
            InterfaceC20787516Fy next = it.next();
            if (next != null) {
                next.bK(message);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsEvent(C895903Vi event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String strOptString = event.LIZIZ.optString("eventName");
        JSONObject jSONObjectOptJSONObject = event.LIZIZ.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        Iterator<InterfaceC20787516Fy> it = C16G0.LIZ.iterator();
        while (it.hasNext()) {
            InterfaceC20787516Fy next = it.next();
            if (next != null) {
                Intrinsics.checkNotNull(strOptString);
                next.onJsEvent(strOptString, jSONObjectOptJSONObject);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void updatePoiComboCollectStatus(C1010240cHr c1010240cHr) {
        String str;
        if (c1010240cHr != null) {
            Iterator<InterfaceC20787516Fy> it = C16G0.LIZ.iterator();
            while (it.hasNext()) {
                InterfaceC20787516Fy next = it.next();
                if (next != null) {
                    PoiStruct poiStruct = c1010240cHr.LIZIZ;
                    String str2 = null;
                    if (poiStruct != null) {
                        str = poiStruct.poiId;
                        str2 = poiStruct.poiName;
                    } else {
                        str = null;
                    }
                    next.onPoiComboCollectEvent(str, str2);
                }
            }
        }
    }
}
