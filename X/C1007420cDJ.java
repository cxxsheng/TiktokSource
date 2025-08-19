package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl;
import com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.PoiFeedCardShortLinkRequest;
import com.ss.android.ugc.aweme.poi.service.DCardExposureState;
import com.ss.android.ugc.aweme.poi.service.IPoiDCardService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.ss.ugc.aweme.PoiDcardControlStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* renamed from: X.0cDJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1007420cDJ {
    public final InterfaceC1659530tB6 LIZ;
    public final InterfaceC1007430cDK LIZIZ;
    public final C1007400cDH LIZJ;
    public Aweme LIZLLL;

    @Subscribe
    public final void onInsertEvent(C1007440cDL intent) {
        FeedCardTemplateInfo feedCardTemplateInfo;
        String str;
        String string;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Aweme aweme = this.LIZLLL;
        if (aweme != null && Intrinsics.areEqual(aweme.getAid(), intent.LIZ)) {
            this.LIZLLL = null;
            FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
            if (feedEventCardInfo != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (str = feedCardTemplateInfo.serverData) != null) {
                try {
                    Object objOpt = new JSONObject(str).opt("control_struct");
                    if (objOpt instanceof String) {
                        string = (String) objOpt;
                    } else if (objOpt == null || (string = objOpt.toString()) == null) {
                        string = "";
                    }
                    PoiDcardControlStruct poiDcardControlStruct = (PoiDcardControlStruct) GsonUtil.fromJson(string, PoiDcardControlStruct.class);
                    if (poiDcardControlStruct != null && poiDcardControlStruct.action == 0) {
                        this.LIZIZ.LIZ(aweme);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.dc.ali2.UtilsKt", "isCardInsert", "java/lang/Throwable", ProfileManager.VERSION);
                    ALog.e("DCardAlienCard", "can't parse control_struct from server_data", th);
                }
            }
        }
    }

    public C1007420cDJ(InterfaceC1659530tB6 context, C1011700cKD callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = context;
        this.LIZIZ = callback;
        this.LIZJ = new C1007400cDH();
    }

    public final void LIZIZ(Aweme aweme, NearbySyncData nearbySyncData) {
        String str;
        if (aweme != null) {
            try {
                FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
                if (feedEventCardInfo != null) {
                    str = feedEventCardInfo.extra;
                } else {
                    str = null;
                }
                Object objFromJson = GsonUtil.getGson().fromJson(str, new TypeToken<LifeNoticeStruct>() { // from class: X.0cDG
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                LifeNoticeStruct lifeNoticeStruct = (LifeNoticeStruct) objFromJson;
                LIZ(aweme, lifeNoticeStruct, nearbySyncData);
                C1007400cDH c1007400cDH = this.LIZJ;
                c1007400cDH.LIZ.storeBoolean("hasEnteredPoi", PoiFeedCardShortLinkRequest.LIZIZ(lifeNoticeStruct));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.dc.ali2.arr2.poi75", "palifnot", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public final void LIZ(Aweme aweme, LifeNoticeStruct lifeNoticeStruct, NearbySyncData nearbySyncData) {
        String deleteCollectCardAid = lifeNoticeStruct.getDeleteCollectCardAid();
        if (deleteCollectCardAid != null) {
            Iterator<T> it = this.LIZ.feedDataContext().v3().iterator();
            while (true) {
                String aid = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((Aweme) next).getAid(), deleteCollectCardAid)) {
                    if (next != null) {
                        String eventType = this.LIZ.getFeedParamP().getEventType();
                        IPoiDCardService iPoiDCardServiceLJIJ = DCardServiceImpl.LJIJ();
                        Intrinsics.checkNotNull(eventType);
                        C1011510cJu c1011510cJu = (C1011510cJu) iPoiDCardServiceLJIJ.LJIILJJIL(eventType).get(deleteCollectCardAid);
                        if (c1011510cJu != null) {
                            DCardExposureState dCardExposureState = c1011510cJu.LIZJ.LIZ;
                            Aweme currentItem = this.LIZ.feedDataContext().getCurrentItem();
                            if (currentItem != null) {
                                aid = currentItem.getAid();
                            }
                            if (!Intrinsics.areEqual(aid, deleteCollectCardAid) && dCardExposureState == DCardExposureState.NOT_EXPOSED) {
                                this.LIZ.feedDataContext().LJIIJ(deleteCollectCardAid, "none");
                            }
                        }
                    }
                }
            }
        }
        List<LifeNoticeStruct> bubbleData = lifeNoticeStruct.getBubbleData();
        if (bubbleData != null) {
            for (LifeNoticeStruct lifeNoticeStruct2 : bubbleData) {
                lifeNoticeStruct2.setNearbyGeneralBubbleSource("alien_card");
                C2401111IsM.LIZIZ.LJLJJI(lifeNoticeStruct2, nearbySyncData);
            }
        }
        List<LifeNoticeStruct> nearbyData = lifeNoticeStruct.getNearbyData();
        if (nearbyData != null) {
            for (LifeNoticeStruct lifeNoticeStruct3 : nearbyData) {
                lifeNoticeStruct3.setNearbyGeneralBubbleSource("alien_card");
                C2401111IsM.LIZIZ.LJLJJI(lifeNoticeStruct3, nearbySyncData);
            }
        }
        if (lifeNoticeStruct.getLeaveCardAid() != null) {
            this.LIZIZ.LIZIZ();
        }
        lifeNoticeStruct.setNearbyGeneralBubbleSource("alien_card");
        C2401111IsM.LIZIZ.LJLJJI(lifeNoticeStruct, nearbySyncData);
        this.LIZLLL = aweme;
    }
}
