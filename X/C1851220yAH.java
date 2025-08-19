package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import androidx.core.content.ContextCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImTopWindowClonexSelfStyleSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.GroupSort;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.SkyLightGroupSort;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.TopOnlineUserListController;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.OnlineListPrivacySetting;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.SelfRecommendInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.SelfVirtualAvatarInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopWindowType;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.VirtualAvatarHost;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yAH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1851220yAH {
    public static final C1851220yAH LIZ = new C1851220yAH();
    public static final Set<String> LIZIZ = new LinkedHashSet();

    public static boolean LIZ(IconInfo iconInfo) {
        Long lLJJJLIIL;
        if (iconInfo == null) {
            return true;
        }
        String strLJIIZILJ = iconInfo.LJIIZILJ();
        if (strLJIIZILJ != null) {
            if (C1740710vI2.LJII() < Long.parseLong(strLJIIZILJ)) {
                return true;
            }
        }
        int iLJJI = iconInfo.LJJI();
        String iconId = String.valueOf(iconInfo.LJJIFFI());
        int iLJIJJ = iconInfo.LJIJJ();
        Intrinsics.checkNotNullParameter(iconId, "iconId");
        if (iLJIJJ != 0 && (((lLJJJLIIL = C1754050vdY.LJ().LJJJLIIL(iLJJI, iconId)) == null || lLJJJLIIL.longValue() != 0) && C1754050vdY.LJ().LJJJJZI(iLJJI, iconId) >= iLJIJJ && System.currentTimeMillis() > C1754050vdY.LJ().LJJJLIIL(iLJJI, iconId).longValue())) {
            return true;
        }
        if (!LIZJ(iconInfo.LJJI(), iconInfo.LJII(), String.valueOf(iconInfo.LJJIFFI()))) {
            int iLJJI2 = iconInfo.LJJI();
            String iconId2 = String.valueOf(iconInfo.LJJIFFI());
            Intrinsics.checkNotNullParameter(iconId2, "iconId");
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            String strValueOf = String.valueOf(iLJJI2);
            c1754050vdYLJ.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strValueOf);
            sb.append(iconId2);
            sb.append("key_skylight_default_long_click_exit");
            Boolean boolValueOf = Boolean.valueOf(c1754050vdYLJ.LIZ.getBoolean(StringBuilderCache.release(sb), false));
            Intrinsics.checkNotNullExpressionValue(boolValueOf, "getSkylightDefaultLongClickExit(...)");
            if (!boolValueOf.booleanValue()) {
                int iLJJI3 = iconInfo.LJJI();
                String iconId3 = String.valueOf(iconInfo.LJJIFFI());
                int iLJIJI = iconInfo.LJIJI();
                Intrinsics.checkNotNullParameter(iconId3, "iconId");
                if (iLJIJI != 0 && C3261018e.LIZ) {
                    int iLJJJLL = C1754050vdY.LJ().LJJJLL(iLJJI3, iconId3);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("TopIconConfigureBaseHelper type:");
                    sb2.append(iLJJI3);
                    sb2.append("  iconId:");
                    sb2.append(iconId3);
                    sb2.append(" showTimes: ");
                    sb2.append(iLJJJLL);
                    IMLog.LIZ(StringBuilderCache.release(sb2));
                    if (C1754050vdY.LJ().LJJJLL(iLJJI3, iconId3) < iLJIJI) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean LIZLLL(int i, String iconId) {
        Intrinsics.checkNotNullParameter(iconId, "iconId");
        Boolean boolLJJJLZIJ = C1754050vdY.LJ().LJJJLZIJ(i, iconId);
        Intrinsics.checkNotNullExpressionValue(boolLJJJLZIJ, "getTopWindowWithRedDotHasClick(...)");
        return boolLJJJLZIJ.booleanValue();
    }

    public static void LJFF(int i, String iconId) {
        Intrinsics.checkNotNullParameter(iconId, "iconId");
        if (System.currentTimeMillis() > C1754050vdY.LJ().LJJJLIIL(i, iconId).longValue()) {
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            Calendar calendar = Calendar.getInstance();
            calendar.add(5, 1);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            long timeInMillis = calendar.getTimeInMillis();
            c1754050vdYLJ.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(String.valueOf(i));
            sb.append(iconId);
            sb.append("key_top_window_today_end_mis");
            c1754050vdYLJ.LIZ.storeLong(StringBuilderCache.release(sb), timeInMillis);
            C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
            c1754050vdYLJ2.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(String.valueOf(i));
            sb2.append(iconId);
            sb2.append("key_top_window_show_days");
            c1754050vdYLJ2.LIZ.storeInt(StringBuilderCache.release(sb2), c1754050vdYLJ2.LJJJJZI(i, iconId) + 1);
        }
    }

    public static boolean LIZJ(int i, int i2, String iconId) {
        Intrinsics.checkNotNullParameter(iconId, "iconId");
        if (i2 == 0 || C1754050vdY.LJ().LJJJJZ(i, iconId) < i2) {
            return false;
        }
        return true;
    }

    public static void LJ(RemoteImageView remoteImageView, String str, Context context) {
        if (str != null && context != null && remoteImageView != null) {
            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LIZLLL = str;
            frescoLoadParams.setAutoPlayAnimations(true);
            c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
            c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
            c555440Ljf.LIZ.LJJIIJ = ContextCompat.getDrawable(context, R.drawable.im_legacy_profile_loading);
            c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(context, R.drawable.im_legacy_profile_loading);
            c555440Ljf.LIZ.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0ylW
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                    if (animatable != null) {
                        try {
                            AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                            animatedDrawable2.setPrivateFrameScheduler(new C1890170zB6(animatedDrawable2.getAnimationBackend()));
                            ((AnimatedDrawable2) animatable).start();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.rel.vie.con26.TopIconConfigureBaseHelper$setBeyondAvatar$1$1", "onFinalImageSet", "java/lang/Throwable", ProfileManager.VERSION);
                            IMLog.LIZLLL("bindCloneXAnimAvatar", "onFinalImageSet error ", th);
                        }
                    }
                }
            });
            c555440Ljf.LIZ("cause_TopIconConfigureBaseHelper");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            remoteImageView.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.SelfVirtualAvatarInfo] */
    public static List LIZIZ(List list, List list2, boolean z, boolean z2, boolean z3) {
        SkyLightGroupSort skyLightGroupSort;
        List<GroupSort> listLIZ;
        VirtualAvatarHost virtualAvatarHostLJJLL;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                IconInfo iconInfo = (IconInfo) it.next();
                AbstractC1851800yBD abstractC1851800yBDLIZ = C1851400yAZ.LIZ(iconInfo.LJJI());
                if (abstractC1851800yBDLIZ != null) {
                    abstractC1851800yBDLIZ.LJ(iconInfo);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        IBusinessData iBusinessDataLJJJJLL = C1754270vdu.LIZIZ().LJJJJLL("skylight_function_group_sort", new C1730100v0v(null, null, null, null, null, "skylight_function_group_sort", null, null, null, null, null, null, null, null, false, 65471));
        if ((iBusinessDataLJJJJLL instanceof SkyLightGroupSort) && (skyLightGroupSort = (SkyLightGroupSort) iBusinessDataLJJJJLL) != null && (listLIZ = skyLightGroupSort.LIZ()) != null) {
            for (GroupSort groupSort : listLIZ) {
                LIZ.getClass();
                ArrayList arrayList2 = new ArrayList();
                if (groupSort != null) {
                    int iLIZ = groupSort.LIZ();
                    List<Integer> listLIZIZ = groupSort.LIZIZ();
                    if (listLIZIZ != null) {
                        Iterator it2 = listLIZIZ.iterator();
                        int i = 0;
                        while (it2.hasNext()) {
                            int iIntValue = ((Number) it2.next()).intValue();
                            if (i < iLIZ) {
                                AbstractC1851800yBD abstractC1851800yBDLIZ2 = C1851400yAZ.LIZ(iIntValue);
                                if (abstractC1851800yBDLIZ2 == null || abstractC1851800yBDLIZ2.LJIILJJIL()) {
                                    if (list != null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        for (Object obj : list) {
                                            if (((IconInfo) obj).LJJI() == iIntValue) {
                                                arrayList3.add(obj);
                                            }
                                        }
                                        Iterator it3 = arrayList3.iterator();
                                        while (it3.hasNext()) {
                                            IconInfo iconInfo2 = (IconInfo) it3.next();
                                            if (!LIZ(iconInfo2)) {
                                                IconInfo selfVirtualAvatarInfo = iconInfo2;
                                                if (iIntValue == TopWindowType.CloneXSelf.getType()) {
                                                    selfVirtualAvatarInfo = iconInfo2;
                                                    if (!ImTopWindowClonexSelfStyleSetting.LIZIZ) {
                                                        RecommendUserResponse recommendUserResponse = TopOnlineUserListController.c;
                                                        if (recommendUserResponse != null) {
                                                            virtualAvatarHostLJJLL = recommendUserResponse.LJJLL();
                                                        } else {
                                                            virtualAvatarHostLJJLL = null;
                                                        }
                                                        selfVirtualAvatarInfo = new SelfVirtualAvatarInfo(virtualAvatarHostLJJLL, PlatformAbility.LIZIZ.getProfile().LJJIJIIJIL());
                                                    }
                                                }
                                                arrayList2.add(selfVirtualAvatarInfo);
                                                i++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                arrayList.addAll(arrayList2);
            }
        }
        if (z2) {
            arrayList.add(new SelfRecommendInfo());
        }
        ArrayList arrayList4 = new ArrayList();
        if (!C1851400yAZ.LIZIZ()) {
            if (list2 != null) {
                arrayList4.addAll(list2);
            }
        } else if (z && list2 != null) {
            arrayList4.addAll(CollectionsKt___CollectionsKt.take(list2, 20));
        }
        arrayList.addAll(arrayList4);
        if (!z3) {
            arrayList.add(new OnlineListPrivacySetting());
        }
        return arrayList;
    }
}
