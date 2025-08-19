package X;

import android.graphics.Paint;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.closefriends.audio.wave.IAudioWaveProgressWidget;
import com.ss.android.ugc.aweme.closefriends.audio.wave.player.AudioPlayController;
import com.ss.android.ugc.aweme.closefriends.audio.wave.player.IAudioPlayerContext;
import com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioDataProvider;
import com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioUIProvider;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.AudioDurationTvConfig;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.AudioWaveConfig;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.AudioWaveProgressView;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.AudioWaveViewConfig;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioControlView;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioViewContext;
import com.ss.android.ugc.aweme.closefriends.audio.wave.util.AudioWaveHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0maz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406500maz implements IAudioWaveProgressWidget {
    public final C1406470maw LIZ;
    public final AudioPlayController LIZIZ;
    public final C1406610mbA LIZJ;

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.IAudioWaveProgressWidget
    public final void bindPlayControlView(IAudioControlView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZJ.LIZJ = view;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.IAudioWaveProgressWidget
    public final IAudioPlayerContext bindPlayer(IMomentPublishModel publishModel) {
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        Aweme aweme = new C2396891IlY(publishModel).LJJIFFI();
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AudioPlayController audioPlayController = this.LIZIZ;
        audioPlayController.LIZLLL(aweme);
        audioPlayController.LIZJ(this.LIZJ);
        return audioPlayController;
    }

    public C1406500maz(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        C1406470maw c1406470maw = new C1406470maw(container);
        this.LIZ = c1406470maw;
        AudioPlayController audioPlayController = new AudioPlayController(container.getContext());
        this.LIZIZ = audioPlayController;
        this.LIZJ = new C1406610mbA(c1406470maw, audioPlayController);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.IAudioWaveProgressWidget
    public final IAudioViewContext bindUI(IAudioDataProvider dataProvider, IAudioUIProvider uiProvider) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int size;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size2;
        AudioWaveConfig audioWaveConfig;
        int iIntValue;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(uiProvider, "uiProvider");
        C1406470maw c1406470maw = this.LIZ;
        c1406470maw.getClass();
        AudioWaveProgressView audioWaveProgressView = c1406470maw.LIZIZ;
        int i = 0;
        if (audioWaveProgressView != null) {
            AudioWaveViewConfig uiConfig = uiProvider.getAudioWaveViewConfig();
            Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
            audioWaveProgressView.a = uiConfig;
            int i2 = 1;
            int[] iArr = uiConfig.LIZJ;
            if (iArr == null || iArr.length != 4) {
                int[] iArr2 = new int[4];
                int i3 = 0;
                do {
                    iArr2[i3] = 0;
                    i3++;
                } while (i3 < 4);
                uiConfig.LIZJ = iArr2;
            }
            int[] iArr3 = uiConfig.LIZJ;
            int i4 = 3;
            audioWaveProgressView.setPadding(iArr3[0], iArr3[1], iArr3[2], iArr3[3]);
            C1406530mb2 c1406530mb2 = new C1406530mb2(dataProvider, uiConfig.LIZ);
            List<Float> originWaveList = c1406530mb2.LIZ.getOriginWaveList();
            int iMin = Math.min(c1406530mb2.LIZ.getWaveSize(), c1406530mb2.LIZ.getOriginWaveList().size());
            if (originWaveList != null) {
                size = originWaveList.size();
            } else {
                size = 0;
            }
            if (1 <= iMin && iMin <= size) {
                arrayList = new ArrayList(iMin);
                int i5 = (size - iMin) / 2;
                for (int i6 = i5; i6 >= i5; i6++) {
                    int i7 = i5 + iMin;
                    if (i6 >= i7 || i7 > size) {
                        break;
                    }
                    if (originWaveList != null) {
                        fFloatValue = originWaveList.get(i6).floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    arrayList.add(Float.valueOf(fFloatValue));
                }
            } else {
                arrayList = new ArrayList();
            }
            int iMin2 = Math.min(c1406530mb2.LIZ.getWaveSize(), c1406530mb2.LIZ.getOriginWaveList().size());
            int i8 = iMin2 / 3;
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList.iterator();
            int i9 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i10 = i9 + 1;
                if (i9 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                arrayList3.add(TuplesKt.to(Integer.valueOf(i9), Float.valueOf(((Number) next).floatValue())));
                i9 = i10;
            }
            List listLIZ = C1406530mb2.LIZ(i8, arrayList3);
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ);
            if (listLIZ.isEmpty() && (!arrayList3.isEmpty())) {
                mutableList.add(arrayList3.get(arrayList3.size() - 1));
            }
            if (mutableList.size() > 0) {
                int size3 = mutableList.size();
                ArrayList arrayList4 = new ArrayList();
                int i11 = -1;
                while (i11 < size3) {
                    if (i11 < 0) {
                        iIntValue = 0;
                    } else {
                        iIntValue = ((Number) ((Pair) mutableList.get(i11)).getFirst()).intValue();
                    }
                    i11++;
                    int iIntValue2 = i11 >= size3 ? iMin2 - 1 : ((Number) ((Pair) mutableList.get(i11)).getFirst()).intValue();
                    int i12 = iIntValue2 - iIntValue;
                    int i13 = i12 - 1;
                    if (i2 <= i13 && i13 < i4) {
                        float fFloatValue2 = (((Number) arrayList.get(iIntValue2)).floatValue() - ((Number) arrayList.get(iIntValue)).floatValue()) / i12;
                        float fFloatValue3 = ((Number) arrayList.get(iIntValue2)).floatValue() - (iIntValue2 * fFloatValue2);
                        while (iIntValue < iIntValue2) {
                            AudioWaveConfig audioWaveConfig2 = c1406530mb2.LIZIZ;
                            int i14 = audioWaveConfig2.LIZ;
                            arrayList4.add(Float.valueOf((((iIntValue * fFloatValue2) + fFloatValue3) * (i14 - r1)) + audioWaveConfig2.LIZIZ));
                            iIntValue++;
                        }
                    } else {
                        double d = 1;
                        double d2 = -Math.acos(d - ((Number) arrayList.get(iIntValue)).floatValue());
                        double dAcos = Math.acos(d - ((Number) arrayList.get(iIntValue2)).floatValue());
                        for (int i15 = iIntValue; i15 < iIntValue2; i15++) {
                            double dCos = d - Math.cos((((dAcos - d2) * (i15 - iIntValue)) / i12) + d2);
                            AudioWaveConfig audioWaveConfig3 = c1406530mb2.LIZIZ;
                            int i16 = audioWaveConfig3.LIZ;
                            arrayList4.add(Float.valueOf((float) ((dCos * (i16 - r15)) + audioWaveConfig3.LIZIZ)));
                        }
                    }
                    i2 = 1;
                    i = 0;
                    i4 = 3;
                }
                int size4 = arrayList.size() - i2;
                arrayList2 = arrayList4;
                if (size4 >= 0) {
                    float fFloatValue4 = ((Number) arrayList.get(size4)).floatValue();
                    AudioWaveConfig audioWaveConfig4 = c1406530mb2.LIZIZ;
                    int i17 = audioWaveConfig4.LIZ;
                    arrayList4.add(Float.valueOf((fFloatValue4 * (i17 - r1)) + audioWaveConfig4.LIZIZ));
                    arrayList2 = arrayList4;
                }
            } else {
                arrayList2 = new ArrayList();
            }
            int size5 = arrayList2.size();
            List arrayList5 = arrayList2;
            if (size5 <= 0) {
                if (iMin2 > 0) {
                    List<Float> list = c1406530mb2.LIZJ;
                    arrayList5 = list.subList(i, Math.min(iMin2, list.size()));
                } else {
                    arrayList5 = new ArrayList();
                }
            }
            audioWaveProgressView.f = arrayList5;
            if (arrayList5 != null) {
                size2 = arrayList5.size();
            } else {
                size2 = 0;
            }
            audioWaveProgressView.e = Math.min(size2, audioWaveProgressView.g);
            AudioWaveViewConfig audioWaveViewConfig = audioWaveProgressView.a;
            if (audioWaveViewConfig != null && (audioWaveConfig = audioWaveViewConfig.LIZ) != null) {
                audioWaveProgressView.b.setAntiAlias(true);
                audioWaveProgressView.b.setStyle(Paint.Style.FILL);
                audioWaveProgressView.b.setColor(audioWaveConfig.LIZLLL);
                audioWaveProgressView.c.setAntiAlias(true);
                audioWaveProgressView.c.setStyle(Paint.Style.FILL);
                audioWaveProgressView.c.setColor(audioWaveConfig.LJ);
            }
            audioWaveProgressView.LIZIZ();
            audioWaveProgressView.setProgress(10000);
            audioWaveProgressView.requestLayout();
        }
        AudioDurationTvConfig durationTvConfig = uiProvider.getDurationTvConfig();
        c1406470maw.LIZLLL = durationTvConfig;
        if (durationTvConfig == null) {
            DuxTextView duxTextView = c1406470maw.LIZJ;
            if (duxTextView != null) {
                duxTextView.setVisibility(8);
            }
        } else {
            DuxTextView duxTextView2 = c1406470maw.LIZJ;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(i);
                List<Float> list2 = AudioWaveHelper.LIZ;
                duxTextView2.setText(AudioWaveHelper.LIZ(1.0f, durationTvConfig.LIZ));
                duxTextView2.setTextColor(durationTvConfig.LIZIZ);
                duxTextView2.setTextSize(i, durationTvConfig.LIZJ);
                Integer num = durationTvConfig.LJ;
                if (num != null) {
                    duxTextView2.setMinimumWidth(num.intValue());
                }
                DuxTextView duxTextView3 = c1406470maw.LIZJ;
                if (duxTextView3 != null) {
                    layoutParams = duxTextView3.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.leftMargin = durationTvConfig.LIZLLL;
                    }
                } else {
                    marginLayoutParams = null;
                }
                DuxTextView duxTextView4 = c1406470maw.LIZJ;
                if (duxTextView4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView4, marginLayoutParams);
                }
                c1406470maw.LJ = durationTvConfig.LJFF;
                return c1406470maw;
            }
        }
        return c1406470maw;
    }
}
