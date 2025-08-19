package X;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Lists;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.port.in.IPoiService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.story.gesture.StoryStickerGestureLayout;
import com.ss.android.ugc.aweme.tag.controller.TagStickerController;
import com.ss.android.vesdk.VESize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.0SuM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC740430SuM implements InterfaceC741650SwK, C0SXW, InterfaceC2308961FJj {
    public StoryStickerGestureLayout a;
    public FrameLayout b;
    public C0SEV d;
    public Rect e;
    public int f;
    public int g;
    public C0S1H h;
    public C742870SyI i;
    public C0SYE k;
    public C728380Sav l;

    /* renamed from: m, reason: collision with root package name */
    public VESize f2253m;
    public C742710Sy2 o;
    public Context p;
    public boolean c = true;
    public final List<C742870SyI> j = new ArrayList();
    public boolean n = true;
    public boolean q = false;

    @Override // X.C0SXW
    public boolean LJFF() {
        return this instanceof TagStickerController;
    }

    public abstract C742870SyI LJIIJ(Context context);

    public void LJIIL() {
        C742870SyI c742870SyI = this.i;
        if (c742870SyI != null) {
            LJIILIIL(c742870SyI);
        }
    }

    @Override // X.C0SXW
    public final boolean LJ() {
        C742870SyI c742870SyI = this.i;
        if (c742870SyI == null) {
            return false;
        }
        return c742870SyI.f.l;
    }

    @Override // X.C0SXW
    public final void LJJIJLIJ() {
        C742870SyI c742870SyI = this.i;
        if (c742870SyI == null) {
            return;
        }
        c742870SyI.LJ(false);
    }

    @Override // X.C0SXW
    public final void LIZJ() {
        VESize vESizeLJJ;
        int i;
        int i2;
        C0S1H c0s1h = this.h;
        if (c0s1h != null && (i = (vESizeLJJ = c0s1h.LJJ()).width) != 0 && (i2 = vESizeLJJ.height) != 0) {
            int[] iArrLIZ = C0SWE.LIZ(i, i2, this.b);
            this.f = iArrLIZ[0];
            this.g = iArrLIZ[1];
            LJIILLIIL();
        }
    }

    public final void LJII() {
        C742870SyI c742870SyILJIIJ = LJIIJ(this.p);
        this.i = c742870SyILJIIJ;
        int i = this.f;
        int i2 = this.g;
        c742870SyILJIIJ.d = i;
        c742870SyILJIIJ.e = i2;
        final TagStickerController tagStickerController = (TagStickerController) this;
        c742870SyILJIIJ.setStickerEditListener(new InterfaceC742920SyN() { // from class: X.0SZk
            @Override // X.InterfaceC742920SyN
            public final void LJIIIZ() {
                tagStickerController.LJIIL();
            }

            @Override // X.InterfaceC742920SyN
            public final void LJ() {
                AbstractC740430SuM abstractC740430SuM = tagStickerController;
                C0SYE c0sye = abstractC740430SuM.k;
                if (c0sye != null) {
                    abstractC740430SuM.i.getDrawView();
                    c0sye.getClass();
                }
            }

            @Override // X.InterfaceC742920SyN
            public final void onClick() {
                C0SYE c0sye = tagStickerController.k;
                if (c0sye != null) {
                    IPoiService iPoiService = C2317371Fga.LJIIJ;
                    C0SXI c0sxi = ((C0SYD) c0sye).LIZ;
                    iPoiService.LJIIIIZZ(null, c0sxi.LJII, false, c0sxi.LIZLLL.getEditContextModel().getCreationId());
                }
            }

            @Override // X.InterfaceC742920SyN
            public final PointF LJFF() {
                C742870SyI c742870SyI;
                AbstractC740430SuM abstractC740430SuM = tagStickerController;
                if (abstractC740430SuM.l != null && (c742870SyI = abstractC740430SuM.i) != null) {
                    PointF[] fourAnglePoint = c742870SyI.getFourAnglePoint();
                    for (PointF pointF : fourAnglePoint) {
                        pointF.x += 0.0f;
                        pointF.y += 0.0f;
                    }
                    return tagStickerController.l.LJIILIIL(fourAnglePoint, 0.0f, 0.0f);
                }
                return new PointF(0.0f, 0.0f);
            }

            @Override // X.InterfaceC742920SyN
            public final Float LIZ(float f) {
                C728380Sav c728380Sav = tagStickerController.l;
                if (c728380Sav != null) {
                    return Float.valueOf(c728380Sav.LIZ(f));
                }
                return Float.valueOf(f);
            }

            @Override // X.InterfaceC742920SyN
            public final boolean LIZJ(float f) {
                AbstractC740430SuM abstractC740430SuM = tagStickerController;
                C728380Sav c728380Sav = abstractC740430SuM.l;
                if (c728380Sav != null) {
                    return c728380Sav.LJIILLIIL(abstractC740430SuM.i.getFourAnglePoint(), f);
                }
                return true;
            }

            @Override // X.InterfaceC742920SyN
            public final boolean LJIIIIZZ(float f) {
                AbstractC740430SuM abstractC740430SuM = tagStickerController;
                C728380Sav c728380Sav = abstractC740430SuM.l;
                if (c728380Sav != null) {
                    return c728380Sav.LJIJI(abstractC740430SuM.i.getFourAnglePoint(), f);
                }
                return true;
            }

            @Override // X.InterfaceC742920SyN
            public final void LJI(boolean z) {
                C0SYE c0sye = tagStickerController.k;
                if (c0sye != null) {
                    C0SYD c0syd = (C0SYD) c0sye;
                    C0SZP c0szp = c0syd.LIZ.LJIIJ;
                    if (c0szp != null && z) {
                        c0szp.LJ();
                    }
                    C0SWH c0swh = c0syd.LIZ.LJI;
                    if (c0swh != null) {
                        if (z) {
                            c0swh.LIZIZ();
                        } else {
                            return;
                        }
                    } else if (!z) {
                        return;
                    }
                    tagStickerController.LJIIIIZZ();
                }
            }

            @Override // X.InterfaceC742920SyN
            public final boolean LJII(float f, float f2) {
                AbstractC740430SuM abstractC740430SuM = tagStickerController;
                C728380Sav c728380Sav = abstractC740430SuM.l;
                if (c728380Sav != null) {
                    return c728380Sav.LJJ(abstractC740430SuM.i.getFourAnglePoint(), f, f2);
                }
                return true;
            }

            @Override // X.InterfaceC742920SyN
            public final int LIZIZ(boolean z, boolean z2, boolean z3) {
                AbstractC740430SuM abstractC740430SuM = tagStickerController;
                C728380Sav c728380Sav = abstractC740430SuM.l;
                if (c728380Sav != null) {
                    if (z) {
                        c728380Sav.LIZIZ();
                        return -1;
                    }
                    C742870SyI c742870SyI = abstractC740430SuM.i;
                    if (c742870SyI == null) {
                        return -1;
                    }
                    return c728380Sav.LJII(c742870SyI.getFourAnglePoint(), z2, z3, true);
                }
                return -1;
            }

            @Override // X.InterfaceC742920SyN
            public final PointF LJIIJ(float f, float f2, boolean z) {
                C742870SyI c742870SyI;
                AbstractC740430SuM abstractC740430SuM = tagStickerController;
                if (abstractC740430SuM.l != null && (c742870SyI = abstractC740430SuM.i) != null) {
                    PointF[] fourAnglePoint = c742870SyI.getFourAnglePoint();
                    for (PointF pointF : fourAnglePoint) {
                        pointF.x += f;
                        pointF.y += f2;
                    }
                    return tagStickerController.l.LJIIJ(fourAnglePoint, f, f2, z);
                }
                return new PointF(0.0f, 0.0f);
            }

            @Override // X.InterfaceC742920SyN
            public final int LIZLLL(float f, float f2, RectF rectF, C726610SVk c726610SVk, C742870SyI c742870SyI, boolean z) {
                return tagStickerController.LJIIJJI(f, f2, c726610SVk, c742870SyI, z);
            }
        });
        ((ArrayList) this.j).add(0, this.i);
    }

    private void LJIILLIIL() {
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        this.e = new Rect(0, 0, layoutParams.width, layoutParams.height);
        C742870SyI c742870SyI = this.i;
        if (c742870SyI != null) {
            int i = this.f;
            int i2 = this.g;
            c742870SyI.d = i;
            c742870SyI.e = i2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.b, this.l);
        Context context = this.p;
        int i3 = this.f;
        C728380Sav c728380Sav = new C728380Sav(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C706770RhA.LJIIIZ(context), C728380Sav.LJIJJLI(context));
        layoutParams2.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c728380Sav, layoutParams2);
        c728380Sav.setDeltaX(i3);
        this.l = c728380Sav;
        this.b.addView(c728380Sav);
    }

    public final void LJIIIIZZ() {
        ViewGroup viewGroup;
        if (this.b != null && this.i != null && this.l != null) {
            StoryStickerGestureLayout storyStickerGestureLayout = this.a;
            if (storyStickerGestureLayout != null) {
                storyStickerGestureLayout.setHightLayerListenerToFirst(this.o);
            }
            if (this.b.getChildCount() > 1) {
                FrameLayout frameLayout = this.b;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout, frameLayout.getChildCount() - 1);
                C742870SyI c742870SyI = this.i;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != c742870SyI) {
                    ViewParent parent = c742870SyI.getParent();
                    if (parent instanceof ViewGroup) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.i);
                    }
                    this.b.addView(this.i);
                }
            }
            if (((ArrayList) this.j).size() > 1) {
                Object obj = ((ArrayList) this.j).get(0);
                C742870SyI c742870SyI2 = this.i;
                if (obj != c742870SyI2) {
                    ((ArrayList) this.j).remove(c742870SyI2);
                    ((ArrayList) this.j).add(0, this.i);
                }
            }
            C728380Sav c728380Sav = this.l;
            if (c728380Sav != null && (viewGroup = (ViewGroup) c728380Sav.getParent()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.l);
                viewGroup.addView(this.l);
            }
            if (((ArrayList) this.j).size() > 0) {
                ((ArrayList) this.j).get(0);
            }
        }
    }

    @Override // X.C0SXW
    public final void LIZIZ(C0SYD c0syd) {
        this.k = c0syd;
    }

    @Override // X.C0SXW
    public final void LIZLLL(boolean z) {
        this.c = z;
    }

    public final void LJIILL(boolean z) {
        C742870SyI c742870SyI = this.i;
        if (c742870SyI != null) {
            c742870SyI.setLockMode(z);
        }
    }

    @Override // X.C0SXW
    public final void LIZ(C0S1H c0s1h) {
        VESize vESizeLJJ;
        int i;
        int i2;
        if (c0s1h != null && this.h == null && (i = (vESizeLJJ = c0s1h.LJJ()).width) != 0 && (i2 = vESizeLJJ.height) != 0) {
            this.h = c0s1h;
            int[] iArrLIZ = C0SWE.LIZ(i, i2, this.b);
            this.f = iArrLIZ[0];
            this.g = iArrLIZ[1];
            LJIILLIIL();
        }
    }

    public boolean LJIILIIL(C742870SyI c742870SyI) {
        if (c742870SyI == null) {
            return false;
        }
        if (c742870SyI.getParent() != null && c742870SyI.getParent() != this.b) {
            return false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.b, c742870SyI);
        this.i = null;
        C0SYE c0sye = this.k;
        if (c0sye != null) {
            c0sye.getClass();
        }
        ((ArrayList) this.j).remove(c742870SyI);
        this.q = true;
        return true;
    }

    public final InteractStickerStruct LJIIIZ(int i) {
        int iLJIIIZ;
        int iLJI;
        int iLJIIIZ2;
        int iLJI2;
        if (!LJFF() || this.i == null) {
            return null;
        }
        InteractStickerStruct interactStickerStruct = new InteractStickerStruct();
        interactStickerStruct.setType(i);
        LinkedList linkedList = new LinkedList();
        NormalTrackTimeStamp normalTrackTimeStamp = new NormalTrackTimeStamp();
        normalTrackTimeStamp.setRotation(C0TRM.LJIIIZ(this.i.getRotateAngle()));
        normalTrackTimeStamp.setScale(Float.valueOf(this.i.getScale()));
        PointF centerViewPoint = this.i.getCenterViewPoint();
        PointF pointF = new PointF();
        VESize vESize = this.f2253m;
        if (vESize == null) {
            iLJIIIZ = C706770RhA.LJIIIZ(this.i.getContext());
            iLJI = C706770RhA.LJI(this.i.getContext());
        } else {
            iLJIIIZ = vESize.width;
            iLJI = vESize.height;
        }
        pointF.set(C0TRM.LJIIIZ((centerViewPoint.x * 1.0f) / iLJIIIZ), C0TRM.LJIIIZ((centerViewPoint.y * 1.0f) / iLJI));
        normalTrackTimeStamp.setX(pointF.x);
        normalTrackTimeStamp.setY(pointF.y);
        normalTrackTimeStamp.setStartTime(0.0f);
        normalTrackTimeStamp.setEndTime(0.0f);
        PointF pointF2 = new PointF(this.i.getContentViewWidth(), this.i.getContentViewHeight());
        int[] outVideoSizeExceptZero = IExternalService.Companion.ensureReady().modelService().videoPublishEditModelService().getOutVideoSizeExceptZero(null);
        if (outVideoSizeExceptZero != null && outVideoSizeExceptZero.length == 2) {
            int i2 = outVideoSizeExceptZero[0];
            int i3 = outVideoSizeExceptZero[1];
            if (i2 / i3 > 1.0f) {
                VESize vESize2 = this.f2253m;
                vESize2.width = i2;
                vESize2.height = i3;
            }
        }
        VESize vESize3 = this.f2253m;
        if (vESize3 == null) {
            iLJIIIZ2 = C706770RhA.LJIIIZ(this.i.getContext());
            iLJI2 = C706770RhA.LJI(this.i.getContext());
        } else {
            iLJIIIZ2 = vESize3.width;
            iLJI2 = vESize3.height;
        }
        PointF pointF3 = new PointF(C0TRM.LJIIIZ(pointF2.x / iLJIIIZ2), C0TRM.LJIIIZ(pointF2.y / iLJI2));
        normalTrackTimeStamp.setWidth(pointF3.x);
        normalTrackTimeStamp.setHeight(pointF3.y);
        linkedList.add(normalTrackTimeStamp);
        C739590St0.LIZLLL(interactStickerStruct, linkedList);
        return interactStickerStruct;
    }

    @Override // X.InterfaceC741650SwK
    public final boolean sP(RectF rectF, InfoStickerModel infoStickerModel) {
        if (!Lists.isEmpty(this.j)) {
            Iterator it = ((ArrayList) this.j).iterator();
            while (it.hasNext()) {
                RectF rectFLIZJ = C726660SVp.LIZJ(((C742870SyI) it.next()).getFourAnglePoint());
                if (rectFLIZJ.top < rectF.top || rectFLIZJ.bottom > rectF.bottom) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final void LJIILJJIL(InteractStickerStruct interactStickerStruct, Boolean bool) {
        NormalTrackTimeStamp normalTrackTimeStampLJ;
        int iLJIIIZ;
        int iLJI;
        if (interactStickerStruct != null && (normalTrackTimeStampLJ = C0TMS.LJ(interactStickerStruct)) != null && this.i != null) {
            PointF pointF = new PointF(normalTrackTimeStampLJ.getX(), normalTrackTimeStampLJ.getY());
            Point point = new Point();
            VESize vESize = this.f2253m;
            if (vESize == null) {
                iLJIIIZ = C706770RhA.LJIIIZ(this.i.getContext());
                iLJI = C706770RhA.LJI(this.i.getContext());
            } else {
                iLJIIIZ = vESize.width;
                iLJI = vESize.height;
            }
            point.set((int) (iLJIIIZ * pointF.x), (int) (iLJI * pointF.y));
            PointF centerViewPoint = this.i.getCenterViewPoint();
            this.i.LJJIIJ(point.x - centerViewPoint.x, point.y - centerViewPoint.y, bool);
            this.i.LJJIII();
            this.i.LJJI(bool, -normalTrackTimeStampLJ.getRotation());
            this.i.LJJIFFI(normalTrackTimeStampLJ.getScale().floatValue());
        }
    }

    @Override // X.C0SXW
    public void LJI(Context context, StoryStickerGestureLayout storyStickerGestureLayout, FrameLayout frameLayout) {
        this.p = context;
        this.b = frameLayout;
        this.a = storyStickerGestureLayout;
        C742710Sy2 c742710Sy2 = new C742710Sy2(this);
        this.o = c742710Sy2;
        StoryStickerGestureLayout storyStickerGestureLayout2 = this.a;
        if (storyStickerGestureLayout2 != null) {
            ((ArrayList) storyStickerGestureLayout2.b).add(0, c742710Sy2);
        }
        StoryStickerGestureLayout storyStickerGestureLayout3 = this.a;
        if (storyStickerGestureLayout3 != null) {
            this.d = storyStickerGestureLayout3.getDeleteView();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIIJJI(float r19, float r20, X.C726610SVk r21, X.C742870SyI r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC740430SuM.LJIIJJI(float, float, X.0SVk, X.0SyI, boolean):int");
    }
}
