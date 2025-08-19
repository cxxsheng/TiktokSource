package X;

import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.os.Build;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.preview.PreviewFocusScaleGestureListener;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.gesture.EffectGestureDetectorV2;
import com.bytedance.android.live.effect.view.EffectLivePreviewActivityProxy;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ni0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class ViewOnTouchListenerC1449290ni0 implements View.OnTouchListener, InterfaceC1445150nbK {
    public final View a;
    public final InterfaceC1449330ni4 b;
    public final PreviewWidgetContext c;
    public final EffectLivePreviewActivityProxy d;
    public final InputMethodManager e;
    public final EffectGestureDetectorV2 f;
    public Disposable g;
    public boolean h;
    public final C1449270nhy i;
    public final GestureDetector j;
    public final C1449340ni5 k;
    public boolean l;

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    public final void LIZ() {
        this.g = RxBus.LIZJ().LIZIZ(C1449380ni9.class).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 178), NitaOptAB.OPEN_ALL));
    }

    public final void onEvent(C1449380ni9 c1449380ni9) {
        if (c1449380ni9 == null) {
        }
        int i = c1449380ni9.LIZ;
        C1449310ni2 c1449310ni2 = c1449380ni9.LIZIZ;
        switch (i) {
            case 201:
                InterfaceC1449330ni4 interfaceC1449330ni4 = this.b;
                if (interfaceC1449330ni4 != null) {
                    interfaceC1449330ni4.LIZ(c1449310ni2.LIZIZ, c1449310ni2.LIZJ);
                    break;
                }
                break;
            case 202:
                InterfaceC1449330ni4 interfaceC1449330ni42 = this.b;
                if (interfaceC1449330ni42 != null) {
                    interfaceC1449330ni42.LIZIZ(c1449310ni2.LIZIZ, c1449310ni2.LIZJ);
                    break;
                }
                break;
            case 203:
                InterfaceC1449330ni4 interfaceC1449330ni43 = this.b;
                if (interfaceC1449330ni43 != null) {
                    interfaceC1449330ni43.processPanEvent(c1449310ni2.LIZIZ, c1449310ni2.LIZJ, c1449310ni2.LIZLLL, c1449310ni2.LJ, c1449310ni2.LJFF);
                    break;
                }
                break;
            case 204:
                InterfaceC1449330ni4 interfaceC1449330ni44 = this.b;
                if (interfaceC1449330ni44 != null) {
                    interfaceC1449330ni44.processLongPressEvent(c1449310ni2.LIZIZ, c1449310ni2.LIZJ);
                    break;
                }
                break;
            case 205:
                InterfaceC1449330ni4 interfaceC1449330ni45 = this.b;
                if (interfaceC1449330ni45 != null) {
                    interfaceC1449330ni45.processScaleEvent(c1449310ni2.LJI, c1449310ni2.LJFF);
                    break;
                }
                break;
            case 206:
                InterfaceC1449330ni4 interfaceC1449330ni46 = this.b;
                if (interfaceC1449330ni46 != null) {
                    interfaceC1449330ni46.processTouchEvent(c1449310ni2.LIZIZ, c1449310ni2.LIZJ);
                    break;
                }
                break;
            case 207:
                InterfaceC1449330ni4 interfaceC1449330ni47 = this.b;
                if (interfaceC1449330ni47 != null) {
                    interfaceC1449330ni47.LIZJ(c1449310ni2.LIZIZ, c1449310ni2.LIZJ, c1449310ni2.LJIIIIZZ, c1449310ni2.LJIIIZ, (int) c1449310ni2.LJII, c1449310ni2.LJIIJ, c1449310ni2.LJIIJJI);
                    break;
                }
                break;
            case 208:
                PreviewWidgetContext previewWidgetContext = this.c;
                if (previewWidgetContext != null) {
                    int iIntValue = 1 - previewWidgetContext.cl1().getValue().intValue();
                    previewWidgetContext.cl1().setValue(Integer.valueOf(iIntValue));
                    LivePluginProperties.KEY_LIVE_CAMERA_TYPE.LIZJ(Integer.valueOf(iIntValue));
                    break;
                }
                break;
        }
    }

    @Override // X.InterfaceC1445150nbK
    public final void hN0(boolean z, Sticker sticker) {
        List<String> types;
        if (sticker != null) {
            types = sticker.getTypes();
        } else {
            types = null;
        }
        boolean z2 = false;
        if (z && types != null && types.contains("TouchGes")) {
            z2 = true;
        }
        this.h = z2;
        C1441520nVT.LIZJ().booleanValue();
    }

    @Override // X.InterfaceC1445150nbK
    public final void showFilterName(String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        C1449270nhy c1449270nhy = this.i;
        if (c1449270nhy != null && !TextUtils.isEmpty(name)) {
            TextView textView = c1449270nhy.d;
            if (textView != null) {
                textView.setText(name);
            }
            if (z) {
                if (c1449270nhy.g == null) {
                    c1449270nhy.g = c1449270nhy.LIZ(true);
                } else {
                    View view = c1449270nhy.e;
                    if (view != null) {
                        view.clearAnimation();
                    }
                }
                View view2 = c1449270nhy.e;
                if (view2 != null) {
                    view2.startAnimation(c1449270nhy.g);
                    return;
                }
                return;
            }
            if (c1449270nhy.h == null) {
                c1449270nhy.h = c1449270nhy.LIZ(false);
            } else {
                View view3 = c1449270nhy.e;
                if (view3 != null) {
                    view3.clearAnimation();
                }
            }
            View view4 = c1449270nhy.e;
            if (view4 == null) {
                return;
            }
            view4.startAnimation(c1449270nhy.h);
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        boolean z;
        EffectGestureDetectorV2 effectGestureDetectorV2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            this.l = false;
        }
        IBinder windowToken = null;
        if (Build.VERSION.SDK_INT >= 35) {
            InputMethodManager inputMethodManager = this.e;
            if (inputMethodManager != null) {
                View view = this.a;
                if (view != null) {
                    windowToken = view.getWindowToken();
                }
                inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
            }
        } else {
            InputMethodManager inputMethodManager2 = this.e;
            if (inputMethodManager2 != null) {
                View view2 = this.a;
                if (view2 != null) {
                    windowToken = view2.getWindowToken();
                }
                if (inputMethodManager2.hideSoftInputFromWindow(windowToken, 0)) {
                    View view3 = this.a;
                    if (view3 != null) {
                        view3.requestFocus();
                    }
                    return true;
                }
            }
        }
        if (this.h) {
            if (event.getAction() == 0) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = !z;
            InterfaceC1439630nSQ interfaceC1439630nSQ = (InterfaceC1439630nSQ) C1713006gX.LIZLLL().LIZIZ().LIZ(InterfaceC1439630nSQ.class);
            if (interfaceC1439630nSQ != null && interfaceC1439630nSQ.isShowStickerView()) {
                if (z2) {
                    interfaceC1439630nSQ.hideStickerView();
                }
                return true;
            }
            View view4 = this.a;
            if (view4 == null || (effectGestureDetectorV2 = this.f) == null || !effectGestureDetectorV2.LIZIZ()) {
                return false;
            }
            EffectGestureDetectorV2 effectGestureDetectorV22 = this.f;
            if (effectGestureDetectorV22 != null) {
                effectGestureDetectorV22.LIZ(view4.getWidth(), view4.getHeight(), view4.getTop(), view4.getLeft());
            }
            EffectGestureDetectorV2 effectGestureDetectorV23 = this.f;
            if (effectGestureDetectorV23 != null) {
                effectGestureDetectorV23.onTouchEvent(event);
            }
            return true;
        }
        C1449340ni5 c1449340ni5 = this.k;
        if (c1449340ni5 != null) {
            c1449340ni5.onTouchEvent(event);
        }
        C1449340ni5 c1449340ni52 = this.k;
        if (c1449340ni52 != null && c1449340ni52.isInProgress()) {
            this.l = true;
        }
        if (this.l) {
            event.setAction(3);
            ALogger.i("StartLiveGestureListener", "scaleGestureDetector intercept event");
        }
        GestureDetector gestureDetector = this.j;
        if (gestureDetector == null || !gestureDetector.onTouchEvent(event)) {
            return false;
        }
        return true;
    }

    public ViewOnTouchListenerC1449290ni0(Context context, View view, InterfaceC1449330ni4 interfaceC1449330ni4, PreviewWidgetContext previewWidgetContext, C639440Ovr previewFocusContext, EffectLivePreviewActivityProxy effectLivePreviewActivityProxy, InputMethodManager inputMethodManager, InterfaceC1449370ni8 interfaceC1449370ni8) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(previewFocusContext, "previewFocusContext");
        this.a = view;
        this.b = interfaceC1449330ni4;
        this.c = previewWidgetContext;
        this.d = effectLivePreviewActivityProxy;
        this.e = inputMethodManager;
        this.f = new EffectGestureDetectorV2(context, LiveEffectContextFactoryDelegate$Type.DEFAULT);
        TextView textView = null;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ipf);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ipe);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        C1449270nhy c1449270nhy = new C1449270nhy(previewFocusContext, effectLivePreviewActivityProxy, previewWidgetContext, textView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, interfaceC1449370ni8);
        this.i = c1449270nhy;
        Intrinsics.checkNotNull(c1449270nhy);
        this.j = new GestureDetector(context, c1449270nhy);
        this.k = new C1449340ni5(context, new PreviewFocusScaleGestureListener());
    }
}
