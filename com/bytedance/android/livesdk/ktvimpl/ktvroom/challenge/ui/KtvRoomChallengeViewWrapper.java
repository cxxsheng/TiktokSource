package com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.ui;

import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.C05F3;
import X.C0C07;
import X.C0PR0;
import X.C0PR1;
import X.C0PSC;
import X.C0PSE;
import X.C0PV9;
import X.C0PVZ;
import X.C0PWC;
import X.C0PWE;
import X.C0PWP;
import X.C1621630sBy;
import X.C269190Aa2;
import X.C269950AbG;
import X.C309360Bxj;
import X.C650040PUx;
import X.C650160PVj;
import X.C651420Pa5;
import X.C909610ZfY;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC649360PSh;
import X.InterfaceC649440PSp;
import X.InterfaceC651410Pa4;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.message.model.KtvChallengeType;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvRoomChallengeViewWrapper implements InterfaceC649440PSp, InterfaceC651410Pa4 {
    public final Context a;
    public final KtvRoomViewModel b;
    public View c;
    public KtvRoomChallengeProgressView d;
    public View e;
    public Function1<? super Boolean, Unit> f;

    @Override // X.InterfaceC651410Pa4
    public final void LIZ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> c909610ZfY) {
    }

    @Override // X.InterfaceC649440PSp
    public final boolean LJ() {
        C0PR0.d.getClass();
        C0PSC c0pscLIZIZ = C0PR1.LIZIZ();
        if (c0pscLIZIZ != null && c0pscLIZIZ.ZV0()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC649440PSp
    public final void onDestroy() {
        C0PSC c0pscLIZIZ;
        this.f = null;
        if (C0PR0.d != null && (c0pscLIZIZ = C0PR1.LIZIZ()) != null) {
            c0pscLIZIZ.Wp(this);
        }
    }

    public final String LJIIJJI() {
        KtvRoomViewModel ktvRoomViewModel = this.b;
        String strSubstring = null;
        if (ktvRoomViewModel == null) {
            return null;
        }
        String strEl1 = KtvRoomViewModel.el1(ktvRoomViewModel);
        if (strEl1 != null && strEl1.length() > 5) {
            StringBuilder sb = StringBuilderCache.get();
            if (strEl1 != null) {
                strSubstring = strEl1.substring(0, 5);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            sb.append(strSubstring);
            sb.append("...");
            return StringBuilderCache.release(sb);
        }
        return strEl1;
    }

    @Override // X.InterfaceC651410Pa4
    public final void LJFF(int i) {
        KtvRoomChallengeProgressView ktvRoomChallengeProgressView = this.d;
        if (ktvRoomChallengeProgressView != null) {
            ktvRoomChallengeProgressView.E1(i);
        }
    }

    @Override // X.InterfaceC651410Pa4
    public final void LJIIIIZZ(long j) {
        KtvRoomChallengeProgressView ktvRoomChallengeProgressView = this.d;
        if (ktvRoomChallengeProgressView != null) {
            ktvRoomChallengeProgressView.D1(j);
        }
    }

    public final void LJIIL(boolean z) {
        int i;
        String str;
        if (z) {
            i = R.drawable.__res_0x7f086dad;
        } else {
            i = R.drawable.__res_0x7f086da9;
        }
        View view = this.c;
        if (view != null) {
            view.setBackgroundResource(i);
        }
        View view2 = this.c;
        if (z) {
            str = "演唱挑战开";
        } else {
            str = "演唱挑战关";
        }
        LiveAccessibilityHelper.LIZ(view2, str);
    }

    @Override // X.InterfaceC649440PSp
    public final void LJII(UserAttr userAttr) {
        View view;
        if (userAttr != null && userAttr.isAdmin()) {
            View view2 = this.c;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            KtvLoggerHelper.LJJJLIIL("challenge_icon");
        } else {
            View view3 = this.c;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            View view4 = this.e;
            if (view4 != null && view4.getVisibility() == 0 && (view = this.e) != null) {
                view.setVisibility(8);
            }
        }
        LJIIL(LJ());
    }

    public final String LJIIJ(String str) {
        if (!TextUtils.isEmpty(LJIIJJI())) {
            String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119daf, LJIIJJI(), str);
            Intrinsics.checkNotNull(strLJJIIJ);
            return strLJJIIJ;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC649440PSp
    public final void LIZLLL(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> c909610ZfY) {
        KtvMusic music;
        C0PSC c0pscLIZIZ;
        String title;
        long j;
        C0PSC c0pscLIZIZ2;
        int value;
        C0PSC c0pscLIZIZ3;
        C651420Pa5 c651420Pa5Yc0;
        int iWN0;
        C0PSC c0pscLIZIZ4;
        if (c909610ZfY == null) {
            return;
        }
        C0PVZ c0pvz = (C0PVZ) c909610ZfY.LIZJ;
        int i = 8;
        if (!(c0pvz instanceof C0PWC) && !(c0pvz instanceof C650160PVj)) {
            MusicPanel musicPanelLIZIZ = c0pvz.LIZIZ();
            C651420Pa5 c651420Pa5Yc02 = null;
            if (musicPanelLIZIZ != null) {
                music = musicPanelLIZIZ.getMusic();
            } else {
                music = null;
            }
            KtvRoomChallengeProgressView ktvRoomChallengeProgressView = this.d;
            int iOn = 0;
            if (ktvRoomChallengeProgressView != null) {
                if (LJ() && C0PSE.LJFF(music)) {
                    i = 0;
                }
                ktvRoomChallengeProgressView.setVisibility(i);
            }
            KtvRoomChallengeProgressView ktvRoomChallengeProgressView2 = this.d;
            if (ktvRoomChallengeProgressView2 != null) {
                if (C0PR0.d != null && (c0pscLIZIZ4 = C0PR1.LIZIZ()) != null) {
                    iWN0 = c0pscLIZIZ4.wN0();
                } else {
                    iWN0 = 0;
                }
                ktvRoomChallengeProgressView2.setProgressBarRange(iWN0);
            }
            KtvRoomChallengeProgressView ktvRoomChallengeProgressView3 = this.d;
            if (ktvRoomChallengeProgressView3 != null) {
                if (C0PR0.d != null && (c0pscLIZIZ3 = C0PR1.LIZIZ()) != null && (c651420Pa5Yc0 = c0pscLIZIZ3.Yc0()) != null) {
                    value = c651420Pa5Yc0.LJFF;
                } else {
                    value = KtvChallengeType.KTV_CHALLENGE_TYPE_GIFT.getValue();
                }
                ktvRoomChallengeProgressView3.setChallengeTypeText(value);
            }
            if (c909610ZfY.LIZJ instanceof C0PWE) {
                KtvRoomChallengeProgressView ktvRoomChallengeProgressView4 = this.d;
                if (ktvRoomChallengeProgressView4 != null) {
                    ktvRoomChallengeProgressView4.E1(0);
                }
                long currentMusicDuration = KtvMusic.I.getCurrentMusicDuration(music);
                KtvRoomChallengeProgressView ktvRoomChallengeProgressView5 = this.d;
                if (ktvRoomChallengeProgressView5 != null) {
                    Long lValueOf = Long.valueOf(currentMusicDuration);
                    if (C0PR0.d != null && (c0pscLIZIZ2 = C0PR1.LIZIZ()) != null) {
                        c651420Pa5Yc02 = c0pscLIZIZ2.Yc0();
                    }
                    long jLongValue = 90;
                    if (c651420Pa5Yc02 != null) {
                        j = c651420Pa5Yc02.LIZLLL;
                        if (j > 0) {
                        }
                        if (lValueOf != null && lValueOf.longValue() < jLongValue) {
                            jLongValue = lValueOf.longValue();
                        }
                        ktvRoomChallengeProgressView5.D1(jLongValue);
                    } else {
                        j = 90;
                    }
                    jLongValue = j;
                    if (lValueOf != null) {
                        jLongValue = lValueOf.longValue();
                    }
                    ktvRoomChallengeProgressView5.D1(jLongValue);
                }
            } else {
                KtvRoomChallengeProgressView ktvRoomChallengeProgressView6 = this.d;
                if (ktvRoomChallengeProgressView6 != null) {
                    if (C0PR0.d != null && (c0pscLIZIZ = C0PR1.LIZIZ()) != null) {
                        iOn = c0pscLIZIZ.on();
                    }
                    ktvRoomChallengeProgressView6.E1(iOn);
                }
            }
            KtvRoomChallengeProgressView ktvRoomChallengeProgressView7 = this.d;
            if (ktvRoomChallengeProgressView7 != null) {
                if (music != null) {
                    title = music.getTitle();
                } else {
                    title = "";
                }
                String strLJIIJ = LJIIJ(title);
                C0PV9.LIZ.getClass();
                ktvRoomChallengeProgressView7.H1(strLJIIJ, C0PV9.LIZLLL(music));
                return;
            }
            return;
        }
        KtvRoomChallengeProgressView ktvRoomChallengeProgressView8 = this.d;
        if (ktvRoomChallengeProgressView8 == null) {
            return;
        }
        ktvRoomChallengeProgressView8.setVisibility(8);
    }

    public KtvRoomChallengeViewWrapper(Context context, KtvRoomViewModel ktvRoomViewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = ktvRoomViewModel;
    }

    @Override // X.InterfaceC649440PSp
    public final void LIZIZ(View view, Function1<? super Boolean, Unit> action) {
        KtvRoomChallengeProgressView ktvRoomChallengeProgressView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(action, "action");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (view != null) {
            ktvRoomChallengeProgressView = (KtvRoomChallengeProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nyg);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nye);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nyc);
        } else {
            ktvRoomChallengeProgressView = null;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        LIZJ(ktvRoomChallengeProgressView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, action);
    }

    @Override // X.InterfaceC651410Pa4
    public final void LJI(int i, boolean z) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        int iWN0;
        C0PSC c0pscLIZIZ;
        LJIIL(z);
        if (z) {
            KtvRoomChallengeProgressView ktvRoomChallengeProgressView = this.d;
            if (ktvRoomChallengeProgressView != null) {
                if (C0PR0.d != null && (c0pscLIZIZ = C0PR1.LIZIZ()) != null) {
                    iWN0 = c0pscLIZIZ.wN0();
                } else {
                    iWN0 = 0;
                }
                ktvRoomChallengeProgressView.setProgressBarRange(iWN0);
            }
            KtvRoomChallengeProgressView ktvRoomChallengeProgressView2 = this.d;
            if (ktvRoomChallengeProgressView2 != null) {
                ktvRoomChallengeProgressView2.setChallengeTypeText(i);
                return;
            }
            return;
        }
        KtvRoomChallengeProgressView ktvRoomChallengeProgressView3 = this.d;
        if (ktvRoomChallengeProgressView3 != null) {
            ktvRoomChallengeProgressView3.setVisibility(8);
        }
        Function1<? super Boolean, Unit> function1 = this.f;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        KtvContext.L1.getClass();
        if (!C0PWP.LJI().Fl1()) {
            return;
        }
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ == null || (interfaceC1162204ZtHl1 = c650040PUxLIZ.hl1()) == null) {
            return;
        }
        Boolean boolLIZ = C0C07.LJJJJI.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        interfaceC1162204ZtHl1.setValue(boolLIZ);
    }

    @Override // X.InterfaceC651410Pa4
    public final void LJIIIZ(int i, int i2) {
        KtvRoomChallengeProgressView ktvRoomChallengeProgressView;
        KtvMusic music;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        TextView textView;
        TextView textView2;
        KtvRoomChallengeProgressView ktvRoomChallengeProgressView2;
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1;
        InterfaceC649360PSh value;
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChallengeResultChanged, resultType: ");
        sb.append(i);
        sb.append(", currentProgress: ");
        sb.append(i2);
        ALogger.i("KtvRoomChallengeViewWrapper", StringBuilderCache.release(sb));
        boolean z = true;
        if ((i == 2 || i == 1) && i2 > 0 && (ktvRoomChallengeProgressView = this.d) != null) {
            ktvRoomChallengeProgressView.E1(i2);
        }
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        KtvMusic music2 = null;
        if (ktvContextLJI != null && (interfaceC1162704ZyOl1 = ktvContextLJI.ol1()) != null && (value = interfaceC1162704ZyOl1.getValue()) != null && (curState = value.getCurState()) != null && (musicPanelLIZIZ = curState.LIZIZ()) != null) {
            music = musicPanelLIZIZ.getMusic();
        } else {
            music = null;
        }
        C0PV9.LIZ.getClass();
        boolean zLIZLLL = C0PV9.LIZLLL(music);
        if (music != null && (ktvRoomChallengeProgressView2 = this.d) != null) {
            ktvRoomChallengeProgressView2.H1(LJIIJ(music.getTitle()), zLIZLLL);
        }
        KtvRoomChallengeProgressView ktvRoomChallengeProgressView3 = this.d;
        if (ktvRoomChallengeProgressView3 != null) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            TextView textView3 = ktvRoomChallengeProgressView3.g;
                            if (textView3 != null) {
                                textView3.setVisibility(8);
                            }
                            View view = ktvRoomChallengeProgressView3.h;
                            if (view != null) {
                                view.setVisibility(0);
                                return;
                            }
                            return;
                        }
                        if (i != 1) {
                            return;
                        }
                    } else {
                        TextView textView4 = ktvRoomChallengeProgressView3.g;
                        if (textView4 != null) {
                            textView4.setVisibility(0);
                        }
                        View view2 = ktvRoomChallengeProgressView3.h;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                        TextView textView5 = ktvRoomChallengeProgressView3.g;
                        if (textView5 == null) {
                            return;
                        }
                        textView5.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119d97));
                        return;
                    }
                } else {
                    TextView textView6 = ktvRoomChallengeProgressView3.g;
                    if (textView6 != null) {
                        textView6.setVisibility(0);
                    }
                    View view3 = ktvRoomChallengeProgressView3.h;
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                    TextView textView7 = ktvRoomChallengeProgressView3.e;
                    if (textView7 != null) {
                        textView7.setVisibility(8);
                    }
                    TextView textView8 = ktvRoomChallengeProgressView3.g;
                    if (textView8 != null) {
                        textView8.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119db1));
                    }
                    if (ktvRoomChallengeProgressView3.i && zLIZLLL && (textView2 = ktvRoomChallengeProgressView3.f) != null) {
                        textView2.setVisibility(0);
                    }
                }
            } else {
                TextView textView9 = ktvRoomChallengeProgressView3.g;
                if (textView9 != null) {
                    textView9.setVisibility(0);
                }
                View view4 = ktvRoomChallengeProgressView3.h;
                if (view4 != null) {
                    view4.setVisibility(8);
                }
                TextView textView10 = ktvRoomChallengeProgressView3.e;
                if (textView10 != null) {
                    textView10.setVisibility(0);
                }
                TextView textView11 = ktvRoomChallengeProgressView3.g;
                if (textView11 != null) {
                    textView11.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119db0));
                }
                if (ktvRoomChallengeProgressView3.i && (textView = ktvRoomChallengeProgressView3.f) != null) {
                    textView.setVisibility(8);
                }
            }
        } else if (i != 1 && i != 2) {
            return;
        }
        MusicPanel musicPanelLIZ = C269950AbG.LIZ(C0PWP.LJI());
        if (musicPanelLIZ != null) {
            music2 = musicPanelLIZ.getMusic();
        }
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ == null || (interfaceC1162204ZtHl1 = c650040PUxLIZ.hl1()) == null) {
            return;
        }
        if (!C0PSE.LIZIZ() || !C0PSE.LJFF(music2)) {
            z = false;
        }
        interfaceC1162204ZtHl1.setValue(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC649440PSp
    public final void LIZJ(KtvRoomChallengeProgressView ktvRoomChallengeProgressView, View view, View view2, Function1<? super Boolean, Unit> action) {
        C0PSC c0pscLIZIZ;
        Intrinsics.checkNotNullParameter(action, "action");
        if (C0PR0.d != null) {
            c0pscLIZIZ = C0PR1.LIZIZ();
        } else {
            c0pscLIZIZ = null;
        }
        this.d = ktvRoomChallengeProgressView;
        if (c0pscLIZIZ != null) {
            c0pscLIZIZ.ZM0(this);
        }
        this.c = view;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, C05F3.LIZ(500L, new ALambdaS488S0200000_15(c0pscLIZIZ, this, 105)));
        }
        int i = 8;
        if (!Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE) && !KtvUtilsKt.LJ()) {
            View view3 = this.c;
            if (view3 != null) {
                view3.setVisibility(8);
            }
        } else {
            View view4 = this.c;
            boolean z = false;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            KtvLoggerHelper.LJJJLIIL("challenge_icon");
            this.e = view2;
            if (view2 != null) {
                if (C0C07.LJJIII.LIZ().booleanValue()) {
                    i = 0;
                }
                view2.setVisibility(i);
            }
            if (c0pscLIZIZ != null && c0pscLIZIZ.ZV0()) {
                z = true;
            }
            LJIIL(z);
        }
        this.f = action;
    }
}
