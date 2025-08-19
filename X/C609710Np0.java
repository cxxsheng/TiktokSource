package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Np0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609710Np0 {
    public static C610140Nph LIZ(AnonymousClass0303 dto) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Intrinsics.checkNotNullParameter(dto, "dto");
        List<C609760Np5> listLIZ = dto.LIZ();
        if (listLIZ != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
            for (C609760Np5 dto2 : listLIZ) {
                Intrinsics.checkNotNullParameter(dto2, "dto");
                try {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(dto2.LIZ());
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.rep.vo.win16", "tra5fdto", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
                }
                String strLIZLLL = dto2.LIZLLL();
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                arrayList.add(new C610090Npc(strLIZLLL, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, dto2.LIZIZ(), dto2.LIZJ()));
            }
            if (!arrayList.isEmpty()) {
                return new C610140Nph(arrayList);
            }
        }
        return null;
    }
}
