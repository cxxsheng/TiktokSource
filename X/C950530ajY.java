package X;

import O.O;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.dynamic.model.HTSLiveHistoryPrecipitationDetail;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAudienceData;
import com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer;
import com.bytedance.android.dynamic.utils.LiveBusinessService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceBaseConfig;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceChooseConfig;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceSettingConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ajY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950530ajY {
    public static String LIZLLL(Object obj) {
        String jSONString = JsonUtil.toJSONString(obj);
        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
        return jSONString;
    }

    public static Object LIZJ(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof HTSLiveLiveDynamicDetailsForAnchorData) {
            return ((HTSLiveLiveDynamicDetailsForAnchorData) obj).clone();
        }
        if (obj instanceof HTSLiveLiveDynamicDetailsForAudienceData) {
            return ((HTSLiveLiveDynamicDetailsForAudienceData) obj).clone();
        }
        if (obj instanceof HTSLivePaidLiveContainer) {
            return ((HTSLivePaidLiveContainer) obj).clone();
        }
        if (obj instanceof HTSLiveHistoryPrecipitationDetail) {
            return ((HTSLiveHistoryPrecipitationDetail) obj).clone();
        }
        if (!(obj instanceof C948680agZ)) {
            return null;
        }
        return ((C948680agZ) obj).clone();
    }

    public static long LJFF(String str) {
        Integer numValueOf;
        if (str != null) {
            try {
                numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.dy.ut.TypeCast", "pacol", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                throw new IllegalArgumentException(O.C("无效的颜色字符串：", str), e);
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return 4294967295L;
        }
        return 4294967295L & numValueOf.intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Map LJI(Object type, String str) {
        Integer numLIZIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        C601802Gf c601802Gf = (C601802Gf) JsonUtil.parse(str, TypeToken.getParameterized(C601802Gf.class, type).getType());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object objLIZ = null;
        if (c601802Gf != null) {
            numLIZIZ = c601802Gf.LIZIZ();
        } else {
            numLIZIZ = null;
        }
        linkedHashMap.put("status_code", numLIZIZ);
        if (c601802Gf != null) {
            objLIZ = c601802Gf.LIZ();
        }
        linkedHashMap.put("data", objLIZ);
        return linkedHashMap;
    }

    public static String LIZ(String str, Map map) {
        Uri uriBuild;
        Uri.Builder builderBuildUpon;
        Uri.Builder builderAppendQueryParameter;
        if (str != null) {
            Uri uri = Uri.parse(str);
            Set<String> queryParameterNamesSafely = SchemaUtilsKt.getQueryParameterNamesSafely(uri);
            Uri.Builder builderClearQuery = Uri.parse(str).buildUpon().clearQuery();
            if (!CollectionUtils.isEmpty(queryParameterNamesSafely) && queryParameterNamesSafely != null) {
                for (String str2 : queryParameterNamesSafely) {
                    String queryParameter = uri.getQueryParameter(str2);
                    if (!TextUtils.isEmpty(queryParameter)) {
                        if (Intrinsics.areEqual("url", str2)) {
                            if (queryParameter != null) {
                                uriBuild = Uri.parse(queryParameter);
                            } else {
                                uriBuild = null;
                            }
                            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                                if (uriBuild != null && (builderBuildUpon = uriBuild.buildUpon()) != null && (builderAppendQueryParameter = builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue())) != null) {
                                    uriBuild = builderAppendQueryParameter.build();
                                } else {
                                    uriBuild = null;
                                }
                            }
                            queryParameter = String.valueOf(uriBuild);
                        }
                        builderClearQuery.appendQueryParameter(str2, queryParameter);
                    }
                }
            }
            return builderClearQuery.toString();
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0085 A[Catch: Exception -> 0x0111, TryCatch #1 {Exception -> 0x0111, blocks: (B:3:0x001b, B:5:0x0022, B:7:0x002c, B:8:0x0035, B:22:0x007d, B:24:0x0085, B:26:0x008f, B:36:0x00ad, B:39:0x00c8, B:35:0x00a9, B:40:0x00e2, B:42:0x00e8, B:44:0x00ee, B:46:0x00f6, B:48:0x0100, B:51:0x010d, B:13:0x0046, B:16:0x0059, B:19:0x0065, B:21:0x006d), top: B:58:0x001b, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ee A[Catch: Exception -> 0x0111, TryCatch #1 {Exception -> 0x0111, blocks: (B:3:0x001b, B:5:0x0022, B:7:0x002c, B:8:0x0035, B:22:0x007d, B:24:0x0085, B:26:0x008f, B:36:0x00ad, B:39:0x00c8, B:35:0x00a9, B:40:0x00e2, B:42:0x00e8, B:44:0x00ee, B:46:0x00f6, B:48:0x0100, B:51:0x010d, B:13:0x0046, B:16:0x0059, B:19:0x0065, B:21:0x006d), top: B:58:0x001b, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(X.C948590agQ r21, android.content.Context r22) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C950530ajY.LIZIZ(X.0agQ, android.content.Context):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LJ(C0G04 params, final Function0 onSuccess, Context context) throws NumberFormatException {
        int feTrendHomePage;
        boolean z;
        String str;
        int feTrendHomePage2;
        int feTrendHomePage3;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNull(context);
        Intrinsics.checkNotNullParameter(context, "context");
        IAnnouncementService iAnnouncementService = (IAnnouncementService) ServiceManager.getService(IAnnouncementService.class);
        String str2 = params.LIZ;
        if (str2 != null) {
            String str3 = "";
            boolean z2 = false;
            switch (str2.hashCode()) {
                case -1352294148:
                    if (str2.equals("create")) {
                        IAnnouncementService iAnnouncementService2 = (IAnnouncementService) ServiceManager.LJIIJ(IAnnouncementService.class);
                        Integer num = params.LJ;
                        if (num != null) {
                            feTrendHomePage = num.intValue();
                        } else {
                            feTrendHomePage = OpenAnnounceBaseConfig.LIZLLL.getFeTrendHomePage();
                        }
                        iAnnouncementService2.openAnnouncementCreateDialogOpt(new OpenAnnounceSettingConfig(context, feTrendHomePage, new AnonymousClass1890() { // from class: X.0ajd
                            @Override // X.AnonymousClass1890
                            public final void LIZ() {
                            }

                            @Override // X.AnonymousClass1890
                            public final void LIZIZ() {
                            }

                            @Override // X.AnonymousClass1890
                            public final void LIZJ(IAnnouncementService.CloseAction closeAction) {
                                Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                            }

                            @Override // X.AnonymousClass1890
                            public final void LIZLLL(Map<String, String> returnsInfo) {
                                Intrinsics.checkNotNullParameter(returnsInfo, "returnsInfo");
                            }

                            @Override // X.AnonymousClass1890
                            public final void LJFF(IAnnouncementService.CloseAction closeAction) {
                                Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                            }

                            @Override // X.AnonymousClass1890
                            public final void LJI(IAnnouncementService.CloseAction closeAction) {
                                Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                            }

                            @Override // X.AnonymousClass1890
                            public final void LJ(IAnnouncementService.CloseAction closeAction) {
                                Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                                if (closeAction.equals(IAnnouncementService.CloseAction.CREATE_SUCCESS)) {
                                    LiveBusinessService.LJII("", true);
                                    onSuccess.invoke();
                                }
                            }
                        }, null, null, false, false, null, 232));
                        break;
                    }
                    break;
                case -347231239:
                    if (str2.equals("switchView")) {
                        Intrinsics.checkNotNull(iAnnouncementService);
                        if (iAnnouncementService.enable()) {
                            Integer num2 = params.LIZJ;
                            if (num2 != null && num2.intValue() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            String str4 = params.LIZIZ;
                            if (str4 != null) {
                                str3 = str4;
                            }
                            Integer num3 = params.LIZLLL;
                            if (num3 != null && num3.intValue() == 1) {
                                z2 = true;
                            }
                            iAnnouncementService.openAnnouncementSettingDialog(context, z, false, str3, "center", z2, new InterfaceC1488050oiW() { // from class: X.0aka
                                @Override // X.InterfaceC1488050oiW
                                public final void LIZIZ() {
                                }

                                @Override // X.InterfaceC1488050oiW
                                public final void onDismiss() {
                                }

                                /* JADX WARN: Removed duplicated region for block: B:11:0x0016 A[PHI: r2
                                  0x0016: PHI (r2v2 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:7:0x000a, B:5:0x0006] A[DONT_GENERATE, DONT_INLINE]] */
                                @Override // X.InterfaceC1488050oiW
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void LIZ(boolean r4, com.bytedance.android.livesdk.announce.AnnouncementInfo r5, X.C182W r6) {
                                    /*
                                        r3 = this;
                                        if (r4 == 0) goto L15
                                        if (r5 == 0) goto L8
                                        java.lang.String r2 = r5.content
                                        if (r2 != 0) goto L16
                                    L8:
                                        java.lang.String r2 = ""
                                        if (r5 != 0) goto L16
                                        r0 = 0
                                    Ld:
                                        com.bytedance.android.dynamic.utils.LiveBusinessService.LJII(r2, r0)
                                        kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1
                                        r0.invoke()
                                    L15:
                                        return
                                    L16:
                                        java.lang.Boolean r1 = r5.switchStatus
                                        java.lang.Boolean r0 = java.lang.Boolean.TRUE
                                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                                        goto Ld
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C951170aka.LIZ(boolean, com.bytedance.android.livesdk.announce.AnnouncementInfo, X.182W):void");
                                }
                            });
                            break;
                        } else {
                            ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).openForenoticeDialog(context, false, true, null, new InterfaceC1448630ngw() { // from class: X.0ajf
                                @Override // X.InterfaceC1448630ngw
                                public final void onCancel() {
                                    onSuccess.invoke();
                                }

                                @Override // X.InterfaceC1448630ngw
                                public final void LIZIZ(ScheduledSettingInfo scheduledInfo) {
                                    Intrinsics.checkNotNullParameter(scheduledInfo, "scheduledInfo");
                                    onSuccess.invoke();
                                }

                                @Override // X.InterfaceC1448630ngw
                                public final void LIZ(ScheduledSettingInfo scheduledInfo) {
                                    Intrinsics.checkNotNullParameter(scheduledInfo, "scheduledInfo");
                                    String scheduledTimeWords = scheduledInfo.getScheduledTimeWords();
                                    if (scheduledTimeWords == null) {
                                        scheduledTimeWords = "";
                                    }
                                    LiveBusinessService.LJII(scheduledTimeWords, scheduledInfo.getMasterSwitch());
                                }
                            }, 1, params.LIZIZ);
                            break;
                        }
                    }
                    break;
                case -122153707:
                    if (str2.equals("settingView")) {
                        Intrinsics.checkNotNull(iAnnouncementService);
                        if (iAnnouncementService.enable()) {
                            Integer num4 = params.LIZJ;
                            if (num4 != null && num4.intValue() == 1) {
                                z2 = true;
                            }
                            String str5 = params.LIZIZ;
                            if (str5 != null) {
                                str3 = str5;
                            }
                            iAnnouncementService.openAnnouncementSettingDialog(context, z2, false, "", str3, false, new InterfaceC1488050oiW() { // from class: X.0akb
                                @Override // X.InterfaceC1488050oiW
                                public final void LIZIZ() {
                                }

                                @Override // X.InterfaceC1488050oiW
                                public final void onDismiss() {
                                }

                                /* JADX WARN: Removed duplicated region for block: B:11:0x0016 A[PHI: r2
                                  0x0016: PHI (r2v2 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:7:0x000a, B:5:0x0006] A[DONT_GENERATE, DONT_INLINE]] */
                                @Override // X.InterfaceC1488050oiW
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void LIZ(boolean r4, com.bytedance.android.livesdk.announce.AnnouncementInfo r5, X.C182W r6) {
                                    /*
                                        r3 = this;
                                        if (r4 == 0) goto L15
                                        if (r5 == 0) goto L8
                                        java.lang.String r2 = r5.content
                                        if (r2 != 0) goto L16
                                    L8:
                                        java.lang.String r2 = ""
                                        if (r5 != 0) goto L16
                                        r0 = 0
                                    Ld:
                                        com.bytedance.android.dynamic.utils.LiveBusinessService.LJII(r2, r0)
                                        kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1
                                        r0.invoke()
                                    L15:
                                        return
                                    L16:
                                        java.lang.Boolean r1 = r5.switchStatus
                                        java.lang.Boolean r0 = java.lang.Boolean.TRUE
                                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                                        goto Ld
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C951180akb.LIZ(boolean, com.bytedance.android.livesdk.announce.AnnouncementInfo, X.182W):void");
                                }
                            });
                            break;
                        } else {
                            ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).openForenoticeDialog(context, false, false, null, new InterfaceC1448630ngw() { // from class: X.0ajg
                                @Override // X.InterfaceC1448630ngw
                                public final void onCancel() {
                                    onSuccess.invoke();
                                }

                                @Override // X.InterfaceC1448630ngw
                                public final void LIZIZ(ScheduledSettingInfo scheduledInfo) {
                                    Intrinsics.checkNotNullParameter(scheduledInfo, "scheduledInfo");
                                    onSuccess.invoke();
                                }

                                @Override // X.InterfaceC1448630ngw
                                public final void LIZ(ScheduledSettingInfo scheduledInfo) {
                                    Intrinsics.checkNotNullParameter(scheduledInfo, "scheduledInfo");
                                    String scheduledTimeWords = scheduledInfo.getScheduledTimeWords();
                                    if (scheduledTimeWords == null) {
                                        scheduledTimeWords = "";
                                    }
                                    LiveBusinessService.LJII(scheduledTimeWords, scheduledInfo.getMasterSwitch());
                                }
                            }, 1, params.LIZIZ);
                            break;
                        }
                    }
                    break;
                case -121879484:
                    if (str2.equals("setting_opt")) {
                        Map<String, String> map = params.LJFF;
                        if (map != null && (str = map.get(LiveBusinessService.d)) != null) {
                            try {
                                long j = Long.parseLong(str);
                                if (j != 0) {
                                    IAnnouncementService iAnnouncementService3 = (IAnnouncementService) ServiceManager.LJIIJ(IAnnouncementService.class);
                                    Integer num5 = params.LJ;
                                    if (num5 != null) {
                                        feTrendHomePage2 = num5.intValue();
                                    } else {
                                        feTrendHomePage2 = OpenAnnounceBaseConfig.LIZLLL.getFeTrendHomePage();
                                    }
                                    iAnnouncementService3.openAnnouncementCreateDialogOpt(new OpenAnnounceSettingConfig(context, feTrendHomePage2, new AnonymousClass1890() { // from class: X.0aje
                                        @Override // X.AnonymousClass1890
                                        public final void LIZ() {
                                        }

                                        @Override // X.AnonymousClass1890
                                        public final void LIZIZ() {
                                        }

                                        @Override // X.AnonymousClass1890
                                        public final void LIZJ(IAnnouncementService.CloseAction closeAction) {
                                            Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                                        }

                                        @Override // X.AnonymousClass1890
                                        public final void LIZLLL(Map<String, String> returnsInfo) {
                                            Intrinsics.checkNotNullParameter(returnsInfo, "returnsInfo");
                                        }

                                        @Override // X.AnonymousClass1890
                                        public final void LJFF(IAnnouncementService.CloseAction closeAction) {
                                            Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                                        }

                                        @Override // X.AnonymousClass1890
                                        public final void LJI(IAnnouncementService.CloseAction closeAction) {
                                            Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                                        }

                                        @Override // X.AnonymousClass1890
                                        public final void LJ(IAnnouncementService.CloseAction closeAction) {
                                            Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                                            LiveBusinessService.LJII("", true);
                                            onSuccess.invoke();
                                        }
                                    }, null, Long.valueOf(j), false, false, null, 232));
                                    break;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.dy.ut.LiveBusinessService", "tlon", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        ToastUtil.centerToast("打开失败");
                        break;
                    }
                    break;
                case 3322014:
                    if (str2.equals("list")) {
                        IAnnouncementService iAnnouncementService4 = (IAnnouncementService) ServiceManager.LJIIJ(IAnnouncementService.class);
                        Integer num6 = params.LJ;
                        if (num6 != null) {
                            feTrendHomePage3 = num6.intValue();
                        } else {
                            feTrendHomePage3 = OpenAnnounceBaseConfig.LIZLLL.getFeTrendHomePage();
                        }
                        iAnnouncementService4.openAnnouncementChooseDialogOpt(new OpenAnnounceChooseConfig(context, feTrendHomePage3, new AnonymousClass1890() { // from class: X.0ajc
                            @Override // X.AnonymousClass1890
                            public final void LIZ() {
                            }

                            @Override // X.AnonymousClass1890
                            public final void LIZIZ() {
                            }

                            @Override // X.AnonymousClass1890
                            public final void LIZJ(IAnnouncementService.CloseAction closeAction) {
                                Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                            }

                            @Override // X.AnonymousClass1890
                            public final void LIZLLL(Map<String, String> returnsInfo) {
                                Intrinsics.checkNotNullParameter(returnsInfo, "returnsInfo");
                            }

                            @Override // X.AnonymousClass1890
                            public final void LJFF(IAnnouncementService.CloseAction closeAction) {
                                Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                            }

                            @Override // X.AnonymousClass1890
                            public final void LJI(IAnnouncementService.CloseAction closeAction) {
                                Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                            }

                            @Override // X.AnonymousClass1890
                            public final void LJ(IAnnouncementService.CloseAction closeAction) {
                                Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                                LiveBusinessService.LJII("", true);
                                onSuccess.invoke();
                            }
                        }, null, null, null, null, null, CameraPositionSearchWaitTime.DEFAULT));
                        break;
                    }
                    break;
            }
        }
    }
}
