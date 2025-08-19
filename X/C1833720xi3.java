package X;

import Y.AConsumerS123S0100000_36;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupConfigFromServerSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPlatformConfSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupChatFeatureConf;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupChatFeatureMap;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.IMGroupChatConf;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApiDyeHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS138S1100000_13;
import kotlin.jvm.internal.ALambdaS27S1100100_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xi3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1833720xi3 {
    public static final C1833720xi3 LIZ = new C1833720xi3();
    public static final Object LIZIZ = new Object();
    public static IMGroupChatConf LIZJ;
    public static Disposable LIZLLL;

    public static IMGroupChatConf LIZIZ() {
        if (!PlatformAbility.LIZIZ.getPerfOpt().LJIIZILJ().LJIILLIIL()) {
            return LIZJ;
        }
        return LJ();
    }

    public static IMGroupChatConf LJ() {
        if (LIZJ != null) {
            IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "getGroupDynamicConfig from cache", null);
            IMGroupChatConf iMGroupChatConf = LIZJ;
            Intrinsics.checkNotNull(iMGroupChatConf);
            return iMGroupChatConf;
        }
        if (!PlatformAbility.LIZIZ.getPerfOpt().LJIIZILJ().LJIILLIIL()) {
            LJIIJ(LJII());
        } else {
            synchronized (LIZIZ) {
                if (LIZJ == null) {
                    LJIIJ(LJII());
                }
            }
        }
        return LIZJ;
    }

    public static IMGroupChatConf LJII() {
        Keva repo = Keva.getRepo("im_group_chat_conf");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0FQE.LIZ());
        sb.append("group_chat_conf");
        try {
            IMGroupChatConf iMGroupChatConf = (IMGroupChatConf) GsonUtil.LJ(IMGroupChatConf.class, repo.getString(StringBuilderCache.release(sb), ""));
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getGroupDynamicConfig from persist:");
            sb2.append(iMGroupChatConf);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            return iMGroupChatConf;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.pla.gro35", "lolocgrdycon", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "getGroupDynamicConfig from persist fail, no persist", null);
            return null;
        }
    }

    public static void LJIIIIZZ(long j) {
        Keva repo = Keva.getRepo("im_group_chat_conf");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0FQE.LIZ());
        sb.append("last_update_time");
        repo.storeLong(StringBuilderCache.release(sb), j);
    }

    public static void LJIIJ(IMGroupChatConf iMGroupChatConf) {
        if (PlatformAbility.LIZIZ.getPerfOpt().LJIIZILJ().LJIILLIIL()) {
            synchronized (LIZIZ) {
                LIZJ = iMGroupChatConf;
            }
            return;
        }
        LIZJ = iMGroupChatConf;
    }

    public static Map LIZLLL(String groupType, String featureType) {
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        Intrinsics.checkNotNullParameter(featureType, "featureType");
        GroupChatFeatureConf groupChatFeatureConfLIZJ = LIZJ(groupType, featureType);
        if (groupChatFeatureConfLIZJ != null) {
            return groupChatFeatureConfLIZJ.getExt();
        }
        return null;
    }

    public static GroupChatFeatureConf LIZJ(String groupType, String featureType) {
        Map<String, GroupChatFeatureMap> bundleMap;
        GroupChatFeatureMap groupChatFeatureMap;
        Map<String, GroupChatFeatureConf> mapLIZ;
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        Intrinsics.checkNotNullParameter(featureType, "featureType");
        IMGroupChatConf iMGroupChatConfLIZIZ = LIZIZ();
        if (iMGroupChatConfLIZIZ != null && (bundleMap = iMGroupChatConfLIZIZ.getBundleMap()) != null && (groupChatFeatureMap = bundleMap.get(groupType)) != null && (mapLIZ = groupChatFeatureMap.LIZ()) != null) {
            return mapLIZ.get(featureType);
        }
        return null;
    }

    public static boolean LJFF(String conversationId, String featureType) {
        int value;
        List<Integer> showList;
        Member member;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(featureType, "featureType");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII != null && (member = conversationLJII.getMember()) != null) {
            value = member.getRole();
        } else {
            value = GroupRole.ORDINARY.getValue();
        }
        GroupChatFeatureConf groupChatFeatureConfLIZJ = LIZJ(ConversationExtKt.LJJLIIJ(conversationLJII), featureType);
        if (groupChatFeatureConfLIZJ != null && (showList = groupChatFeatureConfLIZJ.getShowList()) != null) {
            return showList.contains(Integer.valueOf(value));
        }
        return false;
    }

    public static void LIZ(boolean z, String str, Function0 function0, Function1 function1) {
        Disposable disposable;
        Disposable disposable2 = LIZLLL;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = LIZLLL) != null) {
            disposable.dispose();
        }
        LIZLLL = CommonNetApiUtil.LIZ.requestGroupDynamicConf(ImApiDyeHelper.LIZ(z), true, ImGroupConfigFromServerSetting.LIZ()).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS27S1100100_36(str, (String) System.currentTimeMillis(), (long) function0, (Function0<Unit>) 1), 41), new AConsumerS123S0100000_36((Function1) new ALambdaS138S1100000_13(function1, (Function1<? super Throwable, Unit>) str, (String) 27), 41));
    }

    public static void LJIIIZ(final boolean z, final String from, final Function0 function0, final Function1 function1) {
        boolean z2;
        Map<String, GroupChatFeatureMap> bundleMap;
        Intrinsics.checkNotNullParameter(from, "from");
        if (!C568800MCl.LJ()) {
            return;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getPerfOpt().LJIIZILJ().LJIILLIIL() && TextUtils.equals(from, "coldLaunch")) {
            z2 = true;
        } else {
            IMGroupChatConf iMGroupChatConfLJ = LJ();
            if (iMGroupChatConfLJ != null && (bundleMap = iMGroupChatConfLJ.getBundleMap()) != null) {
                z2 = !bundleMap.isEmpty();
            } else {
                z2 = false;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva repo = Keva.getRepo("im_group_chat_conf");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0FQE.LIZ());
        sb.append("last_update_time");
        long j = jCurrentTimeMillis - repo.getLong(StringBuilderCache.release(sb), 0L);
        if (Intrinsics.areEqual(from, "coldLaunch")) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("requestGroupDynamicConfig, time passed: ");
            sb2.append(j);
            sb2.append(", gap is :");
            sb2.append(ImPlatformConfSettings.LIZ().getGlobalConfInterval());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_SETTING;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("time passed: ");
        sb3.append(j);
        sb3.append(", gap is :");
        sb3.append(ImPlatformConfSettings.LIZ().getGlobalConfInterval());
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
        if (z2 && j < ImPlatformConfSettings.LIZ().getGlobalConfInterval()) {
            IMLog2.LJIIJ(iMModuleTag2, "requestGroupDynamicConfig , still available, no need request", null);
            if (platformAbility.getPerfOpt().LJIIZILJ().LJJIIJZLJL() && TextUtils.equals(from, "coldLaunch")) {
                platformAbility.getPerfOpt().LJIIZILJ().LJIILIIL(new Runnable() { // from class: X.0xi6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1833720xi3.LJ();
                    }
                });
            }
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        IMLog2.LJIIJ(iMModuleTag2, "requestGroupDynamicConfig(): config invalid", null);
        if (platformAbility.getAccount().hasInitialized()) {
            LIZ(z, from, function0, function1);
        } else {
            platformAbility.getAccount().LJIILJJIL(new InterfaceC19388810mZ() { // from class: X.0xi4
                @Override // X.InterfaceC19388810mZ
                public final void onInitComplete() {
                    C1833720xi3.LIZ(z, from, function0, function1);
                    PlatformAbility.LIZIZ.getAccount().LJIILL(this);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0092 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c A[PHI: r3
      0x001c: PHI (r3v2 int) = (r3v0 int), (r3v3 int) binds: [B:32:0x008d, B:8:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJI(java.lang.String r7, com.bytedance.im.core.model.Conversation r8, int r9, kotlin.jvm.functions.Function1 r10, kotlin.jvm.functions.Function0 r11) {
        /*
            java.lang.String r0 = "featureType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "localConfigFunc"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            if (r8 == 0) goto L8c
            com.bytedance.im.core.model.Member r0 = r8.getMember()
            if (r0 == 0) goto L8c
            int r3 = r0.getRole()
        L16:
            java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJLIIIJLLLLLLLZ(r8)
            if (r1 != 0) goto L1e
        L1c:
            java.lang.String r1 = "0"
        L1e:
            com.ss.android.ugc.aweme.im.sdk.chat.platform.IMGroupChatConf r0 = LIZIZ()
            r2 = 0
            if (r0 == 0) goto L89
            java.util.Map r0 = r0.getBundleMap()
            if (r0 == 0) goto L89
            java.lang.Object r0 = r0.get(r1)
            com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupChatFeatureMap r0 = (com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupChatFeatureMap) r0
            if (r0 == 0) goto L89
            java.util.Map r5 = r0.LIZ()
            if (r5 == 0) goto L8a
            java.lang.Object r4 = r5.get(r7)
            com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupChatFeatureConf r4 = (com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupChatFeatureConf) r4
        L3f:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_SETTING
            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "judge by Dynamic Conf,feature = "
            r6.append(r0)
            r6.append(r7)
            java.lang.String r0 = ", conversationID = "
            r6.append(r0)
            if (r8 == 0) goto L87
            java.lang.String r0 = r8.getConversationId()
        L58:
            r6.append(r0)
            java.lang.String r0 = ",actionType = "
            r6.append(r0)
            r6.append(r9)
            java.lang.String r0 = ",role = "
            r6.append(r0)
            r6.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r6)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r2)
            r2 = 1
            r1 = 0
            if (r5 == 0) goto L90
            boolean r0 = r5.isEmpty()
            if (r0 != r2) goto L90
            java.lang.Object r0 = r11.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
        L87:
            r0 = r2
            goto L58
        L89:
            r5 = r2
        L8a:
            r4 = r2
            goto L3f
        L8c:
            r3 = -1
            if (r8 == 0) goto L1c
            goto L16
        L90:
            if (r4 != 0) goto L93
            return r1
        L93:
            if (r9 == 0) goto Lc7
            if (r9 == r2) goto Lb6
            r0 = 2
            if (r9 == r0) goto La5
            java.lang.Object r0 = r11.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r2 = r0.booleanValue()
            return r2
        La5:
            if (r10 == 0) goto Ld8
            java.util.Map r0 = r4.getExt()
            java.lang.Object r0 = r10.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r2 = r0.booleanValue()
            return r2
        Lb6:
            java.util.List r1 = r4.getEditList()
            if (r1 == 0) goto Ld8
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            boolean r0 = r1.contains(r0)
            if (r0 != r2) goto Ld8
            return r2
        Lc7:
            java.util.List r1 = r4.getShowList()
            if (r1 == 0) goto Ld8
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            boolean r0 = r1.contains(r0)
            if (r0 != r2) goto Ld8
            return r2
        Ld8:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1833720xi3.LJI(java.lang.String, com.bytedance.im.core.model.Conversation, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0):boolean");
    }
}
