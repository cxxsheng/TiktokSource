package X;

import android.text.TextUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayConditionOpt;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayConditionOptConfigExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.PlayProgressStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u3b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693320u3b implements InterfaceC1693340u3d {
    public static final C1693320u3b LIZ = new C1693320u3b();
    public static final InterfaceC1693340u3d LIZIZ;

    @Override // X.InterfaceC1693340u3d
    public final C1693350u3e LIZJ() {
        return LIZIZ.LIZJ();
    }

    @Override // X.InterfaceC1693340u3d
    public final List<String> LIZLLL() {
        return LIZIZ.LIZLLL();
    }

    @Override // X.InterfaceC1693340u3d
    public final List<String> LJ() {
        return LIZIZ.LJ();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, X.0u3Z] */
    static {
        InterfaceC1693340u3d interfaceC1693340u3d;
        if (ContinuePlayConditionOpt.LIZ()) {
            interfaceC1693340u3d = new InterfaceC1693340u3d() { // from class: X.0u3c
                public static final C1693350u3e LIZIZ = new C1693350u3e(true, ContinuePlayConditionOptConfigExp.LIZ().LIZ() * 1000, ContinuePlayConditionOptConfigExp.LIZ().LIZIZ() * 1000);
                public static final C1681640tkl LIZJ = new C1681630tkk(ContinuePlayConditionOptConfigExp.LIZ().LIZ() * 1000, ContinuePlayConditionOptConfigExp.LIZ().LIZIZ() * 1000) { // from class: X.0tkl
                    public final HashSet<String> LIZLLL = new HashSet<>();

                    @Override // X.C1681630tkk
                    public final long LIZIZ() {
                        return PageSessionHandleDelay.DEFAULT;
                    }

                    @Override // X.C1681630tkk
                    public final boolean LIZJ(long j, long j2) {
                        return j <= 60000 ? j - j2 <= PageSessionHandleDelay.DEFAULT : j <= Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL ? j - j2 <= 6000 : j - j2 <= ImSdkSlowDbOpCostLimitSettings.DEFAULT;
                    }

                    @Override // X.C1681630tkk
                    public final boolean LIZLLL(long j, long j2) {
                        if (!super.LIZLLL(j, j2)) {
                            return false;
                        }
                        return !LIZJ(j, j2);
                    }

                    @Override // X.C1681630tkk
                    public final String LJ(long j, String eventType) {
                        Intrinsics.checkNotNullParameter(eventType, "eventType");
                        if (this.LIZLLL.contains(eventType)) {
                            return null;
                        }
                        this.LIZLLL.add(eventType);
                        return super.LJ(j, eventType);
                    }
                };

                @Override // X.InterfaceC1693340u3d
                public final C1693350u3e LIZJ() {
                    return LIZIZ;
                }

                @Override // X.InterfaceC1693340u3d
                public final List<String> LIZLLL() {
                    return CollectionsKt__CollectionsKt.emptyList();
                }

                @Override // X.InterfaceC1693340u3d
                public final List<String> LJ() {
                    return CollectionsKt__CollectionsKt.emptyList();
                }

                @Override // X.InterfaceC1693340u3d
                public final C1681630tkk LIZ(String eventType) {
                    Intrinsics.checkNotNullParameter(eventType, "eventType");
                    return LIZJ;
                }

                @Override // X.InterfaceC1693340u3d
                public final C1693310u3a LIZIZ(String eventType) {
                    Intrinsics.checkNotNullParameter(eventType, "eventType");
                    return new C1693310u3a(0L, 0L, 14);
                }
            };
        } else {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = new InterfaceC1693340u3d() { // from class: X.0u3Z
                    public static final C1693310u3a LIZIZ = new C1693310u3a(0, 0, 15);
                    public static final Map<String, C1693310u3a> LIZJ;
                    public static final C1681630tkk LIZLLL;
                    public static final Map<String, C1681630tkk> LJ;
                    public static final C1693350u3e LJFF;
                    public static final List<String> LJI;

                    @Override // X.InterfaceC1693340u3d
                    public final C1693350u3e LIZJ() {
                        return LJFF;
                    }

                    @Override // X.InterfaceC1693340u3d
                    public final List<String> LIZLLL() {
                        return LJI;
                    }

                    @Override // X.InterfaceC1693340u3d
                    public final List<String> LJ() {
                        return CollectionsKt___CollectionsKt.toMutableList((Collection) ((LinkedHashMap) LJ).keySet());
                    }

                    static {
                        C1693310u3a c1693310u3a = new C1693310u3a(0L, 0L, 7);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("homepage_hot", c1693310u3a);
                        linkedHashMap.put("like", c1693310u3a);
                        linkedHashMap.put("collection", c1693310u3a);
                        linkedHashMap.put("media_history", c1693310u3a);
                        linkedHashMap.put("personal_center", c1693310u3a);
                        linkedHashMap.put("homepage_mediumvideo", c1693310u3a);
                        linkedHashMap.put("homepage_square", new C1693310u3a(true, 0L, 0L, false));
                        LIZJ = linkedHashMap;
                        LIZLLL = new C1681630tkk(false, 7);
                        C1681630tkk c1681630tkk = new C1681630tkk(true, 6);
                        C1681630tkk c1681630tkk2 = new C1681630tkk() { // from class: X.0u7j
                            @Override // X.C1681630tkk
                            public final boolean LIZ(Aweme aweme) {
                                PlayProgressStruct playProgressStruct;
                                Intrinsics.checkNotNullParameter(aweme, "aweme");
                                if (aweme.watchLaterInfo != null && (playProgressStruct = aweme.playProgress) != null && Long.valueOf(playProgressStruct.playProgress) != null && C2199921Awd.LIZIZ.enable()) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.C1681630tkk
                            public final String LJ(long j, String eventType) {
                                Intrinsics.checkNotNullParameter(eventType, "eventType");
                                C2199921Awd c2199921Awd = C2199921Awd.LIZIZ;
                                if (c2199921Awd.LJIIIZ(eventType)) {
                                    c2199921Awd.LJIIIIZZ(eventType);
                                    return "上次看到这";
                                }
                                return null;
                            }
                        };
                        C1681630tkk c1681630tkk3 = new C1681630tkk() { // from class: X.0u3U
                            @Override // X.C1681630tkk
                            public final long LIZIZ() {
                                return PageSessionHandleDelay.DEFAULT;
                            }

                            @Override // X.C1681630tkk
                            public final boolean LIZ(Aweme aweme) {
                                Intrinsics.checkNotNullParameter(aweme, "aweme");
                                if (!TextUtils.equals(aweme.getSeriesTabInsertType(), "this_episode") && !C1692800u2l.LJI(aweme)) {
                                    return false;
                                }
                                return true;
                            }
                        };
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put("like", c1681630tkk);
                        linkedHashMap2.put("collection", c1681630tkk);
                        linkedHashMap2.put("media_history", c1681630tkk);
                        linkedHashMap2.put("personal_center", c1681630tkk);
                        linkedHashMap2.put("homepage_hot", c1681630tkk2);
                        linkedHashMap2.put("watch_later_play", c1681630tkk2);
                        linkedHashMap2.put("homepage_playlet_stream", c1681630tkk3);
                        linkedHashMap2.put("playlet_center_page_stream", c1681630tkk3);
                        LJ = linkedHashMap2;
                        LJFF = new C1693350u3e();
                        List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("homepage_mediumvideo");
                        listMutableListOf.add("homepage_square");
                        LJI = listMutableListOf;
                    }

                    @Override // X.InterfaceC1693340u3d
                    public final C1681630tkk LIZ(String eventType) {
                        Intrinsics.checkNotNullParameter(eventType, "eventType");
                        Object obj = ((LinkedHashMap) LJ).get(eventType);
                        if (obj == null) {
                            obj = LIZLLL;
                        }
                        return (C1681630tkk) obj;
                    }

                    @Override // X.InterfaceC1693340u3d
                    public final C1693310u3a LIZIZ(String eventType) {
                        Intrinsics.checkNotNullParameter(eventType, "eventType");
                        Object obj = ((LinkedHashMap) LIZJ).get(eventType);
                        if (obj == null) {
                            obj = LIZIZ;
                        }
                        return (C1693310u3a) obj;
                    }
                };
            }
            interfaceC1693340u3d = (InterfaceC1693340u3d) callScope.getCallResult().value;
        }
        LIZIZ = interfaceC1693340u3d;
    }

    @Override // X.InterfaceC1693340u3d
    public final C1681630tkk LIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return LIZIZ.LIZ(eventType);
    }

    @Override // X.InterfaceC1693340u3d
    public final C1693310u3a LIZIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return LIZIZ.LIZIZ(eventType);
    }
}
