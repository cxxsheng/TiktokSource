package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.specact.f2.GlobalPopupManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ePL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091760ePL {
    public static final Keva LIZ = Keva.getRepo("F2_POPUP_REPO_NAME");

    public static void LIZ() {
        GlobalPopupManager.LJFF("GlobalPopupLocalData [clearCloseCount]: clear close count");
        LIZ.storeStringArray("key_f2_popup_close_time_list", (String[]) new ArrayList().toArray(new String[0]));
    }

    public static void LIZIZ(long j) {
        WeakReference<LifecycleOwner> weakReference = GlobalPopupManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GlobalPopupLocalData [recordCloseTime]: a popup is closed in ");
        sb.append(j);
        GlobalPopupManager.LJFF(StringBuilderCache.release(sb));
        Keva keva = LIZ;
        String[] stringArray = keva.getStringArray("key_f2_popup_close_time_list", new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        List mutableList = ArraysKt___ArraysKt.toMutableList(stringArray);
        mutableList.add(String.valueOf(j));
        keva.storeStringArray("key_f2_popup_close_time_list", (String[]) mutableList.toArray(new String[0]));
    }

    public static void LIZLLL(long j) {
        WeakReference<LifecycleOwner> weakReference = GlobalPopupManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GlobalPopupLocalData [recordShowTime]: a popup is showed in ");
        sb.append(j);
        GlobalPopupManager.LJFF(StringBuilderCache.release(sb));
        Keva keva = LIZ;
        Object[] stringArray = keva.getStringArray("key_f2_popup_show_time_list", new String[0]);
        if (stringArray == null) {
            stringArray = new String[0];
        }
        if (stringArray.length > 20) {
            stringArray = ArraysKt___ArraysJvmKt.copyOfRange(stringArray, 0, 20);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(String.valueOf(j));
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, stringArray);
        keva.storeStringArray("key_f2_popup_show_time_list", (String[]) arrayList.toArray(new String[0]));
    }

    public static void LIZJ(String resourceId, String cycleId) {
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(cycleId, "cycleId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show-");
        sb.append(resourceId);
        sb.append('-');
        sb.append(cycleId);
        LIZ.storeBoolean(StringBuilderCache.release(sb), true);
    }
}
