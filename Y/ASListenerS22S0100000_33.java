package Y;

import X.AbstractC1698840uCV;
import X.C094W;
import X.C094X;
import X.C1044690dBQ;
import X.C10XR;
import X.C1355300lGP;
import X.C1366200lXz;
import X.C1366210lY0;
import X.C1406440mat;
import X.C1659250tAe;
import X.C1659340tAn;
import X.C1668590tPi;
import X.C1671470tUM;
import X.C1678150tf8;
import X.C1679780thl;
import X.C1696130u88;
import X.C1699210uD6;
import X.C1699330uDI;
import X.C1699440uDT;
import X.C1699630uDm;
import X.C1699790uE2;
import X.C1701980uHZ;
import X.InterfaceC1070660drJ;
import X.InterfaceC1365760lXH;
import X.InterfaceC1658160t8t;
import X.InterfaceC1659330tAm;
import X.InterfaceC1698630uCA;
import X.InterfaceC1699710uDu;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.detail.pocket.AbsPocketComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.util.FeedPauseModeMobHelper;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ui.RoundImageView;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.mix.api.Source;
import com.ss.android.ugc.aweme.mix.dialog.ScrollDirection;
import com.ss.android.ugc.aweme.mix.model.MixListDialogParam;
import com.ss.android.ugc.aweme.mix.recommend_mix2btn.MixListDialogHolder;
import com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationListFragment;
import com.ss.android.ugc.aweme.mix.refactor.dialog.RecTabPresenter;
import com.ss.android.ugc.aweme.mix.refactor.dialog.SegmentPresenter;
import com.ss.android.ugc.aweme.mix.videodetail.CompilationTabView;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.WeakenStyleDispatchPresenter;
import com.ss.android.ugc.aweme.seekbar.FeedPauseModeThumbPresenter;
import com.ss.android.ugc.aweme.seekbar.SeekBarThumbPreviewPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeSet;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public class ASListenerS22S0100000_33 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 2:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 6:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
            case 7:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 8:
                onScrollStateChanged$7(this, recyclerView, i);
                break;
            case 9:
                onScrollStateChanged$8(this, recyclerView, i);
                break;
            case 10:
                onScrollStateChanged$9(this, recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 2:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 3:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 4:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            case 5:
                onScrolled$5(this, recyclerView, i, i2);
                break;
            case 6:
                onScrolled$6(this, recyclerView, i, i2);
                break;
            case 7:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 8:
                onScrolled$7(this, recyclerView, i, i2);
                break;
            case 9:
                onScrolled$8(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS22S0100000_33(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$1(ASListenerS22S0100000_33 aSListenerS22S0100000_33, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            C1659340tAn c1659340tAn = (C1659340tAn) aSListenerS22S0100000_33.l0;
            c1659340tAn.LJIIJJI(c1659340tAn.s, c1659340tAn.o, c1659340tAn.p);
        }
    }

    public static final void onScrollStateChanged$2(ASListenerS22S0100000_33 aSListenerS22S0100000_33, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            C1659250tAe c1659250tAe = (C1659250tAe) aSListenerS22S0100000_33.l0;
            c1659250tAe.LJIIIZ(c1659250tAe.q, c1659250tAe.o, c1659250tAe.p);
        }
    }

    public static final void onScrollStateChanged$7(ASListenerS22S0100000_33 aSListenerS22S0100000_33, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        SeekBarThumbPreviewPresenter seekBarThumbPreviewPresenter = (SeekBarThumbPreviewPresenter) aSListenerS22S0100000_33.l0;
        seekBarThumbPreviewPresenter.LJIL = i;
        if (i == 0) {
            seekBarThumbPreviewPresenter.LJI();
        }
    }

    public static final void onScrollStateChanged$9(ASListenerS22S0100000_33 aSListenerS22S0100000_33, RecyclerView recyclerView, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        C1701980uHZ c1701980uHZ = (C1701980uHZ) aSListenerS22S0100000_33.l0;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        c1701980uHZ.LIZJ = z;
    }

    public static final void onScrollStateChanged$0(ASListenerS22S0100000_33 aSListenerS22S0100000_33, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ((C1678150tf8) aSListenerS22S0100000_33.l0).LJIIIIZZ = false;
                    return;
                }
                return;
            }
            ((C1678150tf8) aSListenerS22S0100000_33.l0).LJIIIIZZ = true;
            return;
        }
        ((C1678150tf8) aSListenerS22S0100000_33.l0).LJIIIIZZ(false);
    }

    public static final void onScrollStateChanged$3(ASListenerS22S0100000_33 aSListenerS22S0100000_33, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((AbsPocketComponent) aSListenerS22S0100000_33.l0).getClass();
        if (i == 0) {
            AbsPocketComponent absPocketComponent = (AbsPocketComponent) aSListenerS22S0100000_33.l0;
            Iterator<InterfaceC1698630uCA> it = absPocketComponent.h.iterator();
            while (it.hasNext()) {
                it.next().scrollStateIdle(absPocketComponent.l);
            }
        }
    }

    public static final void onScrollStateChanged$4(ASListenerS22S0100000_33 aSListenerS22S0100000_33, RecyclerView recyclerView, int i) {
        String aid;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((MixListDialogHolder) aSListenerS22S0100000_33.l0).LIZLLL.setCanScrollVertically(recyclerView.canScrollVertically(-1));
        if (i == 0) {
            MixListDialogParam mixListDialogParam = ((MixListDialogHolder) aSListenerS22S0100000_33.l0).LIZJ;
            String str = mixListDialogParam.LIZ;
            String str2 = mixListDialogParam.LIZIZ;
            MixStruct mixStruct = mixListDialogParam.LIZJ;
            Aweme aweme = mixListDialogParam.LIZLLL;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            C1699330uDI.LIZIZ(str, str2, mixStruct, aid, ((MixListDialogHolder) aSListenerS22S0100000_33.l0).LJIIIZ, null);
        }
    }

    public static final void onScrollStateChanged$6(ASListenerS22S0100000_33 aSListenerS22S0100000_33, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            WeakenStyleDispatchPresenter weakenStyleDispatchPresenter = (WeakenStyleDispatchPresenter) aSListenerS22S0100000_33.l0;
            if (!weakenStyleDispatchPresenter.d) {
                weakenStyleDispatchPresenter.d = true;
                weakenStyleDispatchPresenter.a.postDelayed(weakenStyleDispatchPresenter.b, 6000L);
                return;
            }
            return;
        }
        ((WeakenStyleDispatchPresenter) aSListenerS22S0100000_33.l0).LIZ();
    }

    public static final void onScrollStateChanged$5(ASListenerS22S0100000_33 aSListenerS22S0100000_33, RecyclerView recyclerView, int i) {
        MixStruct mixStructLIZ;
        String aid;
        String str;
        String str2;
        Map<String, String> map;
        C1699210uD6 c1699210uD6H2;
        C1406440mat c1406440mat;
        Pair<? extends Source, ? extends Aweme> value;
        Aweme second;
        C1699630uDm c1699630uDmFl1;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecTabPresenter recTabPresenterGV = ((CompilationListFragment) aSListenerS22S0100000_33.l0).GV();
        if (recTabPresenterGV != null) {
            recTabPresenterGV.LJIIIZ = i;
        }
        if (i == 0) {
            CompilationListFragment compilationListFragment = (CompilationListFragment) aSListenerS22S0100000_33.l0;
            C1699440uDT c1699440uDT = compilationListFragment.h;
            CompilationFlow compilationFlowFV = compilationListFragment.FV();
            String str3 = null;
            if (compilationFlowFV != null && (c1699630uDmFl1 = compilationFlowFV.Fl1()) != null) {
                mixStructLIZ = c1699630uDmFl1.LIZ();
            } else {
                mixStructLIZ = null;
            }
            InterfaceC1699710uDu interfaceC1699710uDu = ((CompilationListFragment) aSListenerS22S0100000_33.l0).f11304m;
            if (interfaceC1699710uDu != null && (c1699210uD6H2 = interfaceC1699710uDu.H2()) != null && (c1406440mat = c1699210uD6H2.d) != null && (value = c1406440mat.getValue()) != null && (second = value.getSecond()) != null) {
                aid = second.getAid();
            } else {
                aid = null;
            }
            String value2 = ((CompilationListFragment) aSListenerS22S0100000_33.l0).q.getValue();
            if (c1699440uDT != null && (map = c1699440uDT.LJ) != null) {
                str = map.get("pre_compilation_id");
            } else {
                str = null;
                if (c1699440uDT == null) {
                    str2 = null;
                }
                C1699330uDI.LIZIZ(str2, str3, mixStructLIZ, aid, value2, str);
            }
            str2 = c1699440uDT.LIZ;
            str3 = c1699440uDT.LIZIZ;
            C1699330uDI.LIZIZ(str2, str3, mixStructLIZ, aid, value2, str);
        }
    }

    public static final void onScrollStateChanged$8(ASListenerS22S0100000_33 aSListenerS22S0100000_33, RecyclerView recyclerView, int i) {
        String eventType;
        Aweme aweme;
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        FeedPauseModeThumbPresenter feedPauseModeThumbPresenter = (FeedPauseModeThumbPresenter) aSListenerS22S0100000_33.l0;
        feedPauseModeThumbPresenter.LJIILJJIL = i;
        C1679780thl c1679780thl = feedPauseModeThumbPresenter.LJ;
        if (c1679780thl != null && (mutableLiveData = c1679780thl.o) != null) {
            mutableLiveData.setValue(Integer.valueOf(i));
        }
        FeedPauseModeThumbPresenter feedPauseModeThumbPresenter2 = (FeedPauseModeThumbPresenter) aSListenerS22S0100000_33.l0;
        if (feedPauseModeThumbPresenter2.LJIILJJIL == 1) {
            VideoItemParams videoItemParams = feedPauseModeThumbPresenter2.LIZIZ;
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            } else {
                eventType = null;
            }
            VideoItemParams videoItemParams2 = ((FeedPauseModeThumbPresenter) aSListenerS22S0100000_33.l0).LIZIZ;
            if (videoItemParams2 != null) {
                aweme = videoItemParams2.getAweme();
            } else {
                aweme = null;
            }
            FeedPauseModeMobHelper.LIZIZ(eventType, aweme, IFeedPauseModeBizModule.ModuleName.KEY_FRAMES.getValue(), null);
        }
        FeedPauseModeThumbPresenter feedPauseModeThumbPresenter3 = (FeedPauseModeThumbPresenter) aSListenerS22S0100000_33.l0;
        if (feedPauseModeThumbPresenter3.LJIILJJIL == 0) {
            feedPauseModeThumbPresenter3.LJIIIIZZ();
        }
    }

    public static final void onScrolled$0(ASListenerS22S0100000_33 aSListenerS22S0100000_33, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C1678150tf8 c1678150tf8 = (C1678150tf8) aSListenerS22S0100000_33.l0;
        if (c1678150tf8.LJIIIIZZ) {
            c1678150tf8.LJIIIIZZ(false);
        }
    }

    public static final void onScrolled$1(ASListenerS22S0100000_33 aSListenerS22S0100000_33, RecyclerView recyclerView, int i, int i2) {
        InterfaceC1658160t8t interfaceC1658160t8t;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i != 0 && (interfaceC1658160t8t = ((C1659340tAn) aSListenerS22S0100000_33.l0).G) != null) {
            interfaceC1658160t8t.LJI();
        }
    }

    public static final void onScrolled$3(ASListenerS22S0100000_33 aSListenerS22S0100000_33, RecyclerView recyclerView, int i, int i2) {
        InterfaceC1659330tAm interfaceC1659330tAm;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i != 0 && (interfaceC1659330tAm = ((C1659250tAe) aSListenerS22S0100000_33.l0).E) != null) {
            interfaceC1659330tAm.LJI();
        }
    }

    public static final void onScrolled$5(ASListenerS22S0100000_33 aSListenerS22S0100000_33, RecyclerView recyclerView, int i, int i2) {
        String str;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        MixListDialogHolder mixListDialogHolder = (MixListDialogHolder) aSListenerS22S0100000_33.l0;
        if (i2 > 0) {
            str = "down";
        } else {
            str = "up";
        }
        mixListDialogHolder.LJIIIZ = str;
    }

    public static final void onScrolled$4(ASListenerS22S0100000_33 aSListenerS22S0100000_33, RecyclerView recyclerView, int i, int i2) {
        String str;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        AbsPocketComponent absPocketComponent = (AbsPocketComponent) aSListenerS22S0100000_33.l0;
        if (i2 > 0) {
            str = "up";
        } else {
            str = "down";
        }
        absPocketComponent.getClass();
        absPocketComponent.l = str;
        AbsPocketComponent absPocketComponent2 = (AbsPocketComponent) aSListenerS22S0100000_33.l0;
        absPocketComponent2.f9316m += i2;
        Iterator<InterfaceC1698630uCA> it = absPocketComponent2.h.iterator();
        while (it.hasNext()) {
            it.next().onScrolled(absPocketComponent2.f9316m);
        }
    }

    public static final void onScrolled$7(ASListenerS22S0100000_33 aSListenerS22S0100000_33, RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        SeekBarThumbPreviewPresenter seekBarThumbPreviewPresenter = (SeekBarThumbPreviewPresenter) aSListenerS22S0100000_33.l0;
        seekBarThumbPreviewPresenter.LJIJJLI += i;
        if (seekBarThumbPreviewPresenter.LJIL != 0) {
            int progress = seekBarThumbPreviewPresenter.LIZJ.LIZ.getProgress();
            SeekBarThumbPreviewPresenter seekBarThumbPreviewPresenter2 = (SeekBarThumbPreviewPresenter) aSListenerS22S0100000_33.l0;
            float fLIZLLL = seekBarThumbPreviewPresenter2.LJIJJLI / seekBarThumbPreviewPresenter2.LIZLLL();
            ((SeekBarThumbPreviewPresenter) aSListenerS22S0100000_33.l0).LJIIIIZZ(fLIZLLL);
            C1366200lXz c1366200lXz = ((SeekBarThumbPreviewPresenter) aSListenerS22S0100000_33.l0).LJI;
            if (c1366200lXz != null) {
                int i5 = (int) (fLIZLLL * 10000);
                Iterator<C1366210lY0> it = c1366200lXz.LJFF.iterator();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                while (it.hasNext()) {
                    C1366210lY0 next = it.next();
                    int i9 = i7 + 1;
                    if (i7 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C1366210lY0 c1366210lY0 = next;
                    int i10 = c1366210lY0.LIZJ;
                    if (progress >= i10 && (progress < (i4 = c1366210lY0.LIZLLL) || i4 == c1366200lXz.LIZJ)) {
                        i6 = i7;
                    }
                    if (i5 >= i10 && (i5 < (i3 = c1366210lY0.LIZLLL) || i3 == c1366200lXz.LIZJ)) {
                        i8 = i7;
                    }
                    i7 = i9;
                }
                if (i6 != i8) {
                    ((SeekBarThumbPreviewPresenter) aSListenerS22S0100000_33.l0).LIZJ.LIZ.performHapticFeedback(3);
                }
            }
        }
    }

    public static final void onScrolled$8(ASListenerS22S0100000_33 aSListenerS22S0100000_33, RecyclerView recyclerView, int i, int i2) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        C1671470tUM c1671470tUM;
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        FeedPauseModeThumbPresenter feedPauseModeThumbPresenter = (FeedPauseModeThumbPresenter) aSListenerS22S0100000_33.l0;
        int i3 = feedPauseModeThumbPresenter.LJIILIIL + i;
        feedPauseModeThumbPresenter.LJIILIIL = i3;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(((i3 * 1.0f) / FeedPauseModeThumbPresenter.LJJII) + 0.5f);
        RecyclerView recyclerView2 = feedPauseModeThumbPresenter.LJII;
        Bitmap bitmap2 = null;
        if (recyclerView2 != null) {
            viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(iRoundToInt);
        } else {
            viewHolderFindViewHolderForAdapterPosition = null;
        }
        if ((viewHolderFindViewHolderForAdapterPosition instanceof C1671470tUM) && (c1671470tUM = (C1671470tUM) viewHolderFindViewHolderForAdapterPosition) != null) {
            Drawable drawable = c1671470tUM.a.getDrawable();
            if ((drawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable) != null && (bitmap = bitmapDrawable.getBitmap()) != null && !bitmap.isRecycled()) {
                Bitmap bitmap3 = feedPauseModeThumbPresenter.LJIIIZ;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                }
                Bitmap bitmapCopy = bitmap.copy(bitmap.getConfig(), bitmap.isMutable());
                if (bitmapCopy != null) {
                    RoundImageView roundImageView = feedPauseModeThumbPresenter.LJIIIIZZ;
                    if (roundImageView != null) {
                        roundImageView.setImageBitmap(bitmapCopy);
                    }
                    RoundImageView roundImageView2 = feedPauseModeThumbPresenter.LJIIIIZZ;
                    if (roundImageView2 != null) {
                        roundImageView2.setVisibility(0);
                    }
                    bitmap2 = bitmapCopy;
                }
                feedPauseModeThumbPresenter.LJIIIZ = bitmap2;
            }
        }
        FeedPauseModeThumbPresenter feedPauseModeThumbPresenter2 = (FeedPauseModeThumbPresenter) aSListenerS22S0100000_33.l0;
        if (feedPauseModeThumbPresenter2.LJIILJJIL != 0) {
            feedPauseModeThumbPresenter2.LJIIJ(feedPauseModeThumbPresenter2.LJIILIIL / (feedPauseModeThumbPresenter2.LJIILL * r3));
        }
    }

    public static final void onScrolled$2(ASListenerS22S0100000_33 aSListenerS22S0100000_33, RecyclerView recyclerView, int i, int i2) {
        int i3;
        boolean z;
        C10XR c10xr;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        final C1044690dBQ c1044690dBQ = (C1044690dBQ) aSListenerS22S0100000_33.l0;
        if (c1044690dBQ.LIZJ != null && !c1044690dBQ.LJ) {
            C10XR c10xr2 = c1044690dBQ.LIZ;
            if (c10xr2 != null) {
                Intrinsics.checkNotNull(c10xr2);
                if (!c10xr2.isShowing()) {
                    return;
                }
            }
            int[] iArr = new int[2];
            View view = c1044690dBQ.LIZJ;
            Intrinsics.checkNotNull(view);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            int i4 = iArr[1];
            RecyclerView recyclerView2 = c1044690dBQ.LIZLLL;
            if (recyclerView2 != null) {
                int[] iArr2 = new int[2];
                Intrinsics.checkNotNull(recyclerView2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(recyclerView2, iArr2);
                i3 = iArr2[1];
            } else {
                i3 = 0;
            }
            int screenHeight = (int) (UIUtils.getScreenHeight(c1044690dBQ.LIZIZ) - UIUtils.dip2Px(c1044690dBQ.LIZIZ, 100.0f));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("top = ");
            sb.append(i3);
            sb.append(", bottom = ");
            sb.append(screenHeight);
            sb.append(", loc = ");
            sb.append(i4);
            sb.append(", isInArea = ");
            int i5 = i3 + 1;
            if (i5 <= i4 && i4 < screenHeight) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            StringBuilderCache.release(sb);
            if (i5 > i4 || i4 >= screenHeight) {
                C10XR c10xr3 = c1044690dBQ.LIZ;
                if (c10xr3 == null) {
                    return;
                }
                Intrinsics.checkNotNull(c10xr3);
                if (!c10xr3.isShowing()) {
                    return;
                }
                C10XR c10xr4 = c1044690dBQ.LIZ;
                if (c10xr4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c10xr4);
                }
                c1044690dBQ.LJ = true;
            }
            if (c1044690dBQ.LIZ == null && c1044690dBQ.LIZIZ != null) {
                final String curUserId = AccountProxyService.userService().getCurUserId();
                TextView textView = new TextView(c1044690dBQ.LIZIZ);
                textView.setGravity(17);
                textView.setText(R.string.__res_0x7f110938);
                Activity activity = c1044690dBQ.LIZIZ;
                Intrinsics.checkNotNull(activity);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.ConstTextInverse));
                Activity activity2 = c1044690dBQ.LIZIZ;
                Intrinsics.checkNotNull(activity2);
                C1668590tPi c1668590tPi = new C1668590tPi(activity2);
                c1668590tPi.LJII = 5000L;
                c1668590tPi.LJ = false;
                c1668590tPi.LJIIZILJ = true;
                c1668590tPi.LJFF = 0;
                c1668590tPi.LJI = 0;
                c1668590tPi.LJIIIIZZ = false;
                c1668590tPi.LJIIIZ = textView;
                c1668590tPi.LJJIFFI = UnitUtils.dp2px(8.0d);
                Activity activity3 = c1044690dBQ.LIZIZ;
                Intrinsics.checkNotNull(activity3);
                c1668590tPi.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity3, R.color.__res_0x7f0601d2);
                c1668590tPi.LJIJI = false;
                c1668590tPi.LJIILLIIL = new InterfaceC1070660drJ() { // from class: X.0d7q
                    @Override // X.InterfaceC1070660drJ
                    public final void bubbleShow() {
                        Keva keva = C1044690dBQ.LJII;
                        String str = curUserId;
                        Keva keva2 = C1044690dBQ.LJII;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("COMMENT_BURY_GUIDE_HAS_SHOWN");
                        sb2.append(str);
                        keva2.storeBoolean(StringBuilderCache.release(sb2), true);
                    }
                };
                c1668590tPi.LJIILL = new InterfaceC1365760lXH() { // from class: X.0tPh
                    @Override // X.InterfaceC1365760lXH
                    public final void bubbleDismiss() {
                        c1044690dBQ.LJ = true;
                    }
                };
                c1044690dBQ.LIZ = new C10XR(c1668590tPi);
            }
            View view2 = c1044690dBQ.LIZJ;
            if (view2 == null || (c10xr = c1044690dBQ.LIZ) == null) {
                return;
            }
            Intrinsics.checkNotNull(view2);
            C10XR c10xr5 = c1044690dBQ.LIZ;
            Intrinsics.checkNotNull(c10xr5);
            int iLJI = c10xr5.LJI();
            View view3 = c1044690dBQ.LIZJ;
            Intrinsics.checkNotNull(view3);
            double d = 4;
            c10xr.update(view2, -((iLJI - view3.getWidth()) + UnitUtils.dp2px(d)), -UnitUtils.dp2px(d), -1, -1);
        }
    }

    public static final void onScrolled$6(ASListenerS22S0100000_33 aSListenerS22S0100000_33, RecyclerView recyclerView, int i, int i2) {
        ScrollDirection scrollDirection;
        C1355300lGP c1355300lGP;
        CompilationFlow compilationFlowFV;
        C1699630uDm c1699630uDmFl1;
        String str;
        TreeSet treeSet;
        C094X c094x;
        RecyclerView.LayoutManager layoutManager;
        int iFindFirstVisibleItemPosition;
        RecyclerView.Adapter adapter;
        AbstractC1698840uCV abstractC1698840uCV;
        long j;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        CompilationListFragment compilationListFragment = (CompilationListFragment) aSListenerS22S0100000_33.l0;
        if (i2 > 0) {
            scrollDirection = ScrollDirection.DOWN;
        } else {
            scrollDirection = ScrollDirection.UP;
        }
        compilationListFragment.getClass();
        Intrinsics.checkNotNullParameter(scrollDirection, "<set-?>");
        compilationListFragment.q = scrollDirection;
        SegmentPresenter segmentPresenterHV = ((CompilationListFragment) aSListenerS22S0100000_33.l0).HV();
        if (segmentPresenterHV != null) {
            segmentPresenterHV.LIZLLL();
        }
        RecTabPresenter recTabPresenterGV = ((CompilationListFragment) aSListenerS22S0100000_33.l0).GV();
        C094W c094w = null;
        if (recTabPresenterGV != null && recTabPresenterGV.LJIIIZ != 0 && recTabPresenterGV.LJFF()) {
            RecyclerView recyclerViewLIZLLL = recTabPresenterGV.LIZLLL();
            if (recyclerViewLIZLLL != null) {
                layoutManager = recyclerViewLIZLLL.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            } else {
                iFindFirstVisibleItemPosition = -1;
            }
            if (iFindFirstVisibleItemPosition >= recTabPresenterGV.LIZJ.j) {
                CompilationTabView compilationTabViewLJ = recTabPresenterGV.LJ();
                if (compilationTabViewLJ != null) {
                    compilationTabViewLJ.LIZ(1, 2);
                }
                Function1<? super Integer, Unit> function1 = recTabPresenterGV.LIZIZ.LJIIL;
                if (function1 != null) {
                    function1.invoke(1);
                }
            } else {
                CompilationTabView compilationTabViewLJ2 = recTabPresenterGV.LJ();
                if (compilationTabViewLJ2 != null) {
                    compilationTabViewLJ2.LIZ(0, 2);
                }
                Function1<? super Integer, Unit> function12 = recTabPresenterGV.LIZIZ.LJIIL;
                if (function12 != null) {
                    function12.invoke(0);
                }
                RecyclerView recyclerViewLIZLLL2 = recTabPresenterGV.LIZLLL();
                if (recyclerViewLIZLLL2 != null) {
                    adapter = recyclerViewLIZLLL2.getAdapter();
                } else {
                    adapter = null;
                }
                if ((adapter instanceof C1699790uE2) && (abstractC1698840uCV = (AbstractC1698840uCV) adapter) != null) {
                    Aweme awemeLLLLZIL = abstractC1698840uCV.LLLLZIL(iFindFirstVisibleItemPosition);
                    if (awemeLLLLZIL != null && (mixInfo = awemeLLLLZIL.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null) {
                        j = mixStatisStruct.currentEpisode;
                    } else {
                        j = 0;
                    }
                    recTabPresenterGV.LJIIJ = j;
                }
            }
        }
        if (C1696130u88.LIZ && (c1355300lGP = (C1355300lGP) ((CompilationListFragment) aSListenerS22S0100000_33.l0).u.getValue()) != null && !c1355300lGP.c && (compilationFlowFV = ((CompilationListFragment) aSListenerS22S0100000_33.l0).FV()) != null && (c1699630uDmFl1 = compilationFlowFV.Fl1()) != null && (str = c1699630uDmFl1.LIZ) != null && (treeSet = (TreeSet) ((LinkedHashMap) CompilationFlow.f11291J).get(str)) != null && !treeSet.isEmpty()) {
            SegmentPresenter segmentPresenterHV2 = ((CompilationListFragment) aSListenerS22S0100000_33.l0).HV();
            if (segmentPresenterHV2.LJIIJJI && (c094x = segmentPresenterHV2.LJIIIIZZ) != null) {
                c094w = (C094W) ((ArrayList) segmentPresenterHV2.LJIIJ).get(c094x.c);
            }
            if (c094w == null) {
                C1355300lGP c1355300lGP2 = (C1355300lGP) ((CompilationListFragment) aSListenerS22S0100000_33.l0).u.getValue();
                if (c1355300lGP2 != null) {
                    c1355300lGP2.c = true;
                }
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), ((CompilationListFragment) aSListenerS22S0100000_33.l0).getString(R.string.__res_0x7f115d64), null, null, 0, false, null, false, 252, null);
            } else {
                long j2 = c094w.LIZIZ;
                long j3 = c094w.LIZJ;
                CompilationListFragment compilationListFragment2 = (CompilationListFragment) aSListenerS22S0100000_33.l0;
                Iterator it = treeSet.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    long jLongValue = ((Number) it.next()).longValue();
                    if (j2 <= jLongValue && jLongValue <= j3) {
                        C1355300lGP c1355300lGP3 = (C1355300lGP) compilationListFragment2.u.getValue();
                        if (c1355300lGP3 != null) {
                            c1355300lGP3.c = true;
                        }
                        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), compilationListFragment2.getString(R.string.__res_0x7f115d64), null, null, 0, false, null, false, 252, null);
                    }
                }
            }
            ((CompilationListFragment) aSListenerS22S0100000_33.l0).EV().LLLLLIL(((CompilationListFragment) aSListenerS22S0100000_33.l0).getString(R.string.__res_0x7f115d5f));
        }
    }
}
