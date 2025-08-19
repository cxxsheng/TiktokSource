package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.collection.CollectCategoryViewModel;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.profile.dot.DotEvent;
import com.ss.android.ugc.aweme.profile.dot.collect.CollectDotKevaManager;
import com.ss.android.ugc.aweme.profile.panda.network.IPandaNetUrl;
import com.ss.android.ugc.aweme.profile.panda.network.PandaLongConnectionApi;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkRetrofitMaker;
import com.ss.android.ugc.aweme.service.TabChangeServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.10Pe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19282710Pe implements InterfaceC814180Vq1, InterfaceC853880XUx {
    public static final C19282710Pe LIZ = new C19282710Pe();
    public static boolean LIZIZ;

    public static boolean LIZIZ(C853780XUn c853780XUn) {
        Object obj;
        C19282510Pc c19282510Pc;
        int i;
        Boolean boolValueOf = null;
        if (c853780XUn != null) {
            obj = c853780XUn.LJFF;
        } else {
            obj = null;
        }
        if (obj instanceof C19282510Pc) {
            c19282510Pc = (C19282510Pc) obj;
        } else {
            c19282510Pc = null;
        }
        C19269910Kg c19269910Kg = CollectionType.Companion;
        int i2 = -1;
        if (c19282510Pc != null) {
            i = c19282510Pc.LIZ;
        } else {
            i = -1;
        }
        c19269910Kg.getClass();
        CollectionType collectionTypeLIZ = C19269910Kg.LIZ(i);
        if (c19282510Pc != null) {
            boolValueOf = Boolean.valueOf(c19282510Pc.LIZIZ);
        }
        if (C098S.LIZIZ(boolValueOf)) {
            Lazy lazy = CollectDotKevaManager.LIZ;
            if (c19282510Pc != null) {
                i2 = c19282510Pc.LIZ;
            }
            if (CollectDotKevaManager.LIZ(i2) && CollectDotKevaManager.LIZIZ(collectionTypeLIZ)) {
                CollectCategoryViewModel.Companion companion = CollectCategoryViewModel.b;
                String curUserId = AccountProxyService.userService().getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                companion.getClass();
                if (CollectCategoryViewModel.Companion.LIZJ(collectionTypeLIZ, curUserId)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onProfileCollectDotRemove(C1011640cK7 c1011640cK7) {
        C415230G9u.LIZ("remove collect remind dot whether is showing");
        if (LIZIZ) {
            return;
        }
        C19282610Pd c19282610Pd = new C19282610Pd();
        c19282610Pd.LJIILIIL();
        c19282610Pd.LJIJ(2);
        PandaLongConnectionApi pandaLongConnectionApi = PandaLongConnectionApi.CollectPoiGrouponRemindDot;
        C19283210Pj.LIZLLL(new C367701Oe(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(pandaLongConnectionApi.getBizId(), new C19279910Oc(pandaLongConnectionApi.getBizId(), GsonUtil.toJson(c19282610Pd)))), ""));
        C19282610Pd c19282610Pd2 = new C19282610Pd();
        c19282610Pd2.LJIILIIL();
        c19282610Pd2.LJIJ(1);
        C19283210Pj.LIZLLL(new C367701Oe(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(pandaLongConnectionApi.getBizId(), new C19279910Oc(pandaLongConnectionApi.getBizId(), GsonUtil.toJson(c19282610Pd2)))), ""));
        LIZIZ = true;
    }

    @Override // X.InterfaceC853880XUx
    public void onDotEvent(DotEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C853870XUw.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2) {
                EventBusWrapper.unregister(this);
                return;
            }
            return;
        }
        PandaLongConnectionApi pandaLongConnectionApi = PandaLongConnectionApi.CompilationRedDot;
        Class<IPandaNetUrl> cls = PandaNetworkRetrofitMaker.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PandaNet长链接注册 source=");
        sb.append(pandaLongConnectionApi);
        PandaNetworkRetrofitMaker.LIZ(StringBuilderCache.release(sb));
        pandaLongConnectionApi.setResultType(C19279910Oc.class);
        pandaLongConnectionApi.setBlock(new ALambdaS922S0100000_38(pandaLongConnectionApi, 662));
        C19283210Pj.LJ(pandaLongConnectionApi);
        PandaLongConnectionApi pandaLongConnectionApi2 = PandaLongConnectionApi.FollowCollectFolderRedDot;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PandaNet长链接注册 source=");
        sb2.append(pandaLongConnectionApi2);
        PandaNetworkRetrofitMaker.LIZ(StringBuilderCache.release(sb2));
        pandaLongConnectionApi2.setResultType(C19282810Pf.class);
        pandaLongConnectionApi2.setBlock(new ALambdaS922S0100000_38(pandaLongConnectionApi2, 663));
        C19283210Pj.LJ(pandaLongConnectionApi2);
        PandaLongConnectionApi pandaLongConnectionApi3 = PandaLongConnectionApi.CollectPoiGrouponRemindDot;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("PandaNet长链接注册 source=");
        sb3.append(pandaLongConnectionApi3);
        PandaNetworkRetrofitMaker.LIZ(StringBuilderCache.release(sb3));
        pandaLongConnectionApi3.setResultType(C19282610Pd.class);
        pandaLongConnectionApi3.setBlock(new ALambdaS922S0100000_38(pandaLongConnectionApi3, 664));
        C19283210Pj.LJ(pandaLongConnectionApi3);
        EventBusWrapper.register(this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // X.InterfaceC814180Vq1
    public final boolean LIZ(C853780XUn c853780XUn, String tag) {
        Object obj;
        Boolean boolValueOf;
        Object obj2;
        C19282510Pc c19282510Pc;
        C19282510Pc c19282510Pc2;
        FragmentActivity fragmentActivity;
        Object obj3;
        C19282510Pc c19282510Pc3;
        int i;
        boolean zLIZJ;
        Object obj4;
        C19282510Pc c19282510Pc4;
        Boolean boolValueOf2;
        Object obj5;
        C19282510Pc c19282510Pc5;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Boolean boolValueOf3 = null;
        switch (tag.hashCode()) {
            case -2011466248:
                if (!tag.equals("collect_groupon_node")) {
                    return true;
                }
                return LIZIZ(c853780XUn);
            case -1987440052:
                if (!tag.equals("collect_poi_node")) {
                    return true;
                }
                return LIZIZ(c853780XUn);
            case -1111595417:
                if (tag.equals("collect_follow_folder")) {
                    Lazy lazy = CollectDotKevaManager.LIZ;
                    if (!CollectDotKevaManager.LIZIZ(CollectionType.FavoriteFollowedCollectionType)) {
                        return false;
                    }
                    if (c853780XUn != null) {
                        obj = c853780XUn.LJFF;
                    } else {
                        obj = null;
                    }
                    if ((obj instanceof C19282510Pc) && (c19282510Pc2 = (C19282510Pc) obj) != null) {
                        boolValueOf = Boolean.valueOf(c19282510Pc2.LIZJ);
                    } else {
                        boolValueOf = null;
                    }
                    if (!C098S.LIZIZ(boolValueOf)) {
                        if (c853780XUn != null) {
                            obj2 = c853780XUn.LJFF;
                        } else {
                            obj2 = null;
                        }
                        if ((obj2 instanceof C19282510Pc) && (c19282510Pc = (C19282510Pc) obj2) != null) {
                            boolValueOf3 = Boolean.valueOf(c19282510Pc.LIZLLL);
                        }
                        if (!C098S.LIZIZ(boolValueOf3)) {
                            return false;
                        }
                    }
                    return true;
                }
                return true;
            case -1059699070:
                if (tag.equals("my_tab")) {
                    Activity mainActivity = ActivityStack.getMainActivity();
                    if (!(mainActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) mainActivity) == null || C19274310Ly.LIZ()) {
                        return false;
                    }
                    String strSc = TabChangeServiceImpl.LIZJ().LIZ(fragmentActivity).sc();
                    if (c853780XUn != null) {
                        obj3 = c853780XUn.LJFF;
                    } else {
                        obj3 = null;
                    }
                    if (obj3 instanceof C19282510Pc) {
                        c19282510Pc3 = (C19282510Pc) obj3;
                    } else {
                        c19282510Pc3 = null;
                    }
                    C19269910Kg c19269910Kg = CollectionType.Companion;
                    int i2 = -1;
                    if (c19282510Pc3 != null) {
                        i = c19282510Pc3.LIZ;
                    } else {
                        i = -1;
                    }
                    c19269910Kg.getClass();
                    CollectionType collectionTypeLIZ = C19269910Kg.LIZ(i);
                    if (collectionTypeLIZ != CollectionType.UnSupport) {
                        CollectCategoryViewModel.Companion companion = CollectCategoryViewModel.b;
                        String curUserId = AccountProxyService.userService().getCurUserId();
                        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                        companion.getClass();
                        zLIZJ = CollectCategoryViewModel.Companion.LIZJ(collectionTypeLIZ, curUserId);
                    } else {
                        zLIZJ = false;
                    }
                    if (!Intrinsics.areEqual(strSc, "USER")) {
                        Lazy lazy2 = CollectDotKevaManager.LIZ;
                        if (c19282510Pc3 != null) {
                            i2 = c19282510Pc3.LIZ;
                        }
                        if (CollectDotKevaManager.LIZ(i2)) {
                            if (c19282510Pc3 != null) {
                                boolValueOf2 = Boolean.valueOf(c19282510Pc3.LIZIZ);
                            } else {
                                boolValueOf2 = null;
                            }
                            if (C098S.LIZIZ(boolValueOf2) && zLIZJ) {
                                C415230G9u.LIZ("展示“我”红点");
                                return true;
                            }
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("“我”红点不能展示 当前是否位于'我'tab=");
                    sb.append(Intrinsics.areEqual(strSc, "USER"));
                    sb.append("  下发能否展示一级tab=");
                    if (c853780XUn != null) {
                        obj4 = c853780XUn.LJFF;
                    } else {
                        obj4 = null;
                    }
                    if ((obj4 instanceof C19282510Pc) && (c19282510Pc4 = (C19282510Pc) obj4) != null) {
                        boolValueOf3 = Boolean.valueOf(c19282510Pc4.LIZIZ);
                    }
                    sb.append(boolValueOf3);
                    sb.append("   是否缓存有关注收藏夹tab=");
                    sb.append(zLIZJ);
                    C415230G9u.LIZ(StringBuilderCache.release(sb));
                    return false;
                }
                return true;
            case 875580974:
                if (tag.equals("collect_compilation")) {
                    Lazy lazy3 = CollectDotKevaManager.LIZ;
                    if (!CollectDotKevaManager.LIZIZ(CollectionType.MixCollectionType)) {
                        return false;
                    }
                    if (c853780XUn != null) {
                        obj5 = c853780XUn.LJFF;
                    } else {
                        obj5 = null;
                    }
                    if ((obj5 instanceof C19282510Pc) && (c19282510Pc5 = (C19282510Pc) obj5) != null) {
                        boolValueOf3 = Boolean.valueOf(c19282510Pc5.LJ);
                    }
                    if (!C098S.LIZIZ(boolValueOf3)) {
                        return false;
                    }
                    return true;
                }
                return true;
            case 948280289:
                if (tag.equals("collect_tab_node")) {
                    return LIZIZ(c853780XUn);
                }
                return true;
            default:
                return true;
        }
    }
}
