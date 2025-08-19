package Y;

import X.C1487790oi6;
import X.C176R;
import X.C178V;
import X.C179U;
import X.C17MI;
import X.C17N1;
import X.C17NE;
import X.C17PT;
import X.C20869016ej;
import X.C20876816fz;
import X.C20881316gi;
import X.C20899316jc;
import X.C20901916k2;
import X.C20923916na;
import X.C20937016ph;
import X.C20937516pm;
import X.C20940616qH;
import X.C20955716si;
import X.C20982016wx;
import X.C20986716xi;
import X.C20991416yT;
import X.C20991716yW;
import X.C210174176j;
import X.C210175176k;
import X.C210220178d;
import X.C210223178g;
import X.C210224178h;
import X.C21096417aJ;
import X.C21096817aN;
import X.C21223317um;
import X.C658270Pl8;
import X.InterfaceC1162704Zy;
import X.InterfaceC20901816k1;
import X.InterfaceC20923716nY;
import X.InterfaceC20938316pu;
import X.InterfaceC21096517aK;
import X.InterfaceC21127417fJ;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.profit.dress.IDressListResponse;
import com.bytedance.android.live.profit.dress.IDressModelWrapper;
import com.bytedance.android.live.revlink.impl.multianchor.connect.UnexpectedFrameMonitor;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkUserBanSettingDialog;
import com.bytedance.android.live.revlink.impl.pk.dialog.vm.RevLinkAnchorSubViewModel;
import com.bytedance.android.livesdk.gift.platform.business.effect.delete.LRUCleanStrategy;
import com.bytedance.android.livesdk.link.model.IBattleRecord;
import com.bytedance.android.livesdk.link.model.IBattleRecordsResponse;
import com.bytedance.android.livesdk.link.model.IRecommendAreaActionResponse;
import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import com.bytedance.android.livesdk.link.model.bridge.IPreRTCLinkUserInfo;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfoKt;
import com.bytedance.android.livesdk.revenue.user.RevLiveFollowScene;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class AObjectS65S1100000_43 implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    public static final Object invoke$4(AObjectS65S1100000_43 aObjectS65S1100000_43, Object obj) {
        return PkUserBanSettingDialog.follow$lambda$5(aObjectS65S1100000_43.s0, (C17PT) aObjectS65S1100000_43.l1, (C1487790oi6) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$12(AObjectS65S1100000_43 aObjectS65S1100000_43, Object obj) {
        C17NE<?> c17neM8;
        C17MI c17mi = (C17MI) aObjectS65S1100000_43.l1;
        String str = aObjectS65S1100000_43.s0;
        if (c17mi != null && (c17neM8 = c17mi.m8()) != null && !c17neM8.isDisposed()) {
            Intrinsics.checkNotNull(obj);
            c17neM8.sendJsEvent(str, obj);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$13(AObjectS65S1100000_43 aObjectS65S1100000_43, Object obj) {
        C17MI c17mi = (C17MI) aObjectS65S1100000_43.l1;
        String str = aObjectS65S1100000_43.s0;
        C17NE<?> c17neM8 = c17mi.m8();
        if (c17neM8 != null && !c17neM8.isDisposed()) {
            Intrinsics.checkNotNull(obj);
            c17neM8.sendJsEvent(str, obj);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$14(AObjectS65S1100000_43 aObjectS65S1100000_43, Object obj) {
        C20869016ej c20869016ej = (C20869016ej) aObjectS65S1100000_43.l1;
        c20869016ej.LJFF(aObjectS65S1100000_43.s0, 0L);
        c20869016ej.LIZJ();
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS65S1100000_43 aObjectS65S1100000_43, Object obj) {
        InterfaceC21096517aK interfaceC21096517aK = (InterfaceC21096517aK) aObjectS65S1100000_43.l1;
        String str = aObjectS65S1100000_43.s0;
        List<IDressModelWrapper> dressList = ((IDressListResponse) ((ExtraResponse) obj).LIZJ).getDressList();
        if (!dressList.isEmpty()) {
            C21096817aN.LIZLLL.LIZ(dressList);
        }
        if (interfaceC21096517aK != null) {
            interfaceC21096517aK.LIZIZ(str);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$15(AObjectS65S1100000_43 aObjectS65S1100000_43, Object obj) {
        String str = aObjectS65S1100000_43.s0;
        RevLiveFollowScene revLiveFollowScene = (RevLiveFollowScene) aObjectS65S1100000_43.l1;
        C1487790oi6 RevFollowParams = (C1487790oi6) obj;
        Intrinsics.checkNotNullParameter(RevFollowParams, "$this$RevFollowParams");
        if (str == null) {
            str = "";
        }
        RevFollowParams.getClass();
        RevFollowParams.LIZ = str;
        Map<String, String> mapD20 = ((C17PT) C658270Pl8.LIZ(C17PT.class)).d20(revLiveFollowScene);
        Intrinsics.checkNotNullParameter(mapD20, "<set-?>");
        RevFollowParams.LJFF = mapD20;
        return Unit.INSTANCE;
    }

    public static final Object invoke$17(AObjectS65S1100000_43 aObjectS65S1100000_43, Object obj) {
        C210174176j c210174176j = (C210174176j) aObjectS65S1100000_43.l1;
        String str = aObjectS65S1100000_43.s0;
        if (c210174176j.LJIILL) {
            return Unit.INSTANCE;
        }
        Disposable disposable = c210174176j.LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        int iOrdinal = IRivalRankRecommendResponse.LoadType.OnlyFollowRivals.ordinal();
        String str2 = "ai";
        if (!Intrinsics.areEqual(str, "ai")) {
            str2 = "timer";
        }
        c210174176j.LJI = c210174176j.LJ(0, iOrdinal, "", str2, "");
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS65S1100000_43 aObjectS65S1100000_43, Object obj) {
        HashMap map = (HashMap) aObjectS65S1100000_43.l1;
        map.put(aObjectS65S1100000_43.s0, Long.valueOf(System.currentTimeMillis()));
        KProperty<Object>[] kPropertyArr = C17N1.LIZ;
        C17N1.LJ.setValue(null, C17N1.LIZ[3], map);
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS65S1100000_43 aObjectS65S1100000_43, Object obj) {
        List<IBattleRecord> battleRecordList;
        String str = aObjectS65S1100000_43.s0;
        Function1 function1 = (Function1) aObjectS65S1100000_43.l1;
        IBattleRecordsResponse iBattleRecordsResponse = (IBattleRecordsResponse) ((ExtraResponse) obj).LIZJ;
        if (iBattleRecordsResponse != null && (battleRecordList = iBattleRecordsResponse.getBattleRecordList()) != null) {
            for (IBattleRecord iBattleRecord : battleRecordList) {
                if (Intrinsics.areEqual(iBattleRecord.getBattleId(), str)) {
                    function1.invoke(iBattleRecord);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS65S1100000_43 aObjectS65S1100000_43, Object obj) {
        int errorCode;
        InterfaceC21096517aK interfaceC21096517aK = (InterfaceC21096517aK) aObjectS65S1100000_43.l1;
        String str = aObjectS65S1100000_43.s0;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fetch dress by ids failed. ");
        Intrinsics.checkNotNull(th);
        sb.append(C21096417aJ.LIZ(th));
        C21223317um.LIZJ(4, "DressRepository", StringBuilderCache.release(sb), null);
        if (interfaceC21096517aK != null) {
            String str2 = C21096817aN.LJIIIIZZ;
            Intrinsics.checkNotNullParameter(th, "<this>");
            if (th instanceof ApiServerException) {
                errorCode = ((ApiException) th).getErrorCode();
            } else {
                errorCode = -1;
            }
            interfaceC21096517aK.LIZ(errorCode, str, str2, C21096417aJ.LIZ(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$10(Y.AObjectS65S1100000_43 r5, java.lang.Object r6) {
        /*
            java.lang.Object r4 = r5.l1
            X.176O r4 = (X.C176O) r4
            java.lang.String r3 = r5.s0
            com.bytedance.android.live.network.response.ExtraResponse r6 = (com.bytedance.android.live.network.response.ExtraResponse) r6
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            DATA r0 = r6.LIZJ
            com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse r0 = (com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse) r0
            java.util.List r0 = r0.getSubTabs()
            r5 = 0
            if (r0 == 0) goto L43
            java.util.Iterator r2 = r0.iterator()
        L1c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L4b
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.android.livesdk.link.model.IPkSubTab r0 = (com.bytedance.android.livesdk.link.model.IPkSubTab) r0
            com.bytedance.android.livesdk.link.model.IPkSubTabKey r0 = r0.getKey()
            if (r0 == 0) goto L49
            java.lang.String r0 = r0.getActivityId()
        L33:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L1c
        L39:
            com.bytedance.android.livesdk.link.model.IPkSubTab r1 = (com.bytedance.android.livesdk.link.model.IPkSubTab) r1
            if (r1 == 0) goto L43
            java.lang.String r1 = r1.getTrackingInfo()
            if (r1 != 0) goto L45
        L43:
            java.lang.String r1 = ""
        L45:
            r4.getClass()
            goto L4d
        L49:
            r0 = r5
            goto L33
        L4b:
            r1 = r5
            goto L39
        L4d:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L57
            r0.<init>(r1)     // Catch: java.lang.Exception -> L57
            java.util.Map r5 = com.bytedance.android.live.core.utils.JsonUtil.jsonObjectToMap(r0)     // Catch: java.lang.Exception -> L57
            goto L63
        L57:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.l.rev.im.pk.di.vm.RevLinkAnchorViewModel"
            java.lang.String r2 = "parseLogInfo"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L63:
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r6, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS65S1100000_43.invoke$10(Y.AObjectS65S1100000_43, java.lang.Object):java.lang.Object");
    }

    public static final Object invoke$11(AObjectS65S1100000_43 aObjectS65S1100000_43, Object obj) {
        C210175176k second;
        RevLinkAnchorSubViewModel revLinkAnchorSubViewModel = (RevLinkAnchorSubViewModel) aObjectS65S1100000_43.l1;
        String activityId = aObjectS65S1100000_43.s0;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        revLinkAnchorSubViewModel.k.setValue(((IRecommendAreaActionResponse) extraResponse.LIZJ).getAreas());
        C210174176j c210174176jFl1 = C176R.fl1();
        if (c210174176jFl1 != null) {
            String trackingInfo = ((IRecommendAreaActionResponse) extraResponse.LIZJ).getTrackingInfo();
            if (trackingInfo == null) {
                trackingInfo = "";
            }
            Intrinsics.checkNotNullParameter(activityId, "activityId");
            Pair<String, C210175176k> pairLIZ = c210174176jFl1.LIZ(IRivalRankRecommendResponse.LoadType.OnlyCommonPanel.ordinal(), activityId);
            if (pairLIZ != null && (second = pairLIZ.getSecond()) != null) {
                try {
                    Map<String, String> mapJsonObjectToMap = JsonUtil.jsonObjectToMap(new JSONObject(trackingInfo));
                    if (mapJsonObjectToMap != null) {
                        second.LJFF = mapJsonObjectToMap;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.con7.di.LinkRevPanelLoader", "parseLogInfo", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$16(Y.AObjectS65S1100000_43 r5, java.lang.Object r6) {
        /*
            java.lang.Object r4 = r5.l1
            X.176j r4 = (X.C210174176j) r4
            java.lang.String r3 = r5.s0
            com.bytedance.android.live.network.response.ExtraResponse r6 = (com.bytedance.android.live.network.response.ExtraResponse) r6
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            DATA r0 = r6.LIZJ
            com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse r0 = (com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse) r0
            java.util.List r0 = r0.getSubTabs()
            r5 = 0
            if (r0 == 0) goto L43
            java.util.Iterator r2 = r0.iterator()
        L1c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L4b
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.android.livesdk.link.model.IPkSubTab r0 = (com.bytedance.android.livesdk.link.model.IPkSubTab) r0
            com.bytedance.android.livesdk.link.model.IPkSubTabKey r0 = r0.getKey()
            if (r0 == 0) goto L49
            java.lang.String r0 = r0.getActivityId()
        L33:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L1c
        L39:
            com.bytedance.android.livesdk.link.model.IPkSubTab r1 = (com.bytedance.android.livesdk.link.model.IPkSubTab) r1
            if (r1 == 0) goto L43
            java.lang.String r1 = r1.getTrackingInfo()
            if (r1 != 0) goto L45
        L43:
            java.lang.String r1 = ""
        L45:
            r4.getClass()
            goto L4d
        L49:
            r0 = r5
            goto L33
        L4b:
            r1 = r5
            goto L39
        L4d:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L57
            r0.<init>(r1)     // Catch: java.lang.Exception -> L57
            java.util.Map r5 = com.bytedance.android.live.core.utils.JsonUtil.jsonObjectToMap(r0)     // Catch: java.lang.Exception -> L57
            goto L63
        L57:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.rev.im.con7.di.LinkRevPanelLoader"
            java.lang.String r0 = "parseLogInfo"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L63:
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r6, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS65S1100000_43.invoke$16(Y.AObjectS65S1100000_43, java.lang.Object):java.lang.Object");
    }

    public static final Object invoke$18(AObjectS65S1100000_43 aObjectS65S1100000_43, Object obj) {
        long jLongValue;
        C210174176j c210174176j = (C210174176j) aObjectS65S1100000_43.l1;
        String str = aObjectS65S1100000_43.s0;
        if (c210174176j.LJIILL) {
            return Unit.INSTANCE;
        }
        if (C20955716si.LIZJ()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = c210174176j.LJIIJ.get(IRivalRankRecommendResponse.LoadType.All.ordinal());
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (jCurrentTimeMillis - jLongValue < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                return Unit.INSTANCE;
            }
        }
        Disposable disposable = c210174176j.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        int iOrdinal = IRivalRankRecommendResponse.LoadType.All.ordinal();
        String str2 = "ai";
        if (!Intrinsics.areEqual(str, "ai")) {
            str2 = "timer";
        }
        c210174176j.LIZLLL = c210174176j.LJ(0, iOrdinal, "", str2, "");
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS65S1100000_43 aObjectS65S1100000_43, Object obj) {
        String userIdString;
        String userIdString2;
        String str = aObjectS65S1100000_43.s0;
        C210224178h c210224178h = (C210224178h) aObjectS65S1100000_43.l1;
        IFollowPair iFollowPair = (IFollowPair) obj;
        String userIdString3 = null;
        if (iFollowPair != null) {
            userIdString = iFollowPair.getUserIdString();
        } else {
            userIdString = null;
        }
        if (!TextUtils.isEmpty(userIdString)) {
            if (iFollowPair != null) {
                userIdString2 = iFollowPair.getUserIdString();
            } else {
                userIdString2 = null;
            }
            if (!TextUtils.equals(userIdString2, "0") && iFollowPair != null) {
                userIdString3 = iFollowPair.getUserIdString();
            }
        }
        if (!Intrinsics.areEqual(userIdString3, str)) {
            return Unit.INSTANCE;
        }
        if (iFollowPair != null) {
            int followStatus = iFollowPair.getFollowStatus();
            c210224178h.i2(c210224178h.p, c210224178h.h2(followStatus));
            C178V c178v = c210224178h.f;
            if (c178v != null) {
                c178v.LIZ = followStatus;
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AObjectS65S1100000_43 aObjectS65S1100000_43, Object obj) {
        String userIdString;
        String userIdString2;
        String str = aObjectS65S1100000_43.s0;
        C210223178g c210223178g = (C210223178g) aObjectS65S1100000_43.l1;
        IFollowPair iFollowPair = (IFollowPair) obj;
        String userIdString3 = null;
        if (iFollowPair != null) {
            userIdString = iFollowPair.getUserIdString();
        } else {
            userIdString = null;
        }
        if (!TextUtils.isEmpty(userIdString)) {
            if (iFollowPair != null) {
                userIdString2 = iFollowPair.getUserIdString();
            } else {
                userIdString2 = null;
            }
            if (!TextUtils.equals(userIdString2, "0") && iFollowPair != null) {
                userIdString3 = iFollowPair.getUserIdString();
            }
        }
        if (!Intrinsics.areEqual(userIdString3, str)) {
            return Unit.INSTANCE;
        }
        if (iFollowPair != null) {
            int followStatus = iFollowPair.getFollowStatus();
            c210223178g.i2(c210223178g.p, c210223178g.h2(followStatus));
            C179U c179u = c210223178g.f;
            if (c179u != null) {
                c179u.LIZJ = followStatus;
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$9(AObjectS65S1100000_43 aObjectS65S1100000_43, Object obj) {
        String userIdString;
        String userIdString2;
        String str = aObjectS65S1100000_43.s0;
        C210220178d c210220178d = (C210220178d) aObjectS65S1100000_43.l1;
        IFollowPair iFollowPair = (IFollowPair) obj;
        String userIdString3 = null;
        if (iFollowPair != null) {
            userIdString = iFollowPair.getUserIdString();
        } else {
            userIdString = null;
        }
        if (!TextUtils.isEmpty(userIdString)) {
            if (iFollowPair != null) {
                userIdString2 = iFollowPair.getUserIdString();
            } else {
                userIdString2 = null;
            }
            if (!TextUtils.equals(userIdString2, "0") && iFollowPair != null) {
                userIdString3 = iFollowPair.getUserIdString();
            }
        }
        if (!Intrinsics.areEqual(userIdString3, str)) {
            return Unit.INSTANCE;
        }
        if (iFollowPair != null) {
            int followStatus = iFollowPair.getFollowStatus();
            c210220178d.j2(c210220178d.p, c210220178d.h2(followStatus));
            C179U c179u = c210220178d.g;
            if (c179u != null) {
                c179u.LIZJ = followStatus;
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS65S1100000_43 aObjectS65S1100000_43, Object obj) {
        LRUCleanStrategy lRUCleanStrategy = (LRUCleanStrategy) aObjectS65S1100000_43.l1;
        String str = aObjectS65S1100000_43.s0;
        Map<String, InterfaceC21127417fJ> map = lRUCleanStrategy.LJ.get(str);
        long size = 0;
        for (InterfaceC21127417fJ interfaceC21127417fJ : (List) obj) {
            if (map != null && map.containsKey(interfaceC21127417fJ.getMd5())) {
                map.remove(interfaceC21127417fJ.getMd5());
                size = interfaceC21127417fJ.getSize();
            }
            if (!lRUCleanStrategy.LJI().getAssetPoolNotAddBlackList().contains(str)) {
                lRUCleanStrategy.LIZ.LJIIZILJ(interfaceC21127417fJ.getMd5());
            }
            lRUCleanStrategy.LIZ.LJIILJJIL(interfaceC21127417fJ.getMd5());
        }
        lRUCleanStrategy.LIZ.LIZ();
        Long l = (Long) ((LinkedHashMap) lRUCleanStrategy.LJFF).get(str);
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue > 0) {
                long j = jLongValue - size;
                lRUCleanStrategy.LJFF.put(str, Long.valueOf(j));
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(", 直播间内清理之后size大小: ");
                sb.append(j);
                C21223317um.LIZJ(4, "GiftAssetClean", StringBuilderCache.release(sb), null);
            }
        }
        lRUCleanStrategy.LIZ.LJIILL();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    public static final Object invoke$19(AObjectS65S1100000_43 aObjectS65S1100000_43, Object obj) {
        ?? EmptyList;
        C20937516pm c20937516pmLLLLLZ;
        InterfaceC1162704Zy<Map<Long, IPreRTCLinkUserInfo>> interfaceC1162704ZyAl1;
        Map<Long, IPreRTCLinkUserInfo> value;
        C20923916na c20923916naLJJJZ;
        String strSimpleString;
        C20937016ph c20937016ph;
        String linkMicId;
        C20991416yT c20991416yTLJJIFFI;
        List<C20991716yW> listLJIIIZ;
        UnexpectedFrameMonitor unexpectedFrameMonitor = (UnexpectedFrameMonitor) aObjectS65S1100000_43.l1;
        String str = aObjectS65S1100000_43.s0;
        if (C20982016wx.LIZJ()) {
            InterfaceC20923716nY interfaceC20923716nY = unexpectedFrameMonitor.e;
            if (interfaceC20923716nY != null && (c20991416yTLJJIFFI = interfaceC20923716nY.LJJIFFI()) != null && (listLJIIIZ = c20991416yTLJJIFFI.LJIIIZ()) != null) {
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIZ, 10));
                Iterator it = listLJIIIZ.iterator();
                while (it.hasNext()) {
                    EmptyList.add(((C20991716yW) it.next()).LIZ);
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            Map<Long, IPreRTCLinkUserInfo> mapLJIILIIL = unexpectedFrameMonitor.LJIILIIL();
            if (mapLJIILIIL != null) {
                for (Map.Entry<Long, IPreRTCLinkUserInfo> entry : mapLJIILIIL.entrySet()) {
                    long jLongValue = entry.getKey().longValue();
                    IPreRTCLinkUserInfo value2 = entry.getValue();
                    if (jLongValue != C20986716xi.LIZIZ()) {
                        String linkmicIdStr = value2.getLinkmicIdStr();
                        InterfaceC20938316pu interfaceC20938316puLIZIZ = C20901916k2.LIZIZ();
                        if (interfaceC20938316puLIZIZ != null) {
                            linkMicId = interfaceC20938316puLIZIZ.getLinkMicId();
                        } else {
                            linkMicId = null;
                        }
                        if (!Intrinsics.areEqual(linkmicIdStr, linkMicId) && C20940616qH.LIZLLL(value2)) {
                            Iterator it2 = EmptyList.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                Object next = it2.next();
                                if (Intrinsics.areEqual(next, value2.getLinkmicIdStr())) {
                                    if (next == null) {
                                    }
                                }
                            }
                            arrayList.add(TuplesKt.to(Long.valueOf(jLongValue), value2.getLinkmicIdStr()));
                        }
                    }
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check missing frame source=");
            sb.append(str);
            sb.append(", missingFrames=");
            sb.append(arrayList);
            C21223317um.LIZ("ttlive_anchor_link_frame", StringBuilderCache.release(sb));
            if (!arrayList.isEmpty()) {
                if (unexpectedFrameMonitor.l && (c20937016ph = unexpectedFrameMonitor.k) != null) {
                    c20937016ph.LIZ(3, str, "unexpected_less_frame");
                }
                JSONObject jSONObject = new JSONObject();
                C20881316gi.LIZLLL(jSONObject, "source", str);
                C20881316gi.LIZLLL(jSONObject, "frame_uids", arrayList.toString());
                C20881316gi.LIZIZ(jSONObject, "frame_count", arrayList.size());
                C20881316gi.LIZLLL(jSONObject, "business_api_name", "unexpected_less_frame");
                if (!unexpectedFrameMonitor.l) {
                    IPreRtcInfo iPreRtcInfo = unexpectedFrameMonitor.f6087m;
                    if (iPreRtcInfo != null) {
                        strSimpleString = IPreRtcInfoKt.simpleString(iPreRtcInfo);
                    } else {
                        strSimpleString = null;
                    }
                    C20881316gi.LIZLLL(jSONObject, "pre_rtc_info", strSimpleString);
                }
                UnexpectedFrameMonitor.p.getClass();
                C20876816fz.LIZ(0, "unexpected_less_frame", "", jSONObject);
                C20899316jc c20899316jcLJJJLL = C20901916k2.LJJJLL();
                if (c20899316jcLJJJLL != null) {
                    C20899316jc.LJI(c20899316jcLJJJLL, "unexpected_less_frame", arrayList.size(), null, 0, 0, null, null, null, 252);
                }
            }
            InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
            if (interfaceC20901816k1LJIIJ != null && (c20937516pmLLLLLZ = interfaceC20901816k1LJIIJ.LLLLLZ()) != null && (interfaceC1162704ZyAl1 = c20937516pmLLLLLZ.al1()) != null && (value = interfaceC1162704ZyAl1.getValue()) != null && (c20923916naLJJJZ = C20901916k2.LJJJZ()) != null) {
                c20923916naLJJJZ.LJIIL(value);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a7  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$6(Y.AObjectS65S1100000_43 r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 738
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS65S1100000_43.invoke$6(Y.AObjectS65S1100000_43, java.lang.Object):java.lang.Object");
    }

    public AObjectS65S1100000_43(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
