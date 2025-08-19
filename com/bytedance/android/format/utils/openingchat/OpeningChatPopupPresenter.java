package com.bytedance.android.format.utils.openingchat;

import X.AbstractC20181913rC;
import X.C1E23;
import X.C1E26;
import X.C20182113rE;
import X.C2278721E1b;
import X.InterfaceC1322410kPM;
import X.InterfaceC20181713rA;
import X.InterfaceC20181813rB;
import X.InterpolatorC300840Bjz;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS223S1100000_49;
import kotlin.jvm.internal.ALambdaS574S0200000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class OpeningChatPopupPresenter {
    public final C1E23 LIZ;
    public final FormatLivePlayInfo.TextData LIZIZ;
    public final AbstractC20181913rC LIZJ;
    public final Animator LIZLLL;
    public boolean LJ;

    public final C1E26 LIZ() {
        return this.LIZ.LIZ();
    }

    public final void LIZIZ(float f) {
        if (C2278721E1b.LIZ(this.LIZIZ)) {
            this.LIZ.LIZLLL(f);
        }
    }

    public OpeningChatPopupPresenter(C1E23 popupContainer, FormatLivePlayInfo.TextData textData, String id) {
        AbstractC20181913rC c20182113rE;
        Intrinsics.checkNotNullParameter(popupContainer, "popupContainer");
        Intrinsics.checkNotNullParameter(textData, "textData");
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = popupContainer;
        this.LIZIZ = textData;
        if (C2278721E1b.LIZ(textData)) {
            String url = textData.getAudioUrl();
            Intrinsics.checkNotNull(url);
            List<FormatLivePlayInfo.WordTimestamp> wordAlignment = textData.getWordAlignment();
            Intrinsics.checkNotNull(wordAlignment);
            ArrayList arrayList = new ArrayList();
            for (Object obj : wordAlignment) {
                FormatLivePlayInfo.WordTimestamp wordTimestamp = (FormatLivePlayInfo.WordTimestamp) obj;
                String word = wordTimestamp.getWord();
                if (word != null && word.length() != 0 && wordTimestamp.getStart() >= 0.0d) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                final FormatLivePlayInfo.WordTimestamp wordTimestamp2 = (FormatLivePlayInfo.WordTimestamp) it.next();
                arrayList2.add(new InterfaceC20181713rA() { // from class: X.1E27
                    @Override // X.InterfaceC20181713rA
                    public final String getText() {
                        String word2 = wordTimestamp2.getWord();
                        if (word2 == null) {
                            return "";
                        }
                        return word2;
                    }

                    @Override // X.InterfaceC20181713rA
                    public final long getTimestamp() {
                        return (long) (wordTimestamp2.getStart() * 1000);
                    }
                });
            }
            Intrinsics.checkNotNullParameter(url, "url");
            c20182113rE = new SubtitleAudioPlayer(url, arrayList2, id);
        } else {
            String word2 = textData.getWord();
            c20182113rE = new C20182113rE(word2 == null ? "" : word2, id);
        }
        this.LIZJ = c20182113rE;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC300840Bjz(0.84f, 0.0f, 0.16f, 1.0f));
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setStartDelay(50L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.format.utils.openingchat.OpeningChatPopupPresenter$createDisplayAnimator$avatarAnim$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS574S0200000_49(it2, this.a, 9));
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(new InterpolatorC300840Bjz(0.84f, 0.0f, 0.16f, 1.0f));
        valueAnimatorOfFloat2.setDuration(200L);
        valueAnimatorOfFloat2.setStartDelay(350L);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.format.utils.openingchat.OpeningChatPopupPresenter$createDisplayAnimator$nickNameAnim$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS574S0200000_49(it2, this.a, 10));
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat);
        animatorSet.playTogether(valueAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.1E25
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS880S0100000_49(this.a, 69));
            }
        });
        this.LIZLLL = animatorSet;
        InterfaceC20181813rB interfaceC20181813rB = new InterfaceC20181813rB() { // from class: com.bytedance.android.format.utils.openingchat.OpeningChatPopupPresenter$openingChatSubtitleListener$1
            @Override // X.InterfaceC20181813rB
            public final void LIZ(String fullText) {
                Intrinsics.checkNotNullParameter(fullText, "fullText");
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS223S1100000_49(fullText, this.LIZ, 6));
            }
        };
        InterfaceC1322410kPM interfaceC1322410kPM = new InterfaceC1322410kPM() { // from class: com.bytedance.android.format.utils.openingchat.OpeningChatPopupPresenter$openingChatPlayerListener$1
            @Override // X.InterfaceC1322410kPM
            public final void LJJIFFI() {
                this.LIZ.LIZIZ(1.0f);
            }

            @Override // X.InterfaceC1322410kPM
            public final void LJJIJIL() {
                this.LIZ.LIZIZ(0.3f);
            }

            @Override // X.InterfaceC1322410kPM
            public final void LJJIJL() {
                this.LIZ.LIZIZ(1.0f);
                OpeningChatPopupPresenter openingChatPopupPresenter = this.LIZ;
                openingChatPopupPresenter.LJ = true;
                openingChatPopupPresenter.LIZ.LIZJ();
            }

            @Override // X.InterfaceC1322410kPM
            public final void LJ() {
                this.LIZ.LIZ.setVisible(true);
                this.LIZ.LIZIZ(0.3f);
                if (this.LIZ.LIZ.LIZ() != null && this.LIZ.LIZ.LJ() != null) {
                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS880S0100000_49(this.LIZ, 70));
                } else {
                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS880S0100000_49(this.LIZ, 71));
                }
            }
        };
        c20182113rE.LIZ = interfaceC20181813rB;
        c20182113rE.LIZIZ = interfaceC1322410kPM;
        C1E26 c1e26LIZIZ = this.LIZ.LIZIZ();
        if (c1e26LIZIZ != null) {
            c1e26LIZIZ.setVisibility(4);
        }
        C1E26 c1e26LIZ = LIZ();
        if (c1e26LIZ != null) {
            c1e26LIZ.setScaleX(0.0f);
        }
        C1E26 c1e26LIZ2 = LIZ();
        if (c1e26LIZ2 != null) {
            c1e26LIZ2.setScaleY(0.0f);
        }
        C1E26 c1e26LIZ3 = LIZ();
        if (c1e26LIZ3 != null) {
            c1e26LIZ3.setAlpha(0.0f);
        }
        C1E26 c1e26LJ = this.LIZ.LJ();
        if (c1e26LJ != null) {
            c1e26LJ.setAlpha(0.0f);
        }
    }
}
