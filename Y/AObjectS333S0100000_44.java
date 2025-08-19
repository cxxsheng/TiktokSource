package Y;

import X.AbstractViewOnClickListenerC2252161Cyh;
import X.AnonymousClass1955;
import X.C21381818fF;
import X.C215235195a;
import X.C21604219a1;
import X.C21607219aV;
import X.CallableC21450918qO;
import X.InterfaceC21598119Xs;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.ui.FeedAnchorLayout;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.ui.AvatarImageWithLive;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.metrics.VideoPlayEvent;
import com.ss.android.ugc.aweme.metrics.VideoPlayFinishEvent;
import com.ss.android.ugc.aweme.metrics.VideoPlayTimeEvent;
import com.ss.android.ugc.aweme.miniapp.ad.BdpAdDependServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.aweme.paas.CallScope;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;

/* loaded from: classes40.dex */
public class AObjectS333S0100000_44 implements Function1 {
    public final int $t;
    public Object l0;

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
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            default:
                return null;
        }
    }

    public AObjectS333S0100000_44(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$14(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        ((VideoPlayEvent) aObjectS333S0100000_44.l0).LIZLLL("enter_method", (String) obj);
        return null;
    }

    public static final Object invoke$17(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        ((VideoPlayFinishEvent) aObjectS333S0100000_44.l0).LIZLLL("enter_method", (String) obj);
        return null;
    }

    public static final Object invoke$18(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        ((VideoPlayTimeEvent) aObjectS333S0100000_44.l0).LIZLLL("enter_method", (String) obj);
        return null;
    }

    public static final Object invoke$0(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        C21381818fF c21381818fF = (C21381818fF) aObjectS333S0100000_44.l0;
        CallScope callScope = (CallScope) obj;
        c21381818fF.getClass();
        callScope.on(2, new AObjectS522S0100000_44(c21381818fF, 1));
        return callScope.onDefault(new AObjectS522S0100000_44(c21381818fF, 2));
    }

    public static final Object invoke$1(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        C21381818fF c21381818fF = (C21381818fF) aObjectS333S0100000_44.l0;
        CallScope callScope = (CallScope) obj;
        c21381818fF.getClass();
        callScope.on(2, new ARunnableS380S0100000_44(c21381818fF, 3));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$10(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        C21604219a1 c21604219a1 = (C21604219a1) aObjectS333S0100000_44.l0;
        CallScope callScope = (CallScope) obj;
        c21604219a1.getClass();
        callScope.on(4, new ARunnableS380S0100000_44(c21604219a1, 56));
        return callScope.onDefault(new ARunnableS380S0100000_44(c21604219a1, 58));
    }

    public static final Object invoke$12(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        AvatarImageWithLive avatarImageWithLive = (AvatarImageWithLive) aObjectS333S0100000_44.l0;
        CallScope callScope = (CallScope) obj;
        avatarImageWithLive.getClass();
        callScope.on(3, new ARunnableS380S0100000_44(avatarImageWithLive, 69));
        return callScope.onDefault(new ARunnableS380S0100000_44(avatarImageWithLive, 72));
    }

    public static final Object invoke$13(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        VideoPlayEvent videoPlayEvent = (VideoPlayEvent) aObjectS333S0100000_44.l0;
        CallScope callScope = (CallScope) obj;
        videoPlayEvent.getClass();
        callScope.on(3, new ARunnableS380S0100000_44(videoPlayEvent, 73));
        return callScope.onDefault(new ARunnableS380S0100000_44(videoPlayEvent, 75));
    }

    public static final Object invoke$15(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        EnterPersonalDetailEvent enterPersonalDetailEvent = (EnterPersonalDetailEvent) aObjectS333S0100000_44.l0;
        CallScope callScope = (CallScope) obj;
        enterPersonalDetailEvent.getClass();
        callScope.on(2, new ARunnableS380S0100000_44(enterPersonalDetailEvent, 74));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$16(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        VideoPlayEvent videoPlayEvent = (VideoPlayEvent) aObjectS333S0100000_44.l0;
        CallScope callScope = (CallScope) obj;
        videoPlayEvent.getClass();
        callScope.on(3, new ARunnableS380S0100000_44(videoPlayEvent, 76));
        return callScope.onDefault(new ARunnableS380S0100000_44(videoPlayEvent, 77));
    }

    public static final Object invoke$2(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        C21381818fF c21381818fF = (C21381818fF) aObjectS333S0100000_44.l0;
        CallScope callScope = (CallScope) obj;
        c21381818fF.getClass();
        callScope.on(2, new ARunnableS380S0100000_44(c21381818fF, 4));
        return callScope.onDefault(new ARunnableS380S0100000_44(c21381818fF, 5));
    }

    public static final Object invoke$20(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        ((IExternalService) obj).configService().avsettingsConfig().updateABTestModel((JsonObject) aObjectS333S0100000_44.l0);
        return null;
    }

    public static final Object invoke$21(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        AbstractViewOnClickListenerC2252161Cyh abstractViewOnClickListenerC2252161Cyh = (AbstractViewOnClickListenerC2252161Cyh) aObjectS333S0100000_44.l0;
        CallScope callScope = (CallScope) obj;
        abstractViewOnClickListenerC2252161Cyh.getClass();
        callScope.on(5, new ARunnableS380S0100000_44(abstractViewOnClickListenerC2252161Cyh, 80));
        return callScope.onDefault(new ARunnableS166S0000000_44(3));
    }

    public static final Object invoke$3(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        C21381818fF c21381818fF = (C21381818fF) aObjectS333S0100000_44.l0;
        CallScope callScope = (CallScope) obj;
        c21381818fF.getClass();
        callScope.on(2, new AObjectS522S0100000_44(c21381818fF, 0));
        return callScope.onDefault(new AObjectS47S0000000_44(6));
    }

    public static final Object invoke$6(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        C21604219a1 c21604219a1 = (C21604219a1) aObjectS333S0100000_44.l0;
        CallScope callScope = (CallScope) obj;
        c21604219a1.getClass();
        callScope.on(3, new ARunnableS380S0100000_44(c21604219a1, 62));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$7(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        return Boolean.valueOf(!((C21607219aV) aObjectS333S0100000_44.l0).LJJLIIIIJ((View) obj));
    }

    public static final Object invoke$8(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        return Boolean.valueOf(!((C21607219aV) aObjectS333S0100000_44.l0).LJJLIIIIJ((View) obj));
    }

    public static final Object invoke$9(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        InterfaceC21598119Xs interfaceC21598119Xs;
        Integer num = (Integer) aObjectS333S0100000_44.l0;
        View view = (View) obj;
        if (view != null && (interfaceC21598119Xs = ((FeedAnchorLayout) view).r) != null && num != null) {
            interfaceC21598119Xs.LJIIIIZZ(num.intValue());
            return null;
        }
        return null;
    }

    public static final Object invoke$11(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        C21604219a1 c21604219a1 = (C21604219a1) aObjectS333S0100000_44.l0;
        CallScope callScope = (CallScope) obj;
        c21604219a1.getClass();
        callScope.on(3, new ARunnableS380S0100000_44(c21604219a1, 49));
        callScope.on(4, new ARunnableS380S0100000_44(c21604219a1, 50));
        return callScope.onDefault(new ARunnableS380S0100000_44(c21604219a1, 52));
    }

    public static final Object invoke$22(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        CallableC21450918qO callableC21450918qO = (CallableC21450918qO) aObjectS333S0100000_44.l0;
        ((ReentrantLock) callableC21450918qO.a).lock();
        try {
            callableC21450918qO.c.set(obj);
            callableC21450918qO.b.signalAll();
            ((ReentrantLock) callableC21450918qO.a).unlock();
            return null;
        } catch (Throwable th) {
            ((ReentrantLock) callableC21450918qO.a).unlock();
            throw th;
        }
    }

    public static final Object invoke$23(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        CallableC21450918qO callableC21450918qO = (CallableC21450918qO) aObjectS333S0100000_44.l0;
        ((ReentrantLock) callableC21450918qO.a).lock();
        try {
            callableC21450918qO.d.set(obj);
            callableC21450918qO.b.signalAll();
            ((ReentrantLock) callableC21450918qO.a).unlock();
            return null;
        } catch (Throwable th) {
            ((ReentrantLock) callableC21450918qO.a).unlock();
            throw th;
        }
    }

    public static final Object invoke$4(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        AnonymousClass1955 anonymousClass1955 = (AnonymousClass1955) aObjectS333S0100000_44.l0;
        C215235195a c215235195a = (C215235195a) obj;
        ViewUtils.LIZLLL(anonymousClass1955.LJFF);
        c215235195a.getClass();
        c215235195a.LIZ = anonymousClass1955.LJIILIIL();
        if (anonymousClass1955.LIZLLL.isLive() && anonymousClass1955.LIZLLL.getNewRoomStruct() != null) {
            c215235195a.LIZIZ = Long.valueOf(anonymousClass1955.LIZLLL.getNewRoomStruct().id);
            return null;
        }
        return null;
    }

    public static final Object invoke$5(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        AnonymousClass1955 anonymousClass1955 = (AnonymousClass1955) aObjectS333S0100000_44.l0;
        C215235195a c215235195a = (C215235195a) obj;
        c215235195a.LIZ = anonymousClass1955.LJIILIIL();
        if (anonymousClass1955.LIZLLL.isLive() && anonymousClass1955.LIZLLL.getNewRoomStruct() != null) {
            c215235195a.LIZIZ = Long.valueOf(anonymousClass1955.LIZLLL.getNewRoomStruct().id);
            return null;
        }
        return null;
    }

    public static final Object invoke$19(AObjectS333S0100000_44 aObjectS333S0100000_44, Object obj) {
        BdpAdDependServiceImpl bdpAdDependServiceImpl = (BdpAdDependServiceImpl) aObjectS333S0100000_44.l0;
        CallScope callScope = (CallScope) obj;
        bdpAdDependServiceImpl.getClass();
        callScope.on(2, new AObjectS47S0000000_44(16));
        callScope.on(4, new AObjectS47S0000000_44(17));
        callScope.on(3, new AObjectS47S0000000_44(18));
        callScope.on(6, new AObjectS47S0000000_44(19));
        callScope.on(1, new AObjectS47S0000000_44(15));
        return callScope.onDefault(new AObjectS522S0100000_44(bdpAdDependServiceImpl, 39));
    }
}
