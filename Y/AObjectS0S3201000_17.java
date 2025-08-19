package Y;

import X.C0S8V;
import X.C0SE6;
import X.C0SE7;
import X.C0SE8;
import X.C0SE9;
import X.C0SEB;
import X.C0SVY;
import X.C0SVZ;
import X.C712410RqG;
import X.C713810RsW;
import X.C715310Ruw;
import X.C718730S1c;
import X.C718750S1e;
import X.C718760S1f;
import X.C728550SbC;
import X.InterfaceC699930RQu;
import X.InterfaceC718740S1d;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.InfoStickerEditView;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.mob.bus.MobClickBus;
import com.ss.android.vesdk.VEException;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public class AObjectS0S3201000_17 implements Function1 {
    public final int $t;
    public int i5;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$0(AObjectS0S3201000_17 aObjectS0S3201000_17, Object obj) {
        String[] strArr;
        T t2;
        C718760S1f c718760S1f = (C718760S1f) aObjectS0S3201000_17.l3;
        String str = aObjectS0S3201000_17.s0;
        String str2 = aObjectS0S3201000_17.s1;
        String str3 = aObjectS0S3201000_17.s2;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS0S3201000_17.l4;
        int i = aObjectS0S3201000_17.i5;
        C712410RqG c712410RqG = (C712410RqG) obj;
        c718760S1f.getClass();
        C713810RsW c713810RsW = new C713810RsW();
        c713810RsW.LJIIJJI = str;
        c713810RsW.LJIILJJIL = str2;
        if (TextUtils.isEmpty(str3)) {
            strArr = null;
        } else {
            strArr = new String[]{str3};
        }
        c713810RsW.LJIIL = strArr;
        c712410RqG.LJII().LJJIJLIJ(c713810RsW);
        String str4 = c713810RsW.LIZIZ;
        InterfaceC699930RQu interfaceC699930RQu = c718760S1f.LJIIIIZZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addInfoSticker1 id = ");
        sb.append(1);
        interfaceC699930RQu.i(StringBuilderCache.release(sb));
        int iLIZ = C718750S1e.LIZ();
        if (i != 3 && i != 17 && i != 15 && i != 16) {
            if (i == -1) {
                iLIZ = C718750S1e.LIZIZ + 1;
            }
        } else {
            iLIZ = C718750S1e.LIZIZ;
        }
        try {
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            C715310Ruw.LIZLLL("infosep#initStickerData#isInfoStickerAnimatable", c718760S1f.LJ, new AObjectS60S1100000_17(objectRef2, str4, 0));
            try {
                StickerItemModel stickerItemModel = new StickerItemModel(str2, str, str3, iLIZ, ((Boolean) objectRef2.element).booleanValue(), 0, c718760S1f.LJ.getDuration(), i);
                try {
                    stickerItemModel.setFromSearch(false);
                    stickerItemModel.x = 0.0f;
                    stickerItemModel.y = 0.0f;
                    stickerItemModel.w = 1.0f;
                    stickerItemModel.h = 1.0f;
                    stickerItemModel.cutout = false;
                    stickerItemModel.uiStartTime = 0;
                    stickerItemModel.uiEndTime = c718760S1f.LJ.LJJJJI();
                    Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                    C715310Ruw.LIZLLL("infosep#initStickerData#getSrtInfoStickerInitPosition", c718760S1f.LJ, new AObjectS60S1100000_17(objectRef3, str4, 1));
                    float[] fArr = (float[]) objectRef3.element;
                    stickerItemModel.currentOffsetX = fArr[0];
                    stickerItemModel.currentOffsetY = fArr[1];
                    C715310Ruw.LIZLLL("infosep#initStickerData#setSrtInitialPosition", c718760S1f.LJ, new AObjectS60S1100000_17(fArr, str4, 2));
                    stickerItemModel.setId(1);
                    stickerItemModel.uuid = str4;
                    Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                    C715310Ruw.LIZLLL("infosep#initStickerData#getInfoStickerBoundingBox", c718760S1f.LJ, new AObjectS60S1100000_17(objectRef4, str4, 3));
                    T t3 = objectRef4.element;
                    float f = ((float[]) t3)[2] - ((float[]) t3)[0];
                    InfoStickerEditView infoStickerEditView = c718760S1f.LIZLLL;
                    stickerItemModel.initWidth = f * infoStickerEditView.c;
                    stickerItemModel.initHeight = (((float[]) t3)[1] - ((float[]) t3)[3]) * infoStickerEditView.d;
                    EffectCategoryModel effectCategoryModelInvoke = c718760S1f.LJII.invoke(str2);
                    if (effectCategoryModelInvoke != null) {
                        stickerItemModel.tabId = effectCategoryModelInvoke.getId();
                    }
                    stickerItemModel.isAnimationLoop = false;
                    stickerItemModel.inPath = null;
                    stickerItemModel.inDuration = 0;
                    stickerItemModel.outPath = null;
                    stickerItemModel.outDuration = 0;
                    C0SVY c0svy = new C0SVY(c718760S1f.LIZLLL.getContext(), stickerItemModel, c718760S1f);
                    InfoStickerEditView infoStickerEditView2 = c718760S1f.LIZLLL;
                    c0svy.LJIIJJI(stickerItemModel.currentOffsetX, stickerItemModel.currentOffsetY, infoStickerEditView2.c, infoStickerEditView2.d, infoStickerEditView2.a, infoStickerEditView2.b);
                    C715310Ruw.LIZLLL("infosep#getStickerDrawItem", c718760S1f.LJ, new AObjectS189S0200000_17(stickerItemModel, c0svy, 9));
                    c718760S1f.LIZIZ = c0svy;
                    c0svy.e = false;
                    ((ArrayList) c718760S1f.LIZ).add(c0svy);
                    InterfaceC718740S1d interfaceC718740S1d = c718760S1f.LJFF;
                    if (interfaceC718740S1d != null) {
                        C718730S1c c718730S1c = (C718730S1c) interfaceC718740S1d;
                        VideoPublishEditModel videoPublishEditModel = c718730S1c.LIZ.LIZLLL;
                        if (videoPublishEditModel.infoStickerModel == null) {
                            videoPublishEditModel.infoStickerModel = new InfoStickerModel(c718730S1c.LIZ.LIZLLL.workDir());
                        }
                        c718730S1c.LIZ.LIZLLL.infoStickerModel.addSticker(stickerItemModel);
                    }
                    t2 = c0svy;
                    if (i == 3) {
                        C0SVY c0svy2 = c0svy;
                        TimonTransmit.android_view_View_postDelayed(c718760S1f.LIZLLL, new ARunnableS2S1210000_17(c718760S1f, true, str4, c0svy2, 0), 500L);
                        t2 = c0svy2;
                    }
                } catch (VEException e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.inf37", "instid", "com/ss/android/vesdk/VEException", ProfileManager.VERSION);
                    InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("add info sticker failed: ");
                    sb2.append(str2);
                    interfaceC699930RQuLJFF.LIZ(new RuntimeException(StringBuilderCache.release(sb2), e));
                    MobClickBus.LIZ(new C0S8V(str2, ((ArrayList) c718760S1f.LIZ).size()));
                    t2 = 0;
                    objectRef.element = t2;
                    return null;
                }
            } catch (VEException e2) {
                e = e2;
            }
        } catch (VEException e3) {
            e = e3;
        }
        objectRef.element = t2;
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$1(AObjectS0S3201000_17 aObjectS0S3201000_17, Object obj) {
        String[] strArr;
        T t2;
        C0SVZ c0svz;
        boolean z;
        C0SE6 c0se6 = (C0SE6) aObjectS0S3201000_17.l3;
        String str = aObjectS0S3201000_17.s0;
        String str2 = aObjectS0S3201000_17.s1;
        String str3 = aObjectS0S3201000_17.s2;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS0S3201000_17.l4;
        int i = aObjectS0S3201000_17.i5;
        C712410RqG c712410RqG = (C712410RqG) obj;
        c0se6.getClass();
        C713810RsW c713810RsW = new C713810RsW();
        c713810RsW.LJIIJJI = str;
        c713810RsW.LJIILJJIL = str2;
        if (TextUtils.isEmpty(str3)) {
            strArr = null;
        } else {
            strArr = new String[]{str3};
        }
        c713810RsW.LJIIL = strArr;
        c712410RqG.LJII().LJJIJLIJ(c713810RsW);
        String str4 = c713810RsW.LIZIZ;
        C0SE9 c0se9 = c0se6.LJIIIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addInfoSticker1 id = ");
        sb.append(1);
        c0se9.i(StringBuilderCache.release(sb));
        int iLIZ = C0SE7.LIZ();
        if (i != 3 && i != 17 && i != 15 && i != 16) {
            if (i == -1) {
                iLIZ = C0SE7.LIZIZ + 1;
            }
        } else {
            iLIZ = C0SE7.LIZIZ;
        }
        try {
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            C0SEB.LIZ("infosep#initStickerData#isInfoStickerAnimatable", c0se6.LJ, new AObjectS60S1100000_17(objectRef2, str4, 8));
            try {
                StickerItemModel stickerItemModel = new StickerItemModel(str2, str, str3, iLIZ, ((Boolean) objectRef2.element).booleanValue(), 0, c0se6.LJ.getDuration(), i);
                stickerItemModel.x = 0.0f;
                stickerItemModel.y = 0.0f;
                stickerItemModel.w = 1.0f;
                stickerItemModel.h = 1.0f;
                try {
                    stickerItemModel.cutout = false;
                    stickerItemModel.uiStartTime = 0;
                    stickerItemModel.uiEndTime = c0se6.LJ.LJJJJI();
                    Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                    C0SEB.LIZ("infosep#initStickerData#getSrtInfoStickerInitPosition", c0se6.LJ, new AObjectS60S1100000_17(objectRef3, str4, 9));
                    float[] fArr = (float[]) objectRef3.element;
                    stickerItemModel.currentOffsetX = fArr[0];
                    stickerItemModel.currentOffsetY = fArr[1];
                    C0SEB.LIZ("infosep#initStickerData#setSrtInitialPosition", c0se6.LJ, new AObjectS60S1100000_17(fArr, str4, 10));
                    stickerItemModel.setId(1);
                    stickerItemModel.uuid = str4;
                    Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                    C0SEB.LIZ("infosep#initStickerData#getInfoStickerBoundingBox", c0se6.LJ, new AObjectS60S1100000_17(objectRef4, str4, 11));
                    T t3 = objectRef4.element;
                    float f = ((float[]) t3)[2] - ((float[]) t3)[0];
                    com.ss.android.ugc.aweme.teen.edit.sticker.infosticker.InfoStickerEditView infoStickerEditView = c0se6.LIZLLL;
                    stickerItemModel.initWidth = f * infoStickerEditView.c;
                    stickerItemModel.initHeight = (((float[]) t3)[1] - ((float[]) t3)[3]) * infoStickerEditView.d;
                    EffectCategoryModel effectCategoryModelInvoke = c0se6.LJIIIIZZ.invoke(str2);
                    if (effectCategoryModelInvoke != null) {
                        stickerItemModel.tabId = effectCategoryModelInvoke.getId();
                    }
                    stickerItemModel.isAnimationLoop = false;
                    stickerItemModel.inPath = null;
                    stickerItemModel.inDuration = 0;
                    stickerItemModel.outPath = null;
                    stickerItemModel.outDuration = 0;
                    c0svz = new C0SVZ(c0se6.LIZLLL.getContext(), stickerItemModel, c0se6);
                    com.ss.android.ugc.aweme.teen.edit.sticker.infosticker.InfoStickerEditView infoStickerEditView2 = c0se6.LIZLLL;
                    int i2 = infoStickerEditView2.c;
                    int i3 = infoStickerEditView2.d;
                    int i4 = infoStickerEditView2.a;
                    int i5 = infoStickerEditView2.b;
                    float f2 = stickerItemModel.currentOffsetX;
                    float f3 = stickerItemModel.currentOffsetY;
                    StickerItemModel stickerItemModel2 = c0svz.c;
                    float f4 = stickerItemModel2.initWidth;
                    float f5 = ((i2 * f2) - (f4 / 2.0f)) + i4;
                    float f6 = stickerItemModel2.initHeight;
                    float f7 = ((i3 * f3) - (f6 / 2.0f)) + i5;
                    c0svz.l = new RectF(f5, f7, f4 + f5, f6 + f7);
                    c0svz.n = new Matrix();
                    c0svz.LJIIZILJ(i2);
                    RectF rectF = new RectF(c0svz.l);
                    c0svz.f2195m = rectF;
                    rectF.width();
                    c0svz.LJIIJJI();
                    int i6 = 0;
                    do {
                        PointF[] pointFArr = c0svz.o;
                        if (pointFArr[i6] == null) {
                            pointFArr[i6] = new PointF();
                        }
                        i6++;
                    } while (i6 < 4);
                    C0SEB.LIZ("infosep#getStickerDrawItem", c0se6.LJ, new AObjectS189S0200000_17(stickerItemModel, c0svz, 23));
                    c0se6.LIZIZ = c0svz;
                    c0svz.e = false;
                    ((ArrayList) c0se6.LIZ).add(c0svz);
                    C0SE8 c0se8 = c0se6.LJFF;
                    if (c0se8 != null) {
                        c0se8.LIZIZ(stickerItemModel);
                    }
                } catch (VEException e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.edi.st.inf3.inf37", "instid", "com/ss/android/vesdk/VEException", ProfileManager.VERSION);
                    C0SE9 c0se9LIZ = C728550SbC.LIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("add info sticker failed: ");
                    sb2.append(str2);
                    c0se9LIZ.LIZ(new RuntimeException(StringBuilderCache.release(sb2), e));
                    t2 = 0;
                    objectRef.element = t2;
                    return null;
                }
            } catch (VEException e2) {
                e = e2;
            }
        } catch (VEException e3) {
            e = e3;
        }
        if (i == 3) {
            z = true;
        } else {
            z = false;
            t2 = c0svz;
            if (c0se6.LJII != null) {
            }
            objectRef.element = t2;
            return null;
        }
        TimonTransmit.android_view_View_postDelayed(c0se6.LIZLLL, new ARunnableS2S1210000_17(c0se6, z, str4, c0svz, 1), 500L);
        t2 = c0svz;
        objectRef.element = t2;
        return null;
    }

    public AObjectS0S3201000_17(Object obj, String str, String str2, String str3, Object obj2, int i, int i2) {
        this.$t = i2;
        this.l3 = obj;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
        this.l4 = obj2;
        this.i5 = i;
    }
}
