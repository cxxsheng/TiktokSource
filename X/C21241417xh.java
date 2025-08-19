package X;

import Y.AConsumerS130S0100000_43;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.app.ComponentActivity;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.profit.format.voicechat.fragment.FormatVoiceChatFragment$onViewCreated$4$2;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17xh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21241417xh extends FrameLayout implements InterfaceC21243817y5 {
    public C2354331Gz6 a;
    public InterfaceC21242017xn b;
    public final BehaviorSubject<C21241917xm> c;
    public final ArrayDeque<C21241917xm> d;
    public final ArrayList<C21241917xm> e;
    public final CompositeDisposable f;
    public boolean g;
    public final Lazy h;
    public final Lazy i;
    public final C21241517xi j;

    @Override // X.InterfaceC21243817y5
    public View getView() {
        return this;
    }

    private final InterfaceC21223717uq getLogger() {
        return (InterfaceC21223717uq) this.i.getValue();
    }

    public final AssetsService getAssetsManager() {
        return (AssetsService) this.h.getValue();
    }

    @Override // X.InterfaceC21243817y5
    public final void release() {
        this.f.dispose();
        C2354331Gz6 c2354331Gz6 = this.a;
        if (c2354331Gz6 != null) {
            c2354331Gz6.LIZJ = null;
            c2354331Gz6.LIZIZ(this);
        }
        C2354331Gz6 c2354331Gz62 = this.a;
        if (c2354331Gz62 != null) {
            c2354331Gz62.LIZLLL();
        }
        this.a = null;
        getAssetsManager().jd(this.j);
    }

    public final void LIZJ() {
        InterfaceC21242017xn interfaceC21242017xn;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on play finished, is queue empty: ");
        sb.append(this.d.isEmpty());
        LIZIZ(StringBuilderCache.release(sb));
        this.g = false;
        C21241917xm value = this.c.getValue();
        if (value != null && (interfaceC21242017xn = this.b) != null) {
            interfaceC21242017xn.LIZIZ(value);
        }
        if (!this.d.isEmpty()) {
            this.c.onNext(this.d.removeFirst());
        }
    }

    public final void LIZLLL(FormatVoiceChatFragment$onViewCreated$4$2 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = listener;
    }

    public final void LIZIZ(String str) {
        getLogger().LJIIJJI("GiftPlayerView", str);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.for.GiftPlayerView", "com_bytedance_android_livesdk_gift_format_GiftPlayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC21243817y5
    public final void LIZ(IGift gift) {
        String str;
        List<String> urls;
        Intrinsics.checkNotNullParameter(gift, "gift");
        long id = gift.getId();
        String name = gift.getName();
        IImageModel image = gift.getImage();
        if (image == null || (urls = image.getUrls()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls)) == null) {
            str = "";
        }
        C21241917xm c21241917xm = new C21241917xm(id, gift.getPrimaryEffectId(), name, str);
        if (gift.getType() == 2) {
            if (getAssetsManager().Wa(c21241917xm.LIZLLL) == null) {
                LIZIZ("assets manager is not ready");
                this.e.add(c21241917xm);
                getAssetsManager().Mv0(2, c21241917xm.LIZLLL, "FormatGift", false);
                return;
            } else {
                this.d.addLast(c21241917xm);
                if (!this.g) {
                    this.c.onNext(this.d.removeFirst());
                    return;
                }
                return;
            }
        }
        LIZIZ("not mp4 gift, stop play");
        InterfaceC21242017xn interfaceC21242017xn = this.b;
        if (interfaceC21242017xn != null) {
            interfaceC21242017xn.LIZIZ(c21241917xm);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0shA, X.17xi] */
    public C21241417xh(Context context) throws SecurityException {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        BehaviorSubject<C21241917xm> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.c = behaviorSubjectCreate;
        this.d = new ArrayDeque<>();
        this.e = new ArrayList<>();
        InterfaceC1606650rno interfaceC1606650rno = new InterfaceC1606650rno() { // from class: X.17xj
            @Override // X.InterfaceC1606650rno
            public final void LIZ(int i, int i2) {
            }

            @Override // X.InterfaceC1606650rno
            public final /* synthetic */ void LIZIZ(Map map) {
            }

            @Override // X.InterfaceC1606650rno
            public final void LIZJ(float f, float f2, float f3, float f4) {
            }

            @Override // X.InterfaceC1606650rno
            public final void onEnd() {
                this.LIZ.LIZJ();
            }

            @Override // X.InterfaceC1606650rno
            public final void onStop() {
                this.LIZ.LIZJ();
            }

            @Override // X.InterfaceC1606650rno
            public final void onFirstFrame() {
                InterfaceC21242017xn interfaceC21242017xn;
                C21241417xh c21241417xh = this.LIZ;
                c21241417xh.LIZIZ("on first frame");
                C21241917xm value = c21241417xh.c.getValue();
                if (value != null && (interfaceC21242017xn = c21241417xh.b) != null) {
                    interfaceC21242017xn.LIZ(value);
                }
            }

            @Override // X.InterfaceC1606650rno
            public final void onStart() {
                long j;
                int duration;
                C21241417xh c21241417xh = this.LIZ;
                c21241417xh.LIZIZ("on play start");
                C21241917xm value = c21241417xh.c.getValue();
                if (value != null) {
                    C2354331Gz6 c2354331Gz6 = c21241417xh.a;
                    if (c2354331Gz6 != null) {
                        C2354571GzU c2354571GzU = c2354331Gz6.LIZLLL;
                        if (c2354571GzU != null) {
                            duration = c2354571GzU.getDuration();
                        } else {
                            duration = 0;
                        }
                        j = duration;
                    } else {
                        j = 0;
                    }
                    value.LJ = j;
                    InterfaceC21242017xn interfaceC21242017xn = c21241417xh.b;
                    if (interfaceC21242017xn != null) {
                        interfaceC21242017xn.LIZJ(value);
                    }
                }
            }
        };
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.f = compositeDisposable;
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(65));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(66));
        ?? r3 = new InterfaceC1640970shA() { // from class: X.17xi
            @Override // X.InterfaceC1640970shA
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1640970shA
            public final void LIZ(List<? extends IAssetsModel> assetsModels) {
                Intrinsics.checkNotNullParameter(assetsModels, "assetsModels");
                Iterator<C21241917xm> it = this.LIZ.e.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C21241917xm next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    C21241917xm c21241917xm = next;
                    if (this.LIZ.getAssetsManager().Wa(c21241917xm.LIZLLL) != null) {
                        this.LIZ.d.addLast(c21241917xm);
                        it.remove();
                    }
                }
                if (!this.LIZ.g && (!r1.d.isEmpty())) {
                    C21241417xh c21241417xh = this.LIZ;
                    c21241417xh.c.onNext(c21241417xh.d.removeFirst());
                }
            }
        };
        this.j = r3;
        C2354311Gz4 c2354311Gz4LIZLLL = C2354311Gz4.LIZLLL();
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C2354331Gz6 c2354331Gz6LIZJ = c2354311Gz4LIZLLL.LIZJ((ComponentActivity) context2);
        this.a = c2354331Gz6LIZJ;
        c2354331Gz6LIZJ.LIZJ = interfaceC1606650rno;
        C2354331Gz6 c2354331Gz6 = this.a;
        if (c2354331Gz6 != null) {
            c2354331Gz6.LIZ(this);
        }
        DisposableKt.bind(behaviorSubjectCreate.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 287), 158)), compositeDisposable);
        getAssetsManager().jb(r3);
    }
}
