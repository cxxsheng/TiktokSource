package X;

import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService;
import com.bytedance.android.live.room.api.experience.utils.PlatformExpUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0sAs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1620950sAs {
    public static final Keva LIZ;
    public static C1620930sAq LIZIZ;
    public static C1621110sB8 LIZJ;
    public static boolean LIZLLL;
    public static final PropertyOwner<Boolean> LJ;
    public static final PropertyOwner LJFF;
    public static final PropertyOwner<Boolean> LJI;
    public static final PropertyOwner LJII;
    public static final Set<InterfaceC1611180rv7> LJIIIIZZ;
    public static final Set<String> LJIIIZ;
    public static final PropertyOwner<String> LJIIJ;
    public static final PropertyOwner LJIIJJI;
    public static boolean LJIIL;

    static {
        Object objCreateFailure;
        Keva repo = Keva.getRepo("exp_app_store");
        LIZ = repo;
        String string = repo.getString("normal_fluency_info", "");
        Intrinsics.checkNotNull(string);
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        boolean z = false;
        if (listSplit$default != null && listSplit$default.size() >= 2 && 1 != 0) {
            try {
                objCreateFailure = Boolean.valueOf(Boolean.parseBoolean((String) listSplit$default.get(0)));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.r.api.exp2.sto.app94", "panorena", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            if (Intrinsics.areEqual(objCreateFailure, Boolean.TRUE)) {
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull((String) listSplit$default.get(1));
                if (longOrNull != null && longOrNull.longValue() > 0) {
                    if (System.currentTimeMillis() - longOrNull.longValue() >= PlatformExpUtils.LIZJ().LJIIIIZZ() * 86400000) {
                        z = true;
                    }
                }
                z = !z;
            }
        }
        PropertyOwner<Boolean> propertyOwner = new PropertyOwner<>(Boolean.valueOf(z));
        LJ = propertyOwner;
        LJFF = propertyOwner;
        PropertyOwner<Boolean> propertyOwner2 = new PropertyOwner<>(Boolean.FALSE);
        LJI = propertyOwner2;
        LJII = propertyOwner2;
        LJIIIIZZ = new LinkedHashSet();
        LJIIIZ = new LinkedHashSet();
        PropertyOwner<String> propertyOwner3 = new PropertyOwner<>(LIZIZ());
        LJIIJ = propertyOwner3;
        LJIIJJI = propertyOwner3;
        LJIIL = true;
    }

    public static String LIZIZ() {
        String strRelease;
        if (LIZLLL) {
            Set<InterfaceC1611180rv7> set = LJIIIIZZ;
            if (set.isEmpty()) {
                return "当前性能状态优秀，无需优化。重启APP后将关闭流畅看播";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("当前性能状态一般，已为你优化");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
            Iterator<InterfaceC1611180rv7> it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getDesc());
            }
            Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.take(mutableSet, 5), "、", null, null, 0, null, null, 62, null));
            if (mutableSet.size() > 5) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append((char) 31561);
                sb3.append(mutableSet.size());
                sb3.append((char) 20010);
                strRelease = StringBuilderCache.release(sb3);
            } else {
                strRelease = "";
            }
            sb2.append(strRelease);
            sb.append(StringBuilderCache.release(sb2));
            sb.append("功能。重启APP后将关闭流畅看播");
            return StringBuilderCache.release(sb);
        }
        return "开启后，基于性能状态，为你自动优化动画和功能表现，减少性能负载、耗能，提升看播的流畅度";
    }

    public static void LIZ(boolean z) {
        ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpMiddlewareService.class);
        if (iLiveExpMiddlewareService != null) {
            iLiveExpMiddlewareService.shouldResetPerfBySwitchClose(!z);
        }
        LJI.LIZJ(Boolean.valueOf(z));
    }

    public static void LIZLLL(InterfaceC1611180rv7 scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LJIIIIZZ.remove(scene);
        LJIIJ.LIZJ(LIZIZ());
    }

    public static void LIZJ(boolean z) {
        ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpMiddlewareService.class);
        if (iLiveExpMiddlewareService != null) {
            iLiveExpMiddlewareService.shouldResetPerfBySwitchClose(!z);
        }
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(z);
        sb.append(',');
        sb.append(System.currentTimeMillis());
        keva.storeString("normal_fluency_info", StringBuilderCache.release(sb));
        LJ.LIZJ(Boolean.valueOf(z));
    }
}
