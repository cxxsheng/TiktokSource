package X;

import O.O;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B34, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B34 {
    @JvmStatic
    public static final C2284211EMe LIZIZ() {
        String strLJIIIIZZ;
        C0B36 liveOntologyRecord;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (liveOntologyRecord = liveService.getLiveOntologyRecord()) != null) {
            strLJIIIIZZ = liveOntologyRecord.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        if (TextUtils.isEmpty(strLJIIIIZZ)) {
            boolean z = C289490BGe.LIZLLL;
            List<C2284211EMe> listLIZJ = C0B4J.LIZ().LIZJ();
            if (listLIZJ != null && listLIZJ.size() > 0) {
                return listLIZJ.get(0);
            }
        }
        return null;
    }

    @JvmStatic
    public static final String LIZLLL(C2284211EMe c2284211EMe) {
        C0B36 liveOntologyRecord;
        ILiveService liveService = TTLiveService.getLiveService();
        String strLJIIIIZZ = null;
        if (liveService != null && (liveOntologyRecord = liveService.getLiveOntologyRecord()) != null) {
            strLJIIIIZZ = liveOntologyRecord.LJIIIIZZ();
        }
        if (!TextUtils.isEmpty(strLJIIIIZZ)) {
            Intrinsics.checkNotNull(strLJIIIIZZ);
            return strLJIIIIZZ;
        }
        if (c2284211EMe != null && c2284211EMe.LJIILJJIL() != null) {
            String strLJIILJJIL = c2284211EMe.LJIILJJIL();
            Intrinsics.checkNotNullExpressionValue(strLJIILJJIL, "getUrl(...)");
            return strLJIILJJIL;
        }
        return "";
    }

    @JvmStatic
    public static final String LIZJ(C2284211EMe itemTab) {
        String strLJIIIIZZ;
        boolean z;
        String enterFromMerge;
        C933930aIm nearByLocation;
        String str;
        ILiveService liveService;
        C0B36 liveOntologyRecord;
        C0B36 liveOntologyRecord2;
        C0B36 liveOntologyRecord3;
        C0B36 liveOntologyRecord4;
        Intrinsics.checkNotNullParameter(itemTab, "itemTab");
        ILiveService liveService2 = TTLiveService.getLiveService();
        String strBuild = "";
        if (liveService2 == null || (liveOntologyRecord4 = liveService2.getLiveOntologyRecord()) == null || (strLJIIIIZZ = liveOntologyRecord4.LJIIIIZZ()) == null) {
            strLJIIIIZZ = "";
        }
        boolean z2 = C289490BGe.LIZLLL;
        List<C2284211EMe> listLIZJ = C0B4J.LIZ().LIZJ();
        Intrinsics.checkNotNullExpressionValue(listLIZJ, "getFeedTabList(...)");
        if ((listLIZJ instanceof Collection) && listLIZJ.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it = listLIZJ.iterator();
            while (it.hasNext()) {
                if (((C2284211EMe) it.next()).LJIILIIL() == 3) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        List<String> list = C0B3A.LIZ;
        ILiveService liveService3 = TTLiveService.getLiveService();
        if (liveService3 != null && (liveOntologyRecord3 = liveService3.getLiveOntologyRecord()) != null) {
            enterFromMerge = liveOntologyRecord3.getEnterFromMerge();
        } else {
            enterFromMerge = null;
        }
        ILiveService liveService4 = TTLiveService.getLiveService();
        if (liveService4 != null && (liveOntologyRecord2 = liveService4.getLiveOntologyRecord()) != null) {
            liveOntologyRecord2.getEnterMethod();
        }
        boolean zLIZ = C0B3A.LIZ(enterFromMerge);
        if (itemTab.LJIILIIL() == 1 && (liveService = TTLiveService.getLiveService()) != null && (liveOntologyRecord = liveService.getLiveOntologyRecord()) != null && liveOntologyRecord.LJ() && (!zLIZ || !z)) {
            UrlBuilder urlBuilder = new UrlBuilder(strLJIIIIZZ);
            urlBuilder.addParam("tab_id", itemTab.LJFF());
            strBuild = urlBuilder.build();
            Intrinsics.checkNotNullExpressionValue(strBuild, "build(...)");
        }
        if (TextUtils.isEmpty(strBuild)) {
            if (itemTab.LJIILIIL() == 5) {
                str = "webcast/appointment/feed/";
            } else {
                str = "/webcast/feed/";
            }
            UrlBuilder urlBuilder2 = new UrlBuilder(str);
            new StringBuilder();
            urlBuilder2.addParam("source_key", O.C(itemTab.LJIIIZ(), "_drawer_cover"));
            urlBuilder2.addParam("need_map", 1);
            urlBuilder2.addParam("tab_id", itemTab.LJFF());
            strBuild = urlBuilder2.build();
            Intrinsics.checkNotNullExpressionValue(strBuild, "build(...)");
        }
        if (itemTab.LJIILIIL() == 3 && (nearByLocation = C1606010rmm.LIZIZ.appContext().getNearByLocation()) != null) {
            String string = Uri.parse(strBuild).buildUpon().appendQueryParameter("city_code", nearByLocation.LIZ).appendQueryParameter("city_name", nearByLocation.LIZIZ).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return strBuild;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0B35] */
    @JvmStatic
    public static final C0B35 LIZ(final String str, final String str2, final long j, final int i) {
        return new InterfaceC2284561ENn() { // from class: X.0B35
            public final /* synthetic */ int d = 10;

            @Override // X.InterfaceC2284561ENn
            public final long EH() {
                return j;
            }

            @Override // X.InterfaceC2284561ENn
            public final int Hr() {
                return i;
            }

            @Override // X.InterfaceC2284561ENn
            public final int Qm() {
                return this.d;
            }

            @Override // X.InterfaceC2284561ENn
            public final String k2() {
                String str3 = str;
                if (str3 == null) {
                    return "";
                }
                return str3;
            }

            @Override // X.InterfaceC2284561ENn
            public final String un() {
                String str3 = str2;
                if (str3 == null) {
                    return "";
                }
                return str3;
            }
        };
    }
}
