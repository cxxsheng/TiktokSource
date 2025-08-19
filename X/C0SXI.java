package X;

import Y.ACallableS404S0100000_17;
import Y.ACallableS9S1100000_17;
import Y.AContinuationS184S0300000_17;
import Y.AContinuationS666S0100000_17;
import Y.AContinuationS92S1100000_17;
import Y.AObserverS247S0100000_17;
import Y.ARunnableS154S0200000_17;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.InfoStickerEditView;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.story.gesture.StoryStickerGestureLayout;
import com.ss.android.ugc.aweme.story.shootvideo.IMEditActivity;
import com.ss.android.ugc.aweme.story.shootvideo.edit.IMEditLayout;
import com.ss.android.vesdk.VESize;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t.TimonTransmit;

/* renamed from: X.0SXI, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SXI implements InterfaceC727140SXl {
    public IMEditLayout LIZ;
    public C727250SXw LIZIZ;
    public C719100S2n LIZJ;
    public VideoPublishEditModel LIZLLL;
    public C727180SXp LJ;
    public InterfaceC727030SXa LJFF;
    public C0SWH LJI;
    public IMEditActivity LJII;
    public ViewGroup LJIIIIZZ;
    public FrameLayout LJIIIZ;
    public C0SZP LJIIJ;
    public C0SXL LJIIJJI;
    public C0SXT LJIIL;
    public C727060SXd LJIILIIL;
    public FrameLayout LJIILJJIL;
    public boolean LJIILL;
    public StoryStickerGestureLayout LJIILLIIL;
    public boolean LJIIZILJ = true;
    public C0S1H LJIJ;
    public boolean LJIJI;
    public long LJIJJ;
    public InterfaceC713140RrR LJIJJLI;
    public C0SXY LJIL;
    public List<InteractStickerStruct> LJJ;
    public int LJJI;
    public boolean LJJIFFI;
    public C0SFV LJJII;
    public C0GX3 LJJIII;

    public final boolean LJFF() {
        if (this.LJJI == 0) {
            return true;
        }
        return false;
    }

    public final boolean LJI() {
        if (!this.LIZLLL.getEditImportModel().isUploadType() && !this.LJIJI) {
            return false;
        }
        return true;
    }

    public final EventMapBuilder LIZ() {
        String shootWay = this.LIZLLL.getEditReportModel().getShootWay();
        String creationId = this.LIZLLL.getEditContextModel().getCreationId();
        return C0RJL.LIZ(LJI(), shootWay, creationId, this.LIZLLL.cameraType, LJFF(), true);
    }

    public final C0S1H LIZIZ() {
        C0S1H c0s1h = this.LJIJ;
        if (c0s1h == null) {
            C0S1H editor = this.LJII.getEditor();
            this.LJIJ = editor;
            return editor;
        }
        VESize vESizeLJJ = c0s1h.LJJ();
        if (vESizeLJJ != null && vESizeLJJ.width > 0 && vESizeLJJ.height > 0) {
            return this.LJIJ;
        }
        C0S1H editor2 = this.LJII.getEditor();
        this.LJIJ = editor2;
        return editor2;
    }

    public final boolean LIZJ() {
        if (this.LIZLLL.hasInfoStickers()) {
            Iterator<StickerItemModel> it = this.LIZLLL.infoStickerModel.stickers.iterator();
            while (it.hasNext()) {
                if (it.next().isAnimate) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final boolean LIZLLL() {
        C0S1H c0s1h;
        InfoStickerEditView infoStickerEditView;
        C718760S1f c718760S1f;
        C0SZP c0szp = this.LJIIJ;
        if (c0szp != null && ((ArrayList) c0szp.b).size() > 0) {
            return true;
        }
        C0SWH c0swh = this.LJI;
        if (c0swh != null && (infoStickerEditView = c0swh.c) != null && (c718760S1f = infoStickerEditView.i) != null && ((ArrayList) c718760S1f.LIZ).size() > 0) {
            return true;
        }
        C0SXL c0sxl = this.LJIIJJI;
        if (c0sxl != null && (c0s1h = c0sxl.LIZIZ) != null && c0s1h.LJLJJI() > 0) {
            return true;
        }
        C0SXY c0sxy = this.LJIL;
        if ((c0sxy == null || !c0sxy.LJFF()) && TextUtils.isEmpty(this.LIZLLL.getFilterModel().getEditFilterId())) {
            return false;
        }
        return true;
    }

    public final void LJ() {
        if (!this.LJJIFFI) {
            View view = this.LIZ.b;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        FrameLayout frameLayout = this.LJIILJJIL;
        if (this.LJFF == null) {
            this.LJFF = C2268221DjV.LIZ().LJIIZILJ().ce().LIZLLL(this.LJII, this.LJJIII, frameLayout, this.LIZLLL);
            C2268221DjV.LIZ().LJIIZILJ().ce().LJIIIIZZ(this.LJFF);
            this.LJFF.LIZ(new C0SWJ(this));
        }
        View view2 = this.LIZ.b;
        if (view2 != null) {
            view2.setVisibility(0);
        }
    }

    public final void LJII() {
        C718760S1f c718760S1f;
        if (this.LJI == null) {
            AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
            C0SWH c0swh = new C0SWH(null);
            this.LJI = c0swh;
            C0S1H c0s1hLIZIZ = LIZIZ();
            EditInfoStickerConfigure editInfoStickerConfigureCreateFromVideoPublishEditModel = VideoPublishEditModel.createFromVideoPublishEditModel(this.LIZLLL);
            c0swh.u = c0s1hLIZIZ;
            c0swh.x = editInfoStickerConfigureCreateFromVideoPublishEditModel;
            C0SWH c0swh2 = this.LJI;
            C2268221DjV.LIZ().getSpService().getClass();
            int iIntValue = SharePrefCache.inst().getStoryInfoStickerMaxCount().getCache().intValue();
            c0swh2.f2205t = iIntValue;
            if (iIntValue == 0) {
                c0swh2.f2205t = 30;
            }
            C0SWH c0swh3 = this.LJI;
            c0swh3.a = true;
            c0swh3.F = this.LJIILLIIL.getDeleteView();
            boolean z = false;
            if (this.LIZLLL.isStoryBoomMode()) {
                ArrayList arrayList = new ArrayList();
                for (String str : this.LIZLLL.storyBoomModel.getVideoList()) {
                    MediaModel mediaModel = new MediaModel(-1L);
                    mediaModel.setFileLocalUriPath(str);
                    mediaModel.setDuration(this.LIZLLL.storyBoomModel.getSingleDuration());
                    arrayList.add(mediaModel);
                }
                C0SWH c0swh4 = this.LJI;
                IMEditActivity iMEditActivity = this.LJII;
                View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIIZZ, R.id.y_t_res_0x7f0aa510)).inflate();
                boolean zIsMvThemeVideoType = this.LIZLLL.isMvThemeVideoType();
                IMEditActivity iMEditActivity2 = this.LJII;
                CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                creativeStyleProgressBuilder.LIZ.LIZJ = this.LJII.getString(R.string.__res_0x7f1120df);
                InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(iMEditActivity2, 1219, creativeStyleProgressBuilder);
                c0swh4.C = arrayList;
                c0swh4.LIZLLL(iMEditActivity, viewInflate, ((MediaModel) arrayList.get(0)).getFileLocalUriPath(), zIsMvThemeVideoType, interfaceC679930QeyLIZ);
            } else {
                C0SWH c0swh5 = this.LJI;
                IMEditActivity iMEditActivity3 = this.LJII;
                View viewInflate2 = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIIZZ, R.id.y_t_res_0x7f0aa510)).inflate();
                String strVideoPath = this.LIZLLL.videoPath();
                boolean zIsMvThemeVideoType2 = this.LIZLLL.isMvThemeVideoType();
                IMEditActivity iMEditActivity4 = this.LJII;
                CreativeStyleProgressBuilder creativeStyleProgressBuilder2 = new CreativeStyleProgressBuilder();
                creativeStyleProgressBuilder2.LIZ.LIZJ = this.LJII.getString(R.string.__res_0x7f1120df);
                c0swh5.LIZLLL(iMEditActivity3, viewInflate2, strVideoPath, zIsMvThemeVideoType2, CreativeStyleProgressFactory.LIZ(iMEditActivity4, 1219, creativeStyleProgressBuilder2));
            }
            ((ArrayList) this.LJIILLIIL.c).add(this.LJI.c.getGestureListener());
            C0SWH c0swh6 = this.LJI;
            FrameLayout frameLayout = this.LJIIIZ;
            if (c0swh6.u != null && frameLayout != null) {
                TimonTransmit.android_view_View_post(c0swh6.G, new ARunnableS154S0200000_17(c0swh6, frameLayout, 0));
            }
            this.LJI.w.c = this.LIZJ.Zk1();
            C0SWT c0swt = this.LJI.w;
            C719100S2n c719100S2n = this.LIZJ;
            if (c719100S2n.e == null) {
                c719100S2n.e = new MutableLiveData<>();
            }
            c0swt.a = c719100S2n.e;
            C0SWT c0swt2 = this.LJI.w;
            C719100S2n c719100S2n2 = this.LIZJ;
            if (c719100S2n2.k == null) {
                c719100S2n2.k = new MutableLiveData<>();
            }
            c0swt2.b = c719100S2n2.k;
            C0SWH c0swh7 = this.LJI;
            if (this.LJJI == 1) {
                z = true;
            }
            InfoStickerEditView infoStickerEditView = c0swh7.c;
            if (infoStickerEditView != null) {
                infoStickerEditView.setHaveTimeEdit(z);
            }
            InfoStickerEditView infoStickerEditView2 = this.LJI.c;
            if (infoStickerEditView2 != null) {
                infoStickerEditView2.setHavePinEdit(true);
            }
            this.LJI.c.setStickerDataChangeListener(new C718730S1c(this));
            C719100S2n c719100S2n3 = this.LIZJ;
            if (c719100S2n3.k == null) {
                c719100S2n3.k = new MutableLiveData<>();
            }
            c719100S2n3.k.observe(this.LJII, new AObserverS247S0100000_17(this, 24));
            C0SWH c0swh8 = this.LJI;
            c0swh8.M = new InterfaceC726580SVh() { // from class: X.0SXK
                @Override // X.InterfaceC726580SVh
                public final int LIZLLL(C0SVY c0svy, boolean z2, boolean z3) {
                    return 0;
                }

                @Override // X.InterfaceC726580SVh
                public final void LJ(C0SVY c0svy) {
                }

                @Override // X.InterfaceC726580SVh
                public final void LJIJ() {
                }

                @Override // X.InterfaceC726580SVh
                public final Float LIZ(float f) {
                    return Float.valueOf(f);
                }

                @Override // X.InterfaceC726580SVh
                public final PointF LIZIZ(C0SVY c0svy, float f, float f2) {
                    return new PointF();
                }

                @Override // X.InterfaceC726580SVh
                public final void LIZJ(C0SVY c0svy, int i, int i2, boolean z2, C726610SVk c726610SVk) {
                    if (z2) {
                        this.LIZ.LJIIIZ(true, true);
                        return;
                    }
                    this.LIZ.LJIIIZ(false, true);
                    C0SZP c0szp = this.LIZ.LJIIJ;
                    if (c0szp != null) {
                        c0szp.LJ();
                    }
                    this.LIZ.LJI.LIZIZ();
                }
            };
            c0swh8.N = new C0SWL(this);
            InterfaceC726750SVy interfaceC726750SVy = new InterfaceC726750SVy() { // from class: X.0SXS
                @Override // X.InterfaceC726750SVy
                public final void LIZ() {
                    C0SXI c0sxi = this.LIZ;
                    C0SZP c0szp = c0sxi.LJIIJ;
                    if (c0szp != null) {
                        c0szp.LJ();
                    }
                    C0SXY c0sxy = c0sxi.LJIL;
                    if (c0sxy != null) {
                        c0sxy.LJJIJLIJ();
                    }
                }
            };
            InfoStickerEditView infoStickerEditView3 = c0swh8.c;
            if (infoStickerEditView3 != null && (c718760S1f = infoStickerEditView3.i) != null) {
                c718760S1f.LJI = interfaceC726750SVy;
            }
        }
    }

    public final void LJIIIIZZ() {
        int i;
        int i2;
        boolean zLJIILJJIL;
        C0SZP c0szp = this.LJIIJ;
        if (c0szp != null) {
            c0szp.LJ();
        }
        C0SXY c0sxy = this.LJIL;
        if (c0sxy != null) {
            c0sxy.LJJIJLIJ();
        }
        ArrayList<InterfaceC741650SwK> arrayList = new ArrayList<>();
        arrayList.add(this.LJI);
        arrayList.add(this.LJIIJ);
        arrayList.add(this.LJIL);
        this.LJJII.updateCompiledSize(C2268221DjV.LIZ().LJIIZILJ().ce().LJFF(this.LJIJ, this.LJJII, this.LIZLLL.infoStickerModel, arrayList), false);
        if (TextUtils.equals(this.LIZLLL.getEditReportModel().getEnterFrom(), "from_chat") && !this.LIZLLL.isSendToMultiUser) {
            i = R.string.__res_0x7f114439;
        } else {
            i = R.string.__res_0x7f116cb7;
        }
        IMEditActivity iMEditActivity = this.LJII;
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        creativeStyleProgressBuilder.LIZ.LIZJ = this.LJII.getString(i);
        InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(iMEditActivity, 1302, creativeStyleProgressBuilder);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LJJI != 1 && !LIZJ()) {
            this.LIZLLL.getEditContextModel().setVideoType(8);
        } else {
            if (this.LJJI == 1) {
                i2 = 7;
            } else {
                i2 = 9;
            }
            this.LIZLLL.getEditContextModel().setVideoType(i2);
        }
        ArrayList arrayList2 = new ArrayList();
        VideoPublishEditModel videoPublishEditModel = this.LIZLLL;
        C0S1H c0s1h = this.LJIIJJI.LIZIZ;
        if (c0s1h == null) {
            zLJIILJJIL = true;
        } else {
            zLJIILJJIL = c0s1h.LJIILJJIL();
        }
        videoPublishEditModel.usePaint = true ^ zLJIILJJIL;
        C0SZP c0szp2 = this.LJIIJ;
        if (c0szp2 != null) {
            this.LIZLLL.texts = c0szp2.LIZIZ();
        }
        C0SXY c0sxy2 = this.LJIL;
        if (c0sxy2 != null && c0sxy2.LJFF()) {
            this.LIZLLL.texts = new ArrayList();
            this.LIZLLL.texts.add("interact_sticker");
        }
        if (this.LIZLLL.getEditContextModel().getVideoType() == 8) {
            arrayList2.add(Task.call(new ACallableS404S0100000_17(this, 9), Task.UI_THREAD_EXECUTOR).continueWith(new AContinuationS666S0100000_17(this, 2), Task.BACKGROUND_EXECUTOR));
        } else {
            String strLegacyWorkDir = this.LIZLLL.legacyWorkDir();
            if (Lists.notEmpty(this.LIZLLL.texts)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLegacyWorkDir);
                sb.append(File.separator);
                sb.append("text.png");
                arrayList2.add(Task.call(new ACallableS404S0100000_17(this, 8), Task.UI_THREAD_EXECUTOR).continueWith(new AContinuationS92S1100000_17(this, StringBuilderCache.release(sb), 1), Task.BACKGROUND_EXECUTOR));
            }
            if (this.LIZLLL.usePaint) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strLegacyWorkDir);
                sb2.append(File.separator);
                sb2.append("paint.png");
                arrayList2.add(Task.callInBackground(new ACallableS9S1100000_17(this, StringBuilderCache.release(sb2), 1)));
            }
        }
        Task.delay(Math.max(0L, 500 - (System.currentTimeMillis() - jCurrentTimeMillis))).continueWith(new AContinuationS184S0300000_17(this, arrayList2, interfaceC679930QeyLIZ, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(boolean r6, boolean r7) {
        /*
            r5 = this;
            r5.LJIIZILJ = r6
            if (r7 != 0) goto L9b
            X.0SZP r0 = r5.LJIIJ
            if (r0 == 0) goto Lb
            r0.LJI(r6)
        Lb:
            X.0SWH r0 = r5.LJI
            if (r0 == 0) goto L9b
            com.ss.android.ugc.aweme.shortvideo.edit.infosticker.InfoStickerEditView r2 = r0.c
            if (r2 == 0) goto L9b
            r2.l = r6
            if (r6 != 0) goto L2a
            X.0S1f r1 = r2.i
            X.0SVY r0 = r1.LIZIZ
            if (r0 == 0) goto L23
            r1.LIZ()
            r2.invalidate()
        L23:
            X.0SXY r0 = r5.LJIL
            if (r0 == 0) goto L2a
            r0.LJJIJLIJ()
        L2a:
            X.0SXp r0 = r5.LJ
            r0.LJIIIZ = r6
            r2 = 0
            r4 = 0
            if (r6 == 0) goto L5f
            com.ss.android.ugc.aweme.story.shootvideo.edit.IMEditLayout r1 = r5.LIZ
            boolean r0 = r1.f
            r3 = 1
            if (r0 != 0) goto L3e
            r1.f = r3
            X.C0SZM.LIZIZ(r4, r1)
        L3e:
            X.0SXT r1 = r5.LJIIL
            boolean r0 = r1.LIZIZ
            if (r0 != 0) goto L5e
            r1.LIZIZ = r3
            com.ss.android.ugc.aweme.story.shootvideo.send.view.PublishBottomLayout r0 = r1.LIZ
            r0.getClass()
            X.C0SZM.LIZIZ(r4, r0)
            X.0SXj r0 = r1.LIZJ
            if (r0 == 0) goto L55
            r0.Yc1(r3)
        L55:
            X.0R3d r0 = r1.LIZLLL
            if (r0 == 0) goto L5e
            android.view.View r0 = r0.LIZ
            r0.setVisibility(r2)
        L5e:
            return
        L5f:
            X.0SZP r0 = r5.LJIIJ
            if (r0 == 0) goto L66
            r0.LJ()
        L66:
            X.0SWH r0 = r5.LJI
            if (r0 == 0) goto L6d
            r0.LIZIZ()
        L6d:
            com.ss.android.ugc.aweme.story.shootvideo.edit.IMEditLayout r1 = r5.LIZ
            boolean r0 = r1.f
            if (r0 == 0) goto L78
            r1.f = r2
            X.C0SZM.LIZ(r4, r1)
        L78:
            X.0SXT r1 = r5.LJIIL
            boolean r0 = r1.LIZIZ
            if (r0 == 0) goto L5e
            r1.LIZIZ = r2
            com.ss.android.ugc.aweme.story.shootvideo.send.view.PublishBottomLayout r0 = r1.LIZ
            r0.getClass()
            X.C0SZM.LIZ(r4, r0)
            X.0SXj r0 = r1.LIZJ
            if (r0 == 0) goto L8f
            r0.Yc1(r2)
        L8f:
            X.0R3d r0 = r1.LIZLLL
            if (r0 == 0) goto L5e
            android.view.View r1 = r0.LIZ
            r0 = 8
            r1.setVisibility(r0)
            return
        L9b:
            if (r6 != 0) goto L2a
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0SXI.LJIIIZ(boolean, boolean):void");
    }
}
