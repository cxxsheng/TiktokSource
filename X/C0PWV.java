package X;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.musicreportinfo.KtvComponentMusicReportInfoManager;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.ui.KtvComponentChallengeProgressView;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.midi.KtvComponentMidiView;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0PWV, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PWV implements InterfaceC651410Pa4 {
    public KtvComponentChallengeProgressView a;
    public View b;
    public TextView c;
    public View d;
    public Function0<Unit> e;
    public KtvComponentMidiView f;
    public KtvComponentMusicReportInfoManager g;

    public static boolean LIZJ() {
        KtvMusic music;
        KtvContext.L1.getClass();
        MusicPanel musicPanelLIZ = C269950AbG.LIZ(C0PWP.LJI());
        if (musicPanelLIZ != null) {
            music = musicPanelLIZ.getMusic();
        } else {
            music = null;
        }
        return C0PSE.LJFF(music);
    }

    public final void LIZIZ() {
        boolean z;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Boolean> mutableLiveData;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl12;
        C0PWW value2;
        MutableLiveData<Boolean> mutableLiveData2;
        if (C0PSE.LIZIZ() && LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkMidiSwitch, scoreOpen: ");
        sb.append(z);
        ALogger.i("KtvChallengeViewWrapper", StringBuilderCache.release(sb));
        KtvContext.L1.getClass();
        if (C0PWP.LJI().Fl1()) {
            C650330PWa.n.getClass();
            C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
            if (c650330PWaLIZ != null && (interfaceC1162704ZyEl12 = c650330PWaLIZ.el1()) != null && (value2 = interfaceC1162704ZyEl12.getValue()) != null && (mutableLiveData2 = value2.n) != null) {
                mutableLiveData2.setValue(Boolean.valueOf(z));
                return;
            }
            return;
        }
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ2 = C268680AYd.LIZ();
        if (c650330PWaLIZ2 == null || (interfaceC1162704ZyEl1 = c650330PWaLIZ2.el1()) == null || (value = interfaceC1162704ZyEl1.getValue()) == null || (mutableLiveData = value.p) == null) {
            return;
        }
        mutableLiveData.setValue(Boolean.valueOf(z));
    }

    public final void LIZLLL() {
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1;
        InterfaceC649360PSh value;
        C0PVZ curState;
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162704ZyOl1 = ktvContextLJI.ol1()) != null && (value = interfaceC1162704ZyOl1.getValue()) != null && (curState = value.getCurState()) != null && curState.LIZIZ() != null) {
            if (C0PWP.LJI().Fl1()) {
                View view = this.d;
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJIL(view);
                    return;
                }
                return;
            }
            KtvComponentMusicReportInfoManager ktvComponentMusicReportInfoManager = this.g;
            if (ktvComponentMusicReportInfoManager == null) {
                return;
            }
            ktvComponentMusicReportInfoManager.LJI(C0PZ6.LIZ);
        }
    }

    @Override // X.InterfaceC651410Pa4
    public final void LJIIIIZZ(long j) {
        String str;
        if (j <= 10) {
            str = "#FF3372";
        } else {
            str = "#FFFFFF";
        }
        KtvContext.L1.getClass();
        if (C0PWP.LJI().Fl1()) {
            TextView textView = this.c;
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            }
            TextView textView2 = this.c;
            if (textView2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(j);
                sb.append('s');
                textView2.setText(StringBuilderCache.release(sb));
            }
            View view = this.b;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j);
            sb2.append((char) 31186);
            LiveAccessibilityHelper.LIZ(view, StringBuilderCache.release(sb2));
            return;
        }
        KtvComponentMusicReportInfoManager ktvComponentMusicReportInfoManager = this.g;
        if (ktvComponentMusicReportInfoManager == null) {
            return;
        }
        ktvComponentMusicReportInfoManager.LJI(new C0PZ0(Long.valueOf(j), str));
    }

    @Override // X.InterfaceC651410Pa4
    public final void LIZ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> c909610ZfY) {
        int iWN0;
        C0PR0.d.getClass();
        C0PSC c0pscLIZIZ = C0PR1.LIZIZ();
        int iOn = 0;
        if (c0pscLIZIZ != null && c0pscLIZIZ.ZV0()) {
            STATE state = c909610ZfY.LIZJ;
            if (!(state instanceof C0PWC) && !(state instanceof C650160PVj)) {
                KtvComponentChallengeProgressView ktvComponentChallengeProgressView = this.a;
                if (ktvComponentChallengeProgressView != null) {
                    C0PSC c0pscLIZIZ2 = C0PR1.LIZIZ();
                    if (c0pscLIZIZ2 != null) {
                        iWN0 = c0pscLIZIZ2.wN0();
                    } else {
                        iWN0 = 0;
                    }
                    ktvComponentChallengeProgressView.setProgressBarRange(iWN0);
                }
                if (c909610ZfY.LIZJ instanceof C0PWE) {
                    KtvComponentChallengeProgressView ktvComponentChallengeProgressView2 = this.a;
                    if (ktvComponentChallengeProgressView2 != null) {
                        ktvComponentChallengeProgressView2.D1(0);
                    }
                    KtvContext.L1.getClass();
                    if (C0PWP.LJI().Fl1()) {
                        LIZIZ();
                        return;
                    }
                    TextView textView = this.c;
                    if (textView != null) {
                        UtilityKotlinExtentionsKt.LJIJI(textView);
                    }
                    View view = this.d;
                    if (view != null) {
                        UtilityKotlinExtentionsKt.LJIL(view);
                    }
                    KtvComponentMusicReportInfoManager ktvComponentMusicReportInfoManager = this.g;
                    if (ktvComponentMusicReportInfoManager == null) {
                        return;
                    }
                    ktvComponentMusicReportInfoManager.LJI(new C0PZ0(null, null));
                    return;
                }
                KtvComponentChallengeProgressView ktvComponentChallengeProgressView3 = this.a;
                if (ktvComponentChallengeProgressView3 == null) {
                    return;
                }
                C0PSC c0pscLIZIZ3 = C0PR1.LIZIZ();
                if (c0pscLIZIZ3 != null) {
                    iOn = c0pscLIZIZ3.on();
                }
                ktvComponentChallengeProgressView3.D1(iOn);
                return;
            }
            KtvComponentChallengeProgressView ktvComponentChallengeProgressView4 = this.a;
            if (ktvComponentChallengeProgressView4 != null) {
                UtilityKotlinExtentionsKt.LJIJI(ktvComponentChallengeProgressView4);
            }
            TextView textView2 = this.c;
            if (textView2 == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIJI(textView2);
        }
    }

    @Override // X.InterfaceC651410Pa4
    public final void LJFF(int i) {
        Long lValueOf;
        C0PSC c0pscLIZIZ;
        C651420Pa5 c651420Pa5Yc0;
        if (C0PSE.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("评分");
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            if (C0PR0.d != null && (c0pscLIZIZ = C0PR1.LIZIZ()) != null && (c651420Pa5Yc0 = c0pscLIZIZ.Yc0()) != null) {
                lValueOf = Long.valueOf(c651420Pa5Yc0.LIZJ);
            } else {
                lValueOf = null;
            }
            String strValueOf = String.valueOf(lValueOf);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append('/');
            sb2.append(strValueOf);
            String strRelease2 = StringBuilderCache.release(sb2);
            SpannableString spannableString = new SpannableString(strRelease2);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FF3372"));
            ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FF3372"));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, 0, strRelease.length(), 33);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan2, strRelease.length(), strRelease2.length(), 33);
            KtvComponentMidiView ktvComponentMidiView = this.f;
            if (ktvComponentMidiView != null) {
                ktvComponentMidiView.D1(spannableString, true);
                return;
            }
            return;
        }
        KtvComponentChallengeProgressView ktvComponentChallengeProgressView = this.a;
        if (ktvComponentChallengeProgressView == null) {
            return;
        }
        ktvComponentChallengeProgressView.D1(i);
    }

    @Override // X.InterfaceC651410Pa4
    public final void LJI(int i, boolean z) {
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Boolean> mutableLiveData;
        C0PSC c0pscLIZIZ;
        int iWN0 = 0;
        if (z) {
            KtvComponentChallengeProgressView ktvComponentChallengeProgressView = this.a;
            if (ktvComponentChallengeProgressView != null) {
                if (C0PR0.d != null && (c0pscLIZIZ = C0PR1.LIZIZ()) != null) {
                    iWN0 = c0pscLIZIZ.wN0();
                }
                ktvComponentChallengeProgressView.setProgressBarRange(iWN0);
            }
            KtvComponentChallengeProgressView ktvComponentChallengeProgressView2 = this.a;
            if (ktvComponentChallengeProgressView2 != null) {
                ktvComponentChallengeProgressView2.setChallengeTypeText(i);
            }
        } else {
            KtvComponentChallengeProgressView ktvComponentChallengeProgressView3 = this.a;
            if (ktvComponentChallengeProgressView3 != null) {
                UtilityKotlinExtentionsKt.LJIJI(ktvComponentChallengeProgressView3);
            }
            TextView textView = this.c;
            if (textView != null) {
                UtilityKotlinExtentionsKt.LJIJI(textView);
            }
            LIZLLL();
            KtvContext.L1.getClass();
            if (C0PWP.LJI().Fl1()) {
                C650330PWa.n.getClass();
                C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
                if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.n) != null) {
                    mutableLiveData.setValue(C0C07.LJJIZ.LIZ());
                }
            }
            if (C0PSE.LIZIZ()) {
                SpannableString spannableString = new SpannableString("0");
                KtvComponentMidiView ktvComponentMidiView = this.f;
                if (ktvComponentMidiView != null) {
                    ktvComponentMidiView.D1(spannableString, false);
                }
            }
        }
        Function0<Unit> function0 = this.e;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0352  */
    @Override // X.InterfaceC651410Pa4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 889
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0PWV.LJIIIZ(int, int):void");
    }
}
