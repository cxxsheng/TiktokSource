package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0atM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956610atM {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str, String str2) {
        ArrayList arrayList;
        IBaseUser iBaseUserV2;
        List<IAnchorLinkUserBridge> listLJII;
        String idString;
        C1458150nwI linkUserInfoCenter;
        List<ILinkPlayerInfoBridge> listLJIIL;
        String idString2;
        IBaseUser user;
        if (str2 == null) {
            return ProfileManager.VERSION;
        }
        InterfaceC956550atG iInteractService = C0BZY.LIZJ().getIInteractService();
        List mutableList = null;
        if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (listLJIIL = linkUserInfoCenter.LJIIL()) != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIL, 10));
            for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge : listLJIIL) {
                if (iLinkPlayerInfoBridge != null) {
                    user = iLinkPlayerInfoBridge.getUser();
                } else {
                    user = null;
                }
                arrayList2.add(user);
            }
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                IBaseUserBase iBaseUserBase = (IBaseUserBase) it.next();
                if (iBaseUserBase != null) {
                    idString2 = iBaseUserBase.getIdString();
                } else {
                    idString2 = null;
                }
                arrayList.add(idString2);
            }
        } else {
            arrayList = null;
        }
        ILinkService iLinkService = (ILinkService) C1486650ogG.LIZJ(ILinkService.class);
        C175I multiAnchorService = iLinkService.getMultiAnchorService();
        if (multiAnchorService != null && (listLJII = multiAnchorService.LJII()) != null) {
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJII, 10));
            Iterator<T> it2 = listLJII.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((IAnchorLinkUserBridge) it2.next()).getUser());
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                IBaseUserBase iBaseUserBase2 = (IBaseUserBase) it3.next();
                if (iBaseUserBase2 != null && (idString = iBaseUserBase2.getIdString()) != null) {
                    arrayList4.add(idString);
                }
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
        }
        InterfaceC1647280srL pkService = iLinkService.getPkService();
        if (pkService != null && (iBaseUserV2 = pkService.V2()) != null && mutableList != null) {
            mutableList.add(iBaseUserV2.getIdString());
        }
        if (Intrinsics.areEqual(str2, str)) {
            return "2";
        }
        if (mutableList != null && mutableList.contains(str2)) {
            return "3";
        }
        if (arrayList == null || !arrayList.contains(str2)) {
            return ProfileManager.VERSION;
        }
        return "4";
    }
}
