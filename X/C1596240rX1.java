package X;

import android.text.SpannableString;
import android.text.style.CharacterStyle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.liveinteract.ResCacheOpt;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rX1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1596240rX1 implements InterfaceC1596440rXL {
    public final C1596420rXJ LIZ;
    public final InterfaceC1596500rXR LIZIZ;
    public final InterfaceC1596510rXS LIZJ;

    @Override // X.InterfaceC1596440rXL
    public final void LIZIZ(IImageModel iImageModel) {
        InterfaceC1596500rXR interfaceC1596500rXR = this.LIZIZ;
        if (interfaceC1596500rXR != null) {
            interfaceC1596500rXR.LIZ(iImageModel);
        }
    }

    @Override // X.InterfaceC1596440rXL
    public final void LIZ(Queue<C916503bM> img) {
        SpannableString spannableString;
        String accessibilityText;
        ITextPieceImage.ScaleType scaleType;
        ITextPieceImage.ScaleType scaleType2;
        C1597000rYF c1597000rYF;
        IImageModel imageModel;
        IImageModel.IContent imageContent;
        String accessibilityText2;
        IImageModel imageModel2;
        IImageModel.IContent imageContent2;
        C1596460rXN c1596460rXN;
        Intrinsics.checkNotNullParameter(img, "img");
        if (this.LIZIZ == null) {
            return;
        }
        InterfaceC1596510rXS interfaceC1596510rXS = this.LIZJ;
        if (interfaceC1596510rXS != null && interfaceC1596510rXS.LIZ()) {
            spannableString = new SpannableString(this.LIZ.LIZ);
        } else {
            spannableString = this.LIZ.LIZ;
        }
        List<C1596330rXA> list = this.LIZ.LIZIZ;
        PriorityQueue priorityQueue = (PriorityQueue) img;
        if (list.size() != priorityQueue.size()) {
            return;
        }
        while (priorityQueue.size() > 0) {
            C916503bM c916503bM = (C916503bM) priorityQueue.poll();
            if (c916503bM != null && c916503bM.LIZIZ < list.size()) {
                C1596330rXA c1596330rXA = list.get(c916503bM.LIZIZ);
                if (c916503bM.LIZ != null) {
                    Iterator it = ((HashSet) C1596210rWy.LIZLLL).iterator();
                    boolean z = false;
                    while (true) {
                        accessibilityText = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        List<CharacterStyle> listLIZ = ((InterfaceC1586970rI4) it.next()).LIZ(c1596330rXA.LIZJ, c916503bM.LIZ);
                        if (listLIZ != null) {
                            for (CharacterStyle characterStyle : listLIZ) {
                                if (characterStyle instanceof C1597000rYF) {
                                    C1597000rYF c1597000rYF2 = (C1597000rYF) characterStyle;
                                    ITextPieceImage imageValue = c1596330rXA.LIZJ.getImageValue();
                                    if (imageValue != null && (imageModel2 = imageValue.getImageModel()) != null && (imageContent2 = imageModel2.getImageContent()) != null) {
                                        accessibilityText2 = imageContent2.getAccessibilityText();
                                    } else {
                                        accessibilityText2 = null;
                                    }
                                    c1597000rYF2.a = accessibilityText2;
                                    C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
                                    if (((Boolean) ResCacheOpt.LIZIZ(new SettingKey<Boolean>() { // from class: X.082a
                                        {
                                            Boolean bool = Boolean.TRUE;
                                        }
                                    })).booleanValue()) {
                                        z = true;
                                    }
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, characterStyle, c1596330rXA.LIZ, c1596330rXA.LIZIZ, 33);
                            }
                            C1596210rWy c1596210rWy2 = C1596210rWy.LIZIZ;
                            if (!((Boolean) ResCacheOpt.LIZIZ(new SettingKey<Boolean>() { // from class: X.082a
                                {
                                    Boolean bool = Boolean.TRUE;
                                }
                            })).booleanValue()) {
                                z = true;
                            }
                        }
                    }
                    spannableString.removeSpan(c1596330rXA.LJII);
                    if (!z) {
                        ITextPieceImage imageValue2 = c1596330rXA.LIZJ.getImageValue();
                        if (imageValue2 != null) {
                            scaleType = imageValue2.getScaleType();
                        } else {
                            scaleType = null;
                        }
                        if (scaleType == ITextPieceImage.ScaleType.FIT_TEXT_SIZE) {
                            c1597000rYF = new C1597130rYS(c916503bM.LIZ);
                        } else {
                            ITextPieceImage imageValue3 = c1596330rXA.LIZJ.getImageValue();
                            if (imageValue3 != null) {
                                scaleType2 = imageValue3.getScaleType();
                            } else {
                                scaleType2 = null;
                            }
                            if (scaleType2 == ITextPieceImage.ScaleType.FIT_TEXT_SIZE_CENTER_CANVAS) {
                                c1597000rYF = new C1597140rYT(c916503bM.LIZ);
                            } else {
                                c1597000rYF = new C1597000rYF(c916503bM.LIZ);
                            }
                        }
                        ITextPieceImage imageValue4 = c1596330rXA.LIZJ.getImageValue();
                        if (imageValue4 != null && (imageModel = imageValue4.getImageModel()) != null && (imageContent = imageModel.getImageContent()) != null) {
                            accessibilityText = imageContent.getAccessibilityText();
                        }
                        c1597000rYF.a = accessibilityText;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c1597000rYF, c1596330rXA.LIZ, c1596330rXA.LIZIZ, 33);
                    }
                } else {
                    ITextPieceImage imageValue5 = c1596330rXA.LIZJ.getImageValue();
                    if (imageValue5 != null && imageValue5.getEnableTextWhenFailed() && (c1596460rXN = c1596330rXA.LJII) != null) {
                        spannableString.removeSpan(c1596460rXN);
                    }
                }
            }
        }
        this.LIZIZ.LIZIZ(spannableString);
    }

    public C1596240rX1(C1596420rXJ toLoadSpan, InterfaceC1596500rXR interfaceC1596500rXR, InterfaceC1596510rXS interfaceC1596510rXS) {
        Intrinsics.checkNotNullParameter(toLoadSpan, "toLoadSpan");
        this.LIZ = toLoadSpan;
        this.LIZIZ = interfaceC1596500rXR;
        this.LIZJ = interfaceC1596510rXS;
    }
}
