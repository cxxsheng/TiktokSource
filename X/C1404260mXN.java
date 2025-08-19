package X;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.sdk.xbridge.cn.info.ScreenUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.CFGroupStruct;
import com.ss.ugc.aweme.CFIdStruct;
import com.ss.ugc.aweme.CFStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0mXN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1404260mXN {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJFF(Aweme aweme) {
        if (C21629519e6.LJIJI(aweme)) {
            C21629519e6.LJJLIIIJLJLI(aweme);
        }
    }

    public static boolean LIZLLL(Aweme aweme) {
        CFGroupStruct cFGroupStruct;
        List<CFStruct> list;
        if (aweme == null || (cFGroupStruct = aweme.cfGroup) == null || (list = cFGroupStruct.cfList) == null || list.size() <= 0) {
            return false;
        }
        return true;
    }

    public static Pair LIZ(InterfaceC1403840mWh interfaceC1403840mWh) {
        ArrayList arrayList;
        MutableLiveData mutableLiveDataLJIJI;
        List list;
        if (interfaceC1403840mWh != null && (mutableLiveDataLJIJI = interfaceC1403840mWh.LJIJI()) != null && (list = (List) mutableLiveDataLJIJI.getValue()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C1402430mUQ) it.next()).LIZ);
            }
        } else {
            arrayList = null;
        }
        return LIZIZ(arrayList);
    }

    public static Pair LIZIZ(List list) {
        List<CFIdStruct> list2;
        if (list == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Aweme aweme = (Aweme) obj;
            if (LIZLLL(aweme) && (aweme == null || !C1403060mVR.LIZJ(aweme))) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Aweme aweme2 = (Aweme) it.next();
            if (aweme2 != null) {
                String authorUid = aweme2.getAuthorUid();
                if (authorUid != null && authorUid.length() > 0) {
                    sb2.append(authorUid);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                CFGroupStruct cFGroupStruct = aweme2.cfGroup;
                if (cFGroupStruct != null && (list2 = cFGroupStruct.cfIdList) != null) {
                    for (CFIdStruct cFIdStruct : list2) {
                        if (i < 200) {
                            String str = cFIdStruct.id;
                            if (!TextUtils.isEmpty(str)) {
                                sb.append(str);
                                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                i++;
                            }
                        }
                    }
                }
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strDropLast = StringsKt___StringsKt.dropLast(string, 1);
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return TuplesKt.to(strDropLast, StringsKt___StringsKt.dropLast(string2, 1));
    }

    public static void LIZJ(C409920FvX c409920FvX) {
        int screenWidth;
        if (c409920FvX == null) {
            return;
        }
        float f = c409920FvX.LIZIZ;
        float f2 = c409920FvX.LIZJ;
        Integer num = c409920FvX.LIZ;
        if (num != null && num.intValue() > 0) {
            screenWidth = c409920FvX.LIZ.intValue();
        } else {
            screenWidth = ScreenUtils.INSTANCE.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
        }
        float f3 = (screenWidth - C1404280mXP.LJ) / 2.0f;
        Pair pair = new Pair(Float.valueOf(f3), Float.valueOf(f3 + C1404280mXP.LJ));
        Pair pair2 = new Pair(Integer.valueOf(C1404280mXP.LJI), Integer.valueOf(C1404280mXP.LJFF + C1404280mXP.LJI));
        if (f >= ((Number) pair.getFirst()).floatValue() && f <= ((Number) pair.getSecond()).floatValue() && f2 >= ((Number) pair2.getFirst()).intValue()) {
            ((Number) pair2.getSecond()).intValue();
        }
    }

    public static boolean LJ(Aweme aweme, Aweme aweme2) {
        String authorUid;
        String authorUid2;
        if (LIZLLL(aweme) && LIZLLL(aweme2)) {
            String authorUid3 = null;
            if (aweme != null && (authorUid = aweme.getAuthorUid()) != null && authorUid.length() != 0) {
                if (aweme != null) {
                    authorUid2 = aweme.getAuthorUid();
                } else {
                    authorUid2 = null;
                }
                if (aweme2 != null) {
                    authorUid3 = aweme2.getAuthorUid();
                }
                if (Intrinsics.areEqual(authorUid2, authorUid3)) {
                    return true;
                }
            }
        }
        return false;
    }
}
