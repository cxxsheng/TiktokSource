package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0BaO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294890BaO {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new SimpleDateFormat("yyyy-MM-dd");
    }

    @JvmStatic
    public static final boolean LJ() {
        return ((Boolean) C0Q6W.Y2.getValue(null, C0Q6W.LIZ[437])).booleanValue();
    }

    @JvmStatic
    public static final boolean LJFF() {
        C297730Bey.h.getClass();
        InterfaceC294910BaQ interfaceC294910BaQLIZIZ = C0BZ6.LIZIZ();
        if (interfaceC294910BaQLIZIZ != null && interfaceC294910BaQLIZIZ.He()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJIIIIZZ() {
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && iInteractService.getInteractAudienceService() != null) {
            return C294900BaP.LIZIZ().LIZJ;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJIIJ() {
        InterfaceC294910BaQ interfaceC294910BaQLIZIZ;
        if (C297730Bey.h != null && (interfaceC294910BaQLIZIZ = C0BZ6.LIZIZ()) != null && interfaceC294910BaQLIZIZ.Cf()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJIIJJI() {
        C0C3F videoTalkService;
        C294900BaP c294900BaPLJII;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (videoTalkService = iInteractService.getVideoTalkService()) != null && (c294900BaPLJII = videoTalkService.LJII()) != null) {
            return c294900BaPLJII.LIZJ;
        }
        return false;
    }

    public static boolean LIZLLL() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        if (C0BSG.LIZ()) {
            C297730Bey.h.getClass();
            C297730Bey c297730BeyLIZ = C0BZ6.LIZ();
            if (c297730BeyLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c297730BeyLIZ.d.LIZ(c297730BeyLIZ, C297730Bey.i[2])) != null) {
                return ((Boolean) interfaceC1162304Zu.getValue()).booleanValue();
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJII() {
        if (!C0BSG.LIZ()) {
            if (C294920BaR.LJ()) {
                Boolean boolLIZ = C0C07.LLIILII.LIZ();
                Intrinsics.checkNotNull(boolLIZ);
                if (!boolLIZ.booleanValue()) {
                    return false;
                }
            } else {
                Integer numLIZ = C0C07.LJLILLLLZI.LIZ();
                if (numLIZ == null || numLIZ.intValue() != -1) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    public static final String LIZIZ() {
        String strLJJIII;
        String strLJJIII2;
        StringBuilder sb = StringBuilderCache.get();
        Integer numLIZ = C0C07.LJIJJLI.LIZ();
        Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
        if (numLIZ.intValue() == 2) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119acc);
            Intrinsics.checkNotNull(strLJJIII);
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119aca);
            Intrinsics.checkNotNull(strLJJIII);
        }
        sb.append(strLJJIII);
        sb.append((char) 65292);
        String strLIZ = C0C07.LJIL.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getValue(...)");
        if (strLIZ.length() == 0) {
            strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119ace);
            Intrinsics.checkNotNull(strLJJIII2);
        } else {
            strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119acd);
            Intrinsics.checkNotNull(strLJJIII2);
        }
        sb.append(strLJJIII2);
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final String LIZJ() {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        int iLIZLLL = C294920BaR.LIZLLL();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(iLIZLLL);
        sb2.append(LiveCoinConfigUtils.INSTANCE.getCurrency());
        sb.append(StringBuilderCache.release(sb2));
        sb.append(' ');
        int iLIZJ = C294920BaR.LIZJ();
        if (iLIZJ < 120) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(iLIZJ);
            sb3.append((char) 31186);
            strRelease = StringBuilderCache.release(sb3);
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(iLIZJ / 60);
            sb4.append("分钟");
            strRelease = StringBuilderCache.release(sb4);
        }
        sb.append(strRelease);
        return StringBuilderCache.release(sb);
    }

    public static int LIZ() {
        List<String> listUo;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        Collection collectionC;
        String idString;
        int i = 0;
        if (C0BSG.LIZ()) {
            C297730Bey.h.getClass();
            InterfaceC294910BaQ interfaceC294910BaQLIZIZ = C0BZ6.LIZIZ();
            if (interfaceC294910BaQLIZIZ != null && (listUo = interfaceC294910BaQLIZIZ.Uo()) != null && !listUo.isEmpty()) {
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                ArrayList arrayList = null;
                if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (collectionC = linkUserInfoCenter.C()) != null) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionC, 10));
                    Iterator it = collectionC.iterator();
                    while (it.hasNext()) {
                        IBaseUser user = ((ILinkPlayerInfoBridge) it.next()).getUser();
                        if (user != null) {
                            idString = user.getIdString();
                        } else {
                            idString = null;
                        }
                        arrayList2.add(idString);
                    }
                    arrayList = arrayList2;
                }
                if (Lists.isEmpty(arrayList)) {
                    return 0 + listUo.size();
                }
                i = 0;
                for (Object obj : listUo) {
                    if (arrayList == null || !arrayList.contains(obj)) {
                        i++;
                    }
                }
            }
        }
        return i;
    }

    @JvmStatic
    public static final boolean LJIIIZ(IRoom iRoom) {
        ILinkerDetail linkerDetail;
        List<Long> playModes;
        if (iRoom == null || (linkerDetail = iRoom.getLinkerDetail()) == null || (playModes = linkerDetail.getPlayModes()) == null || !playModes.contains(11L)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJI(IRoom iRoom) {
        Map<String, String> anchorABMap;
        String str;
        Integer intOrNull;
        if (iRoom == null || (anchorABMap = iRoom.getAnchorABMap()) == null || (str = anchorABMap.get("optran_paid_linkmic")) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null || intOrNull.intValue() != 2) {
            return false;
        }
        return true;
    }

    public static void LJIILIIL(boolean z) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        if (C0BSG.LIZ()) {
            C297730Bey.h.getClass();
            C297730Bey c297730BeyLIZ = C0BZ6.LIZ();
            if (c297730BeyLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c297730BeyLIZ.d.LIZ(c297730BeyLIZ, C297730Bey.i[2])) != null) {
                interfaceC1162304Zu.setValue(Boolean.valueOf(z));
            }
        }
    }

    @JvmStatic
    public static final long LJIIL(ILinkPlayerInfoBridge info) {
        Intrinsics.checkNotNullParameter(info, "info");
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLIZJ = C309360Bxj.LJFF().LIZJ();
        if (interfaceC1162204ZtLIZJ != null && interfaceC1162204ZtLIZJ.getValue().booleanValue()) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLIZJ2 = C309360Bxj.LJFF().LIZJ();
            if (interfaceC1162204ZtLIZJ2 != null) {
                interfaceC1162204ZtLIZJ2.setValue(Boolean.FALSE);
            }
            return TimeUtil.LIZJ() / 1000;
        }
        long paidLinkCurrentTime = info.getPaidLinkCurrentTime();
        if (paidLinkCurrentTime > 0) {
            return paidLinkCurrentTime;
        }
        return TimeUtil.LIZJ();
    }
}
