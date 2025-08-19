package X;

import com.ss.android.ugc.asve.editor.ASVEEditor;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.VEWatermarkParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318841Fix {
    public final String LIZ;
    public volatile boolean LIZIZ;
    public C2318861Fiz LIZJ;
    public ASVEEditor LIZLLL;

    public C2318841Fix(String workSpace) {
        Intrinsics.checkNotNullParameter(workSpace, "workSpace");
        this.LIZ = workSpace;
    }

    public final void LIZIZ(C2318861Fiz c2318861Fiz) {
        this.LIZIZ = false;
        ASVEEditor aSVEEditor = this.LIZLLL;
        if (aSVEEditor != null) {
            aSVEEditor.destroy();
        }
        this.LIZLLL = null;
        LIZJ(c2318861Fiz);
    }

    public static void LIZJ(C2318861Fiz c2318861Fiz) {
        String str;
        String str2;
        String[] strArr;
        String[] strArr2;
        VEWatermarkParam vEWatermarkParam = c2318861Fiz.LIZJ;
        if (vEWatermarkParam != null && (strArr2 = vEWatermarkParam.images) != null && strArr2.length != 0) {
            for (String str3 : strArr2) {
                FileUtils.LJIJI(str3);
            }
        }
        VEWatermarkParam vEWatermarkParam2 = c2318861Fiz.LIZJ;
        if (vEWatermarkParam2 != null && (strArr = vEWatermarkParam2.secondHalfImages) != null && strArr.length != 0) {
            for (String str4 : strArr) {
                FileUtils.LJIJI(str4);
            }
        }
        C788470Upe c788470Upe = c2318861Fiz.LJ;
        if (c788470Upe != null && (str2 = c788470Upe.LIZ) != null) {
            FileUtils.LJIJI(str2);
        }
        C788470Upe c788470Upe2 = c2318861Fiz.LJ;
        if (c788470Upe2 != null && (str = c788470Upe2.LIZIZ) != null) {
            FileUtils.LJIJI(str);
        }
    }

    public final void LIZ(final C2318861Fiz watermarkParam, final InterfaceC2318881Fj1 interfaceC2318881Fj1) {
        int i;
        Intrinsics.checkNotNullParameter(watermarkParam, "watermarkParam");
        VEWatermarkParam vEWatermarkParam = watermarkParam.LIZJ;
        int iLJZL = -1;
        if (vEWatermarkParam != null) {
            Intrinsics.checkNotNull(vEWatermarkParam);
            String[] strArr = vEWatermarkParam.images;
            if (strArr == null || strArr.length == 0) {
                interfaceC2318881Fj1.LIZ(-1, 0, "images in veWatermarkParam is null or empty");
                return;
            }
        }
        C2317371Fga.LJII();
        if (this.LIZLLL == null) {
            ASVEEditor aSVEEditor = new ASVEEditor(this.LIZ);
            aSVEEditor.LJIIL(false);
            aSVEEditor.LJIJJLI(11);
            this.LIZLLL = aSVEEditor;
        }
        ASVEEditor aSVEEditor2 = this.LIZLLL;
        if (aSVEEditor2 != null) {
            this.LIZJ = watermarkParam;
            VEWatermarkParam vEWatermarkParam2 = watermarkParam.LIZJ;
            if (vEWatermarkParam2 != null) {
                watermarkParam.LIZLLL.setWatermark(vEWatermarkParam2);
            }
            C788470Upe c788470Upe = watermarkParam.LJ;
            if (c788470Upe != null) {
                VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(watermarkParam.LIZ);
                if (c788470Upe.LIZLLL <= 0) {
                    if (videoFileInfo != null) {
                        i = videoFileInfo.duration;
                    } else {
                        i = 0;
                    }
                    c788470Upe.LIZLLL = i;
                }
                C717080Rxn c717080Rxn = new C717080Rxn(new String[]{watermarkParam.LIZ, c788470Upe.LIZ});
                c717080Rxn.LIZIZ(watermarkParam.LJFF);
                int i2 = c788470Upe.LIZLLL;
                c717080Rxn.LIZIZ = new int[]{0, i2};
                c717080Rxn.LIZJ = new int[]{i2, i2 + c788470Upe.LIZJ};
                C788470Upe c788470Upe2 = watermarkParam.LJ;
                Intrinsics.checkNotNull(c788470Upe2);
                c717080Rxn.LIZLLL = c788470Upe2.LJ;
                iLJZL = aSVEEditor2.LJZL(c717080Rxn);
                VEWatermarkParam vEWatermarkParam3 = watermarkParam.LIZJ;
                if (vEWatermarkParam3 != null) {
                    vEWatermarkParam3.duration = c788470Upe.LIZLLL;
                }
            } else {
                if (watermarkParam.LIZJ != null) {
                    C717080Rxn c717080Rxn2 = new C717080Rxn(new String[]{watermarkParam.LIZ});
                    c717080Rxn2.LIZIZ(watermarkParam.LJFF);
                    iLJZL = aSVEEditor2.LJZL(c717080Rxn2);
                }
                interfaceC2318881Fj1.LIZ(iLJZL, 0, "init editor failed with errorCode:" + iLJZL);
                LIZIZ(watermarkParam);
            }
            if (iLJZL == 0) {
                watermarkParam.getClass();
                this.LIZIZ = true;
                aSVEEditor2.setBackgroundColor(watermarkParam.LJI);
                aSVEEditor2.LJLLILLLL(watermarkParam.LIZIZ, null, watermarkParam.LIZLLL, new VEListener.VEEditorCompileListener() { // from class: X.1Fj0
                    @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                    public final void onCompileDone() {
                        InterfaceC2318881Fj1 interfaceC2318881Fj12 = interfaceC2318881Fj1;
                        if (interfaceC2318881Fj12 != null) {
                            interfaceC2318881Fj12.onSuccess();
                        }
                        this.LIZIZ((C2318861Fiz) watermarkParam);
                    }

                    @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                    public final void onCompileProgress(float f) {
                        InterfaceC2318881Fj1 interfaceC2318881Fj12 = interfaceC2318881Fj1;
                        if (interfaceC2318881Fj12 != null) {
                            interfaceC2318881Fj12.onUpdate(f);
                        }
                    }

                    @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                    public final void onCompileError(int i3, int i4, float f, String str) {
                        InterfaceC2318881Fj1 interfaceC2318881Fj12 = interfaceC2318881Fj1;
                        if (interfaceC2318881Fj12 != null) {
                            if (str == null) {
                                str = "";
                            }
                            interfaceC2318881Fj12.LIZ(i3, i4, str);
                        }
                        this.LIZIZ((C2318861Fiz) watermarkParam);
                    }
                });
                return;
            }
            interfaceC2318881Fj1.LIZ(iLJZL, 0, "init editor failed with errorCode:" + iLJZL);
            LIZIZ(watermarkParam);
        }
    }
}
