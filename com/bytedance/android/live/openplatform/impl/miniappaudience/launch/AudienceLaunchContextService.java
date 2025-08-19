package com.bytedance.android.live.openplatform.impl.miniappaudience.launch;

import X.AbstractC1461890o2K;
import X.AbstractC1468530oD2;
import X.AbstractC1469590oEk;
import X.AbstractC1525340pgf;
import X.C1461940o2P;
import X.C1465340o7t;
import X.C1468550oD4;
import X.C1468580oD7;
import X.C1469600oEl;
import X.C1469660oEr;
import X.C1469690oEu;
import X.C1469720oEx;
import X.C1469740oEz;
import X.C1469750oF0;
import X.C1469760oF1;
import X.C1469780oF3;
import X.C1469850oFA;
import X.C1469960oFL;
import X.C1621630sBy;
import X.C23532093v;
import X.C268930AZc;
import X.C902530ZMa;
import X.InterfaceC1162704Zy;
import X.InterfaceC1485280oe3;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.openplatform.api.constant.LaunchParamConstant$Scene;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniAppSource;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductJumpSetting;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.api.utils.OpenPlatformHostInfoPresenter;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.utils.KtExtensionKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS97S1300000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class AudienceLaunchContextService extends AbstractC1469590oEk {
    public static final C1469780oF3 Companion = new Object() { // from class: X.0oF3
    };

    private final Map<String, String> getQueryExtra() {
        Map<String, String> mapEmptyMap;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        if (c1469760oF1LIZ == null || (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (mapEmptyMap = value.h) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        return linkedHashMap;
    }

    private final ShelfCardInfo getExplainCardInfo() {
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        List<ShelfCardInfo> list;
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        ShelfCardInfo shelfCardInfo = null;
        if (c1469760oF1LIZ == null || (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (list = value.b) == null) {
            return null;
        }
        ListIterator<ShelfCardInfo> listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            ShelfCardInfo shelfCardInfoPrevious = listIterator.previous();
            if (shelfCardInfoPrevious.getStatus() == 1) {
                shelfCardInfo = shelfCardInfoPrevious;
                break;
            }
        }
        return shelfCardInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getExplainCardSchema() {
        /*
            r4 = this;
            com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo r3 = r4.getExplainCardInfo()
            X.0ZMa r0 = X.C902530ZMa.LIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.Integer r1 = (java.lang.Integer) r1
            r2 = 1
            if (r1 == 0) goto L54
            int r0 = r1.intValue()
            if (r0 == r2) goto L3f
            int r1 = r1.intValue()
            r0 = 2
            if (r1 != r0) goto L54
            X.0oF0 r0 = X.C1469760oF1.j
            r0.getClass()
            X.0oF1 r0 = X.C1469750oF0.LIZ()
            if (r0 == 0) goto L54
            X.04Zy r0 = r0.Zk1()
            if (r0 == 0) goto L54
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo r0 = (com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo) r0
            if (r0 == 0) goto L54
            java.util.List<com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo> r0 = r0.b
            if (r0 == 0) goto L54
            int r0 = r0.size()
            if (r0 <= r2) goto L54
        L3f:
            if (r3 == 0) goto L5c
            com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo r0 = r3.getProductInfo()
            if (r0 == 0) goto L56
            com.bytedance.android.live.openplatform.api.model.shelf.ProductJumpSetting r0 = r0.i
            if (r0 == 0) goto L56
            boolean r0 = r0.a
            if (r0 != r2) goto L56
            java.lang.String r0 = r4.getOtherPageSchema(r3)
        L53:
            return r0
        L54:
            if (r3 == 0) goto L5c
        L56:
            java.lang.String r0 = r3.getSchema()
            if (r0 != 0) goto L53
        L5c:
            java.lang.String r0 = ""
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.miniappaudience.launch.AudienceLaunchContextService.getExplainCardSchema():java.lang.String");
    }

    private final Map<String, String> getBdpLogExtra() {
        String str;
        String str2;
        String str3;
        InterfaceC1162704Zy<C23532093v> interfaceC1162704ZyAl1;
        C23532093v value;
        Map<String, String> mapLIZIZ;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value2;
        ShelfMicroAppInfo shelfMicroAppInfo;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk12;
        ShelfInfo value3;
        ShelfMicroAppInfo shelfMicroAppInfo2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1469660oEr.LJ(getOpenPlatformContext().g, linkedHashMap);
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        String str4 = "";
        if (c1469760oF1LIZ == null || (interfaceC1162704ZyZk12 = c1469760oF1LIZ.Zk1()) == null || (value3 = interfaceC1162704ZyZk12.getValue()) == null || (shelfMicroAppInfo2 = value3.a) == null || (str = shelfMicroAppInfo2.a) == null) {
            str = "";
        }
        linkedHashMap.put("program_id", str);
        C1469760oF1 c1469760oF1LIZ2 = C1469750oF0.LIZ();
        if (c1469760oF1LIZ2 == null || (interfaceC1162704ZyZk1 = c1469760oF1LIZ2.Zk1()) == null || (value2 = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value2.a) == null || (str2 = shelfMicroAppInfo.b) == null) {
            str2 = "";
        }
        linkedHashMap.put("program_name", str2);
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAudienceLinkEngineOn()) {
            str3 = "guest";
        } else {
            str3 = "audience";
        }
        linkedHashMap.put("projection_user_type", str3);
        String adId = LiveAdLog.inst().getAdId();
        if (adId == null) {
            adId = "";
        }
        linkedHashMap.put("ad_id", adId);
        String creativeId = LiveAdLog.inst().getCreativeId();
        if (creativeId == null) {
            creativeId = "";
        }
        linkedHashMap.put("cid", creativeId);
        String logExtra = LiveAdLog.inst().getLogExtra();
        if (logExtra != null) {
            str4 = logExtra;
        }
        linkedHashMap.put("log_extra", str4);
        C1469760oF1 c1469760oF1LIZ3 = C1469750oF0.LIZ();
        if (c1469760oF1LIZ3 != null && (interfaceC1162704ZyAl1 = c1469760oF1LIZ3.al1()) != null && (value = interfaceC1162704ZyAl1.getValue()) != null && (mapLIZIZ = value.LIZIZ()) != null) {
            linkedHashMap.putAll(mapLIZIZ);
        }
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceLaunchContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }

    private final boolean isShelf(MountedMiniAppSource mountedMiniAppSource) {
        int i = C1469850oFA.LIZ[mountedMiniAppSource.ordinal()];
        if (i != 2 && i != 7 && i != 8) {
            return false;
        }
        return true;
    }

    public final String getLaunchSchema(MountedMiniAppSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return getLaunchSchema(getMountedMiniAppSchema(source, null), getMiniAppLaunchParams(getMountedMiniAppSchema(source, null), source, null, MapsKt__MapsKt.emptyMap()));
    }

    private final String getShelfPageCardActionButtonSchema(ShelfCardInfo shelfCardInfo) {
        ProductInfo productInfo;
        ProductJumpSetting productJumpSetting;
        Integer value = C902530ZMa.LIZ.getValue();
        if (shelfCardInfo != null && (productInfo = shelfCardInfo.getProductInfo()) != null && (productJumpSetting = productInfo.i) != null && productJumpSetting.a && value != null && (value.intValue() == 1 || value.intValue() == 2)) {
            return getOtherPageSchema(shelfCardInfo);
        }
        return getShelfPageCardSchema(shelfCardInfo, "view");
    }

    public final String getLaunchSchema(ShelfCardInfo cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        MountedMiniAppSource mountedMiniAppSource = MountedMiniAppSource.ShelfPageCard;
        return getLaunchSchema(getMountedMiniAppSchema(mountedMiniAppSource, cardInfo), getMiniAppLaunchParams(getMountedMiniAppSchema(mountedMiniAppSource, cardInfo), mountedMiniAppSource, cardInfo, MapsKt__MapsKt.emptyMap()));
    }

    private final void openMiniAppWithLogin(Function0<Unit> function0) {
        if (!((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
            InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
            Context context = getOpenPlatformContext().b;
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setMsg(C1621630sBy.LJJIII(R.string.__res_0x7f11946d));
            builder.setSource("open_platform");
            builder.setFromType(-1);
            Disposable disposableSubscribe = interfaceC1485280oe3User.login(context, builder.build()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(function0, (Function0<Unit>) 949), 412), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(221), 412));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            autoDispose(disposableSubscribe);
            return;
        }
        function0.invoke();
    }

    public final void openMiniApp(String location) {
        Intrinsics.checkNotNullParameter(location, "location");
        MountedMiniAppSource mountedMiniAppSource = MountedMiniAppSource.ToolbarDirectMicroApp;
        String mountedMiniAppSchema = getMountedMiniAppSchema(mountedMiniAppSource, null);
        C1469600oEl miniAppLaunchParams = getMiniAppLaunchParams(getMountedMiniAppSchema(mountedMiniAppSource, null), mountedMiniAppSource, null, MapsKt__MapsKt.emptyMap());
        miniAppLaunchParams.getClass();
        miniAppLaunchParams.LIZJ = location;
        miniAppLaunchParams.LIZLLL = "";
        miniAppLaunchParams.LJ = "";
        miniAppLaunchParams.LJFF = "";
        AbstractC1469590oEk.openMiniApp$default(this, mountedMiniAppSchema, miniAppLaunchParams, null, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003c A[PHI: r1
      0x003c: PHI (r1v14 java.lang.String) = (r1v1 java.lang.String), (r1v15 java.lang.String) binds: [B:25:0x003a, B:23:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0040 A[PHI: r1
      0x0040: PHI (r1v13 java.lang.String) = (r1v1 java.lang.String), (r1v14 java.lang.String) binds: [B:25:0x003a, B:27:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getOtherPageSchema(com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo r7) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.miniappaudience.launch.AudienceLaunchContextService.getOtherPageSchema(com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo):java.lang.String");
    }

    public final void openMiniApp(MountedMiniAppSource source, Map<String, String> bdpLogExtra) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(bdpLogExtra, "bdpLogExtra");
        AbstractC1469590oEk.openMiniApp$default(this, getMountedMiniAppSchema(source, null), getMiniAppLaunchParams(getMountedMiniAppSchema(source, null), source, null, bdpLogExtra), null, 4, null);
    }

    public final void openMiniApp(MountedMiniAppSource source, ShelfCardInfo cardInfo) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        AbstractC1469590oEk.openMiniApp$default(this, getMountedMiniAppSchema(source, cardInfo), getMiniAppLaunchParams(getMountedMiniAppSchema(source, cardInfo), source, cardInfo, MapsKt__MapsKt.emptyMap()), null, 4, null);
    }

    private final boolean isDirectPay(ShelfCardInfo shelfCardInfo, MountedMiniAppSource mountedMiniAppSource) {
        ProductInfo productInfo;
        ProductJumpSetting productJumpSetting;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        List<ShelfCardInfo> list;
        ProductInfo productInfo2;
        ProductJumpSetting productJumpSetting2;
        Integer value2 = C902530ZMa.LIZ.getValue();
        int i = C1469850oFA.LIZ[mountedMiniAppSource.ordinal()];
        if (i != 5) {
            if (i != 8 || shelfCardInfo == null || (productInfo2 = shelfCardInfo.getProductInfo()) == null || (productJumpSetting2 = productInfo2.i) == null || !productJumpSetting2.a || value2 == null) {
                return false;
            }
            if (value2.intValue() != 1 && value2.intValue() != 2) {
                return false;
            }
        } else {
            if (value2 == null) {
                return false;
            }
            if (value2.intValue() != 1) {
                if (value2.intValue() != 2) {
                    return false;
                }
                C1469760oF1.j.getClass();
                C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
                if (c1469760oF1LIZ == null || (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (list = value.b) == null || list.size() <= 1) {
                    return false;
                }
            }
            ShelfCardInfo explainCardInfo = getExplainCardInfo();
            if (explainCardInfo == null || (productInfo = explainCardInfo.getProductInfo()) == null || (productJumpSetting = productInfo.i) == null || !productJumpSetting.a) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getMountedMiniAppSchema(com.bytedance.android.live.openplatform.api.constant.MountedMiniAppSource r5, com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo r6) {
        /*
            r4 = this;
            int[] r1 = X.C1469850oFA.LIZ
            int r0 = r5.ordinal()
            r0 = r1[r0]
            java.lang.String r3 = ""
            switch(r0) {
                case 1: goto L5d;
                case 2: goto L5d;
                case 3: goto L5d;
                case 4: goto L50;
                case 5: goto L4b;
                case 6: goto L1f;
                case 7: goto L18;
                case 8: goto L13;
                default: goto Ld;
            }
        Ld:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L13:
            java.lang.String r0 = r4.getShelfPageCardActionButtonSchema(r6)
            goto L7f
        L18:
            java.lang.String r0 = "card"
            java.lang.String r0 = r4.getShelfPageCardSchema(r6, r0)
            goto L7f
        L1f:
            X.0oF0 r0 = X.C1469760oF1.j
            r0.getClass()
            X.0oF1 r0 = X.C1469750oF0.LIZ()
            if (r0 == 0) goto L7e
            X.04Zy r0 = r0.Zk1()
            if (r0 == 0) goto L7e
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo r0 = (com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo) r0
            if (r0 == 0) goto L7e
            java.util.List<com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo> r0 = r0.b
            if (r0 == 0) goto L7e
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo r0 = (com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo) r0
            if (r0 == 0) goto L7e
            java.lang.String r0 = r0.getSchema()
            if (r0 != 0) goto L7f
            goto L7e
        L4b:
            java.lang.String r0 = r4.getExplainCardSchema()
            goto L7f
        L50:
            com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo r0 = r4.getExplainCardInfo()
            if (r0 == 0) goto L7e
            java.lang.String r0 = r0.getSchema()
            if (r0 != 0) goto L7f
            goto L7e
        L5d:
            X.0oF0 r0 = X.C1469760oF1.j
            r0.getClass()
            X.0oF1 r0 = X.C1469750oF0.LIZ()
            if (r0 == 0) goto L7e
            X.04Zy r0 = r0.Zk1()
            if (r0 == 0) goto L7e
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo r0 = (com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo) r0
            if (r0 == 0) goto L7e
            com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo r0 = r0.a
            if (r0 == 0) goto L7e
            java.lang.String r0 = r0.d
            if (r0 != 0) goto L7f
        L7e:
            r0 = r3
        L7f:
            X.0oEu r2 = new X.0oEu
            r2.<init>(r0)
            com.bytedance.android.live.openplatform.api.constant.MountedMiniAppSource r0 = com.bytedance.android.live.openplatform.api.constant.MountedMiniAppSource.ShelfPageLinkCast
            if (r5 != r0) goto Lb7
            java.lang.String r1 = "1"
        L8a:
            java.lang.String r0 = "if_shelf_projection_position"
            r2.LIZIZ(r0, r1)
            X.0o2P r0 = X.AbstractC1461890o2K.d
            r0.getClass()
            com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo r0 = X.C1461940o2P.LIZIZ()
            if (r0 == 0) goto Lb5
            java.lang.String r1 = r0.LIZIZ()
        L9e:
            java.lang.String r0 = "coexist_module"
            r2.LIZIZ(r0, r1)
            if (r6 == 0) goto La8
            r4.appendProductInfo(r6, r2)
        La8:
            com.bytedance.android.live.openplatform.api.utils.SchemaInfo r0 = r2.LIZJ()
            if (r0 == 0) goto Lba
            java.lang.String r0 = r0.LJII()
            if (r0 == 0) goto Lba
            return r0
        Lb5:
            r1 = r3
            goto L9e
        Lb7:
            java.lang.String r1 = "0"
            goto L8a
        Lba:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.miniappaudience.launch.AudienceLaunchContextService.getMountedMiniAppSchema(com.bytedance.android.live.openplatform.api.constant.MountedMiniAppSource, com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo):java.lang.String");
    }

    private final String getShelfPageCardSchema(ShelfCardInfo shelfCardInfo, String str) {
        String str2;
        String str3;
        String str4;
        String strLJII;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        List<ShelfCardInfo> list;
        ProductJumpSetting productJumpSetting;
        C902530ZMa c902530ZMa;
        Integer value2;
        Integer value3;
        if (shelfCardInfo != null && shelfCardInfo.getSchema() != null) {
            C1469690oEu c1469690oEu = new C1469690oEu(shelfCardInfo.getSchema());
            c1469690oEu.LIZIZ("click_position", str);
            ProductInfo productInfo = shelfCardInfo.getProductInfo();
            if (productInfo != null) {
                str2 = productInfo.a;
            } else {
                str2 = null;
            }
            int size = 0;
            if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                str3 = "go_purchase";
            } else {
                str3 = "view";
            }
            c1469690oEu.LIZIZ("click_icon_type", str3);
            ProductInfo productInfo2 = shelfCardInfo.getProductInfo();
            if (productInfo2 != null && (productJumpSetting = productInfo2.i) != null && productJumpSetting.a && (((value2 = (c902530ZMa = C902530ZMa.LIZ).getValue()) != null && value2.intValue() == 1) || ((value3 = c902530ZMa.getValue()) != null && value3.intValue() == 2))) {
                str4 = "confirm_payment_page";
            } else {
                str4 = "mp_page";
            }
            c1469690oEu.LIZIZ("icon_link_type", str4);
            C1469760oF1.j.getClass();
            C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
            if (c1469760oF1LIZ != null && (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (list = value.b) != null) {
                size = list.size();
            }
            c1469690oEu.LIZIZ("shelf_card_num", String.valueOf(size));
            SchemaInfo schemaInfoLIZJ = c1469690oEu.LIZJ();
            if (schemaInfoLIZJ != null && (strLJII = schemaInfoLIZJ.LJII()) != null) {
                return strLJII;
            }
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void appendProductInfo(com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo r8, X.C1469690oEu r9) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.miniappaudience.launch.AudienceLaunchContextService.appendProductInfo(com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo, X.0oEu):void");
    }

    private final Map<String, String> getCustomFieldExtra(String str, boolean z, boolean z2) throws JSONException {
        JSONObject jSONObject;
        float f;
        int i;
        String strBuildPullUrl;
        String str2;
        User owner;
        String nickName;
        User owner2;
        ImageModel avatarThumb;
        List<String> list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObject2 = SchemaInfo.LJIILL;
        SchemaInfo schemaInfoLIZ = C1469740oEz.LIZ(str);
        if (schemaInfoLIZ == null || (jSONObject = C1469740oEz.LIZIZ(schemaInfoLIZ.LIZJ("launch_config"))) == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("xscreen_config");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        if (z && OpenPlatformHostInfoPresenter.LIZ() && new SSettingKey<Boolean>() { // from class: X.0OpJ
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            f = 1.0f;
        } else {
            f = 0.7f;
        }
        if (f == 0.7f && new SSettingKey<Boolean>() { // from class: X.0Opb
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            i = 1;
        } else {
            i = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("x screen rate: ");
        sb.append(f);
        sb.append(", ");
        sb.append(i);
        C268930AZc.LIZ("AudienceLaunchContextService", StringBuilderCache.release(sb));
        KtExtensionKt.LIZLLL("rate", Float.valueOf(f), jSONObjectOptJSONObject);
        KtExtensionKt.LIZLLL("optimize_gesture", Integer.valueOf(i), jSONObjectOptJSONObject);
        KtExtensionKt.LIZLLL("second_full_screen", Integer.valueOf(i), jSONObjectOptJSONObject);
        KtExtensionKt.LIZLLL("capsule_button_type", 2, jSONObjectOptJSONObject);
        KtExtensionKt.LIZLLL("top_nav_bar", 0, jSONObjectOptJSONObject);
        KtExtensionKt.LIZLLL("top_radius", 12, jSONObjectOptJSONObject);
        if (z2) {
            jSONObjectOptJSONObject.put("capsule_button_type", 4);
        }
        jSONObject.put("xscreen_config", jSONObjectOptJSONObject);
        linkedHashMap.put("launch_config", C1469740oEz.LIZJ(jSONObject));
        JSONObject jSONObject3 = new JSONObject();
        Room room = getOpenPlatformContext().g;
        String str3 = "";
        if (room == null || (strBuildPullUrl = room.buildPullUrl()) == null) {
            strBuildPullUrl = "";
        }
        jSONObject3.put("live_url", strBuildPullUrl);
        Room room2 = getOpenPlatformContext().g;
        if (room2 == null || (owner2 = room2.getOwner()) == null || (avatarThumb = owner2.getAvatarThumb()) == null || (list = avatarThumb.mUrls) == null || !(!list.isEmpty()) || (str2 = list.get(0)) == null) {
            str2 = "";
        }
        jSONObject3.put("live_user_avatar", str2);
        Room room3 = getOpenPlatformContext().g;
        if (room3 != null && (owner = room3.getOwner()) != null && (nickName = owner.getNickName()) != null) {
            str3 = nickName;
        }
        jSONObject3.put("live_user_name", str3);
        linkedHashMap.put("live_info", C1469740oEz.LIZJ(jSONObject3));
        return linkedHashMap;
    }

    @Override // X.AbstractC1469590oEk
    public void openMiniApp(String schema, C1469600oEl launchParams, Function0<Unit> function0) {
        boolean z;
        boolean z2;
        String strLIZJ;
        String strLIZJ2;
        String strLIZJ3;
        String strLIZJ4;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(launchParams, "launchParams");
        getOpenPlatformContext().LIZIZ(C1465340o7t.class);
        if (schema.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (schema.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                JSONObject jSONObject = SchemaInfo.LJIILL;
                SchemaInfo schemaInfoLIZ = C1469740oEz.LIZ(schema);
                if (schemaInfoLIZ != null && schemaInfoLIZ.LIZIZ == SchemaInfo.Host.MICROAPP && (strLIZJ = schemaInfoLIZ.LIZJ("inspect")) != null && strLIZJ.length() != 0 && (strLIZJ2 = schemaInfoLIZ.LIZJ("ide_inspect_version")) != null && strLIZJ2.length() != 0 && (strLIZJ3 = schemaInfoLIZ.LIZJ("ide_config")) != null && strLIZJ3.length() != 0) {
                    JSONObject jSONObject2 = SchemaInfo.LJIILL;
                    SchemaInfo schemaInfoLIZ2 = C1469740oEz.LIZ(schema);
                    if (schemaInfoLIZ2 != null && (strLIZJ4 = schemaInfoLIZ2.LIZJ("ide_config")) != null) {
                        try {
                            objCreateFailure = new JSONObject(strLIZJ4);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min8.deb.min154", "auddetoa", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        JSONObject jSONObject3 = (JSONObject) objCreateFailure;
                        if (jSONObject3 != null && jSONObject3.has("inspect_platform") && Intrinsics.areEqual(jSONObject3.get("inspect_platform"), "iOS")) {
                            ToastUtil.centerToast("使用ios手机可进行观众端调试");
                        }
                    }
                }
            }
        }
        AbstractC1525340pgf abstractC1525340pgf = (AbstractC1525340pgf) getOpenPlatformContext().LIZIZ(C1465340o7t.class);
        if (!Intrinsics.areEqual(schema, "") && schema.length() != 0) {
            JSONObject jSONObject4 = SchemaInfo.LJIILL;
            SchemaInfo schemaInfoLIZ3 = C1469740oEz.LIZ(schema);
            if (schemaInfoLIZ3 != null && schemaInfoLIZ3.LIZIZ == SchemaInfo.Host.MICROAPP && (schemaInfoLIZ3.LIZLLL.getValue() == SchemaInfo.VersionType.latest || schemaInfoLIZ3.LIZLLL.getValue() == SchemaInfo.VersionType.audit || schemaInfoLIZ3.LIZLLL.getValue() == SchemaInfo.VersionType.preview)) {
                JSONObject jSONObject5 = SchemaInfo.LJIILL;
                SchemaInfo schemaInfoLIZ4 = C1469740oEz.LIZ(schema);
                if (schemaInfoLIZ4 != null) {
                    if (schemaInfoLIZ4.LIZIZ == SchemaInfo.Host.MICROAPP) {
                        schemaInfoLIZ4.LIZLLL.getValue();
                        C1469720oEx c1469720oEx = SchemaInfo.VersionType.Companion;
                    }
                    if (!Intrinsics.areEqual(schemaInfoLIZ4.LIZ(), abstractC1525340pgf.b)) {
                        C268930AZc.LIZIZ("AudienceLaunchContextService", "openMiniApp fail: audience can not open mini app", null);
                        return;
                    }
                }
            }
        }
        openMiniAppWithLogin(new ALambdaS97S1300000_30(this, (AudienceLaunchContextService) schema, (String) launchParams, (C1469600oEl) function0, (Function0<Unit>) 5));
    }

    private final C1469600oEl getMiniAppLaunchParams(String str, MountedMiniAppSource mountedMiniAppSource, ShelfCardInfo shelfCardInfo, Map<String, String> map) {
        String str2;
        String str3;
        C1468580oD7 c1468580oD7;
        String strLJ;
        String strLJ2;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        List<ShelfCardInfo> list;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk12;
        ShelfInfo value2;
        List<ShelfCardInfo> list2;
        String str4 = LaunchParamConstant$Scene.LIZIZ;
        AbstractC1461890o2K.d.getClass();
        String str5 = "coexist_live";
        if (C1469960oFL.LIZJ(C1461940o2P.LIZIZ())) {
            str2 = "coexist_live";
        } else {
            str2 = "live";
        }
        int[] iArr = C1469850oFA.LIZ;
        String str6 = "live_shelf_card";
        switch (iArr[mountedMiniAppSource.ordinal()]) {
            case 1:
                str3 = "connection_panel";
                break;
            case 2:
            case 3:
            case 7:
            case 8:
                str3 = "live_shelf_card";
                break;
            case 4:
            case 5:
                str3 = "in_live_card";
                break;
            case 6:
                str3 = "in_live_link";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (!C1469960oFL.LIZJ(C1461940o2P.LIZIZ())) {
            str5 = "live";
        }
        String strLIZJ = C1469660oEr.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        switch (iArr[mountedMiniAppSource.ordinal()]) {
            case 1:
                str6 = "connection_panel";
                break;
            case 2:
            case 3:
            case 7:
            case 8:
                break;
            case 4:
            case 5:
                str6 = "live_popup_card";
                break;
            case 6:
                str6 = "live_link";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        Map<String, String> bdpLogExtra = getBdpLogExtra();
        bdpLogExtra.putAll(map);
        ShelfCardInfo shelfCardInfo2 = null;
        C1469600oEl c1469600oEl = new C1469600oEl(str4, str2, str3, str5, strLIZJ, str6, bdpLogExtra, getQueryExtra(), getCustomFieldExtra(str, isShelf(mountedMiniAppSource), isDirectPay(shelfCardInfo, mountedMiniAppSource)), false, false, null, 14656);
        if ((mountedMiniAppSource == MountedMiniAppSource.ConnectionPanel || mountedMiniAppSource == MountedMiniAppSource.ShelfPageLinkCast) && (c1468580oD7 = ((AbstractC1468530oD2) getOpenPlatformContext().LIZIZ(C1468550oD4.class)).a) != null) {
            boolean z = true;
            if ((!StringsKt__StringsKt.isBlank(c1468580oD7.LIZIZ)) && ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isLinkCasting()) {
                String str7 = c1468580oD7.LIZIZ;
                Intrinsics.checkNotNullParameter(str7, "<set-?>");
                c1469600oEl.LJII = str7;
                c1469600oEl.LJIIIIZZ.putAll(c1468580oD7.LIZJ);
                C1469760oF1.j.getClass();
                C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
                if (c1469760oF1LIZ == null || (interfaceC1162704ZyZk12 = c1469760oF1LIZ.Zk1()) == null || (value2 = interfaceC1162704ZyZk12.getValue()) == null || (list2 = value2.b) == null || !(!list2.isEmpty())) {
                    z = false;
                }
                if (z) {
                    C1469760oF1 c1469760oF1LIZ2 = C1469750oF0.LIZ();
                    String schema = null;
                    if (c1469760oF1LIZ2 != null && (interfaceC1162704ZyZk1 = c1469760oF1LIZ2.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (list = value.b) != null) {
                        shelfCardInfo2 = list.get(0);
                    }
                    Map<String, String> map2 = c1469600oEl.LJIIIZ;
                    JSONObject jSONObject = SchemaInfo.LJIILL;
                    if (shelfCardInfo2 != null) {
                        schema = shelfCardInfo2.getSchema();
                    }
                    SchemaInfo schemaInfoLIZ = C1469740oEz.LIZ(schema);
                    if (schemaInfoLIZ == null || (strLJ2 = schemaInfoLIZ.LJ()) == null) {
                        strLJ2 = "";
                    }
                    map2.put("anchor_mount_page", strLJ2);
                } else {
                    Map<String, String> map3 = c1469600oEl.LJIIIZ;
                    JSONObject jSONObject2 = SchemaInfo.LJIILL;
                    SchemaInfo schemaInfoLIZ2 = C1469740oEz.LIZ(str);
                    if (schemaInfoLIZ2 == null || (strLJ = schemaInfoLIZ2.LJ()) == null) {
                        strLJ = "";
                    }
                    map3.put("anchor_mount_page", strLJ);
                    return c1469600oEl;
                }
            }
        }
        return c1469600oEl;
    }
}
