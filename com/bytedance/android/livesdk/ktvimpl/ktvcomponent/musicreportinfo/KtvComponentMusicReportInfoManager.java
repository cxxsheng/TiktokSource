package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.musicreportinfo;

import X.AbstractC651080PYx;
import X.C0PW4;
import X.C0PZ2;
import X.C0PZ3;
import X.C0PZ4;
import X.C0PZ5;
import X.C0PZ6;
import X.C650400PWh;
import X.C651030PYs;
import X.C651100PYz;
import Y.AConsumerS102S0100000_15;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.musicreportinfo.KtvComponentMusicReportInfoManager;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.singer.KtvComponentEmptyView;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvComponentMusicReportInfoManager {
    public Disposable LIZ;
    public Disposable LIZIZ;
    public Disposable LIZJ;
    public Disposable LIZLLL;
    public Disposable LJ;
    public final C650400PWh LJFF = new C650400PWh();
    public final MutableLiveData LJI = new MutableLiveData(C0PZ6.LIZ);
    public final C651030PYs LJII = new Observer<AbstractC651080PYx>() { // from class: X.0PYs
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            TextView textView;
            int i;
            AbstractC651080PYx abstractC651080PYx = (AbstractC651080PYx) obj;
            String strLJJIII = null;
            if (abstractC651080PYx instanceof C0PZ5) {
                C650400PWh c650400PWh = this.a.LJFF;
                KtvComponentEmptyView ktvComponentEmptyView = c650400PWh.LIZ;
                if (ktvComponentEmptyView != null) {
                    UtilityKotlinExtentionsKt.LJIJI(ktvComponentEmptyView);
                }
                TextView textView2 = c650400PWh.LIZJ;
                if (textView2 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView2);
                }
                TextView textView3 = c650400PWh.LIZLLL;
                if (textView3 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView3);
                }
                C651070PYw c651070PYw = c650400PWh.LJ;
                if (c651070PYw != null) {
                    c651070PYw.LIZIZ();
                }
                TextView textView4 = c650400PWh.LJFF;
                if (textView4 != null) {
                    UtilityKotlinExtentionsKt.LJIL(textView4);
                }
                TextView textView5 = this.a.LJFF.LJFF;
                if (textView5 != null) {
                    textView5.setTextSize(20.0f);
                    if (((C0PZ5) abstractC651080PYx).LIZ) {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119ece);
                    }
                    textView5.setText(strLJJIII);
                    return;
                }
                return;
            }
            if (abstractC651080PYx instanceof C0PZ2) {
                C650400PWh c650400PWh2 = this.a.LJFF;
                KtvComponentEmptyView ktvComponentEmptyView2 = c650400PWh2.LIZ;
                if (ktvComponentEmptyView2 != null) {
                    UtilityKotlinExtentionsKt.LJIL(ktvComponentEmptyView2);
                }
                KtvComponentEmptyView ktvComponentEmptyView3 = c650400PWh2.LIZIZ;
                if (ktvComponentEmptyView3 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(ktvComponentEmptyView3);
                }
                TextView textView6 = c650400PWh2.LIZJ;
                if (textView6 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView6);
                }
                TextView textView7 = c650400PWh2.LIZLLL;
                if (textView7 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView7);
                }
                C651070PYw c651070PYw2 = c650400PWh2.LJ;
                if (c651070PYw2 != null) {
                    c651070PYw2.LIZIZ();
                }
                TextView textView8 = c650400PWh2.LJFF;
                if (textView8 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView8);
                }
                C0PV9 c0pv9 = C0PV9.LIZ;
                C0PZ2 c0pz2 = (C0PZ2) abstractC651080PYx;
                KtvMusic ktvMusic = c0pz2.LIZ;
                c0pv9.getClass();
                if (C0PV9.LIZLLL(ktvMusic)) {
                    KtvComponentEmptyView ktvComponentEmptyView4 = c650400PWh2.LIZ;
                    if (ktvComponentEmptyView4 != null) {
                        ktvComponentEmptyView4.LIZIZ(c0pz2.LIZ);
                    }
                    KtvComponentEmptyView ktvComponentEmptyView5 = c650400PWh2.LIZ;
                    if (ktvComponentEmptyView5 == null) {
                        return;
                    }
                    UtilityKotlinExtentionsKt.LJIL(ktvComponentEmptyView5);
                    return;
                }
                KtvComponentEmptyView ktvComponentEmptyView6 = c650400PWh2.LIZ;
                if (ktvComponentEmptyView6 == null) {
                    return;
                }
                UtilityKotlinExtentionsKt.LJIJI(ktvComponentEmptyView6);
                return;
            }
            if (abstractC651080PYx instanceof C0PZ3) {
                C650400PWh c650400PWh3 = this.a.LJFF;
                KtvComponentEmptyView ktvComponentEmptyView7 = c650400PWh3.LIZ;
                if (ktvComponentEmptyView7 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(ktvComponentEmptyView7);
                }
                KtvComponentEmptyView ktvComponentEmptyView8 = c650400PWh3.LIZIZ;
                if (ktvComponentEmptyView8 != null) {
                    UtilityKotlinExtentionsKt.LJIL(ktvComponentEmptyView8);
                }
                TextView textView9 = c650400PWh3.LIZJ;
                if (textView9 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView9);
                }
                TextView textView10 = c650400PWh3.LIZLLL;
                if (textView10 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView10);
                }
                C651070PYw c651070PYw3 = c650400PWh3.LJ;
                if (c651070PYw3 != null) {
                    c651070PYw3.LIZIZ();
                }
                KtvComponentEmptyView ktvComponentEmptyView9 = this.a.LJFF.LIZIZ;
                if (ktvComponentEmptyView9 == null) {
                    return;
                }
                ktvComponentEmptyView9.LIZLLL(((C0PZ3) abstractC651080PYx).LIZ);
                return;
            }
            if (abstractC651080PYx instanceof C0PZ0) {
                C650400PWh c650400PWh4 = this.a.LJFF;
                KtvComponentEmptyView ktvComponentEmptyView10 = c650400PWh4.LIZ;
                if (ktvComponentEmptyView10 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(ktvComponentEmptyView10);
                }
                KtvComponentEmptyView ktvComponentEmptyView11 = c650400PWh4.LIZIZ;
                if (ktvComponentEmptyView11 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(ktvComponentEmptyView11);
                }
                TextView textView11 = c650400PWh4.LIZJ;
                if (textView11 != null) {
                    UtilityKotlinExtentionsKt.LJIL(textView11);
                }
                TextView textView12 = c650400PWh4.LIZLLL;
                if (textView12 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView12);
                }
                C651070PYw c651070PYw4 = c650400PWh4.LJ;
                if (c651070PYw4 != null) {
                    c651070PYw4.LIZIZ();
                }
                TextView textView13 = c650400PWh4.LJFF;
                if (textView13 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView13);
                }
                C0PZ0 c0pz0 = (C0PZ0) abstractC651080PYx;
                Long l = c0pz0.LIZ;
                if (l == null || c0pz0.LIZIZ == null || (textView = this.a.LJFF.LIZJ) == null) {
                    return;
                }
                if (l.longValue() <= 10) {
                    i = R.drawable.__res_0x7f086daa;
                } else {
                    i = R.drawable.__res_0x7f086dab;
                }
                Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(i);
                drawableLJIIJJI.setBounds(0, 0, UtilityKotlinExtentionsKt.LJIIJ(12), UtilityKotlinExtentionsKt.LJIIJ(12));
                textView.setCompoundDrawables(drawableLJIIJJI, null, null, null);
                textView.setCompoundDrawablePadding(UtilityKotlinExtentionsKt.LJIIJ(1));
                textView.setText(String.valueOf(KtvUtilsKt.LJ(c0pz0.LIZ.longValue())));
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c0pz0.LIZIZ));
                return;
            }
            if (abstractC651080PYx instanceof C0PZ4) {
                C650400PWh c650400PWh5 = this.a.LJFF;
                KtvComponentEmptyView ktvComponentEmptyView12 = c650400PWh5.LIZ;
                if (ktvComponentEmptyView12 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(ktvComponentEmptyView12);
                }
                KtvComponentEmptyView ktvComponentEmptyView13 = c650400PWh5.LIZIZ;
                if (ktvComponentEmptyView13 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(ktvComponentEmptyView13);
                }
                TextView textView14 = c650400PWh5.LIZJ;
                if (textView14 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView14);
                }
                TextView textView15 = c650400PWh5.LIZLLL;
                if (textView15 != null) {
                    UtilityKotlinExtentionsKt.LJIL(textView15);
                }
                C651070PYw c651070PYw5 = c650400PWh5.LJ;
                if (c651070PYw5 != null) {
                    c651070PYw5.LIZIZ();
                }
                TextView textView16 = c650400PWh5.LJFF;
                if (textView16 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView16);
                }
                TextView textView17 = this.a.LJFF.LIZLLL;
                if (textView17 == null) {
                    return;
                }
                textView17.setText(((C0PZ4) abstractC651080PYx).LIZ);
                return;
            }
            if (abstractC651080PYx instanceof C651100PYz) {
                C650400PWh c650400PWh6 = this.a.LJFF;
                KtvComponentEmptyView ktvComponentEmptyView14 = c650400PWh6.LIZ;
                if (ktvComponentEmptyView14 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(ktvComponentEmptyView14);
                }
                KtvComponentEmptyView ktvComponentEmptyView15 = c650400PWh6.LIZIZ;
                if (ktvComponentEmptyView15 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(ktvComponentEmptyView15);
                }
                TextView textView18 = c650400PWh6.LIZJ;
                if (textView18 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView18);
                }
                TextView textView19 = c650400PWh6.LIZLLL;
                if (textView19 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView19);
                }
                C651070PYw c651070PYw6 = c650400PWh6.LJ;
                if (c651070PYw6 != null) {
                    c651070PYw6.LIZIZ();
                }
                TextView textView20 = c650400PWh6.LJFF;
                if (textView20 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView20);
                }
                KtvComponentMusicReportInfoManager ktvComponentMusicReportInfoManager = this.a;
                C651100PYz c651100PYz = (C651100PYz) abstractC651080PYx;
                C0PV9 c0pv92 = C0PV9.LIZ;
                Long lLJIIIIZZ = c651100PYz.LIZ.LJIIIIZZ();
                c0pv92.getClass();
                if (!C0PV9.LJ(lLJIIIIZZ)) {
                    return;
                }
                if (c651100PYz.LIZ.LJIIL()) {
                    final C651070PYw c651070PYw7 = ktvComponentMusicReportInfoManager.LJFF.LJ;
                    if (c651070PYw7 == null) {
                        return;
                    }
                    float fLJI = c651100PYz.LIZ.LJI();
                    String strLJIIIZ = c651100PYz.LIZ.LJIIIZ();
                    String strLJFF = c651100PYz.LIZ.LJFF();
                    ConstraintLayout constraintLayout = c651070PYw7.LIZLLL;
                    if (constraintLayout != null) {
                        constraintLayout.setVisibility(0);
                    }
                    final TextView textView21 = c651070PYw7.LJFF;
                    if (textView21 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(textView21.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0PYu
                            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                            public final void onGlobalLayout() {
                                c651070PYw7.LIZJ(textView21, r2.getWidth(), textView21.getHeight());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(textView21.getViewTreeObserver(), this);
                            }
                        });
                    }
                    final TextView textView22 = c651070PYw7.LJ;
                    if (textView22 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(textView22.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0PYv
                            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                            public final void onGlobalLayout() {
                                c651070PYw7.LIZJ(textView22, r2.getWidth(), textView22.getHeight());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(textView22.getViewTreeObserver(), this);
                            }
                        });
                    }
                    ImageView imageView = c651070PYw7.LJI;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    int i2 = (int) fLJI;
                    TextView textView23 = c651070PYw7.LJ;
                    if (textView23 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(i2);
                        sb.append(' ');
                        textView23.setText(StringBuilderCache.release(sb));
                    }
                    if (strLJFF != null && strLJFF.length() != 0 && strLJFF.length() > 4) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append((Object) strLJFF.subSequence(0, 4));
                        sb2.append("...");
                        strLJFF = StringBuilderCache.release(sb2);
                    }
                    if (strLJIIIZ != null && strLJIIIZ.length() != 0 && strLJIIIZ.length() > 6) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append((Object) strLJIIIZ.subSequence(0, 6));
                        sb3.append("...");
                        strLJIIIZ = StringBuilderCache.release(sb3);
                    }
                    TextView textView24 = c651070PYw7.LIZJ;
                    if (textView24 != null) {
                        textView24.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119df5, strLJFF));
                    }
                    TextView textView25 = c651070PYw7.LIZIZ;
                    if (textView25 != null) {
                        textView25.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119ec3, strLJIIIZ));
                    }
                    ImageView imageView2 = c651070PYw7.LIZ;
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                    }
                    ConstraintLayout constraintLayout2 = c651070PYw7.LIZLLL;
                    if (constraintLayout2 == null) {
                        return;
                    }
                    constraintLayout2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086dbc));
                    return;
                }
                C651070PYw c651070PYw8 = ktvComponentMusicReportInfoManager.LJFF.LJ;
                if (c651070PYw8 == null) {
                    return;
                }
                float fLJI2 = c651100PYz.LIZ.LJI();
                String strLJIIIZ2 = c651100PYz.LIZ.LJIIIZ();
                String strLJFF2 = c651100PYz.LIZ.LJFF();
                double dLIZJ = c651100PYz.LIZ.LIZJ();
                ConstraintLayout constraintLayout3 = c651070PYw8.LIZLLL;
                if (constraintLayout3 != null) {
                    constraintLayout3.setVisibility(0);
                }
                TextView textView26 = c651070PYw8.LJFF;
                if (textView26 != null) {
                    textView26.setTextColor(-1);
                }
                TextView textView27 = c651070PYw8.LJ;
                if (textView27 != null) {
                    textView27.setTextColor(-1);
                }
                ImageView imageView3 = c651070PYw8.LJI;
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
                TextView textView28 = c651070PYw8.LJ;
                if (textView28 != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append((int) fLJI2);
                    sb4.append(' ');
                    textView28.setText(StringBuilderCache.release(sb4));
                }
                if (strLJFF2 != null && strLJFF2.length() != 0 && strLJFF2.length() > 4) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append((Object) strLJFF2.subSequence(0, 4));
                    sb5.append("...");
                    strLJFF2 = StringBuilderCache.release(sb5);
                }
                if (strLJIIIZ2 != null && strLJIIIZ2.length() != 0 && strLJIIIZ2.length() > 6) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append((Object) strLJIIIZ2.subSequence(0, 6));
                    sb6.append("...");
                    strLJIIIZ2 = StringBuilderCache.release(sb6);
                }
                int iAbs = Math.abs(((int) dLIZJ) - ((int) fLJI2));
                TextView textView29 = c651070PYw8.LIZJ;
                if (textView29 != null) {
                    textView29.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119df4, strLJFF2, Integer.valueOf(iAbs)));
                }
                TextView textView30 = c651070PYw8.LIZIZ;
                if (textView30 != null) {
                    textView30.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119ec3, strLJIIIZ2));
                }
                ImageView imageView4 = c651070PYw8.LIZ;
                if (imageView4 != null) {
                    imageView4.setVisibility(8);
                }
                ConstraintLayout constraintLayout4 = c651070PYw8.LIZLLL;
                if (constraintLayout4 == null) {
                    return;
                }
                constraintLayout4.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086dbb));
                return;
            }
            if (!(abstractC651080PYx instanceof C0PZ6)) {
                return;
            }
            C650400PWh c650400PWh7 = this.a.LJFF;
            KtvComponentEmptyView ktvComponentEmptyView16 = c650400PWh7.LIZ;
            if (ktvComponentEmptyView16 != null) {
                UtilityKotlinExtentionsKt.LJIJI(ktvComponentEmptyView16);
            }
            KtvComponentEmptyView ktvComponentEmptyView17 = c650400PWh7.LIZIZ;
            if (ktvComponentEmptyView17 != null) {
                UtilityKotlinExtentionsKt.LJIJI(ktvComponentEmptyView17);
            }
            TextView textView31 = c650400PWh7.LIZJ;
            if (textView31 != null) {
                UtilityKotlinExtentionsKt.LJIJI(textView31);
            }
            TextView textView32 = c650400PWh7.LIZLLL;
            if (textView32 != null) {
                UtilityKotlinExtentionsKt.LJIJI(textView32);
            }
            C651070PYw c651070PYw9 = c650400PWh7.LJ;
            if (c651070PYw9 != null) {
                c651070PYw9.LIZIZ();
            }
            TextView textView33 = c650400PWh7.LJFF;
            if (textView33 == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIJI(textView33);
        }
    };

    public final void LIZ() {
        this.LJI.removeObserver(this.LJII);
        Disposable disposable = this.LIZ;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LIZIZ;
        if (disposable2 != null && !disposable2.isDisposed()) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.LIZJ;
        if (disposable3 != null && !disposable3.isDisposed()) {
            disposable3.dispose();
        }
        Disposable disposable4 = this.LIZLLL;
        if (disposable4 != null && !disposable4.isDisposed()) {
            disposable4.dispose();
        }
        Disposable disposable5 = this.LJ;
        if (disposable5 != null && !disposable5.isDisposed()) {
            disposable5.dispose();
        }
    }

    public final void LJI(AbstractC651080PYx viewState) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        MutableLiveData mutableLiveData = this.LJI;
        if ((mutableLiveData instanceof MutableLiveData) && mutableLiveData != null) {
            mutableLiveData.setValue(viewState);
        }
    }

    public final void LIZIZ(boolean z) {
        Disposable disposable = this.LIZLLL;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        LJI(new C0PZ5(z));
        this.LIZLLL = Observable.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 548), 242));
    }

    public final void LIZLLL(C0PW4 seiModel) {
        Intrinsics.checkNotNullParameter(seiModel, "seiModel");
        Disposable disposable = this.LJ;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        LJI(new C651100PYz(seiModel));
        this.LJ = Observable.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 550), 242));
    }

    public final void LIZJ(long j, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Disposable disposable = this.LIZJ;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        LJI(new C0PZ4(text));
        this.LIZJ = Observable.timer(j, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 549), 242));
    }

    public static void LJFF(KtvComponentMusicReportInfoManager ktvComponentMusicReportInfoManager, KtvMusic ktvMusic, long j) {
        Disposable disposable = ktvComponentMusicReportInfoManager.LIZ;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        ktvComponentMusicReportInfoManager.LJI(new C0PZ3(ktvMusic));
        ktvComponentMusicReportInfoManager.LIZ = Observable.timer(j, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(ktvComponentMusicReportInfoManager, (KtvComponentMusicReportInfoManager) null, (Function0<Unit>) 98), 242));
    }

    public final void LJ(KtvMusic ktvMusic, long j, Function0<Unit> function0) {
        Disposable disposable = this.LIZIZ;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        LJI(new C0PZ2(ktvMusic));
        this.LIZIZ = Observable.timer(j, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(this, (KtvComponentMusicReportInfoManager) function0, (Function0<Unit>) 97), 242));
    }
}
