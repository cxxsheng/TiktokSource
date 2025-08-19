package X;

import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tNR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1667180tNR implements InterfaceC1667240tNX {
    public final float LIZ;
    public final InterfaceC1667190tNS LIZIZ;
    public final VideoItemParams LIZJ;
    public float LIZLLL;
    public float LJ;
    public float LJFF;
    public float LJI;
    public float LJII;
    public float LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;

    public final void LIZLLL() {
        int i = this.LJIIIZ;
        if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    this.LIZIZ.LJIJJ();
                    return;
                }
                return;
            }
            this.LIZIZ.LJJIJIIJI();
            return;
        }
        this.LIZIZ.LJIJI();
    }

    public final boolean LIZJ(MotionEvent motionEvent) {
        SmartService service;
        this.LJFF = motionEvent.getX() - this.LIZLLL;
        this.LJI = motionEvent.getY() - this.LJ;
        this.LJII = Math.abs(this.LJFF);
        float fAbs = Math.abs(this.LJI);
        this.LJIIIIZZ = fAbs;
        float f = this.LJFF;
        float f2 = -this.LIZ;
        if (f < f2 && this.LJII > fAbs && (this.LJIIJ & 4) == 4) {
            this.LJIIIZ = 4;
        }
        if (this.LJI < f2 && fAbs > this.LJII && (this.LJIIJ & 1) == 1 && (service = SmartServiceManager.Companion.instance().getService("smart_feed_questionnaire")) != null) {
            C19948512ue c19948512ue = new C19948512ue();
            c19948512ue.LJIIJJI(this.LIZJ.getAweme().getAid(), "awemeId");
            C19948512ue c19948512ueLIZLLL = service.LIZLLL("shouldIgnoreShow", c19948512ue);
            if (c19948512ueLIZLLL != null && !Intrinsics.areEqual(c19948512ueLIZLLL.LIZLLL("ignore"), Boolean.TRUE)) {
                this.LJIIIZ = 1;
            }
        }
        float f3 = this.LJI;
        if (f3 > this.LIZ && f3 > this.LJII && (this.LJIIJ & 2) == 2) {
            this.LJIIIZ = 2;
        }
        if (this.LJIIIZ != 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1667240tNX
    public final boolean LIZIZ(MotionEvent motionEvent, ViewGroup view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (motionEvent != null && this.LJIIJ != 0) {
            int actionMasked = motionEvent.getActionMasked();
            boolean z = true;
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        this.LIZLLL = 0.0f;
                        this.LJ = 0.0f;
                        this.LJFF = 0.0f;
                        this.LJI = 0.0f;
                        this.LJIIIZ = 0;
                    }
                } else if (this.LJIIIZ == 0) {
                    if (LIZJ(motionEvent)) {
                        LIZLLL();
                        return true;
                    }
                }
                return true;
            }
            int i = this.LJIIIZ;
            if (i != 0 && i != 1 && i != 2 && i != 4) {
                z = false;
            }
            this.LIZLLL = 0.0f;
            this.LJ = 0.0f;
            this.LJFF = 0.0f;
            this.LJI = 0.0f;
            this.LJIIIZ = 0;
            return z;
        }
        return false;
    }

    @Override // X.InterfaceC1667240tNX
    public final boolean LIZ(MotionEvent motionEvent, ViewGroup view) {
        ViewParent parent;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!FeedPinchService.INSTANCE.isPinchStableView(this.LIZJ.fragment.getContext(), this.LIZJ.getEventType()) && motionEvent != null && this.LJIIJ != 0) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 3 && (parent = view.getParent()) != null) {
                        parent.requestDisallowInterceptTouchEvent(false);
                    }
                } else {
                    if (this.LJIIIZ != 0) {
                        return true;
                    }
                    if (LIZJ(motionEvent)) {
                        ViewParent parent2 = view.getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        LIZLLL();
                        return true;
                    }
                    float f = this.LJIIIIZZ;
                    float f2 = this.LIZ;
                    if (f <= f2 && this.LJII <= f2) {
                        ViewParent parent3 = view.getParent();
                        if (parent3 != null) {
                            parent3.requestDisallowInterceptTouchEvent(true);
                            return false;
                        }
                    } else {
                        ViewParent parent4 = view.getParent();
                        if (parent4 != null) {
                            parent4.requestDisallowInterceptTouchEvent(false);
                            return false;
                        }
                    }
                }
            } else {
                this.LIZLLL = motionEvent.getX();
                this.LJ = motionEvent.getY();
                this.LJIIIZ = 0;
                ViewParent parent5 = view.getParent();
                if (parent5 != null) {
                    parent5.requestDisallowInterceptTouchEvent(true);
                    return false;
                }
            }
        }
        return false;
    }

    public C1667180tNR(float f, InterfaceC1667190tNS listener, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        this.LIZ = f;
        this.LIZIZ = listener;
        this.LIZJ = videoItemParams;
    }
}
