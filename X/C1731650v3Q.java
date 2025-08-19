package X;

import O.O;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryCacheModel;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryOptExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0v3Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731650v3Q {
    public static final C1731650v3Q LIZ = new C1731650v3Q();

    public static Aweme LIZ(C1731730v3Y imAweme) {
        Intrinsics.checkNotNullParameter(imAweme, "imAweme");
        if (imAweme.LIZJ) {
            Aweme aweme = new Aweme();
            aweme.setAwemeType(6000);
            aweme.setFakeResponse(true);
            aweme.setAid(imAweme.LIZ);
            aweme.setExternalType(imAweme.LIZLLL);
            return aweme;
        }
        if (imAweme.LJIIJJI >= 0) {
            Aweme aweme2 = new Aweme();
            aweme2.setAwemeType(6000);
            aweme2.setFakeResponse(true);
            aweme2.setAid(imAweme.LIZ);
            aweme2.setExternalType(imAweme.LIZLLL);
            aweme2.setExtra(String.valueOf(imAweme.LJIIJJI));
            return aweme2;
        }
        if (AwemePreloadMemoryOptExperiment.LIZ().LIZ()) {
            return ComponentCallbacks2C1729540v01.a.LIZ(imAweme.LIZ);
        }
        return AwemePreloadMemoryCacheModel.a.LIZ(imAweme.LIZ);
    }

    public static void LIZIZ(int i, Aweme aweme, List list) {
        String aid;
        Object longOrNull;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (C1737140vCH.LIZJ(aweme)) {
            aid = aweme.getRepostGroupId();
        } else {
            aid = aweme.getAid();
        }
        if (aid == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(aid)) == null) {
            IMLog iMLog = IMLog.LIZ;
            longOrNull = Unit.INSTANCE;
        }
        IMLog2.LJIIJ(IMModuleTag.CHAT_ROOM, O.C("wyh xxxx updateMessageInvalid aid : ", aweme.getAid()), null);
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Message message = (Message) obj;
                long index = message.getIndex();
                if (((longOrNull instanceof Long) && index == ((Number) longOrNull).longValue()) || Intrinsics.areEqual(C1729600v07.LJIIIIZZ(message), aweme.getAid())) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Message message2 = (Message) it.next();
                int iLJII = C1732790v5G.LJII(i);
                if (!Intrinsics.areEqual(message2.getLocalExt().get("l:aweme_state"), String.valueOf(iLJII))) {
                    Map<String, String> localExt = message2.getLocalExt();
                    Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                    localExt.put("l:aweme_state", String.valueOf(iLJII));
                    Map<String, String> localExt2 = message2.getLocalExt();
                    Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
                    localExt2.put("l:aweme_info_update_time", String.valueOf(System.currentTimeMillis()));
                    C1745320vPT.LIZ();
                    C20433614qh.LJIIZILJ().LLLIILIL(message2, false, true);
                }
            }
        }
    }

    public static String LIZJ(List list, Long l, String str) {
        String strLJIIIIZZ = null;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Message message = (Message) obj;
                long index = message.getIndex();
                if ((l != null && index == l.longValue()) || Intrinsics.areEqual(C1729600v07.LJIIIIZZ(message), str)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Message message2 = (Message) it.next();
                strLJIIIIZZ = C1729600v07.LJIIIIZZ(message2);
                C1732790v5G.LIZ.getClass();
                int iLJII = C1732790v5G.LJII(7);
                if (!Intrinsics.areEqual(message2.getLocalExt().get("l:aweme_state"), String.valueOf(iLJII))) {
                    Map<String, String> localExt = message2.getLocalExt();
                    Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                    localExt.put("l:aweme_state", String.valueOf(iLJII));
                    Map<String, String> localExt2 = message2.getLocalExt();
                    Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
                    localExt2.put("l:aweme_info_update_time", String.valueOf(System.currentTimeMillis()));
                    C1745320vPT.LIZ().getClass();
                    C20433614qh.LJIIZILJ().LLLIILIL(message2, false, true);
                }
            }
        }
        return strLJIIIIZZ;
    }
}
