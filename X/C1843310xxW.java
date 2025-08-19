package X;

import Y.ACallableS129S0200000_36;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.face2face.group.model.EnterF2fParams;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.business.backpack.IMTargetGroupPanelType;
import com.ss.android.ugc.aweme.im.business.huolongguo.settings.ABImShareHeaderDownGradeSettings;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xxW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1843310xxW {
    public static final C1843310xxW LIZ = new C1843310xxW();

    public static void LIZLLL(Context context) {
        C1843310xxW c1843310xxW = LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_PANEL_ROUTE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HlgPanelUtils, jumpToWechatDelay, down grade = ");
        sb.append(ABImShareHeaderDownGradeSettings.LIZ());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!ABImShareHeaderDownGradeSettings.LIZ()) {
            TransmitHandler transmitHandler = C503630JiI.LIZ;
            C503630JiI.LIZJ(c1843310xxW, 500L, new ALambdaS867S0100000_36(context, 268));
        }
    }

    public static void LJ(Context context) {
        C1843310xxW c1843310xxW = LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_PANEL_ROUTE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HlgPanelUtils, jumpToWechatDelay, down grade = ");
        sb.append(ABImShareHeaderDownGradeSettings.LIZ());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!ABImShareHeaderDownGradeSettings.LIZ()) {
            TransmitHandler transmitHandler = C503630JiI.LIZ;
            C503630JiI.LIZJ(c1843310xxW, 500L, new ALambdaS867S0100000_36(context, 269));
        }
    }

    public static String LIZ(String str, Uri uri, Bundle bundle) {
        try {
            if (bundle != null) {
                return bundle.getString(str);
            }
            if (uri != null) {
                return uri.getQueryParameter(str);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.bac6.img4", "gpar", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(java.lang.String r85, java.lang.String r86, java.lang.String r87, java.lang.String r88, java.lang.String r89, java.lang.String r90, java.lang.Integer r91, java.lang.String r92, java.lang.Integer r93, java.lang.String r94, kotlin.jvm.functions.Function1 r95) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1843310xxW.LJFF(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.String, kotlin.jvm.functions.Function1):void");
    }

    public static void LIZIZ(Context activity, String enterFrom, String enterMethod, String panelType, final Function3 callback, Boolean bool, String str, String fixedBtnText, Integer num, Integer num2, boolean z, String createGroupTitle, String[] strArr) {
        Long lSafeToLong;
        ArrayList<String> arrayList;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (str != null) {
            lSafeToLong = IMExtKt.safeToLong(str);
        } else {
            lSafeToLong = null;
        }
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_PANEL_ROUTE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HlgPanelUtils, jumpToPanel enterFrom= ");
        sb.append(enterFrom);
        sb.append(", enterMethod = ");
        sb.append(enterMethod);
        sb.append(", onlyGroup = ");
        sb.append(bool);
        sb.append(", panelType = ");
        sb.append(panelType);
        sb.append(", taskTypeStr = ");
        sb.append(str);
        sb.append(", buttonText = ");
        sb.append(fixedBtnText);
        sb.append(", businessType = ");
        sb.append(num);
        sb.append(", filterFollower = ");
        sb.append(z);
        sb.append(", createGroupEntrance = ");
        sb.append(createGroupTitle);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Bundle bundle = new Bundle();
        if (lSafeToLong != null) {
            bundle.putLong("task_type", lSafeToLong.longValue());
        }
        if (num != null) {
            bundle.putInt("business_type", num.intValue());
        }
        bundle.putString("chat_game_type", C1842380xw1.LIZ(lSafeToLong));
        bundle.putString("enter_time", String.valueOf(System.currentTimeMillis()));
        long jLongValue = -1;
        if (Intrinsics.areEqual(panelType, IMTargetGroupPanelType.SELECT_GROUP.getValue())) {
            EnterRelationParams.V2.getClass();
            EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(50, null);
            builderLIZ.setEnterMethod(enterMethod);
            builderLIZ.LIZ.F = enterFrom;
            boolean zAreEqual = Intrinsics.areEqual(bool, Boolean.TRUE);
            EnterRelationParams enterRelationParams = builderLIZ.LIZ;
            enterRelationParams.P2 = zAreEqual;
            enterRelationParams.f10896t = z;
            enterRelationParams.f10894Y = 0;
            builderLIZ.LIZLLL(bundle);
            EnterRelationParams enterRelationParams2 = builderLIZ.LIZ;
            enterRelationParams2.r = true;
            enterRelationParams2.s = false;
            enterRelationParams2.b2 = 0;
            if (lSafeToLong != null) {
                jLongValue = lSafeToLong.longValue();
            }
            EnterRelationParams enterRelationParams3 = builderLIZ.LIZ;
            enterRelationParams3.M = jLongValue;
            enterRelationParams3.V = new Callback<C1842280xvr>() { // from class: X.0xxY
                @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                public final void run(C1842280xvr c1842280xvr) {
                    Integer numValueOf;
                    String strLIZ;
                    String strLIZ2;
                    String string;
                    C1842280xvr c1842280xvr2 = c1842280xvr;
                    Function3<String, String, Integer, Unit> function3 = callback;
                    if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SELECT_GROUP, status = ");
                        Integer numValueOf2 = null;
                        if (c1842280xvr2 != null) {
                            numValueOf = Integer.valueOf(c1842280xvr2.LIZ);
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        sb2.append(", cid = ");
                        if (c1842280xvr2 != null) {
                            strLIZ = c1842280xvr2.LIZ();
                        } else {
                            strLIZ = null;
                        }
                        sb2.append(strLIZ);
                        IMLog.i("pitaya_ImPanelUtils", StringBuilderCache.release(sb2));
                        if (c1842280xvr2 != null) {
                            strLIZ2 = c1842280xvr2.LIZ();
                            string = c1842280xvr2.LIZIZ.getString("conversation_short_id");
                            numValueOf2 = Integer.valueOf(c1842280xvr2.LIZ);
                        } else {
                            strLIZ2 = null;
                            string = null;
                        }
                        function3.invoke(strLIZ2, string, numValueOf2);
                        return;
                    }
                    Task.call(new ACallableS129S0200000_36(c1842280xvr2, function3, 0), Task.UI_THREAD_EXECUTOR);
                }
            };
            if (num2 != null && num2.intValue() > 0) {
                builderLIZ.LIZ.P = num2.intValue();
            }
            if (fixedBtnText != null && fixedBtnText.length() != 0) {
                Intrinsics.checkNotNullParameter(fixedBtnText, "fixedBtnText");
                builderLIZ.LIZ.g1 = fixedBtnText;
            }
            if (createGroupTitle != null && createGroupTitle.length() != 0) {
                Intrinsics.checkNotNullParameter(createGroupTitle, "createGroupTitle");
                builderLIZ.LIZ.p1 = createGroupTitle;
            }
            IMInternalProxy.get().getContactSelectPanelService().enterChooseContact(activity, builderLIZ.LIZ);
            return;
        }
        if (Intrinsics.areEqual(panelType, IMTargetGroupPanelType.CREATE_GROUP.getValue())) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            List<Long> listLIZ = IMInternalProxy.get().getContactService().LIZ();
            if (listLIZ != null) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                Iterator<T> it = listLIZ.iterator();
                while (it.hasNext()) {
                    arrayList3.add(String.valueOf(((Number) it.next()).longValue()));
                }
                arrayList2.addAll(arrayList3);
            }
            if (strArr != null && strArr.length != 0) {
                arrayList = new ArrayList<>();
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, strArr);
            } else {
                arrayList = new ArrayList<>();
            }
            EnterRelationParams.V2.getClass();
            EnterRelationParams.Builder builderLIZ2 = EnterRelationParams.Companion.LIZ(53, null);
            builderLIZ2.LIZ.f = true;
            builderLIZ2.setEnterMethod(enterMethod);
            EnterRelationParams enterRelationParams4 = builderLIZ2.LIZ;
            enterRelationParams4.F = enterFrom;
            enterRelationParams4.s = false;
            enterRelationParams4.f10894Y = 0;
            if (lSafeToLong != null) {
                jLongValue = lSafeToLong.longValue();
            }
            builderLIZ2.LIZ.M = jLongValue;
            EnterRelationParams enterRelationParams5 = builderLIZ2.LIZ;
            enterRelationParams5.getClass();
            enterRelationParams5.g2 = arrayList2;
            EnterRelationParams enterRelationParams6 = builderLIZ2.LIZ;
            enterRelationParams6.getClass();
            enterRelationParams6.p2 = arrayList;
            EnterRelationParams enterRelationParams7 = builderLIZ2.LIZ;
            enterRelationParams7.b2 = 0;
            enterRelationParams7.V = new Callback<C1842280xvr>() { // from class: X.0xxX
                @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                public final void run(C1842280xvr c1842280xvr) {
                    Integer numValueOf;
                    String strLIZ;
                    String strLIZ2;
                    String string;
                    C1842280xvr c1842280xvr2 = c1842280xvr;
                    Function3<String, String, Integer, Unit> function3 = callback;
                    if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                        IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_PANEL_ROUTE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("HlgPanelUtils, CREATE_GROUP, status = ");
                        Integer numValueOf2 = null;
                        if (c1842280xvr2 != null) {
                            numValueOf = Integer.valueOf(c1842280xvr2.LIZ);
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        sb2.append(", cid = ");
                        if (c1842280xvr2 != null) {
                            strLIZ = c1842280xvr2.LIZ();
                        } else {
                            strLIZ = null;
                        }
                        sb2.append(strLIZ);
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                        if (c1842280xvr2 != null) {
                            strLIZ2 = c1842280xvr2.LIZ();
                            string = c1842280xvr2.LIZIZ.getString("conversation_short_id");
                            numValueOf2 = Integer.valueOf(c1842280xvr2.LIZ);
                        } else {
                            strLIZ2 = null;
                            string = null;
                        }
                        function3.invoke(strLIZ2, string, numValueOf2);
                        return;
                    }
                    Task.call(new ACallableS129S0200000_36(c1842280xvr2, function3, 1), Task.UI_THREAD_EXECUTOR);
                }
            };
            if (num2 != null && num2.intValue() > 0) {
                builderLIZ2.LIZ.P = num2.intValue();
            }
            IMInternalProxy.get().getContactSelectPanelService().enterChooseContact(activity, builderLIZ2.LIZ);
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_from", enterFrom);
            c1849320y7D.LJJIFFI("enter_method", enterMethod);
            Set<String> setKeySet = bundle.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
            for (String str2 : setKeySet) {
                Intrinsics.checkNotNull(str2);
                c1849320y7D.LJI(bundle.get(str2), str2);
            }
            C1866710yZG.LJFF("create_group_panel_show", c1849320y7D.builder());
            return;
        }
        if (!Intrinsics.areEqual(panelType, IMTargetGroupPanelType.F2F.getValue())) {
            return;
        }
        HashMap map = new HashMap();
        if (lSafeToLong != null) {
            map.put("task_type", String.valueOf(lSafeToLong.longValue()));
        }
        map.put("chat_game_type", C1842380xw1.LIZ(lSafeToLong));
        map.put("enter_time", String.valueOf(System.currentTimeMillis()));
        map.put("pitaya_create_group_type", "face_to_face");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        EnterF2fParams enterF2fParamsLJJJLL = platformAbility.getRelation().LJJJLL(enterFrom, enterMethod, map);
        platformAbility.getRelation().LJJLIIIJILLIZJL(callback);
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("enter_from", enterFrom);
        c0vss.LIZ.putString("login_method", enterMethod);
        c0vss.LIZ.putBoolean("force_group_create", true);
        c0vss.LIZ.putSerializable("enter_f2f_params", enterF2fParamsLJJJLL);
        c0vss.LIZ.putSerializable("ext_mob_params", map);
        platformAbility.getFriends().LJJIIZI();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//radar");
        smartRouteBuildRoute.withParam(c0vss.LIZ);
        smartRouteBuildRoute.open();
    }
}
