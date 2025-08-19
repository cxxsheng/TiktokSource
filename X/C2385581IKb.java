package X;

import android.content.Context;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.ui.titlebar.MainTitleBarContainer;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IKb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2385581IKb {
    public final InterfaceC2385641IKh LIZ;
    public AbstractC2385611IKe LIZIZ;

    public final void LIZ() {
        if (this.LIZIZ != null) {
            return;
        }
        int drawerLayoutOpenStatus = this.LIZ.getDrawerLayoutOpenStatus();
        if (drawerLayoutOpenStatus != 0) {
            if (drawerLayoutOpenStatus != 1 && drawerLayoutOpenStatus != 2) {
                if (drawerLayoutOpenStatus != 3) {
                    final InterfaceC2385641IKh interfaceC2385641IKh = this.LIZ;
                    this.LIZIZ = new AbstractC2385611IKe(interfaceC2385641IKh) { // from class: X.1IKc
                        @Override // X.AbstractC2385611IKe
                        public final boolean LJFF(MotionEvent motionEvent) {
                            return false;
                        }

                        @Override // X.AbstractC2385611IKe
                        public final boolean LJI(MotionEvent motionEvent) {
                            return false;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(interfaceC2385641IKh);
                            Intrinsics.checkNotNullParameter(interfaceC2385641IKh, "drawerLayoutHost");
                        }
                    };
                    return;
                } else {
                    final InterfaceC2385641IKh interfaceC2385641IKh2 = this.LIZ;
                    this.LIZIZ = new C2385631IKg(interfaceC2385641IKh2) { // from class: X.1IKd
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(interfaceC2385641IKh2);
                            Intrinsics.checkNotNullParameter(interfaceC2385641IKh2, "drawerLayoutHost");
                        }
                    };
                    return;
                }
            }
            if (this.LIZ.LIZLLL()) {
                final InterfaceC2385641IKh interfaceC2385641IKh3 = this.LIZ;
                this.LIZIZ = new AbstractC2385611IKe(interfaceC2385641IKh3) { // from class: X.1IKi
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(interfaceC2385641IKh3);
                        Intrinsics.checkNotNullParameter(interfaceC2385641IKh3, "drawerLayoutHost");
                    }

                    @Override // X.AbstractC2385611IKe
                    public final boolean LJFF(MotionEvent motionEvent) {
                        InterfaceC2385491IJs multiScreenListener;
                        if (motionEvent == null || motionEvent.getAction() == 0) {
                            return false;
                        }
                        if (this.LJIIIIZZ) {
                            return true;
                        }
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        float f = this.LJ;
                        int i = (int) (x - f);
                        int i2 = (int) (y - this.LJFF);
                        float fAbs = Math.abs(x - f);
                        float fAbs2 = Math.abs(y - this.LJFF);
                        if (x > this.LJ && 0.5f * fAbs > fAbs2 && fAbs > this.LIZLLL) {
                            InterfaceC2385641IKh interfaceC2385641IKh4 = this.LIZ;
                            if (!interfaceC2385641IKh4.LJ(i, i2, ((int) x) - interfaceC2385641IKh4.getVideoAreaRight(), (int) y) && ((multiScreenListener = this.LIZ.getMultiScreenListener()) == null || !multiScreenListener.Y())) {
                                return true;
                            }
                        }
                        return false;
                    }

                    @Override // X.AbstractC2385611IKe
                    public final boolean LJI(MotionEvent motionEvent) {
                        boolean z = false;
                        if (motionEvent == null) {
                            return false;
                        }
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        if (this.LJIIIIZZ) {
                            this.LIZ.LLLLJI((int) (x - this.LJI), true);
                        } else {
                            float fAbs = Math.abs(x - this.LJ);
                            float fAbs2 = Math.abs(y - this.LJFF);
                            if (x > this.LJ && 0.5f * fAbs > fAbs2 && fAbs > this.LIZLLL) {
                                int i = (int) (x - this.LJI);
                                this.LJIIIIZZ = true;
                                this.LIZ.LIZIZ(1);
                                this.LIZ.LLLLJI(i, true);
                                this.LIZ.LJIIJ(false);
                            }
                            this.LJI = x;
                            LJ(motionEvent);
                            return z;
                        }
                        z = true;
                        this.LJI = x;
                        LJ(motionEvent);
                        return z;
                    }
                };
                return;
            } else {
                this.LIZ.LJII();
                final InterfaceC2385641IKh interfaceC2385641IKh4 = this.LIZ;
                this.LIZIZ = new AbstractC2385671IKk(interfaceC2385641IKh4) { // from class: X.1IKf
                    @Override // X.AbstractC2385611IKe
                    public final ArrayList<C1IK4> LIZJ() {
                        ArrayList<C1IK4> arrayList = this.LIZJ;
                        if (arrayList.isEmpty()) {
                            InterfaceC2385641IKh drawerLayoutHost = this.LIZ;
                            int i = (int) this.LIZLLL;
                            Intrinsics.checkNotNullParameter(drawerLayoutHost, "drawerLayoutHost");
                            arrayList.add(new C1IK4(i, drawerLayoutHost.getVideoAreaRight(), drawerLayoutHost.getVideoAreaBottom()) { // from class: X.1IK5
                                @Override // X.C1IK4, X.C2385661IKj
                                public final boolean LIZ() {
                                    Aweme aweme = this.LJII;
                                    if (aweme == null) {
                                        return false;
                                    }
                                    return C21629519e6.LJJJIL(aweme);
                                }

                                @Override // X.C1IK4
                                public final boolean LIZIZ(MotionEvent ev) {
                                    Intrinsics.checkNotNullParameter(ev, "ev");
                                    return super.LIZIZ(ev);
                                }

                                @Override // X.C1IK4
                                public final boolean LIZJ(MotionEvent ev) {
                                    int size;
                                    boolean z;
                                    boolean z2;
                                    FragmentActivity fragmentActivityTryAsFragmentActivity;
                                    List<ImageUrlStruct> list;
                                    Intrinsics.checkNotNullParameter(ev, "ev");
                                    super.LIZJ(ev);
                                    Aweme aweme = this.LJII;
                                    if (aweme != null && (list = aweme.images) != null) {
                                        size = list.size();
                                    } else {
                                        size = 0;
                                    }
                                    if (size == 1) {
                                        return false;
                                    }
                                    float x = ev.getX();
                                    float y = ev.getY();
                                    float fAbs = Math.abs(x - this.LJFF);
                                    float fAbs2 = Math.abs(y - this.LJI);
                                    float f = this.LJFF;
                                    if (x > f && 0.5f * fAbs > fAbs2 && fAbs > this.LJ) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (x < f && fAbs * 0.5d > fAbs2 && fAbs > this.LJ) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    PhotosService photosService = PhotosService.LIZIZ;
                                    Context context = this.LJIIIIZZ;
                                    if (context != null) {
                                        fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context);
                                    } else {
                                        fragmentActivityTryAsFragmentActivity = null;
                                    }
                                    InterfaceC21618019cF interfaceC21618019cFLJJJJZ = photosService.LJJJJZ(fragmentActivityTryAsFragmentActivity);
                                    if (z && interfaceC21618019cFLJJJJZ != null && interfaceC21618019cFLJJJJZ.g70()) {
                                        return true;
                                    }
                                    if (!z2 || interfaceC21618019cFLJJJJZ == null || !interfaceC21618019cFLJJJJZ.OV()) {
                                        return false;
                                    }
                                    return true;
                                }
                            });
                        }
                        return arrayList;
                    }

                    @Override // X.AbstractC2385611IKe
                    public final ArrayList<C2385661IKj> LIZ() {
                        MainTitleBarContainer mainTitleBarContainerHe1;
                        ArrayList<C2385661IKj> touchAreaList = this.LIZIZ;
                        InterfaceC2385641IKh drawerLayoutHost = this.LIZ;
                        Intrinsics.checkNotNullParameter(touchAreaList, "touchAreaList");
                        Intrinsics.checkNotNullParameter(drawerLayoutHost, "drawerLayoutHost");
                        if (touchAreaList.isEmpty()) {
                            int i = C2249351CuA.LIZ;
                            C1BRK homepageContainerAbility = EzHomePage.INSTANCE.getHomepageContainerAbility();
                            if (homepageContainerAbility != null && (mainTitleBarContainerHe1 = homepageContainerAbility.he1()) != null) {
                                int[] iArr = new int[2];
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(mainTitleBarContainerHe1, iArr);
                                int[] iArr2 = {iArr[0], iArr[1], iArr[0] + mainTitleBarContainerHe1.getWidth(), iArr[1] + mainTitleBarContainerHe1.getHeight()};
                                if (iArr2.length >= 4) {
                                    touchAreaList.add(new C2385661IKj(iArr2[0], iArr2[1], drawerLayoutHost.getVideoAreaRight(), iArr2[3]));
                                }
                            }
                            touchAreaList.add(new C2385661IKj(0, drawerLayoutHost.getVideoAreaBottom() - C2249351CuA.LJ, drawerLayoutHost.getVideoAreaRight(), drawerLayoutHost.getVideoAreaBottom()));
                        }
                        return touchAreaList;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(interfaceC2385641IKh4);
                        Intrinsics.checkNotNullParameter(interfaceC2385641IKh4, "drawerLayoutHost");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:41:0x0096  */
                    /* JADX WARN: Removed duplicated region for block: B:45:0x009c A[PHI: r3
                      0x009c: PHI (r3v1 boolean) = (r3v0 boolean), (r3v3 boolean) binds: [B:43:0x0099, B:28:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // X.AbstractC2385611IKe
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean LJFF(android.view.MotionEvent r14) {
                        /*
                            r13 = this;
                            r12 = 0
                            if (r14 != 0) goto L4
                            return r12
                        L4:
                            int r0 = r14.getAction()
                            if (r0 != 0) goto Lb
                            return r12
                        Lb:
                            boolean r0 = r13.LJIIIIZZ
                            r4 = 1
                            if (r0 == 0) goto L11
                            return r4
                        L11:
                            float r8 = r14.getX()
                            float r7 = r14.getY()
                            float r0 = r13.LJ
                            float r0 = r8 - r0
                            int r6 = (int) r0
                            float r0 = r13.LJFF
                            float r0 = r7 - r0
                            int r5 = (int) r0
                            X.1IKh r0 = r13.LIZ
                            int r0 = r0.getVideoAreaRight()
                            float r0 = (float) r0
                            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
                            if (r0 <= 0) goto La0
                            float r0 = r13.LJ
                            float r0 = r8 - r0
                            float r10 = java.lang.Math.abs(r0)
                            float r0 = r13.LJFF
                            float r0 = r7 - r0
                            float r9 = java.lang.Math.abs(r0)
                            float r1 = r13.LJ
                            int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                            if (r0 <= 0) goto L9e
                            r0 = 1056964608(0x3f000000, float:0.5)
                            float r0 = r0 * r10
                            int r0 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
                            if (r0 <= 0) goto L9e
                            float r0 = r13.LIZLLL
                            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
                            if (r0 <= 0) goto L9e
                            r11 = 1
                        L52:
                            int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                            if (r0 >= 0) goto L98
                            double r2 = (double) r10
                            r0 = 4602678819172646912(0x3fe0000000000000, double:0.5)
                            double r2 = r2 * r0
                            double r0 = (double) r9
                            int r9 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                            if (r9 <= 0) goto L98
                            float r0 = r13.LIZLLL
                            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
                            if (r0 <= 0) goto L98
                            r3 = 1
                        L66:
                            X.1IKh r2 = r13.LIZ
                            int r0 = r2.getVideoAreaRight()
                            float r0 = (float) r0
                            float r8 = r8 - r0
                            int r1 = (int) r8
                            int r0 = (int) r7
                            boolean r0 = r2.LJ(r6, r5, r1, r0)
                            if (r0 == 0) goto L9c
                            r1 = 1
                        L77:
                            X.1IKh r0 = r13.LIZ
                            boolean r0 = r0.getDrawerIsFullOpened()
                            if (r0 == 0) goto L96
                            X.1IKh r0 = r13.LIZ
                            X.1IJs r0 = r0.getMultiScreenListener()
                            if (r0 == 0) goto L96
                            boolean r0 = r0.Y()
                            if (r0 != r4) goto L96
                        L8d:
                            if (r1 != 0) goto L95
                            if (r4 != 0) goto L95
                            if (r3 != 0) goto La0
                            if (r11 != 0) goto La0
                        L95:
                            return r12
                        L96:
                            r4 = 0
                            goto L8d
                        L98:
                            r3 = 0
                            if (r11 == 0) goto L9c
                            goto L66
                        L9c:
                            r1 = 0
                            goto L77
                        L9e:
                            r11 = 0
                            goto L52
                        La0:
                            com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate r0 = com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate.INSTANCE
                            boolean r0 = r0.LJIIJJI()
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2385621IKf.LJFF(android.view.MotionEvent):boolean");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:31:0x0070  */
                    /* JADX WARN: Removed duplicated region for block: B:37:0x007a  */
                    /* JADX WARN: Removed duplicated region for block: B:41:0x0085  */
                    @Override // X.AbstractC2385611IKe
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean LJI(android.view.MotionEvent r12) {
                        /*
                            r11 = this;
                            com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate r0 = com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate.INSTANCE
                            boolean r0 = r0.LJIIJJI()
                            r7 = 0
                            if (r0 == 0) goto L2d
                            if (r12 != 0) goto Lc
                            return r7
                        Lc:
                            float r6 = r12.getX()
                            float r1 = r12.getY()
                            float r0 = r11.LJI
                            float r0 = r6 - r0
                            int r5 = (int) r0
                            int r0 = r11.LJII
                            r4 = 1
                            if (r0 != 0) goto L28
                            boolean r0 = r11.LJIIIIZZ
                            if (r0 == 0) goto L2e
                            X.1IKh r0 = r11.LIZ
                            r0.LLLLJI(r5, r4)
                        L27:
                            r7 = 1
                        L28:
                            r11.LJI = r6
                            r11.LJ(r12)
                        L2d:
                            return r7
                        L2e:
                            float r0 = r11.LJ
                            float r0 = r6 - r0
                            float r9 = java.lang.Math.abs(r0)
                            float r0 = r11.LJFF
                            float r1 = r1 - r0
                            float r8 = java.lang.Math.abs(r1)
                            float r1 = r11.LJ
                            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                            if (r0 <= 0) goto L78
                            r0 = 1056964608(0x3f000000, float:0.5)
                            float r0 = r0 * r9
                            int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
                            if (r0 <= 0) goto L78
                            float r0 = r11.LIZLLL
                            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                            if (r0 <= 0) goto L78
                            r10 = 1
                        L51:
                            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                            if (r0 >= 0) goto L75
                            double r2 = (double) r9
                            r0 = 4602678819172646912(0x3fe0000000000000, double:0.5)
                            double r2 = r2 * r0
                            double r0 = (double) r8
                            int r8 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                            if (r8 <= 0) goto L75
                            float r0 = r11.LIZLLL
                            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                            if (r0 <= 0) goto L75
                            r1 = 1
                            X.1IKh r0 = r11.LIZ
                            boolean r0 = r0.getDrawerSupportHorizontalHalfToFull()
                            if (r0 == 0) goto L76
                            r0 = 1
                        L6e:
                            if (r10 != 0) goto L7a
                            if (r0 != 0) goto L95
                            if (r1 == 0) goto L28
                            goto L27
                        L75:
                            r1 = 0
                        L76:
                            r0 = 0
                            goto L6e
                        L78:
                            r10 = 0
                            goto L51
                        L7a:
                            if (r0 != 0) goto L95
                            X.1IKh r0 = r11.LIZ
                            r0.LJIIJ(r7)
                        L81:
                            r11.LJIIIIZZ = r4
                            if (r1 != 0) goto L88
                            if (r10 == 0) goto L93
                            r7 = 1
                        L88:
                            X.1IKh r0 = r11.LIZ
                            r0.LIZIZ(r7)
                            X.1IKh r0 = r11.LIZ
                            r0.LLLLJI(r5, r4)
                            goto L27
                        L93:
                            r7 = -1
                            goto L88
                        L95:
                            X.1IKh r0 = r11.LIZ
                            r0.LJI()
                            X.1IKh r0 = r11.LIZ
                            r0.LJIIJ(r4)
                            goto L81
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2385621IKf.LJI(android.view.MotionEvent):boolean");
                    }
                };
                return;
            }
        }
        this.LIZIZ = new C2385631IKg(this.LIZ);
    }

    public C2385581IKb(InterfaceC2385641IKh drawerLayoutHost) {
        Intrinsics.checkNotNullParameter(drawerLayoutHost, "drawerLayoutHost");
        this.LIZ = drawerLayoutHost;
    }

    public final boolean LIZIZ(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 0) {
            this.LIZIZ = null;
            this.LIZ.cancel();
            if (this.LIZ.getDrawerViewDragState() == 2) {
                this.LIZ.LJIIIZ();
            }
        }
        LIZ();
        AbstractC2385611IKe abstractC2385611IKe = this.LIZIZ;
        if (abstractC2385611IKe != null) {
            return abstractC2385611IKe.LIZLLL(ev);
        }
        return false;
    }

    public final boolean LIZJ(MotionEvent motionEvent) {
        Integer numValueOf;
        LIZ();
        AbstractC2385611IKe abstractC2385611IKe = this.LIZIZ;
        int i = 0;
        if (abstractC2385611IKe == null) {
            return false;
        }
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getActionMasked())) != null && numValueOf.intValue() == 2 && abstractC2385611IKe.LJII == -1) {
            float fAbs = Math.abs(motionEvent.getX() - abstractC2385611IKe.LJ);
            float fAbs2 = Math.abs(motionEvent.getY() - abstractC2385611IKe.LJFF);
            if (Math.max(fAbs, fAbs2) >= abstractC2385611IKe.LIZLLL) {
                if (fAbs <= fAbs2) {
                    i = 1;
                }
                abstractC2385611IKe.LJII = i;
            }
        }
        return abstractC2385611IKe.LJFF(motionEvent);
    }

    public final boolean LIZLLL(MotionEvent motionEvent) {
        AbstractC2385611IKe abstractC2385611IKe;
        int i = 0;
        if (motionEvent == null || (abstractC2385611IKe = this.LIZIZ) == null) {
            return false;
        }
        Integer numValueOf = Integer.valueOf(motionEvent.getActionMasked());
        if (numValueOf != null && numValueOf.intValue() == 2 && abstractC2385611IKe.LJII == -1) {
            float fAbs = Math.abs(motionEvent.getX() - abstractC2385611IKe.LJ);
            float fAbs2 = Math.abs(motionEvent.getY() - abstractC2385611IKe.LJFF);
            if (Math.max(fAbs, fAbs2) >= abstractC2385611IKe.LIZLLL) {
                if (fAbs <= fAbs2) {
                    i = 1;
                }
                abstractC2385611IKe.LJII = i;
            }
        }
        return abstractC2385611IKe.LJI(motionEvent);
    }
}
