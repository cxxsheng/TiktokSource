package X;

import X.C1853290yDc;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS67S0010000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yDc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853290yDc {
    public static final C1853290yDc LIZ = new C1853290yDc();
    public static volatile boolean LIZIZ = true;
    public static final ConcurrentHashMap<String, C1853330yDg> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C1853330yDg> LIZLLL = new ConcurrentHashMap<>();
    public static final CopyOnWriteArrayList<C1853330yDg> LJ = new CopyOnWriteArrayList<>();
    public static final CopyOnWriteArrayList<C1853330yDg> LJFF = new CopyOnWriteArrayList<>();
    public static final CopyOnWriteArrayList<InterfaceC556730Llk> LJI = new CopyOnWriteArrayList<>();
    public static C1853300yDd LJII;

    public static void LIZJ() {
        IMLog.i("msg_split refresh");
        NoticeSessionUtilsKt.LIZJ("FamiliarTopDataManager_refresh", new ALambdaS67S0010000_36(true, 4), true);
    }

    public static List LIZIZ(boolean z) {
        List listLIZ;
        final boolean zLIZ;
        IMLog.i("msg_split queryFollowedSession");
        CopyOnWriteArrayList<C1853330yDg> copyOnWriteArrayList = LJFF;
        if (copyOnWriteArrayList.isEmpty() || z) {
            IMContactAdaptDataLayer.LIZ.getClass();
            if (!IMContactAdaptDataLayer.LJIIJ()) {
                C194974119t c194974119tLJIILLIIL = C194974119t.LJIILLIIL();
                String strLJIIIZ = C194974119t.LJIIIZ();
                c194974119tLJIILLIIL.getClass();
                listLIZ = C194974119t.LJI(20, "FamiliarTopDataManager-queryFollowedUser", strLJIIIZ, false, 0, null);
            } else {
                C0FS5 c0fs5 = C0FS5.LIZ;
                List listLIZ2 = C381270EqQ.LIZ();
                List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                c0fs5.getClass();
                listLIZ = C0FS5.LIZ(20, 0, "FamiliarTopDataManager-queryFollowedUser", listLIZ2, false, listEmptyList);
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZ) {
                IMUser iMUser = (IMUser) obj;
                if (iMUser.getUid() != null) {
                    IMUser.Companion companion = IMUser.Companion;
                    String uid = iMUser.getUid();
                    companion.getClass();
                    if (!IMUser.Companion.LIZJ(uid) && !iMUser.isBlock() && !iMUser.isBlocked()) {
                        arrayList.add(obj);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                final IMUser iMUser2 = (IMUser) it.next();
                final String strLIZJ = C1754620veT.LIZJ(iMUser2.getUid());
                C1853300yDd c1853300yDd = LJII;
                if (c1853300yDd != null) {
                    zLIZ = c1853300yDd.LIZ(0, iMUser2.getUid(), strLIZJ);
                } else {
                    zLIZ = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("msg_split assembleSession, title = ");
                sb.append(C1729700v0H.LJIILIIL(iMUser2));
                sb.append(", activeState = ");
                sb.append(zLIZ);
                sb.append(", conversationId = ");
                sb.append(strLIZJ);
                IMLog.i(StringBuilderCache.release(sb));
                arrayList2.add(new C1853330yDg(strLIZJ, iMUser2.getUid(), iMUser2.getSecUid(), C1729700v0H.LJIILIIL(iMUser2), AppImageUri.LJ(iMUser2.getAvatarThumb()), zLIZ, new Function5<View, View, Integer, Integer, Map<String, ? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.split.FamiliarTopDataManager$assembleSession$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(5);
                    }

                    @Override // kotlin.jvm.functions.Function5
                    public /* bridge */ /* synthetic */ Unit invoke(View view, View view2, Integer num, Integer num2, Map<String, ? extends String> map) {
                        View itemView = view;
                        int iIntValue = num.intValue();
                        num2.intValue();
                        Map<String, ? extends String> extraParam = map;
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        Intrinsics.checkNotNullParameter(view2, "<unused var>");
                        Intrinsics.checkNotNullParameter(extraParam, "extraParam");
                        C1853290yDc c1853290yDc = C1853290yDc.LIZ;
                        C1853290yDc.LIZ(itemView, strLIZJ, iIntValue, iMUser2, zLIZ, extraParam);
                        return Unit.INSTANCE;
                    }
                }));
            }
            CopyOnWriteArrayList<C1853330yDg> copyOnWriteArrayList2 = LJFF;
            copyOnWriteArrayList2.clear();
            copyOnWriteArrayList2.addAll(arrayList2);
            return copyOnWriteArrayList2;
        }
        return copyOnWriteArrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0242  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.view.View r95, java.lang.String r96, int r97, com.ss.android.ugc.aweme.im.service.model.IMUser r98, boolean r99, java.util.Map r100) {
        /*
            Method dump skipped, instructions count: 633
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1853290yDc.LIZ(android.view.View, java.lang.String, int, com.ss.android.ugc.aweme.im.service.model.IMUser, boolean, java.util.Map):void");
    }
}
