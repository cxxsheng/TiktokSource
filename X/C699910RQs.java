package X;

import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.sticker.types.save_photo.SavePhotoStickerProcessorImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0RQs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699910RQs extends C0RQ2 implements C0ROB, ByteXGenericLifecycleObserver {
    public final AppCompatActivity b;
    public final LifecycleOwner c;
    public final InterfaceC699940RQv d;
    public final InterfaceC699930RQu e;
    public final HandlerC285110Azi f;
    public Effect g;

    @Override // X.C0RQ2
    public final void LJ() {
        this.g = null;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return C0RQX.LJJIJ(session.LIZ);
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        String extra;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        Effect effect = session.LIZ;
        this.g = effect;
        if (effect != null && (extra = effect.getExtra()) != null) {
            try {
                if (!TextUtils.isEmpty(new JSONObject(extra).optString("hint_for_saving_captured_image"))) {
                    this.d.LIZIZ(this.b, this.g);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pre.ha.sav6", "dowwat1mar", "java/lang/Exception", ProfileManager.VERSION);
                this.e.LIZ(e);
            }
        }
    }

    public C699910RQs(AppCompatActivity activity, LifecycleOwner lifecycleOwner, SavePhotoStickerProcessorImpl processor) {
        C0RQ1 logger = C0RQ1.LIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.b = activity;
        this.c = lifecycleOwner;
        this.d = processor;
        this.e = logger;
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(lifecycleOwner);
        QmiHandler.setName2(handlerC285110Azi, "SavePhotoStickerHandler_<init>_safeHandler");
        this.f = handlerC285110Azi;
    }

    @Override // X.C0ROB
    public final void onMessageReceived(final int i, final int i2, int i3, final String str) {
        if (C0RQX.LJJIJ(this.g) && i3 == 0) {
            this.f.post(new Runnable() { // from class: X.0RQt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    String extra;
                    if (i == 69 && i2 == 0) {
                        C699910RQs c699910RQs = this;
                        String str2 = str;
                        Effect effect = c699910RQs.g;
                        if (effect != null && C699860RQn.LJIILJJIL(effect.getExtra(), "need_to_remove_label_for_capture_image")) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c699910RQs.d.LIZJ(str2, z);
                        Effect effect2 = c699910RQs.g;
                        if (effect2 != null && (extra = effect2.getExtra()) != null) {
                            try {
                                c699910RQs.d.LIZ(new JSONObject(extra).optString("hint_for_saving_captured_image"));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pre.ha.sav6", "ustitoa", "java/lang/Exception", ProfileManager.VERSION);
                                c699910RQs.e.LIZ(e);
                            }
                        }
                    }
                }
            });
        }
    }
}
