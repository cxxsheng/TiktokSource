package Y;

import X.C1421100myX;
import X.C1487790oi6;
import X.C17NQ;
import X.C17PT;
import X.C20954716sY;
import X.C21070817Qx;
import X.C21096817aN;
import X.C21124117em;
import X.C21129117fa;
import X.C21181717o4;
import X.C21223317um;
import X.C658270Pl8;
import X.InterfaceC21124217en;
import Y.AObjectS509S0100000_30;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.revenue.platform.hybrid.api.HybridType;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.MultiAnchorLinkUserInviteDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorTeamPkUserInviteDialog;
import com.bytedance.android.livesdk.revenue.user.RevLiveFollowScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.Uris;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.google.gson.JsonObject;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes39.dex */
public class AObjectS27S1000000_43 implements Function1 {
    public final int $t;
    public String s0;

    public static final Object invoke$6(AObjectS27S1000000_43 aObjectS27S1000000_43, Object obj) {
        return MultiAnchorLinkUserInviteDialog.onCreate$lambda$4$lambda$3$lambda$2(aObjectS27S1000000_43.s0, (C20954716sY) obj);
    }

    public static final Object invoke$7(AObjectS27S1000000_43 aObjectS27S1000000_43, Object obj) {
        return MultiAnchorTeamPkUserInviteDialog.onCreate$lambda$4$lambda$3$lambda$2(aObjectS27S1000000_43.s0, (C20954716sY) obj);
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
            default:
                return null;
        }
    }

    public AObjectS27S1000000_43(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final Object invoke$10(AObjectS27S1000000_43 aObjectS27S1000000_43, Object obj) {
        String str = aObjectS27S1000000_43.s0;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("type", "update_score");
        it.put("data", str);
        return Unit.INSTANCE;
    }

    public static final Object invoke$14(AObjectS27S1000000_43 aObjectS27S1000000_43, Object obj) {
        String str = aObjectS27S1000000_43.s0;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("type", "update_score");
        it.put("data", str);
        return Unit.INSTANCE;
    }

    public static final Object invoke$15(AObjectS27S1000000_43 aObjectS27S1000000_43, Object obj) {
        String str = aObjectS27S1000000_43.s0;
        C21124117em it = (C21124117em) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC21124217en interfaceC21124217en = it.LIZ;
        if (interfaceC21124217en != null) {
            return interfaceC21124217en;
        }
        throw C21129117fa.LIZLLL(str);
    }

    public static final Object invoke$2(AObjectS27S1000000_43 aObjectS27S1000000_43, Object obj) {
        String str = aObjectS27S1000000_43.s0;
        JsonObject it = (JsonObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.has(str));
    }

    public static final Object invoke$3(AObjectS27S1000000_43 aObjectS27S1000000_43, Object obj) {
        String str = aObjectS27S1000000_43.s0;
        C17NQ createCardOrNull = (C17NQ) obj;
        Intrinsics.checkNotNullParameter(createCardOrNull, "$this$createCardOrNull");
        createCardOrNull.LJFF(str, HybridType.LYNX, null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS27S1000000_43 aObjectS27S1000000_43, Object obj) {
        String str = aObjectS27S1000000_43.s0;
        C17NQ createCardOrNull = (C17NQ) obj;
        Intrinsics.checkNotNullParameter(createCardOrNull, "$this$createCardOrNull");
        createCardOrNull.LJFF(str, HybridType.LYNX, null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS27S1000000_43 aObjectS27S1000000_43, Object obj) {
        String str = aObjectS27S1000000_43.s0;
        C17NQ createCardOrNull = (C17NQ) obj;
        Intrinsics.checkNotNullParameter(createCardOrNull, "$this$createCardOrNull");
        createCardOrNull.LJFF(str, HybridType.LYNX, null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AObjectS27S1000000_43 aObjectS27S1000000_43, Object obj) {
        String str = aObjectS27S1000000_43.s0;
        C17NQ createCardOrNull = (C17NQ) obj;
        Intrinsics.checkNotNullParameter(createCardOrNull, "$this$createCardOrNull");
        createCardOrNull.LJFF(str, HybridType.LYNX, null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$9(AObjectS27S1000000_43 aObjectS27S1000000_43, Object obj) {
        String str = aObjectS27S1000000_43.s0;
        C21181717o4 reportTrace = (C21181717o4) obj;
        Intrinsics.checkNotNullParameter(reportTrace, "$this$reportTrace");
        reportTrace.LIZ.put("cancel_reason", str);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS27S1000000_43 aObjectS27S1000000_43, Object obj) {
        String roomId = aObjectS27S1000000_43.s0;
        if (!Intrinsics.areEqual(C21096817aN.LJIIIIZZ, obj)) {
            C21096817aN c21096817aN = C21096817aN.LIZ;
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            DisposableKt.bind(C21096817aN.LIZ(roomId).subscribe(), C21096817aN.LIZIZ);
        } else {
            C21223317um.LIZJ(4, "DressRepository", "Fetch all dress succeed with no update", null);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$11(AObjectS27S1000000_43 aObjectS27S1000000_43, Object obj) {
        String str = aObjectS27S1000000_43.s0;
        C1487790oi6 RevFollowParams = (C1487790oi6) obj;
        Intrinsics.checkNotNullParameter(RevFollowParams, "$this$RevFollowParams");
        if (str == null) {
            str = "";
        }
        RevFollowParams.getClass();
        RevFollowParams.LIZ = str;
        Map<String, String> mapD20 = ((C17PT) C658270Pl8.LIZ(C17PT.class)).d20(RevLiveFollowScene.MultiAnchorPanel);
        Intrinsics.checkNotNullParameter(mapD20, "<set-?>");
        RevFollowParams.LJFF = mapD20;
        return Unit.INSTANCE;
    }

    public static final Object invoke$13(AObjectS27S1000000_43 aObjectS27S1000000_43, Object obj) {
        String str = aObjectS27S1000000_43.s0;
        HashMap indexMap = (HashMap) obj;
        Intrinsics.checkNotNullParameter(indexMap, "indexMap");
        if (str != null) {
            try {
                String path = Uris.INSTANCE.parse(str).getPath();
                if (path == null) {
                    path = "";
                }
                indexMap.put("server_api_name", path);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.mon.LiveFullLinkPKMonitor", "monitorAudienceSeiTimeout$lambda$11", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0myX] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.17WB] */
    public static final Object invoke$0(AObjectS27S1000000_43 aObjectS27S1000000_43, Object it) {
        final String roomId = aObjectS27S1000000_43.s0;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C21070817Qx.LIZ("dress")) {
            final AObjectS27S1000000_43 aObjectS27S1000000_432 = new AObjectS27S1000000_43(roomId, 1);
            final ?? r3 = new Function0() { // from class: X.17WB
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    String str = roomId;
                    C21096817aN c21096817aN = C21096817aN.LIZ;
                    C21096817aN.LIZ(str);
                    return Unit.INSTANCE;
                }
            };
            final CompositeDisposable cd = C21096817aN.LIZIZ;
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Intrinsics.checkNotNullParameter(cd, "cd");
            Single singleFromCallable = Single.fromCallable(new ACallableS417S0100000_30((C1421100myX) new Function0() { // from class: X.0myX
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    long jLongValue;
                    String str = roomId;
                    CompositeDisposable compositeDisposable = cd;
                    final Function0 function0 = r3;
                    final Function1 function1 = aObjectS27S1000000_432;
                    C17O1 c17o1 = (C17O1) C658270Pl8.LIZ(C17O1.class);
                    Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
                    if (longOrNull != null) {
                        jLongValue = longOrNull.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    c17o1.Rq(jLongValue, C1413270mlu.class, new AObjectS509S0100000_30(function0, 7), null, new Function3() { // from class: X.0mlt
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Function0 function02 = function0;
                            Function1 function12 = function1;
                            C1413270mlu c1413270mlu = (C1413270mlu) obj;
                            if (c1413270mlu == null) {
                                function02.invoke();
                                return Unit.INSTANCE;
                            }
                            String str2 = c1413270mlu.LIZ;
                            if (str2 == null) {
                                str2 = "";
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Fetch roomBackendData dress version success. ");
                            sb.append(str2);
                            ALogger.i("DressBackendProcessor", StringBuilderCache.release(sb));
                            function12.invoke(str2);
                            return Unit.INSTANCE;
                        }
                    }, null, compositeDisposable);
                    return "";
                }
            }, 4));
            Intrinsics.checkNotNullExpressionValue(singleFromCallable, "fromCallable(function)");
            return singleFromCallable;
        }
        C21096817aN c21096817aN = C21096817aN.LIZ;
        return C21096817aN.LIZ(roomId);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$12(Y.AObjectS27S1000000_43 r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS27S1000000_43.invoke$12(Y.AObjectS27S1000000_43, java.lang.Object):java.lang.Object");
    }
}
