package Y;

import X.C0SWB;
import X.C0SWH;
import X.C0T3P;
import X.C734840SlL;
import X.C741450Sw0;
import X.C741460Sw1;
import X.InterfaceC719760S5b;
import X.InterfaceC727360SYh;
import X.InterfaceC741480Sw3;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.editSticker.text.effect.EffectTextStickerInputLayout;
import com.ss.android.ugc.aweme.effect.EffectModel;
import com.ss.android.ugc.aweme.poi.content.scene.PoiImageEditingRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishPreviewRootScene;
import com.ss.android.ugc.aweme.shortvideo.widget.ChooseVideoCoverView;
import com.ss.android.ugc.aweme.test.TestRootScene;
import com.ss.android.ugc.aweme.tools.infini.text.view.InfiniTextAutomaticErrorCorrectionView;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class ATListenerS623S0100000_17 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            case 5:
                return onTouch$5(this, view, motionEvent);
            case 6:
                return onTouch$6(this, view, motionEvent);
            case 7:
                return onTouch$7(this, view, motionEvent);
            case 8:
                return onTouch$8(this, view, motionEvent);
            case 9:
                return onTouch$9(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS623S0100000_17(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$5(ATListenerS623S0100000_17 aTListenerS623S0100000_17, View view, MotionEvent motionEvent) {
        ((ChooseVideoCoverView) aTListenerS623S0100000_17.l0).n.onNext(motionEvent);
        return true;
    }

    public static final boolean onTouch$4(ATListenerS623S0100000_17 aTListenerS623S0100000_17, View view, MotionEvent motionEvent) {
        ViewPager viewPager = ((ImagesPublishPreviewRootScene) aTListenerS623S0100000_17.l0).d;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager = null;
        }
        return viewPager.dispatchTouchEvent(motionEvent);
    }

    public static final boolean onTouch$2(ATListenerS623S0100000_17 aTListenerS623S0100000_17, View view, MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 2) {
            InterfaceC719760S5b interfaceC719760S5bLLJJJ = ((PoiImageEditingRootScene) aTListenerS623S0100000_17.l0).LLJJJ();
            if (interfaceC719760S5bLLJJJ != null) {
                interfaceC719760S5bLLJJJ.pause(true);
            }
            PoiImageEditingRootScene poiImageEditingRootScene = (PoiImageEditingRootScene) aTListenerS623S0100000_17.l0;
            poiImageEditingRootScene.x = true;
            InterfaceC727360SYh interfaceC727360SYh = (InterfaceC727360SYh) poiImageEditingRootScene.o.getValue();
            if (interfaceC727360SYh != null) {
                interfaceC727360SYh.o51();
            }
        }
        return false;
    }

    public static final boolean onTouch$7(ATListenerS623S0100000_17 aTListenerS623S0100000_17, View view, MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 2) {
            InterfaceC719760S5b interfaceC719760S5bLLJJIJIL = ((TestRootScene) aTListenerS623S0100000_17.l0).LLJJIJIL();
            if (interfaceC719760S5bLLJJIJIL != null) {
                interfaceC719760S5bLLJJIJIL.pause(true);
            }
            TestRootScene testRootScene = (TestRootScene) aTListenerS623S0100000_17.l0;
            testRootScene.z = true;
            InterfaceC727360SYh interfaceC727360SYh = (InterfaceC727360SYh) testRootScene.j.getValue();
            if (interfaceC727360SYh != null) {
                interfaceC727360SYh.o51();
            }
        }
        return false;
    }

    public static final boolean onTouch$8(ATListenerS623S0100000_17 aTListenerS623S0100000_17, View view, MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            ((C0T3P) aTListenerS623S0100000_17.l0).getUiActions().LJI.invoke();
            if (C734840SlL.LIZ()) {
                ((C0T3P) aTListenerS623S0100000_17.l0).getUiActions().LJIJJ.invoke(null);
            } else {
                ((C0T3P) aTListenerS623S0100000_17.l0).getUiActions().LJIJI.invoke();
                return false;
            }
        }
        return false;
    }

    public static final boolean onTouch$0(ATListenerS623S0100000_17 aTListenerS623S0100000_17, View view, MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                float fAbs = Math.abs(((EffectTextStickerInputLayout) aTListenerS623S0100000_17.l0).R - y);
                EffectTextStickerInputLayout effectTextStickerInputLayout = (EffectTextStickerInputLayout) aTListenerS623S0100000_17.l0;
                if (fAbs < effectTextStickerInputLayout.S) {
                    float fAbs2 = Math.abs(effectTextStickerInputLayout.Q - x);
                    EffectTextStickerInputLayout effectTextStickerInputLayout2 = (EffectTextStickerInputLayout) aTListenerS623S0100000_17.l0;
                    if (fAbs2 < effectTextStickerInputLayout2.S) {
                        effectTextStickerInputLayout2.LIZJ();
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        EffectTextStickerInputLayout effectTextStickerInputLayout3 = (EffectTextStickerInputLayout) aTListenerS623S0100000_17.l0;
        effectTextStickerInputLayout3.Q = x;
        effectTextStickerInputLayout3.R = y;
        return false;
    }

    public static final boolean onTouch$1(ATListenerS623S0100000_17 aTListenerS623S0100000_17, View view, MotionEvent motionEvent) {
        C741450Sw0 c741450Sw0 = (C741450Sw0) aTListenerS623S0100000_17.l0;
        int adapterPosition = c741450Sw0.getAdapterPosition();
        if (-1 == adapterPosition) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                c741450Sw0.c.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                C741460Sw1 c741460Sw1 = c741450Sw0.f;
                InterfaceC741480Sw3 interfaceC741480Sw3 = c741460Sw1.d;
                if (interfaceC741480Sw3 != null) {
                    interfaceC741480Sw3.LIZ(1, adapterPosition, (EffectModel) ((ArrayList) c741460Sw1.b).get(adapterPosition));
                }
            }
        } else {
            c741450Sw0.c.animate().scaleX(1.2f).scaleY(1.2f).setDuration(100L).start();
            C741460Sw1 c741460Sw12 = c741450Sw0.f;
            InterfaceC741480Sw3 interfaceC741480Sw32 = c741460Sw12.d;
            if (interfaceC741480Sw32 != null) {
                interfaceC741480Sw32.LIZ(0, adapterPosition, (EffectModel) ((ArrayList) c741460Sw12.b).get(adapterPosition));
            }
        }
        return true;
    }

    public static final boolean onTouch$3(ATListenerS623S0100000_17 aTListenerS623S0100000_17, View view, MotionEvent motionEvent) {
        C0SWH c0swh = (C0SWH) aTListenerS623S0100000_17.l0;
        c0swh.getClass();
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(c0swh.j, rect);
        if (motionEvent.getY() >= rect.top - UIUtils.dip2Px(c0swh.b, 20.0f) && motionEvent.getY() <= rect.bottom + UIUtils.dip2Px(c0swh.b, 20.0f)) {
            float fHeight = rect.top + (rect.height() / 2);
            float x = motionEvent.getX() - rect.left;
            if (x < 0.0f) {
                x = 0.0f;
            } else if (x > rect.width()) {
                x = rect.width();
            }
            return c0swh.j.onTouchEvent(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), x, fHeight, motionEvent.getMetaState()));
        }
        return false;
    }

    public static final boolean onTouch$6(ATListenerS623S0100000_17 aTListenerS623S0100000_17, View view, MotionEvent motionEvent) {
        C0SWB c0swb = (C0SWB) aTListenerS623S0100000_17.l0;
        c0swb.getClass();
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(c0swb.i, rect);
        if (motionEvent.getY() >= rect.top - UIUtils.dip2Px(c0swb.a, 20.0f) && motionEvent.getY() <= rect.bottom + UIUtils.dip2Px(c0swb.a, 20.0f)) {
            float fHeight = rect.top + (rect.height() / 2);
            float x = motionEvent.getX() - rect.left;
            if (x < 0.0f) {
                x = 0.0f;
            } else if (x > rect.width()) {
                x = rect.width();
            }
            return c0swb.i.onTouchEvent(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), x, fHeight, motionEvent.getMetaState()));
        }
        return false;
    }

    public static final boolean onTouch$9(ATListenerS623S0100000_17 aTListenerS623S0100000_17, View view, MotionEvent event) {
        Integer numValueOf;
        InfiniTextAutomaticErrorCorrectionView infiniTextAutomaticErrorCorrectionView;
        C0T3P c0t3p = (C0T3P) aTListenerS623S0100000_17.l0;
        if (c0t3p.G) {
            c0t3p.getUiActions().LJJ.invoke();
            return true;
        }
        if (event != null) {
            numValueOf = Integer.valueOf(event.getAction());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                InfiniTextAutomaticErrorCorrectionView infiniTextAutomaticErrorCorrectionView2 = ((C0T3P) aTListenerS623S0100000_17.l0).A;
                if (infiniTextAutomaticErrorCorrectionView2 != null) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    List<RectF> list = infiniTextAutomaticErrorCorrectionView2.a.LIZIZ;
                    if (list != null) {
                        Iterator it = ((ArrayList) list).iterator();
                        int i = 0;
                        while (it.hasNext()) {
                            Object next = it.next();
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            if (infiniTextAutomaticErrorCorrectionView2.LIZ((RectF) next, event)) {
                                infiniTextAutomaticErrorCorrectionView2.a.LIZLLL = i;
                                infiniTextAutomaticErrorCorrectionView2.invalidate();
                                return true;
                            }
                            i = i2;
                        }
                    }
                    infiniTextAutomaticErrorCorrectionView2.invalidate();
                }
                ((C0T3P) aTListenerS623S0100000_17.l0).getUiActions().LJI.invoke();
                return false;
            }
            if (numValueOf.intValue() == 1) {
                InfiniTextAutomaticErrorCorrectionView infiniTextAutomaticErrorCorrectionView3 = ((C0T3P) aTListenerS623S0100000_17.l0).A;
                if (infiniTextAutomaticErrorCorrectionView3 != null) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    List<RectF> list2 = infiniTextAutomaticErrorCorrectionView3.a.LIZIZ;
                    if (list2 != null) {
                        Iterator it2 = ((ArrayList) list2).iterator();
                        int i3 = 0;
                        while (it2.hasNext()) {
                            Object next2 = it2.next();
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            if (infiniTextAutomaticErrorCorrectionView3.LIZ((RectF) next2, event)) {
                                return true;
                            }
                            i3 = i4;
                        }
                    }
                    infiniTextAutomaticErrorCorrectionView3.invalidate();
                    return false;
                }
            } else if (numValueOf.intValue() == 2 && (infiniTextAutomaticErrorCorrectionView = ((C0T3P) aTListenerS623S0100000_17.l0).A) != null) {
                Intrinsics.checkNotNullParameter(event, "event");
                List<RectF> list3 = infiniTextAutomaticErrorCorrectionView.a.LIZIZ;
                if (list3 != null) {
                    Iterator it3 = ((ArrayList) list3).iterator();
                    int i5 = 0;
                    while (it3.hasNext()) {
                        Object next3 = it3.next();
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (infiniTextAutomaticErrorCorrectionView.LIZ((RectF) next3, event)) {
                            return true;
                        }
                        i5 = i6;
                    }
                }
                infiniTextAutomaticErrorCorrectionView.invalidate();
            }
        }
        return false;
    }
}
