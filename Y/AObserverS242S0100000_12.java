package Y;

import X.C0GCY;
import X.C0GU1;
import X.C0GU2;
import X.C0K58;
import X.C0XZO;
import X.C1361520lQR;
import X.C1676140tbt;
import X.C21643019gH;
import X.C527550Kfm;
import X.C565130LzI;
import X.C816770VuC;
import X.C848190X9a;
import X.InterfaceC535510Ksc;
import android.text.TextUtils;
import androidx.lifecycle.Observer;
import com.bytedance.common.ultra.danmaku.util.DanmakuLogInstanceHolder;
import com.bytedance.common.ultra.danmaku.util.IDanmakuALog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuActivityLayerPresenter;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuActivityLayerPresenter$observeVM$1$2;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuActivityLayerPresenter$observeVM$2$2;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuActivityLayerPresenter$tryPlayAlphaVideo$1;
import com.ss.android.ugc.aweme.feed.danmaku.ab.gecko.DanmakuEggSwitch;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedLittleBellPresenter;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.ObservableEmitter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes5.dex */
public class AObserverS242S0100000_12 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
        }
    }

    public AObserverS242S0100000_12(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$8(AObserverS242S0100000_12 aObserverS242S0100000_12, Object obj) {
        Pair<Integer, Integer> it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1676140tbt) aObserverS242S0100000_12.l0).d0(it);
    }

    public static final void onChanged$0(AObserverS242S0100000_12 aObserverS242S0100000_12, Object obj) {
        InterfaceC535510Ksc interfaceC535510Ksc;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (TextUtils.equals("USER", it) && (interfaceC535510Ksc = ((C0XZO) aObserverS242S0100000_12.l0).LIZJ) != null) {
            interfaceC535510Ksc.LIZLLL(null, "", true);
        }
    }

    public static final void onChanged$11(AObserverS242S0100000_12 aObserverS242S0100000_12, Object obj) {
        C1361520lQR c1361520lQR = (C1361520lQR) aObserverS242S0100000_12.l0;
        List<Effect> list = (List) obj;
        if (c1361520lQR.a != null && c1361520lQR.b.isAdded()) {
            c1361520lQR.LIZ(list);
        }
    }

    public static final void onChanged$12(AObserverS242S0100000_12 aObserverS242S0100000_12, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((ObservableEmitter) aObserverS242S0100000_12.l0).onNext("fmp结束");
        ((ObservableEmitter) aObserverS242S0100000_12.l0).onComplete();
    }

    public static final void onChanged$3(AObserverS242S0100000_12 aObserverS242S0100000_12, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            FeedLittleBellPresenter feedLittleBellPresenter = (FeedLittleBellPresenter) aObserverS242S0100000_12.l0;
            feedLittleBellPresenter.getClass();
            C816770VuC.LIZJ(feedLittleBellPresenter, 8);
        }
    }

    public static final void onChanged$9(AObserverS242S0100000_12 aObserverS242S0100000_12, Object obj) {
        ((C1676140tbt) aObserverS242S0100000_12.l0).c0(Integer.valueOf(((Number) obj).intValue()));
    }

    public static final void onChanged$4(AObserverS242S0100000_12 aObserverS242S0100000_12, Object obj) {
        boolean z;
        if (((ChatListLogic) aObserverS242S0100000_12.l0).findAndJumpToSpecifiedMsgRunnable != null) {
            IMModuleTag iMModuleTag = IMModuleTag.MESSAGE_ANCHOR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRefreshCallback findAndJumpToSpecifiedMsgRunnable = ");
            if (((ChatListLogic) aObserverS242S0100000_12.l0).findAndJumpToSpecifiedMsgRunnable != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            Runnable runnable = ((ChatListLogic) aObserverS242S0100000_12.l0).findAndJumpToSpecifiedMsgRunnable;
            if (runnable != null) {
                runnable.run();
            }
            ((ChatListLogic) aObserverS242S0100000_12.l0).findAndJumpToSpecifiedMsgRunnable = null;
        }
    }

    public static final void onChanged$5(AObserverS242S0100000_12 aObserverS242S0100000_12, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        IMLog iMLog = IMLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" persist pageSelectedLiveData ");
        sb.append(zBooleanValue);
        C21643019gH.LIZIZ(iMLog, StringBuilderCache.release(sb));
        ((Ref.BooleanRef) aObserverS242S0100000_12.l0).element = zBooleanValue;
    }

    public static final void onChanged$6(AObserverS242S0100000_12 aObserverS242S0100000_12, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        IMLog iMLog = IMLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" persist feedViewPagerPageSelected ");
        sb.append(zBooleanValue);
        C21643019gH.LIZIZ(iMLog, StringBuilderCache.release(sb));
        ((Ref.BooleanRef) aObserverS242S0100000_12.l0).element = zBooleanValue;
    }

    public static final void onChanged$7(AObserverS242S0100000_12 aObserverS242S0100000_12, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        IMLog iMLog = IMLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" persist onRefresh ");
        sb.append(zBooleanValue);
        C21643019gH.LIZIZ(iMLog, StringBuilderCache.release(sb));
        if (zBooleanValue) {
            ((Ref.BooleanRef) aObserverS242S0100000_12.l0).element = true;
        }
    }

    public static final void onChanged$10(AObserverS242S0100000_12 aObserverS242S0100000_12, Object obj) {
        C0GU1 c0gu1;
        C1361520lQR c1361520lQR = (C1361520lQR) aObserverS242S0100000_12.l0;
        Boolean bool = (Boolean) obj;
        if (c1361520lQR.a != null && c1361520lQR.b.isAdded()) {
            if (bool.booleanValue()) {
                if (c1361520lQR.g == null) {
                    C0GCY c0gcyLIZ = C0K58.LIZ(c1361520lQR.a, c1361520lQR.e);
                    c1361520lQR.g = c0gcyLIZ;
                    c0gcyLIZ.b.observe(c1361520lQR.a, new AObserverS242S0100000_12(c1361520lQR, 11));
                }
                C0GCY c0gcy = c1361520lQR.g;
                if (c0gcy != null && (c0gu1 = c0gcy.a) != null) {
                    c0gu1.LJJIFFI("douyidou", new C0GU2(c0gcy));
                    return;
                }
                return;
            }
            c1361520lQR.LIZ(new ArrayList());
        }
    }

    public static final void onChanged$2(AObserverS242S0100000_12 aObserverS242S0100000_12, Object obj) {
        IDanmakuALog warnALog;
        Integer numValueOf;
        IDanmakuALog errorALog;
        C848190X9a eggContext = (C848190X9a) obj;
        Intrinsics.checkNotNullParameter(eggContext, "eggContext");
        C527550Kfm c527550Kfm = eggContext.LIZ;
        if (c527550Kfm != null && (numValueOf = Integer.valueOf(c527550Kfm.LIZLLL())) != null) {
            if (numValueOf.intValue() == 1) {
                DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
                if (danmakuLogInstanceHolder.getLevel() <= 6 && (errorALog = danmakuLogInstanceHolder.getErrorALog()) != null) {
                    IDanmakuALog.DefaultImpls.log$default(errorALog, "danmaku_activity", "lottie activity is not supported", null, 4, null);
                    return;
                }
                return;
            }
            if (numValueOf.intValue() == 2) {
                DanmakuActivityLayerPresenter danmakuActivityLayerPresenter = (DanmakuActivityLayerPresenter) aObserverS242S0100000_12.l0;
                BuildersKt__Builders_commonKt.launch$default(C565130LzI.LIZ(danmakuActivityLayerPresenter.getQContext()), null, null, new DanmakuActivityLayerPresenter$tryPlayAlphaVideo$1(danmakuActivityLayerPresenter, new DanmakuActivityLayerPresenter$observeVM$2$2((DanmakuActivityLayerPresenter) aObserverS242S0100000_12.l0), eggContext, null), 3, null);
                return;
            }
        }
        DanmakuLogInstanceHolder danmakuLogInstanceHolder2 = DanmakuLogInstanceHolder.INSTANCE;
        if (danmakuLogInstanceHolder2.getLevel() > 5 || (warnALog = danmakuLogInstanceHolder2.getWarnALog()) == null) {
            return;
        }
        IDanmakuALog.DefaultImpls.log$default(warnALog, "danmaku_activity", "egg type not implemented", null, 4, null);
    }

    public static final void onChanged$1(AObserverS242S0100000_12 aObserverS242S0100000_12, Object obj) {
        IDanmakuALog warnALog;
        Integer numValueOf;
        IDanmakuALog errorALog;
        C848190X9a eggContext = (C848190X9a) obj;
        Intrinsics.checkNotNullParameter(eggContext, "eggContext");
        if (((Boolean) DanmakuEggSwitch.LIZ.getValue()).booleanValue()) {
            C527550Kfm c527550Kfm = eggContext.LIZ;
            if (c527550Kfm != null && (numValueOf = Integer.valueOf(c527550Kfm.LIZLLL())) != null) {
                if (numValueOf.intValue() == 1) {
                    DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
                    if (danmakuLogInstanceHolder.getLevel() <= 6 && (errorALog = danmakuLogInstanceHolder.getErrorALog()) != null) {
                        IDanmakuALog.DefaultImpls.log$default(errorALog, "danmaku_activity", "lottie activity is not supported", null, 4, null);
                        return;
                    }
                    return;
                }
                if (numValueOf.intValue() == 2) {
                    DanmakuActivityLayerPresenter danmakuActivityLayerPresenter = (DanmakuActivityLayerPresenter) aObserverS242S0100000_12.l0;
                    BuildersKt__Builders_commonKt.launch$default(C565130LzI.LIZ(danmakuActivityLayerPresenter.getQContext()), null, null, new DanmakuActivityLayerPresenter$tryPlayAlphaVideo$1(danmakuActivityLayerPresenter, new DanmakuActivityLayerPresenter$observeVM$1$2((DanmakuActivityLayerPresenter) aObserverS242S0100000_12.l0), eggContext, null), 3, null);
                    return;
                }
            }
            DanmakuLogInstanceHolder danmakuLogInstanceHolder2 = DanmakuLogInstanceHolder.INSTANCE;
            if (danmakuLogInstanceHolder2.getLevel() > 5 || (warnALog = danmakuLogInstanceHolder2.getWarnALog()) == null) {
                return;
            }
            IDanmakuALog.DefaultImpls.log$default(warnALog, "danmaku_activity", "egg type not implemented", null, 4, null);
        }
    }
}
