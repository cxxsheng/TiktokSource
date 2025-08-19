package X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.13en, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20105013en implements InterfaceC20104213ef {
    public final ISimPlayer LIZ;
    public InterfaceC20105613et LIZLLL;
    public OnPreRenderListener LJFF;
    public final C20105113eo LIZIZ = new C20105113eo();
    public C20105413er LIZJ = null;
    public final C20106013ex LJ = new C20106013ex();
    public String LJI = null;

    @Override // X.InterfaceC20104213ef
    public final void LJI() {
        InterfaceC20105613et interfaceC20105613et = this.LIZLLL;
        if (interfaceC20105613et != null) {
            interfaceC20105613et.LIZLLL();
        }
    }

    @Override // X.InterfaceC20104213ef
    public final void pause() {
        C20105413er c20105413er = this.LIZJ;
        if (c20105413er != null) {
            if (c20105413er.LIZLLL != null) {
                c20105413er.LIZLLL = null;
                return;
            }
            return;
        }
        this.LIZ.pause();
    }

    @Override // X.InterfaceC20104213ef
    public final void resume() {
        C20105413er c20105413er = this.LIZJ;
        if (c20105413er != null) {
            if (c20105413er.LIZIZ.LIZIZ()) {
                new RunnableC20105213ep(c20105413er).run();
                return;
            } else {
                c20105413er.LIZLLL = new RunnableC20105213ep(c20105413er);
                return;
            }
        }
        this.LIZ.resume();
    }

    @Override // X.InterfaceC20104213ef
    public final void LIZJ(OnPreRenderListener onPreRenderListener) {
        this.LJFF = onPreRenderListener;
    }

    public C20105013en(ISimPlayer iSimPlayer) {
        this.LIZ = iSimPlayer;
    }

    @Override // X.InterfaceC20104213ef
    public final void LIZIZ(InterfaceC20091213cZ interfaceC20091213cZ) {
        InterfaceC20105613et interfaceC20105613et;
        if (!PlayerSettingCenter.getFixPlayHostBindMemLeak() || interfaceC20091213cZ == null || (interfaceC20105613et = this.LIZLLL) == null) {
            return;
        }
        FrameLayout playViewContainer = interfaceC20091213cZ.getPlayViewContainer();
        View view = interfaceC20105613et.getView();
        if (playViewContainer != null && view != null && view.getParent() == playViewContainer) {
            this.LIZJ = null;
            this.LIZLLL = null;
        }
    }

    @Override // X.InterfaceC20104213ef
    public final void LJ(InterfaceC20091213cZ interfaceC20091213cZ) {
        SimRadar.keyScan("SurfaceBinder", "changePlayerHost", interfaceC20091213cZ);
        InterfaceC20105613et interfaceC20105613etLJII = LJII(interfaceC20091213cZ);
        this.LIZLLL = interfaceC20105613etLJII;
        if (interfaceC20105613etLJII == null) {
            return;
        }
        C20105413er c20105413er = new C20105413er(this.LIZ, interfaceC20105613etLJII);
        this.LIZJ = c20105413er;
        c20105413er.LIZ(interfaceC20091213cZ.useForSharePlayer());
    }

    @Override // X.InterfaceC20104213ef
    public final void LIZ(InterfaceC20076613aD interfaceC20076613aD) {
        SimRadar.keyScan("ContainerBinder", "play", interfaceC20076613aD.LIZIZ());
        InterfaceC20105613et interfaceC20105613et = this.LIZLLL;
        if (interfaceC20105613et == null) {
            this.LIZ.prepare(C13ZU.LIZ(interfaceC20076613aD, null));
            String.format("play when videoView attached. aid:%s", interfaceC20076613aD.getKey());
            return;
        }
        C20105413er c20105413er = new C20105413er(this.LIZ, interfaceC20105613et);
        this.LIZJ = c20105413er;
        if (interfaceC20105613et.LIZIZ()) {
            interfaceC20105613et.LIZJ();
            new RunnableC20104913em(c20105413er, interfaceC20076613aD).run();
        } else {
            c20105413er.LIZJ = new RunnableC20104913em(c20105413er, interfaceC20076613aD);
        }
        String.format("play when videoView attached. aid:%s", interfaceC20076613aD.getKey());
    }

    public final InterfaceC20105613et LJII(InterfaceC20091213cZ interfaceC20091213cZ) {
        FrameLayout playViewContainer = interfaceC20091213cZ.getPlayViewContainer();
        View viewFindViewWithTag = playViewContainer.findViewWithTag("VIDEO_VIEW_TAG");
        Boolean boolValueOf = Boolean.valueOf(interfaceC20091213cZ.isUseTextureViewDirectly());
        if (viewFindViewWithTag == null) {
            C20105113eo c20105113eo = this.LIZIZ;
            InterfaceC20105613et interfaceC20105613etLIZ = c20105113eo.LIZ(boolValueOf);
            String.format("create: holder:%s, total:%s", interfaceC20105613etLIZ, Integer.valueOf(c20105113eo.LIZ.size()));
            interfaceC20105613etLIZ.LIZ(playViewContainer);
            String.format("attach when videoView null. container:%s", playViewContainer);
            return interfaceC20105613etLIZ;
        }
        return this.LIZIZ.LIZIZ(viewFindViewWithTag);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b7  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v4, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r7v5 */
    @Override // X.InterfaceC20104213ef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.InterfaceC20091213cZ r9) {
        /*
            r8 = this;
            X.13ex r3 = r8.LJ
            android.widget.FrameLayout r0 = r9.getPlayViewContainer()
            if (r0 != 0) goto L12
            r3.getClass()
        Lb:
            X.13et r0 = r8.LJII(r9)
            r8.LIZLLL = r0
            return
        L12:
            java.lang.ref.WeakReference<android.widget.FrameLayout> r1 = r3.LIZIZ
            r7 = 0
            if (r1 == 0) goto L66
            java.lang.Object r4 = r1.get()
            android.view.View r4 = (android.view.View) r4
        L1d:
            java.lang.ref.WeakReference<android.view.ViewGroup> r1 = r3.LIZ
            if (r1 == 0) goto L64
            java.lang.Object r6 = r1.get()
        L25:
            java.lang.ref.WeakReference<android.view.ViewGroup> r1 = r3.LIZJ
            if (r1 == 0) goto L62
            java.lang.Object r5 = r1.get()
            android.view.View r5 = (android.view.View) r5
        L2f:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "attach begin:"
            r2.append(r1)
            android.content.Context r1 = r0.getContext()
            r2.append(r1)
            com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r1.<init>(r0)
            r3.LIZIZ = r1
            if (r6 != 0) goto Lb
            if (r5 != 0) goto L77
            android.view.ViewParent r5 = r0.getParent()
            r2 = 0
        L52:
            if (r5 == 0) goto L68
            boolean r1 = r5 instanceof android.view.ViewGroup
            if (r1 == 0) goto L60
            r7 = r5
            android.view.View r7 = (android.view.View) r7
        L5b:
            android.view.ViewParent r5 = r5.getParent()
            goto L52
        L60:
            r2 = 1
            goto L5b
        L62:
            r5 = r7
            goto L2f
        L64:
            r6 = r7
            goto L25
        L66:
            r4 = r7
            goto L1d
        L68:
            if (r2 == 0) goto Lb
            r5 = r7
            if (r5 == 0) goto Lb
            r3.getClass()
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r1.<init>(r5)
            r3.LIZJ = r1
        L77:
            java.lang.String r1 = "SIM_KIT_VIDEO_CONTAINER_LIST_TAG"
            android.view.View r1 = r5.findViewWithTag(r1)
            if (r1 != 0) goto Lb7
            if (r4 == 0) goto Lb
        L81:
            android.view.ViewParent r2 = r4.getParent()
            android.view.ViewParent r1 = r0.getParent()
            if (r2 == r1) goto La8
            android.view.ViewParent r1 = r4.getParent()
            boolean r1 = r1 instanceof android.view.View
            if (r1 == 0) goto Lb
            android.view.ViewParent r1 = r0.getParent()
            boolean r1 = r1 instanceof android.view.View
            if (r1 == 0) goto Lb
            android.view.ViewParent r4 = r4.getParent()
            android.view.View r4 = (android.view.View) r4
            android.view.ViewParent r0 = r0.getParent()
            android.view.View r0 = (android.view.View) r0
            goto L81
        La8:
            android.view.ViewParent r1 = r4.getParent()
            if (r1 == 0) goto Lb
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r1)
            r3.LIZ = r0
            goto Lb
        Lb7:
            r3.getClass()
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r1)
            r3.LIZ = r0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20105013en.LIZLLL(X.13cZ):void");
    }

    @Override // X.InterfaceC20104213ef
    public final void LJFF(C20104513ei c20104513ei) {
        FrameLayout frameLayout;
        ViewGroup viewGroup;
        InterfaceC20105613et interfaceC20105613etLIZIZ;
        View view;
        InterfaceC20076613aD interfaceC20076613aD = c20104513ei.LIZ;
        boolean z = c20104513ei.LIZIZ;
        int i = c20104513ei.LIZJ;
        C20106013ex c20106013ex = this.LJ;
        WeakReference<FrameLayout> weakReference = c20106013ex.LIZIZ;
        FrameLayout frameLayout2 = null;
        if (weakReference != null) {
            frameLayout = weakReference.get();
        } else {
            frameLayout = null;
        }
        WeakReference<ViewGroup> weakReference2 = c20106013ex.LIZ;
        if (weakReference2 != null) {
            viewGroup = weakReference2.get();
        } else {
            viewGroup = null;
        }
        if (viewGroup != null && frameLayout != null) {
            while (frameLayout.getParent() != null && frameLayout.getParent() != viewGroup) {
                if (!(frameLayout.getParent() instanceof View)) {
                    break;
                } else {
                    frameLayout = (View) frameLayout.getParent();
                }
            }
            ArrayList arrayList = new ArrayList();
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i2));
            }
            arrayList.remove(frameLayout);
            if (arrayList.size() != 0) {
                String.format("findNearbyHolder current: [top:%s, bottom:%s]", Integer.valueOf(frameLayout.getTop()), Integer.valueOf(frameLayout.getBottom()));
                if (z) {
                    Iterator it = arrayList.iterator();
                    view = null;
                    while (it.hasNext()) {
                        View view2 = (View) it.next();
                        int top = view2.getTop() - frameLayout.getBottom();
                        if (top >= 0 && top <= 200) {
                            String.format("findNearbyHolder isBelowCurrent: [top:%s, bottom:%s]", Integer.valueOf(view2.getTop()), Integer.valueOf(view2.getBottom()));
                            view = view2;
                        }
                    }
                } else {
                    Iterator it2 = arrayList.iterator();
                    view = null;
                    while (it2.hasNext()) {
                        View view3 = (View) it2.next();
                        int top2 = frameLayout.getTop() - view3.getBottom();
                        if (top2 >= 0 && top2 <= 200) {
                            String.format("findNearbyHolder isAboveCurrent: [top:%s, bottom:%s]", Integer.valueOf(view3.getTop()), Integer.valueOf(view3.getBottom()));
                            view = view3;
                        }
                    }
                }
                if (view != null) {
                    frameLayout2 = (FrameLayout) view.findViewWithTag("SIM_KIT_VIDEO_CONTAINER_TAG");
                }
            }
        }
        if (frameLayout2 == null) {
            String.format("preRender nearbyContainer null, return. aid:%s, type:%s, isBelowCurrent:%s", interfaceC20076613aD.getKey(), Integer.valueOf(i), Boolean.valueOf(z));
            return;
        }
        if (TextUtils.equals(interfaceC20076613aD.getKey(), this.LJI)) {
            String.format("triggerPreRender. mPreparingAid exists, return. mPreparingAid:%s, type:%s, isBelowCurrent:%s", this.LJI, Integer.valueOf(i), Boolean.valueOf(z));
            return;
        }
        this.LJI = interfaceC20076613aD.getKey();
        View viewFindViewWithTag = frameLayout2.findViewWithTag("VIDEO_VIEW_TAG");
        if (viewFindViewWithTag == null) {
            String.format("do preRender when videoView null. aid:%s, type:%s, isBelowCurrent:%s", interfaceC20076613aD.getKey(), Integer.valueOf(i), Boolean.valueOf(z));
            C20105113eo c20105113eo = this.LIZIZ;
            interfaceC20105613etLIZIZ = c20105113eo.LIZ(Boolean.FALSE);
            String.format("create: holder:%s, total:%s", interfaceC20105613etLIZIZ, Integer.valueOf(c20105113eo.LIZ.size()));
            interfaceC20105613etLIZIZ.LIZ(frameLayout2);
        } else {
            String.format("do preRender when videoView attached. aid:%s, type:%s, isBelowCurrent:%s", interfaceC20076613aD.getKey(), Integer.valueOf(i), Boolean.valueOf(z));
            interfaceC20105613etLIZIZ = this.LIZIZ.LIZIZ(viewFindViewWithTag);
        }
        if (interfaceC20076613aD.LJ() != null && interfaceC20076613aD.LJ().LIZ == null) {
            interfaceC20076613aD.LJ().LIZ = this.LJFF;
        }
        if (interfaceC20105613etLIZIZ == null) {
            String.format("do preRender error:surfaceHolder null. aid:%s, type:%s, isBelowCurrent:%s", interfaceC20076613aD.getKey(), Integer.valueOf(i), Boolean.valueOf(z));
        } else {
            new C20105713eu(this.LIZ, interfaceC20105613etLIZIZ, interfaceC20076613aD).run();
        }
    }
}
