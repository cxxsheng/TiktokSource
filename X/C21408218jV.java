package X;

import android.view.MotionEvent;
import android.view.ViewParent;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.ad.feed.VideoViewHolderRootView;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.commercialize.views.BDLongClickContainerRelativeView;
import com.ss.android.ugc.aweme.feed.model.LongClickInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.18jV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21408218jV implements InterfaceC2222408gV {
    public final long LIZ = C0UMS.LIZ();
    public boolean LIZIZ = true;
    public InterfaceC21408418jX LIZJ;
    public BDLongClickContainerRelativeView LIZLLL;
    public C1893720zGp LJ;
    public C1013950cNq LJFF;
    public VideoViewHolderRootView LJI;
    public UrlModel LJII;
    public UrlModel LJIIIIZZ;
    public LongClickInfo LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public int LJIILIIL;
    public boolean LJIILJJIL;
    public final int LJIILL;
    public final int LJIILLIIL;
    public final RunnableC21408318jW LJIIZILJ;

    /* JADX WARN: Type inference failed for: r0v9, types: [X.18jW] */
    public C21408218jV() {
        int screenWidth = ScreenUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
        this.LJIILL = (screenWidth * 2) / 3;
        this.LJIILLIIL = screenWidth / 30;
        C085A.LIZIZ(90);
        this.LJIIZILJ = new Runnable() { // from class: X.18jW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewParent parent;
                C1893720zGp c1893720zGp = this.a.LJ;
                if (c1893720zGp != null && c1893720zGp.getVisibility() == 0) {
                    C21408218jV c21408218jV = this.a;
                    c21408218jV.LJIIJJI = true;
                    BDLongClickContainerRelativeView bDLongClickContainerRelativeView = c21408218jV.LIZLLL;
                    if (bDLongClickContainerRelativeView != null && (parent = bDLongClickContainerRelativeView.getParent()) != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                    C21408218jV c21408218jV2 = this.a;
                    if (!c21408218jV2.LJIILJJIL) {
                        c21408218jV2.LJIILJJIL = true;
                        C1893720zGp c1893720zGp2 = c21408218jV2.LJ;
                        if (c1893720zGp2 != null) {
                            c1893720zGp2.setVisibility(0);
                        }
                    }
                    C21408218jV c21408218jV3 = this.a;
                    c21408218jV3.LJIILIIL = 1;
                    VideoViewHolderRootView videoViewHolderRootView = c21408218jV3.LJI;
                    if (videoViewHolderRootView != null) {
                        videoViewHolderRootView.setLongClickMode(true);
                    }
                    C1893720zGp c1893720zGp3 = this.a.LJ;
                    if (c1893720zGp3 != null) {
                        c1893720zGp3.LJI();
                    }
                }
            }
        };
    }

    public final void LIZ(boolean z) {
        this.LJIIJ = z;
        C1893720zGp c1893720zGp = this.LJ;
        if (c1893720zGp != null) {
            c1893720zGp.setCanTouch(z);
        }
    }

    public final void LIZIZ(boolean z) {
        this.LIZIZ = z;
        if (!z && this.LJIIJ) {
            C1893720zGp c1893720zGp = this.LJ;
            if (c1893720zGp != null) {
                TimonTransmit.android_view_View_removeCallbacks(c1893720zGp, this.LJIIZILJ);
            }
            C1893720zGp c1893720zGp2 = this.LJ;
            if (c1893720zGp2 != null) {
                c1893720zGp2.LJIIL();
            }
            InterfaceC21408418jX interfaceC21408418jX = this.LIZJ;
            if (interfaceC21408418jX != null) {
                interfaceC21408418jX.LIZLLL(true);
            }
        }
    }

    @Override // X.InterfaceC2222408gV
    public final boolean dispatchTouch(MotionEvent motionEvent) {
        InterfaceC21408418jX interfaceC21408418jX;
        if (motionEvent == null || !this.LJIIJ || !this.LIZIZ) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        BDLongClickContainerRelativeView bDLongClickContainerRelativeView = this.LIZLLL;
        if (bDLongClickContainerRelativeView != null) {
            float x2 = bDLongClickContainerRelativeView.getX() + this.LJIILLIIL;
            float x3 = bDLongClickContainerRelativeView.getX() + this.LJIILLIIL + this.LJIILL;
            float y2 = ((bDLongClickContainerRelativeView.getY() + bDLongClickContainerRelativeView.getHeight()) - this.LJIILL) - this.LJIILLIIL;
            float y3 = (bDLongClickContainerRelativeView.getY() + bDLongClickContainerRelativeView.getHeight()) - this.LJIILLIIL;
            if (x2 <= x && x <= x3 && y2 <= y && y <= y3) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action != 2) {
                            if (action != 3) {
                                return true;
                            }
                        } else {
                            if (!this.LJIIJ || this.LJIILIIL == 0) {
                                return false;
                            }
                            motionEvent.getX();
                            motionEvent.getY();
                            return true;
                        }
                    }
                    C1893720zGp c1893720zGp = this.LJ;
                    if (c1893720zGp != null) {
                        TimonTransmit.android_view_View_removeCallbacks(c1893720zGp, this.LJIIZILJ);
                    }
                    if (!this.LJIIJ) {
                        return false;
                    }
                    if (!this.LJIIJJI) {
                        C1893720zGp c1893720zGp2 = this.LJ;
                        if (c1893720zGp2 != null) {
                            c1893720zGp2.LJIIL();
                        }
                        C1013950cNq c1013950cNq = this.LJFF;
                        if (c1013950cNq != null) {
                            c1013950cNq.LIZ();
                        }
                        if (motionEvent.getAction() == 1) {
                            InterfaceC21408418jX interfaceC21408418jX2 = this.LIZJ;
                            if (interfaceC21408418jX2 != null) {
                                interfaceC21408418jX2.LJ();
                            }
                        } else {
                            InterfaceC21408418jX interfaceC21408418jX3 = this.LIZJ;
                            if (interfaceC21408418jX3 != null) {
                                interfaceC21408418jX3.LIZIZ();
                            }
                        }
                    } else {
                        C1893720zGp c1893720zGp3 = this.LJ;
                        if (c1893720zGp3 != null) {
                            c1893720zGp3.LJIIL();
                        }
                        C1013950cNq c1013950cNq2 = this.LJFF;
                        if (c1013950cNq2 != null) {
                            c1013950cNq2.LIZ();
                        }
                        if (this.LJIILIIL == 1 && !this.LJIIL && (interfaceC21408418jX = this.LIZJ) != null) {
                            interfaceC21408418jX.LIZLLL(false);
                        }
                    }
                    VideoViewHolderRootView videoViewHolderRootView = this.LJI;
                    if (videoViewHolderRootView != null) {
                        videoViewHolderRootView.setLongClickMode(false);
                    }
                    this.LJIILIIL = 0;
                    return true;
                }
                this.LJIIL = false;
                this.LJIIJJI = false;
                motionEvent.getX();
                motionEvent.getY();
                if (!this.LJIIJ) {
                    return false;
                }
                C1893720zGp c1893720zGp4 = this.LJ;
                if (c1893720zGp4 != null) {
                    c1893720zGp4.setVisibility(0);
                }
                C1893720zGp c1893720zGp5 = this.LJ;
                if (c1893720zGp5 != null) {
                    TimonTransmit.android_view_View_removeCallbacks(c1893720zGp5, this.LJIIZILJ);
                }
                C1893720zGp c1893720zGp6 = this.LJ;
                if (c1893720zGp6 != null) {
                    TimonTransmit.android_view_View_postDelayed(c1893720zGp6, this.LJIIZILJ, this.LIZ);
                }
                C1893720zGp c1893720zGp7 = this.LJ;
                if (c1893720zGp7 != null) {
                    c1893720zGp7.LJIILIIL(this.LJII, true);
                }
                C1013950cNq c1013950cNq3 = this.LJFF;
                if (c1013950cNq3 != null) {
                    c1013950cNq3.LIZ();
                }
                motionEvent.getX();
                motionEvent.getY();
                InterfaceC21408418jX interfaceC21408418jX4 = this.LIZJ;
                if (interfaceC21408418jX4 != null) {
                    interfaceC21408418jX4.LIZ();
                }
                return false;
            }
        }
        return false;
    }
}
