package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.profit.dress.config.IChorusEvaluateEffectConfig;
import com.bytedance.android.live.profit.dress.config.IChorusMidiConfig;
import com.bytedance.android.live.profit.dress.config.ILinkmicRealTimeChorusStage;
import com.bytedance.android.livesdkapi.depend.message.BackgroundMaterial;
import com.bytedance.android.livesdkapi.depend.message.BuoyMaterial;
import com.bytedance.android.livesdkapi.depend.message.FeedbackMaterial;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinMaterial;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0PnF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659580PnF {
    public static final MidiSkinDressInfo LIZ(C0PWT c0pwt, String str, int i) {
        List<ILinkmicRealTimeChorusStage> list;
        List<ILinkmicRealTimeChorusStage> list2;
        ILinkmicRealTimeChorusStage iLinkmicRealTimeChorusStage;
        IImageModel buoyBall;
        IImageModel buoyTailing;
        IImageModel univScatterDecoA;
        IImageModel univScatterDecoB;
        IImageModel advanScatterDecoA;
        IImageModel advanScatterDecoB;
        IImageModel buoyAreaBg;
        IImageModel niceIcon;
        IImageModel goodIcon;
        IImageModel perfectIcon;
        String scoreColor = null;
        if (c0pwt == null || (list = c0pwt.LIZJ) == null || list.isEmpty() || (list2 = c0pwt.LIZJ) == null || (iLinkmicRealTimeChorusStage = (ILinkmicRealTimeChorusStage) CollectionsKt___CollectionsKt.getOrNull(list2, i)) == null) {
            return null;
        }
        MidiSkinDressInfo midiSkinDressInfo = new MidiSkinDressInfo();
        MidiSkinMaterial midiSkinMaterial = new MidiSkinMaterial();
        BuoyMaterial buoyMaterial = new BuoyMaterial();
        IChorusMidiConfig midiConfig = iLinkmicRealTimeChorusStage.getMidiConfig();
        if (midiConfig != null) {
            buoyBall = midiConfig.getBuoyBall();
        } else {
            buoyBall = null;
        }
        buoyMaterial.setBuoyBall(buoyBall);
        IChorusMidiConfig midiConfig2 = iLinkmicRealTimeChorusStage.getMidiConfig();
        if (midiConfig2 != null) {
            buoyTailing = midiConfig2.getBuoyTailing();
        } else {
            buoyTailing = null;
        }
        buoyMaterial.setBuoyTailing(buoyTailing);
        IChorusMidiConfig midiConfig3 = iLinkmicRealTimeChorusStage.getMidiConfig();
        if (midiConfig3 != null) {
            univScatterDecoA = midiConfig3.getUnivScatterDecoA();
        } else {
            univScatterDecoA = null;
        }
        buoyMaterial.setUnivScatterDecoA(univScatterDecoA);
        IChorusMidiConfig midiConfig4 = iLinkmicRealTimeChorusStage.getMidiConfig();
        if (midiConfig4 != null) {
            univScatterDecoB = midiConfig4.getUnivScatterDecoB();
        } else {
            univScatterDecoB = null;
        }
        buoyMaterial.setUnivScatterDecoB(univScatterDecoB);
        buoyMaterial.setUnivScatterDecoC(null);
        IChorusMidiConfig midiConfig5 = iLinkmicRealTimeChorusStage.getMidiConfig();
        if (midiConfig5 != null) {
            advanScatterDecoA = midiConfig5.getAdvanScatterDecoA();
        } else {
            advanScatterDecoA = null;
        }
        buoyMaterial.setAdvanScatterDecoA(advanScatterDecoA);
        IChorusMidiConfig midiConfig6 = iLinkmicRealTimeChorusStage.getMidiConfig();
        if (midiConfig6 != null) {
            advanScatterDecoB = midiConfig6.getAdvanScatterDecoB();
        } else {
            advanScatterDecoB = null;
        }
        buoyMaterial.setAdvanScatterDecoB(advanScatterDecoB);
        midiSkinMaterial.setBuoy(buoyMaterial);
        BackgroundMaterial backgroundMaterial = new BackgroundMaterial();
        IChorusMidiConfig midiConfig7 = iLinkmicRealTimeChorusStage.getMidiConfig();
        if (midiConfig7 != null) {
            buoyAreaBg = midiConfig7.getBuoyAreaBg();
        } else {
            buoyAreaBg = null;
        }
        backgroundMaterial.setBuoyAreaBg(buoyAreaBg);
        backgroundMaterial.setSongTitleBgImage(iLinkmicRealTimeChorusStage.getSongTitleBgImage());
        backgroundMaterial.setGlobalBg(null);
        backgroundMaterial.setScoreboardBg(null);
        backgroundMaterial.setToneLineStart(iLinkmicRealTimeChorusStage.getThemeColor());
        backgroundMaterial.setToneLineEnd(iLinkmicRealTimeChorusStage.getThemeColor());
        midiSkinMaterial.setBg(backgroundMaterial);
        FeedbackMaterial feedbackMaterial = new FeedbackMaterial();
        IChorusEvaluateEffectConfig evaluateConfig = iLinkmicRealTimeChorusStage.getEvaluateConfig();
        if (evaluateConfig != null) {
            niceIcon = evaluateConfig.getNiceIcon();
        } else {
            niceIcon = null;
        }
        feedbackMaterial.setNice(niceIcon);
        IChorusEvaluateEffectConfig evaluateConfig2 = iLinkmicRealTimeChorusStage.getEvaluateConfig();
        if (evaluateConfig2 != null) {
            goodIcon = evaluateConfig2.getGoodIcon();
        } else {
            goodIcon = null;
        }
        feedbackMaterial.setGood(goodIcon);
        IChorusEvaluateEffectConfig evaluateConfig3 = iLinkmicRealTimeChorusStage.getEvaluateConfig();
        if (evaluateConfig3 != null) {
            perfectIcon = evaluateConfig3.getPerfectIcon();
        } else {
            perfectIcon = null;
        }
        feedbackMaterial.setPerfect(perfectIcon);
        feedbackMaterial.setAdvanPerfectBg(null);
        feedbackMaterial.setAdvanPerfectTx(null);
        midiSkinMaterial.setFeedback(feedbackMaterial);
        midiSkinMaterial.setLyricColorValue(iLinkmicRealTimeChorusStage.getThemeColor());
        IChorusMidiConfig midiConfig8 = iLinkmicRealTimeChorusStage.getMidiConfig();
        if (midiConfig8 != null) {
            scoreColor = midiConfig8.getScoreColor();
        }
        midiSkinMaterial.setScoreColor(scoreColor);
        midiSkinDressInfo.setMaterial(midiSkinMaterial);
        midiSkinDressInfo.setDressId(str);
        return midiSkinDressInfo;
    }
}
