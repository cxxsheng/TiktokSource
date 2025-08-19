package Y;

import X.C08VT;
import X.C0RDW;
import X.C0RWC;
import X.C1377120lpb;
import X.C1G59;
import X.C530450KkS;
import X.C678200QcB;
import X.C678590Qco;
import X.C679370Qe4;
import X.C684080Qlf;
import X.C690330Qvk;
import X.C693390R1q;
import X.C693630R2o;
import X.C703670RcA;
import X.InterfaceC691220QxB;
import android.graphics.Bitmap;
import android.os.Looper;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.face2face.F2fAvatarTextHelper;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.shortvideo.widget.UploadButton;
import com.ss.android.ugc.aweme.story.quickshoot.QuickShootControlProgressScene;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.toolbar.optimize.config.BeautyConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.LivePhotoConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressScene;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarLocalPosition;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class AObserverS246S0100000_16 implements Observer {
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
            case 13:
                onChanged$13(this, obj);
                break;
        }
    }

    public AObserverS246S0100000_16(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$0(AObserverS246S0100000_16 aObserverS246S0100000_16, Object obj) {
        C08VT c08vt = (C08VT) aObserverS246S0100000_16.l0;
        if (obj != null) {
            c08vt.onChanged(obj);
        }
    }

    public static final void onChanged$10(AObserverS246S0100000_16 aObserverS246S0100000_16, Object obj) {
        int i;
        Triple triple = (Triple) obj;
        View view = ((C693390R1q) aObserverS246S0100000_16.l0).f;
        if (view != null) {
            if (((Boolean) triple.getFirst()).booleanValue()) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    public static final void onChanged$13(AObserverS246S0100000_16 aObserverS246S0100000_16, Object obj) {
        C0RWC c0rwc = (C0RWC) aObserverS246S0100000_16.l0;
        C693630R2o c693630R2o = (C693630R2o) obj;
        c0rwc.getClass();
        if (c693630R2o != null) {
            c693630R2o.checkHandled(new AObjectS307S0100000_16(c0rwc, 23));
        }
    }

    public static final void onChanged$2(AObserverS246S0100000_16 aObserverS246S0100000_16, Object obj) {
        C703670RcA c703670RcA = (C703670RcA) aObserverS246S0100000_16.l0;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            c703670RcA.v2.getMediaController().LJIL(bool.booleanValue());
        } else {
            c703670RcA.getClass();
        }
    }

    public static final void onChanged$3(AObserverS246S0100000_16 aObserverS246S0100000_16, Object obj) {
        C703670RcA c703670RcA = (C703670RcA) aObserverS246S0100000_16.l0;
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            c703670RcA.v2.getMediaController().renderFrame(bitmap.getWidth(), bitmap.getHeight(), bitmap);
        } else {
            c703670RcA.getClass();
        }
    }

    public static final void onChanged$4(AObserverS246S0100000_16 aObserverS246S0100000_16, Object obj) {
        UploadButton uploadButton = (UploadButton) aObserverS246S0100000_16.l0;
        C678590Qco c678590Qco = (C678590Qco) obj;
        uploadButton.getClass();
        if (c678590Qco != null) {
            uploadButton.LJJZZIII(true, c678590Qco.LIZ.LIZ, c678590Qco.LIZIZ, C678200QcB.LIZ);
        }
    }

    public static final void onChanged$6(AObserverS246S0100000_16 aObserverS246S0100000_16, Object obj) {
        C0RDW c0rdwLJJIJIL;
        AbsToolbarItemConfiguration absToolbarItemConfigurationLIZIZ;
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (!zBooleanValue) {
            InterfaceC691220QxB interfaceC691220QxB = ((BeautyConfig) aObserverS246S0100000_16.l0).o;
            if (interfaceC691220QxB != null && (absToolbarItemConfigurationLIZIZ = interfaceC691220QxB.LIZIZ()) != null) {
                c0rdwLJJIJIL = absToolbarItemConfigurationLIZIZ.LJJIJIL();
            } else {
                c0rdwLJJIJIL = null;
            }
            if (c0rdwLJJIJIL == OptimizedRecordToolbarLocalPosition.BEAUTY_POSITION) {
                LifecycleOwner lifecycleOwner = ((BeautyConfig) aObserverS246S0100000_16.l0).f13035m;
                Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type com.bytedance.scene.Scene");
                final BeautyConfig beautyConfig = (BeautyConfig) aObserverS246S0100000_16.l0;
                SceneExtensionsKt.LIZJ((Scene) lifecycleOwner, new Runnable() { // from class: X.0Qx0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0RDW c0rdwLJJIJIL2;
                        AbsToolbarItemConfiguration absToolbarItemConfigurationLIZIZ2;
                        if (!zBooleanValue) {
                            InterfaceC691220QxB interfaceC691220QxB2 = beautyConfig.o;
                            if (interfaceC691220QxB2 != null && (absToolbarItemConfigurationLIZIZ2 = interfaceC691220QxB2.LIZIZ()) != null) {
                                c0rdwLJJIJIL2 = absToolbarItemConfigurationLIZIZ2.LJJIJIL();
                            } else {
                                c0rdwLJJIJIL2 = null;
                            }
                            if (c0rdwLJJIJIL2 == OptimizedRecordToolbarLocalPosition.BEAUTY_POSITION && !beautyConfig.LJJJJ()) {
                                beautyConfig.LJJJJJL(false);
                                beautyConfig.getClass();
                            }
                        }
                    }
                });
            }
        }
    }

    public static final void onChanged$7(AObserverS246S0100000_16 aObserverS246S0100000_16, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it.getFirst(), C684080Qlf.LIZ)) {
            ((BeautyConfig) aObserverS246S0100000_16.l0).LJJJJJL(false);
            ((BeautyConfig) aObserverS246S0100000_16.l0).getClass();
        }
    }

    public static final void onChanged$8(AObserverS246S0100000_16 aObserverS246S0100000_16, Object obj) {
        C0RDW c0rdwLJJIJIL;
        AbsToolbarItemConfiguration absToolbarItemConfigurationLIZIZ;
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (!zBooleanValue) {
            InterfaceC691220QxB interfaceC691220QxB = ((LivePhotoConfig) aObserverS246S0100000_16.l0).o;
            if (interfaceC691220QxB != null && (absToolbarItemConfigurationLIZIZ = interfaceC691220QxB.LIZIZ()) != null) {
                c0rdwLJJIJIL = absToolbarItemConfigurationLIZIZ.LJJIJIL();
            } else {
                c0rdwLJJIJIL = null;
            }
            if (c0rdwLJJIJIL == OptimizedRecordToolbarLocalPosition.LIVE_PHOTO) {
                final LivePhotoConfig livePhotoConfig = (LivePhotoConfig) aObserverS246S0100000_16.l0;
                SceneExtensionsKt.LIZJ(livePhotoConfig.f13049m, new Runnable() { // from class: X.0Qx9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0RDW c0rdwLJJIJIL2;
                        AbsToolbarItemConfiguration absToolbarItemConfigurationLIZIZ2;
                        if (!zBooleanValue) {
                            InterfaceC691220QxB interfaceC691220QxB2 = livePhotoConfig.o;
                            if (interfaceC691220QxB2 != null && (absToolbarItemConfigurationLIZIZ2 = interfaceC691220QxB2.LIZIZ()) != null) {
                                c0rdwLJJIJIL2 = absToolbarItemConfigurationLIZIZ2.LJJIJIL();
                            } else {
                                c0rdwLJJIJIL2 = null;
                            }
                            if (c0rdwLJJIJIL2 == OptimizedRecordToolbarLocalPosition.LIVE_PHOTO && !livePhotoConfig.LJJJJ()) {
                                livePhotoConfig.LJJJJJ(false);
                                livePhotoConfig.w = true;
                            }
                        }
                    }
                });
            }
        }
    }

    public static final void onChanged$9(AObserverS246S0100000_16 aObserverS246S0100000_16, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it.getFirst(), C684080Qlf.LIZ)) {
            ((LivePhotoConfig) aObserverS246S0100000_16.l0).LJJJJJ(false);
            ((LivePhotoConfig) aObserverS246S0100000_16.l0).w = true;
        }
    }

    public static final void onChanged$1(AObserverS246S0100000_16 aObserverS246S0100000_16, Object obj) {
        F2fAvatarTextHelper f2fAvatarTextHelper;
        C1377120lpb c1377120lpb = (C1377120lpb) aObserverS246S0100000_16.l0;
        Boolean bool = (Boolean) obj;
        c1377120lpb.getClass();
        if (bool != null) {
            if (!bool.booleanValue() && !(!SimpleLocationHelper.Companion.isLocationEnabled())) {
                C690330Qvk c690330Qvk = (C690330Qvk) ViewModelProviders.of(c1377120lpb.getActivity()).get(C690330Qvk.class);
                ArrayList arrayList = new ArrayList();
                c690330Qvk.getClass();
                if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                    c690330Qvk.a.setValue(arrayList);
                } else {
                    c690330Qvk.a.postValue(arrayList);
                }
            }
            C679370Qe4 c679370Qe4 = c1377120lpb.e;
            if (c679370Qe4 != null && (f2fAvatarTextHelper = c679370Qe4.a) != null) {
                f2fAvatarTextHelper.LIZ();
            }
        }
    }

    public static final void onChanged$11(AObserverS246S0100000_16 aObserverS246S0100000_16, Object obj) {
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZAG-D QuickShootControlProgressScene-onActivityCreated: recordHandsFreeApi_changePressToCombine ");
        sb.append(obj);
        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
        if (((AllInOneRecordControlProgressScene) aObserverS246S0100000_16.l0).Ie().getMode() != 1000 && ((AllInOneRecordControlProgressScene) aObserverS246S0100000_16.l0).Ie().getMode() != 1001) {
            if (((AllInOneRecordControlProgressScene) aObserverS246S0100000_16.l0).Ie().getMode() == 3) {
                ((AllInOneRecordControlProgressScene) aObserverS246S0100000_16.l0).Ie().LIZJ();
                ((AllInOneRecordControlProgressScene) aObserverS246S0100000_16.l0).Ie().invalidate();
                return;
            }
            return;
        }
        ((AllInOneRecordControlProgressScene) aObserverS246S0100000_16.l0).Ie().LJIIL(1001);
        ((AllInOneRecordControlProgressScene) aObserverS246S0100000_16.l0).Ie().invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$12(Y.AObserverS246S0100000_16 r4, java.lang.Object r5) {
        /*
            java.lang.Object r4 = r4.l0
            X.0RWC r4 = (X.C0RWC) r4
            X.0RW7 r5 = (X.C0RW7) r5
            r4.getClass()
            if (r5 == 0) goto L45
            X.0RW4 r0 = r5.LIZ
            int r3 = r0.LIZIZ
            X.0RW4 r0 = r5.LIZIZ
            int r2 = r0.LIZIZ
            if (r3 < 0) goto L2e
            java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect> r0 = r4.LJFF
            if (r0 == 0) goto L2e
            int r0 = r0.size()
            if (r3 >= r0) goto L2e
            if (r2 == r3) goto L30
            X.0RWD r1 = r4.LIZIZ
            r1.d = r2
            java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect> r0 = r4.LJFF
            java.lang.Object r0 = r0.get(r3)
            r1.notifyItemChanged(r3, r0)
        L2e:
            if (r2 < 0) goto L45
        L30:
            java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect> r0 = r4.LJFF
            if (r0 == 0) goto L45
            int r0 = r0.size()
            if (r2 >= r0) goto L45
            X.0RWD r1 = r4.LIZIZ
            java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect> r0 = r4.LJFF
            java.lang.Object r0 = r0.get(r2)
            r1.notifyItemChanged(r2, r0)
        L45:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS246S0100000_16.onChanged$12(Y.AObserverS246S0100000_16, java.lang.Object):void");
    }

    public static final void onChanged$5(AObserverS246S0100000_16 aObserverS246S0100000_16, Object obj) {
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZAG-D QuickShootControlProgressScene-onActivityCreated: recordHandsFreeApi_changePressToCombine ");
        sb.append(obj);
        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
        if (((QuickShootControlProgressScene) aObserverS246S0100000_16.l0).Ie().getMode() != 1000 && ((QuickShootControlProgressScene) aObserverS246S0100000_16.l0).Ie().getMode() != 1001) {
            if (((QuickShootControlProgressScene) aObserverS246S0100000_16.l0).Ie().getMode() == 3) {
                ((QuickShootControlProgressScene) aObserverS246S0100000_16.l0).Ie().LIZJ();
                ((QuickShootControlProgressScene) aObserverS246S0100000_16.l0).Ie().invalidate();
                return;
            }
            return;
        }
        ((QuickShootControlProgressScene) aObserverS246S0100000_16.l0).Ie().LJIIL(1001);
        ((QuickShootControlProgressScene) aObserverS246S0100000_16.l0).Ie().invalidate();
    }
}
