package X;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.constants.VEClipType;
import com.ss.android.vesdk.filterparam.pub.VEAmazingFilter;
import com.ss.android.vesdk.filterparam.pub.VEBefEffectFilter;

/* renamed from: X.0vy8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766810vy8 {
    public String LIZ;
    public VEClipType LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public String LJ;
    public AbstractC1761770vq0 LJFF;

    public final TEBundle LIZ() {
        TEBundle tEBundleObtain;
        AbstractC1761770vq0 abstractC1761770vq0 = this.LJFF;
        if (abstractC1761770vq0 != null) {
            tEBundleObtain = TEBundle.obtain();
            abstractC1761770vq0.getClass();
            tEBundleObtain.setLong("filterLayer", -1L);
            tEBundleObtain.setBool("visible", true);
            tEBundleObtain.setInt("filterType", abstractC1761770vq0.LIZ.value);
            switch (C1762350vqw.LIZIZ[abstractC1761770vq0.LIZ.ordinal()]) {
                case 1:
                    tEBundleObtain.setString("res", ((C1761760vpz) abstractC1761770vq0).LIZIZ);
                    tEBundleObtain.setLong("startTime", 0L);
                    tEBundleObtain.setLong("endTime", 0L);
                    tEBundleObtain.setBool("useNewAnim", false);
                    break;
                case 2:
                    C1766860vyD c1766860vyD = (C1766860vyD) abstractC1761770vq0;
                    tEBundleObtain.setLong("blur", 0L);
                    tEBundleObtain.setString("color", c1766860vyD.LIZIZ);
                    tEBundleObtain.setBool("enableAntiAliasing", false);
                    tEBundleObtain.setString("image", c1766860vyD.LIZJ);
                    tEBundleObtain.setString("gradientTopColor", c1766860vyD.LIZLLL);
                    tEBundleObtain.setString("gradientBottomColor", c1766860vyD.LJ);
                    break;
                case 3:
                    tEBundleObtain.setDouble("bottomLeftX", 0.0d);
                    tEBundleObtain.setDouble("bottomLeftY", 0.0d);
                    tEBundleObtain.setDouble("bottomRightX", 0.0d);
                    tEBundleObtain.setDouble("bottomRightY", 0.0d);
                    tEBundleObtain.setDouble("topLeftX", 0.0d);
                    tEBundleObtain.setDouble("topLeftY", 0.0d);
                    tEBundleObtain.setDouble("topRightX", 0.0d);
                    tEBundleObtain.setDouble("topRightY", 0.0d);
                    break;
                case 4:
                    C1766840vyB c1766840vyB = (C1766840vyB) abstractC1761770vq0;
                    tEBundleObtain.setDouble("alpha", c1766840vyB.LIZIZ);
                    tEBundleObtain.setDouble("anchorX", 0.0d);
                    tEBundleObtain.setDouble("anchorY", 0.0d);
                    tEBundleObtain.setString("blendMode", c1766840vyB.LIZJ);
                    tEBundleObtain.setString("borderColor", c1766840vyB.LIZLLL);
                    tEBundleObtain.setDouble("borderWidth", 0.0d);
                    tEBundleObtain.setBool("flipX", false);
                    tEBundleObtain.setBool("flipY", false);
                    tEBundleObtain.setBool("isAutoFitScale", c1766840vyB.LJ);
                    tEBundleObtain.setDouble("positionX", 0.0d);
                    tEBundleObtain.setDouble("positionY", 0.0d);
                    tEBundleObtain.setDouble("rotation", 0.0d);
                    tEBundleObtain.setDouble("scaleX", c1766840vyB.LJFF);
                    tEBundleObtain.setDouble("scaleY", c1766840vyB.LJI);
                    break;
                case 5:
                    VEAmazingFilter vEAmazingFilter = (VEAmazingFilter) abstractC1761770vq0;
                    tEBundleObtain.setInt("amazingEffectMode", vEAmazingFilter.LIZIZ.ordinal());
                    tEBundleObtain.setLong("effectEndOffset", 0L);
                    tEBundleObtain.setLong("effectStartOffset", 0L);
                    tEBundleObtain.setLong("flag", 0L);
                    tEBundleObtain.setString("param", vEAmazingFilter.LIZJ);
                    tEBundleObtain.setLong("renderIndex", vEAmazingFilter.LIZLLL);
                    tEBundleObtain.setString("res", vEAmazingFilter.LJ);
                    break;
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    if (abstractC1761770vq0 instanceof C1766790vy6) {
                        C1766790vy6 c1766790vy6 = (C1766790vy6) abstractC1761770vq0;
                        tEBundleObtain.setBool("isBuffered", false);
                        tEBundleObtain.setBool("isRichText", false);
                        tEBundleObtain.setBool("isBrushSticker", false);
                        tEBundleObtain.setString("res", c1766790vy6.LIZIZ);
                        if (c1766790vy6 instanceof C1766800vy7) {
                            C1766800vy7 c1766800vy7 = (C1766800vy7) c1766790vy6;
                            tEBundleObtain.setString("dependentResourceParam", c1766800vy7.LIZJ);
                            tEBundleObtain.setString("json", c1766800vy7.LIZLLL);
                        }
                        if (c1766790vy6 instanceof C1766820vy9) {
                            C1766820vy9 c1766820vy9 = (C1766820vy9) c1766790vy6;
                            tEBundleObtain.setString("text", c1766820vy9.LIZJ);
                            tEBundleObtain.setString("richText", c1766820vy9.LIZLLL);
                            tEBundleObtain.setDouble("fontSize", c1766820vy9.LJ);
                            tEBundleObtain.setLong("alignType", c1766820vy9.LJFF);
                            tEBundleObtain.setString("textColor", c1766820vy9.LJI);
                            tEBundleObtain.setString("effectPath", c1766820vy9.LJII);
                            tEBundleObtain.setDouble("textAlpha", c1766820vy9.LJIIIIZZ);
                            tEBundleObtain.setString("backgroundColor", c1766820vy9.LJIIIZ);
                            tEBundleObtain.setDouble("backgroundAlpha", c1766820vy9.LJIIJ);
                            tEBundleObtain.setBool("background", false);
                            tEBundleObtain.setDouble("boldWidth", 0.0d);
                            tEBundleObtain.setBool("shadow", false);
                            tEBundleObtain.setString("shadowColor", c1766820vy9.LJIIJJI);
                            tEBundleObtain.setDouble("shadowAlpha", c1766820vy9.LJIIL);
                            tEBundleObtain.setDouble("shadowSmoothing", c1766820vy9.LJIILIIL);
                            tEBundleObtain.setDouble("shadowOffsetX", 0.0d);
                            tEBundleObtain.setDouble("shadowOffsetY", 0.0d);
                            tEBundleObtain.setString("outlineColor", c1766820vy9.LJIILJJIL);
                            tEBundleObtain.setDouble("outlineAlpha", c1766820vy9.LJIILL);
                            tEBundleObtain.setBool("outline", false);
                            tEBundleObtain.setDouble("outlineWidth", 0.0d);
                            tEBundleObtain.setDouble("charSpacing", 0.0d);
                            tEBundleObtain.setString("fontPath", c1766820vy9.LJIILLIIL);
                            tEBundleObtain.setString("shapePath", c1766820vy9.LJIIZILJ);
                            tEBundleObtain.setDouble("innerPadding", 0.0d);
                            tEBundleObtain.setLong("italicDegree", 0L);
                            tEBundleObtain.setDouble("lineMaxWidth", c1766820vy9.LJIJ);
                            tEBundleObtain.setString("fallbackFontPath", c1766820vy9.LJIJI);
                            tEBundleObtain.setString("fallbackFontPathList", c1766820vy9.LJIJJ);
                            tEBundleObtain.setDouble("lineGap", c1766820vy9.LJIJJLI);
                            tEBundleObtain.setBool("useEffectDefaultColor", false);
                            tEBundleObtain.setBool("shapeFlipX", false);
                            tEBundleObtain.setBool("shapeFlipY", false);
                            tEBundleObtain.setLong("typeSettingKind", 0L);
                            tEBundleObtain.setBool("underline", false);
                            tEBundleObtain.setDouble("underlineOffset", 0.0d);
                            tEBundleObtain.setDouble("underlineWidth", 0.0d);
                            tEBundleObtain.setString("ktvColor", c1766820vy9.LJIL);
                            tEBundleObtain.setString("ktvOutlineColor", c1766820vy9.LJJ);
                            tEBundleObtain.setString("ktvShadowColor", c1766820vy9.LJJI);
                            break;
                        }
                    }
                    break;
                case 11:
                    C1766830vyA c1766830vyA = (C1766830vyA) abstractC1761770vq0;
                    tEBundleObtain.setString("animIn", c1766830vyA.LIZIZ);
                    tEBundleObtain.setString("animOut", c1766830vyA.LIZJ);
                    tEBundleObtain.setLong("animInDuration", 0L);
                    tEBundleObtain.setLong("animOutDuration", 0L);
                    tEBundleObtain.setBool("animLoop", false);
                    tEBundleObtain.setString("animLoopPath", c1766830vyA.LIZLLL);
                    tEBundleObtain.setLong("animLoopDuration", 0L);
                    tEBundleObtain.setLong("animLoopIn", 0L);
                    tEBundleObtain.setLong("animLoopOut", 0L);
                    tEBundleObtain.setString("animPropertyKey", c1766830vyA.LJ);
                    tEBundleObtain.setString("animPropertyVal", c1766830vyA.LJFF);
                    tEBundleObtain.setString("animInResId", c1766830vyA.LJI);
                    tEBundleObtain.setString("animOutResId", c1766830vyA.LJII);
                    tEBundleObtain.setString("animLoopResId", c1766830vyA.LJIIIIZZ);
                    tEBundleObtain.setLong("animInStart", 0L);
                    tEBundleObtain.setLong("animOutStart", 0L);
                    tEBundleObtain.setLong("animLoopStart", 0L);
                    break;
                case 12:
                    VEBefEffectFilter vEBefEffectFilter = (VEBefEffectFilter) abstractC1761770vq0;
                    tEBundleObtain.setString("res", vEBefEffectFilter.LIZIZ);
                    tEBundleObtain.setLong("reqId", 0L);
                    tEBundleObtain.setBool("needReload", false);
                    tEBundleObtain.setLong("stickerId", 0L);
                    tEBundleObtain.setString("stickerTag", vEBefEffectFilter.LIZJ);
                    tEBundleObtain.setBool("isSyncLoadResource", false);
                    tEBundleObtain.setStringArray("composerTags", null);
                    tEBundleObtain.setDoubleArray("composerValues", null);
                    tEBundleObtain.setLong("timeout", 0L);
                    tEBundleObtain.setInt("effectFilterType", vEBefEffectFilter.LIZLLL.ordinal());
                    break;
                case 13:
                    tEBundleObtain.setFloat("audio_speed", ((C1761710vpu) abstractC1761770vq0).LIZIZ);
                    break;
                case 14:
                    tEBundleObtain.setFloat("audio_volume", ((C1763620vsz) abstractC1761770vq0).LIZIZ);
                    break;
                case 15:
                    C1761700vpt c1761700vpt = (C1761700vpt) abstractC1761770vq0;
                    tEBundleObtain.setString("makeup_res_path", c1761700vpt.LIZIZ);
                    tEBundleObtain.setFloat("makeup_lip_intensity", c1761700vpt.LIZJ);
                    tEBundleObtain.setFloat("makeup_blusher_intensity", c1761700vpt.LIZLLL);
                    tEBundleObtain.setBool("makeup_male_state", c1761700vpt.LJ);
                    break;
                case 16:
                    tEBundleObtain.setInt("stream_flags", 0);
                    tEBundleObtain.setString("extra_string", null);
                    break;
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    tEBundleObtain.setFloat("intensity", 0.0f);
                    break;
                case 18:
                    C1766850vyC c1766850vyC = (C1766850vyC) abstractC1761770vq0;
                    tEBundleObtain.setString("json", c1766850vyC.LIZIZ);
                    tEBundleObtain.setString("rawJson", c1766850vyC.LIZJ);
                    tEBundleObtain.setString("updateParam", c1766850vyC.LIZLLL);
                    tEBundleObtain.setString("scaleJson", c1766850vyC.LJ);
                    tEBundleObtain.setBool("isProductionSide", false);
                    break;
            }
        } else {
            tEBundleObtain = TEBundle.obtain();
        }
        tEBundleObtain.setString("ClipPath", this.LIZ);
        tEBundleObtain.setInt("ClipType", this.LIZIZ.ordinal());
        tEBundleObtain.setLong("TrimIn", this.LIZJ);
        tEBundleObtain.setLong("TrimOut", this.LIZLLL);
        tEBundleObtain.setString("ClipId", this.LJ);
        tEBundleObtain.setBool("ReverseCurveSpeed", false);
        tEBundleObtain.setDouble("Speed", 1.0d);
        tEBundleObtain.setBool("isCurveSpeedTransferred", false);
        return tEBundleObtain;
    }
}
