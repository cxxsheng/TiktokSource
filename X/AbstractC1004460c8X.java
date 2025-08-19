package X;

import X.AbstractC1004470c8Y;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.statistic.ConsumeRecordSetting;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c8X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1004460c8X<RecordType extends AbstractC1004470c8Y> implements InterfaceC1489620ol3 {
    public static final Keva LIZIZ;
    public final Map<String, RecordType> LIZ;

    public abstract String LJI();

    public abstract String LJIIIIZZ(NearbyLifeCardStruct nearbyLifeCardStruct);

    public abstract boolean LJIIIZ(long j, boolean z);

    public abstract RecordType LJIIJ(String str);

    public abstract List<RecordType> LJIIJJI(String str);

    public final void LJIILIIL() {
        LJFF();
        LJIILJJIL();
    }

    static {
        Keva repo = Keva.getRepo("keva_poi_card_consume_info");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZIZ = repo;
    }

    public final void LJIILJJIL() {
        Collection collectionValues = ((LinkedHashMap) this.LIZ).values();
        if (collectionValues.isEmpty()) {
            LIZIZ.erase(LJI());
        } else {
            LIZIZ.storeString(LJI(), GsonUtil.toJson(collectionValues));
        }
    }

    public AbstractC1004460c8X() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object objCreateFailure = null;
        String string = LIZIZ.getString(LJI(), null);
        if (string != null) {
            try {
                List<RecordType> listLJIIJJI = LJIIJJI(string);
                if (listLJIIJJI != null) {
                    for (RecordType recordtype : listLJIIJJI) {
                        linkedHashMap.put(recordtype.getId(), recordtype);
                    }
                    objCreateFailure = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.fee3.sta4.bas114", "reaffi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        this.LIZ = linkedHashMap;
    }

    public final boolean LJFF() {
        Iterator it = ((LinkedHashMap) this.LIZ).entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (System.currentTimeMillis() - ((AbstractC1004470c8Y) ((Map.Entry) it.next()).getValue()).getShowTimeStamp() > ((ConsumeRecordSetting.Config) ConsumeRecordSetting.LIZ.getValue()).getTimeoutHour() * TimeUnit.HOURS.toMillis(1L)) {
                it.remove();
                i++;
            }
        }
        if (i <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1489620ol3
    public void LIZJ(NearbyLifeCardStruct data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC1489620ol3
    public final void LIZ(NearbyLifeCardStruct data) {
        Intrinsics.checkNotNullParameter(data, "data");
        AbstractC1004470c8Y abstractC1004470c8YLJII = LJII(data);
        if (abstractC1004470c8YLJII == null) {
            return;
        }
        abstractC1004470c8YLJII.setCollected(1);
        LJIILIIL();
    }

    @Override // X.InterfaceC1489620ol3
    public final void LIZIZ(NearbyLifeCardStruct data) {
        Intrinsics.checkNotNullParameter(data, "data");
        AbstractC1004470c8Y abstractC1004470c8YLJII = LJII(data);
        if (abstractC1004470c8YLJII == null) {
            return;
        }
        abstractC1004470c8YLJII.setDisliked(1);
        LJIILIIL();
    }

    @Override // X.InterfaceC1489620ol3
    public final void LJ(NearbyLifeCardStruct data) {
        Intrinsics.checkNotNullParameter(data, "data");
        AbstractC1004470c8Y abstractC1004470c8YLJII = LJII(data);
        if (abstractC1004470c8YLJII == null) {
            return;
        }
        abstractC1004470c8YLJII.setClickedCard(1);
        LJIILIIL();
    }

    public final RecordType LJII(NearbyLifeCardStruct data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String strLJIIIIZZ = LJIIIIZZ(data);
        if (strLJIIIIZZ != null) {
            return (RecordType) ((LinkedHashMap) this.LIZ).get(strLJIIIIZZ);
        }
        return null;
    }

    public final RecordType LJIIL(NearbyLifeCardStruct data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String strLJIIIIZZ = LJIIIIZZ(data);
        if (strLJIIIIZZ != null) {
            RecordType recordtype = (RecordType) ((LinkedHashMap) this.LIZ).get(strLJIIIIZZ);
            if (recordtype != null) {
                return recordtype;
            }
            RecordType recordtype2 = (RecordType) LJIIJ(strLJIIIIZZ);
            this.LIZ.put(strLJIIIIZZ, recordtype2);
            return recordtype2;
        }
        return null;
    }

    @Override // X.InterfaceC1489620ol3
    public final void LIZLLL(NearbyLifeCardStruct data, long j, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        AbstractC1004470c8Y abstractC1004470c8YLJII = LJII(data);
        if (abstractC1004470c8YLJII == null) {
            return;
        }
        abstractC1004470c8YLJII.setStayTime(abstractC1004470c8YLJII.getStayTime() + j);
        if (LJIIIZ(j, z)) {
            abstractC1004470c8YLJII.setSkipped(1);
        }
        LJIILIIL();
    }
}
