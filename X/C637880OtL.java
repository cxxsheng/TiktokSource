package X;

import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdk.config.LIVECORE_VE_TEXTURE_HD;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OtL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C637880OtL implements IFilterManager.FaceDetectListener, IFilterManager.EffectMsgListener, IFilterManager.ExpressionDetectListener, InterfaceC1439660nST, InterfaceC637940OtR {
    public final InterfaceC637760Ot9 a;
    public InterfaceC638400OuB b;
    public C630360OhD c;
    public C631610OjE d;
    public ArrayList<IVideoEffectProcessor.FaceDetectListener> e;
    public InterfaceC637860OtJ f;
    public InterfaceC639450Ovs g;
    public final PropertyOwner<Integer> h = new PropertyOwner<>(0);
    public final ArrayList<C672470QJe> i = new ArrayList<>();

    @Override // X.InterfaceC637940OtR
    public final ArrayList<C672470QJe> LIZIZ() {
        return this.i;
    }

    public final Observable<Integer> LJFF() {
        return C0PBC.LIZJ(this.h);
    }

    public C637880OtL() {
        InterfaceC637760Ot9 interfaceC637760Ot9Invoke;
        Function0<? extends InterfaceC637760Ot9> function0 = C637800OtD.LIZIZ;
        if (function0 != null) {
            interfaceC637760Ot9Invoke = function0.invoke();
        } else {
            interfaceC637760Ot9Invoke = null;
        }
        this.a = interfaceC637760Ot9Invoke;
    }

    @Override // X.InterfaceC637940OtR
    @Deprecated(message = "")
    public final void LIZ(InterfaceC637860OtJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f = listener;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor.ExpressionDetectListener
    public final void onExpressionDetectResultCallback(IVideoEffectProcessor.ExpressionBundle[] expressionBundleArr) {
        if (expressionBundleArr != null) {
            MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0OtN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                }
            });
        }
    }

    @Override // X.InterfaceC1439660nST
    public final void LIZLLL(C637820OtF effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        effect.LIZ = this.b;
        effect.LIZIZ = new WeakReference<>(this.d);
        effect.LIZJ = true;
        effect.LIZLLL = true;
    }

    @Override // X.InterfaceC637940OtR
    public final synchronized void LJ(IVideoEffectProcessor.FaceDetectListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.e == null) {
            this.e = new ArrayList<>();
        }
        ArrayList<IVideoEffectProcessor.FaceDetectListener> arrayList = this.e;
        if (arrayList != null) {
            arrayList.add(listener);
        }
    }

    @Override // X.InterfaceC637940OtR
    public final synchronized void LIZJ(C1437910nPe listener) {
        ArrayList<IVideoEffectProcessor.FaceDetectListener> arrayList;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ArrayList<IVideoEffectProcessor.FaceDetectListener> arrayList2 = this.e;
        if (arrayList2 == null) {
            return;
        }
        int size = arrayList2.size();
        while (true) {
            size--;
            if (size > 0) {
                if (arrayList2.get(size) == listener && (arrayList = this.e) != null) {
                    arrayList.remove(size);
                }
            } else {
                return;
            }
        }
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor.FaceDetectListener
    public final void onFaceDetectResultCallback(final int i) {
        ArrayList<IVideoEffectProcessor.FaceDetectListener> arrayList = this.e;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = size - 1;
                arrayList.get(size).onFaceDetectResultCallback(i);
                if (i2 < 0) {
                    break;
                } else {
                    size = i2;
                }
            }
        }
        MainThreadPostUtils.LIZIZ(new Runnable(i) { // from class: X.0OuP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<String> list = LiveEffectContext.LJII;
                C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().LLLLZ(ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
            }
        });
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor.EffectMsgListener
    public final void onMessageReceived(final int i, final int i2, final int i3, final String str) {
        if (i == 2139095041) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("arg = ");
            sb.append(i2);
            sb.append(' ');
            sb.append(i3);
            sb.append("  ");
            sb.append(str);
            ALogger.i("NewStartLiveFragmentTag", StringBuilderCache.release(sb));
            this.h.LIZJ(1);
            Boolean value = LIVECORE_VE_TEXTURE_HD.INSTANCE.getValue();
            InterfaceC639450Ovs interfaceC639450Ovs = this.g;
            if (interfaceC639450Ovs != null) {
                Intrinsics.checkNotNull(value);
                interfaceC639450Ovs.P(value.booleanValue());
                return;
            }
            return;
        }
        MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0OtM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C637880OtL c637880OtL = this.a;
                if (c637880OtL.f == null) {
                    c637880OtL.i.add(new C672470QJe(i, i2, i3, str));
                    if (this.a.i.size() > 1000) {
                        this.a.i.clear();
                    }
                }
                InterfaceC637860OtJ interfaceC637860OtJ = this.a.f;
                if (interfaceC637860OtJ != null) {
                    interfaceC637860OtJ.onMessageReceived(i, i2, i3, str);
                }
            }
        });
    }
}
