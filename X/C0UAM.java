package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.slideslip.config.EditInsertPropConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.fetcher.SlideFetchScene;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.mob.InfiniSlideMob;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UAM, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UAM implements C0UAL {
    public final CreationData LIZ;
    public final InterfaceC700130RRo LIZIZ;
    public final Function1<Effect, Boolean> LIZJ;
    public final Function2<List<SlipEffect>, Boolean, Unit> LIZLLL;
    public long LJ;
    public final SlideFetchScene LJFF;

    @Override // X.C0UAL
    public final void LIZ() {
    }

    @Override // X.C0UAL
    public final SlideFetchScene getScene() {
        return this.LJFF;
    }

    @Override // X.C0UAL
    public final void LIZIZ(EditInsertPropConfig insertConfig) {
        boolean z;
        final ArrayList arrayListArrayListOf;
        Intrinsics.checkNotNullParameter(insertConfig, "insertConfig");
        List<String> inheritPropList = insertConfig.getInheritPropList();
        final boolean z2 = false;
        final boolean z3 = true;
        if (inheritPropList != null && !inheritPropList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            final List<String> inheritPropList2 = insertConfig.getInheritPropList();
            if (inheritPropList2 != null) {
                this.LJ = System.currentTimeMillis();
                InterfaceC700130RRo interfaceC700130RRo = this.LIZIZ;
                if (interfaceC700130RRo != null) {
                    interfaceC700130RRo.LIZJ(inheritPropList2, true, null, new IFetchEffectListListener() { // from class: X.0UAN
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                        public final void onFail(ExceptionResult exceptionResult) {
                            String str;
                            String msg;
                            C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("fetchInsertEffectList onFail, e = ");
                            sb.append(exceptionResult);
                            sb.append(", effectIds = ");
                            sb.append(inheritPropList2);
                            ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
                            CreationData creationData = this.LIZ.LIZ;
                            long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ.LJ;
                            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(inheritPropList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                            if (z2) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            if (exceptionResult == null || (msg = exceptionResult.getMsg()) == null) {
                                msg = "fetch insert effect list fail!";
                            }
                            InfiniSlideMob.LIZ(creationData, "0", jCurrentTimeMillis, strJoinToString$default, "", str, msg);
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(List<Effect> list) {
                            SlipEffect slipHotEffect;
                            List<Effect> list2 = list;
                            ArrayList arrayList = new ArrayList();
                            if (list2 != null) {
                                C0UAM c0uam = this.LIZ;
                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                                for (Effect effect : list2) {
                                    if (c0uam.LIZJ.invoke(effect).booleanValue()) {
                                        slipHotEffect = new SlipEffect.SlipUnusableEffect(effect);
                                    } else {
                                        slipHotEffect = new SlipEffect.SlipHotEffect(effect, "insert_Effect");
                                    }
                                    arrayList2.add(slipHotEffect);
                                }
                                arrayList.addAll(arrayList2);
                            }
                            CollectionsKt__MutableCollectionsKt.retainAll((List) arrayList, (Function1) AFLambdaS375S0000000_18.get$arr$(226));
                            boolean z4 = !arrayList.isEmpty();
                            String str = ProfileManager.VERSION;
                            if (z4) {
                                ToolsLogUtil.i(C1098190eZi.LIZIZ, "fetchInsertEffectList onSuccess");
                                this.LIZ.LIZLLL.invoke(arrayList, Boolean.valueOf(z2));
                                CreationData creationData = this.LIZ.LIZ;
                                long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ.LJ;
                                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(inheritPropList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                                String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS375S0000000_18.get$arr$(227), 30, null);
                                if (!z2) {
                                    str = "0";
                                }
                                InfiniSlideMob.LIZ(creationData, ProfileManager.VERSION, jCurrentTimeMillis, strJoinToString$default, strJoinToString$default2, str, "");
                                return;
                            }
                            ToolsLogUtil.i(C1098190eZi.LIZIZ, "fetchInsertEffectList onSuccess, but all effect be filtered");
                            CreationData creationData2 = this.LIZ.LIZ;
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - this.LIZ.LJ;
                            String strJoinToString$default3 = CollectionsKt___CollectionsKt.joinToString$default(inheritPropList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                            if (!z2) {
                                str = "0";
                            }
                            InfiniSlideMob.LIZ(creationData2, "0", jCurrentTimeMillis2, strJoinToString$default3, "", str, "all effects be filtered");
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        String propId = insertConfig.getPropId();
        if (propId == null || propId.length() == 0 || (arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(insertConfig.getPropId())) == null) {
            return;
        }
        this.LJ = System.currentTimeMillis();
        InterfaceC700130RRo interfaceC700130RRo2 = this.LIZIZ;
        if (interfaceC700130RRo2 == null) {
            return;
        }
        interfaceC700130RRo2.LIZJ(arrayListArrayListOf, true, null, new IFetchEffectListListener() { // from class: X.0UAN
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
            public final void onFail(ExceptionResult exceptionResult) {
                String str;
                String msg;
                C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchInsertEffectList onFail, e = ");
                sb.append(exceptionResult);
                sb.append(", effectIds = ");
                sb.append(arrayListArrayListOf);
                ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
                CreationData creationData = this.LIZ.LIZ;
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ.LJ;
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayListArrayListOf, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                if (z3) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                if (exceptionResult == null || (msg = exceptionResult.getMsg()) == null) {
                    msg = "fetch insert effect list fail!";
                }
                InfiniSlideMob.LIZ(creationData, "0", jCurrentTimeMillis, strJoinToString$default, "", str, msg);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(List<Effect> list) {
                SlipEffect slipHotEffect;
                List<Effect> list2 = list;
                ArrayList arrayList = new ArrayList();
                if (list2 != null) {
                    C0UAM c0uam = this.LIZ;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    for (Effect effect : list2) {
                        if (c0uam.LIZJ.invoke(effect).booleanValue()) {
                            slipHotEffect = new SlipEffect.SlipUnusableEffect(effect);
                        } else {
                            slipHotEffect = new SlipEffect.SlipHotEffect(effect, "insert_Effect");
                        }
                        arrayList2.add(slipHotEffect);
                    }
                    arrayList.addAll(arrayList2);
                }
                CollectionsKt__MutableCollectionsKt.retainAll((List) arrayList, (Function1) AFLambdaS375S0000000_18.get$arr$(226));
                boolean z4 = !arrayList.isEmpty();
                String str = ProfileManager.VERSION;
                if (z4) {
                    ToolsLogUtil.i(C1098190eZi.LIZIZ, "fetchInsertEffectList onSuccess");
                    this.LIZ.LIZLLL.invoke(arrayList, Boolean.valueOf(z3));
                    CreationData creationData = this.LIZ.LIZ;
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ.LJ;
                    String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayListArrayListOf, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                    String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS375S0000000_18.get$arr$(227), 30, null);
                    if (!z3) {
                        str = "0";
                    }
                    InfiniSlideMob.LIZ(creationData, ProfileManager.VERSION, jCurrentTimeMillis, strJoinToString$default, strJoinToString$default2, str, "");
                    return;
                }
                ToolsLogUtil.i(C1098190eZi.LIZIZ, "fetchInsertEffectList onSuccess, but all effect be filtered");
                CreationData creationData2 = this.LIZ.LIZ;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - this.LIZ.LJ;
                String strJoinToString$default3 = CollectionsKt___CollectionsKt.joinToString$default(arrayListArrayListOf, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                if (!z3) {
                    str = "0";
                }
                InfiniSlideMob.LIZ(creationData2, "0", jCurrentTimeMillis2, strJoinToString$default3, "", str, "all effects be filtered");
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0UAM(CreationData creationData, InterfaceC700130RRo stickerDataManager, Function1<? super Effect, Boolean> forceFilter, Function2<? super List<SlipEffect>, ? super Boolean, Unit> onFetchInsertDataSuccess) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(forceFilter, "forceFilter");
        Intrinsics.checkNotNullParameter(onFetchInsertDataSuccess, "onFetchInsertDataSuccess");
        this.LIZ = creationData;
        this.LIZIZ = stickerDataManager;
        this.LIZJ = forceFilter;
        this.LIZLLL = onFetchInsertDataSuccess;
        this.LJFF = SlideFetchScene.FETCH_INSERT_DATA;
    }
}
