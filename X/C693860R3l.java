package X;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0R3l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C693860R3l extends C0RQ2 implements C0ROB, ByteXGenericLifecycleObserver {
    public final Lazy<InterfaceC693880R3n> b;
    public final Function0<Unit> c;
    public final HandlerC285110Azi d;
    public Effect e;

    @Override // X.C0RQ2
    public final void LJ() {
        this.e = null;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        if (this.b.isInitialized()) {
            this.b.getValue().onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private final void onStop() {
        if (this.b.isInitialized()) {
            this.b.getValue().pauseGame();
        }
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return C699860RQn.LJIIJJI(session.LIZ);
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        this.c.invoke();
        this.e = session.LIZ;
    }

    public C693860R3l(LifecycleOwner lifecycleOwner, Lazy gameModule) {
        AFLambdaS314S0000000_16 stopAutoPlayMusic = AFLambdaS314S0000000_16.get$arr$(674);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(gameModule, "gameModule");
        Intrinsics.checkNotNullParameter(stopAutoPlayMusic, "stopAutoPlayMusic");
        this.b = gameModule;
        this.c = stopAutoPlayMusic;
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(lifecycleOwner);
        QmiHandler.setName2(handlerC285110Azi, "GameStickerHandler_<init>_safeHandler");
        this.d = handlerC285110Azi;
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    @Override // X.C0ROB
    public final void onMessageReceived(final int i, final int i2, final int i3, final String str) {
        if (!C699860RQn.LJIIJJI(this.e)) {
            return;
        }
        this.d.post(new Runnable() { // from class: X.0R3m
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String unzipPath;
                int i4 = i;
                if (i4 != 45) {
                    if (i4 == 48) {
                        this.b.getValue().LIZLLL();
                        return;
                    }
                    return;
                }
                if (i2 != 2) {
                    return;
                }
                C693860R3l c693860R3l = this;
                int i5 = i3;
                String str2 = str;
                c693860R3l.getClass();
                try {
                    String strOptString = new JSONObject(str2).optString("effectPath");
                    Effect effect = c693860R3l.e;
                    String unzipPath2 = null;
                    if (effect != null) {
                        unzipPath = effect.getUnzipPath();
                    } else {
                        unzipPath = null;
                    }
                    if (TextUtils.isEmpty(unzipPath)) {
                        return;
                    }
                    Intrinsics.checkNotNull(strOptString);
                    Effect effect2 = c693860R3l.e;
                    if (effect2 != null) {
                        unzipPath2 = effect2.getUnzipPath();
                    }
                    Intrinsics.checkNotNull(unzipPath2);
                    if (!StringsKt__StringsKt.contains((CharSequence) strOptString, (CharSequence) unzipPath2, true)) {
                        return;
                    }
                    c693860R3l.b.getValue().LIZ(str2, i5, c693860R3l.e);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pre.ha.gam145", "enga", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
