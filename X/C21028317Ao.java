package X;

import Y.AObjectS0S0601000_43;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revlink.impl.pk.feedview.frame.ModeType;
import com.bytedance.android.livesdk.link.model.IBattleSkinConfig;
import com.bytedance.android.livesdk.link.model.IBattleTitleConfig;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.IBreakthroughConfig;
import com.bytedance.android.livesdk.link.model.IBreakthroughInfo;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21028317Ao implements C04QO {
    public C17B2 LIZ;
    public C17AW LIZIZ;
    public Long LIZJ;
    public ModeType LIZLLL;
    public AbstractC21034217Cv LJ;
    public IBattleUserInfo LJFF;
    public Integer LJI;
    public Integer LJII;
    public IBattleTitleConfig LJIIIIZZ;
    public C21032717Cg LJIIIZ;
    public IVoteSetting LJIIJ;
    public AbstractC20962916ts LJIIJJI;
    public String LJIIL;
    public IBreakthroughConfig LJIILIIL;
    public IBreakthroughInfo LJIILJJIL;
    public List<? extends InterfaceC20899116ja> LJIILL;
    public C21030017Bf LJIILLIIL;
    public final MutableLiveData<C17C4> LJIIZILJ = new MutableLiveData<>();
    public Long LJIJ;
    public C17MI LJIJI;
    public boolean LJIJJ;
    public Function0<Unit> LJIJJLI;

    @Override // X.C04QO
    public final Function0<Unit> LIZ() {
        return this.LJIJJLI;
    }

    public final void LJ() {
        FrameLayout frameLayout;
        if (this.LIZLLL == ModeType.BreakThough) {
            C17AW c17aw = this.LIZIZ;
            if (c17aw != null) {
                frameLayout = c17aw.LIZLLL;
            } else {
                frameLayout = null;
            }
            C17B2 c17b2 = this.LIZ;
            if (c17b2 != null) {
                c17b2.LIZLLL(frameLayout);
            }
        }
    }

    public final InterfaceC20910516lQ LIZIZ() {
        AbstractC21034217Cv abstractC21034217Cv = this.LJ;
        if (abstractC21034217Cv instanceof C17D3) {
            Intrinsics.checkNotNull(abstractC21034217Cv, "null cannot be cast to non-null type com.bytedance.android.live.revlink.impl.pk.feedview.machine.FeedPkState.PK");
            C17CU c17cu = ((C17D3) abstractC21034217Cv).LIZJ;
            if (c17cu == null) {
                return null;
            }
            return c17cu.LIZLLL;
        }
        if (!(abstractC21034217Cv instanceof C17D2)) {
            return null;
        }
        Intrinsics.checkNotNull(abstractC21034217Cv, "null cannot be cast to non-null type com.bytedance.android.live.revlink.impl.pk.feedview.machine.FeedPkState.PENAL");
        C17BP c17bp = ((C17D2) abstractC21034217Cv).LIZJ;
        if (c17bp == null) {
            return null;
        }
        return c17bp.LIZJ;
    }

    public final IBattleSkinConfig LIZJ() {
        AbstractC21034217Cv abstractC21034217Cv = this.LJ;
        if (abstractC21034217Cv instanceof C17D3) {
            Intrinsics.checkNotNull(abstractC21034217Cv, "null cannot be cast to non-null type com.bytedance.android.live.revlink.impl.pk.feedview.machine.FeedPkState.PK");
            C17CU c17cu = ((C17D3) abstractC21034217Cv).LIZJ;
            if (c17cu == null) {
                return null;
            }
            return c17cu.LJ;
        }
        if (!(abstractC21034217Cv instanceof C17D2)) {
            return null;
        }
        Intrinsics.checkNotNull(abstractC21034217Cv, "null cannot be cast to non-null type com.bytedance.android.live.revlink.impl.pk.feedview.machine.FeedPkState.PENAL");
        C17BP c17bp = ((C17D2) abstractC21034217Cv).LIZJ;
        if (c17bp == null) {
            return null;
        }
        return c17bp.LIZLLL;
    }

    public final int LIZLLL() {
        AbstractC21034217Cv abstractC21034217Cv = this.LJ;
        if (abstractC21034217Cv instanceof C17D3) {
            Intrinsics.checkNotNull(abstractC21034217Cv, "null cannot be cast to non-null type com.bytedance.android.live.revlink.impl.pk.feedview.machine.FeedPkState.PK");
            C17CU c17cu = ((C17D3) abstractC21034217Cv).LIZJ;
            if (c17cu == null) {
                return 0;
            }
            return c17cu.LJFF;
        }
        if (!(abstractC21034217Cv instanceof C17D2)) {
            return 0;
        }
        Intrinsics.checkNotNull(abstractC21034217Cv, "null cannot be cast to non-null type com.bytedance.android.live.revlink.impl.pk.feedview.machine.FeedPkState.PENAL");
        C17BP c17bp = ((C17D2) abstractC21034217Cv).LIZJ;
        if (c17bp == null) {
            return 0;
        }
        return c17bp.LJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI() {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21028317Ao.LJI():void");
    }

    public final void LJFF(int i) {
        String str;
        C172A c172a;
        C17NE<?> c17neM8;
        Integer num = this.LJI;
        IBattleTitleConfig iBattleTitleConfig = this.LJIIIIZZ;
        IBreakthroughConfig iBreakthroughConfig = this.LJIILIIL;
        IBreakthroughInfo iBreakthroughInfo = this.LJIILJJIL;
        List<? extends InterfaceC20899116ja> list = this.LJIILL;
        C17AW c17aw = this.LIZIZ;
        if (c17aw != null) {
            AObjectS0S0601000_43 aObjectS0S0601000_43 = new AObjectS0S0601000_43(this, i, iBreakthroughConfig, iBreakthroughInfo, list, iBattleTitleConfig, num, 0);
            C21027417Af c21027417Af = c17aw.LJFF;
            if (c21027417Af != null) {
                AbstractC21034217Cv abstractC21034217Cv = c21027417Af.LIZIZ;
                aObjectS0S0601000_43.invoke(c21027417Af);
                AbstractC21034217Cv abstractC21034217Cv2 = c21027417Af.LIZIZ;
                String str2 = null;
                if (abstractC21034217Cv != null) {
                    str = abstractC21034217Cv.LIZ;
                } else {
                    str = null;
                }
                if (abstractC21034217Cv2 != null) {
                    str2 = abstractC21034217Cv2.LIZ;
                }
                if (!Intrinsics.areEqual(str, str2) && c17aw.LJIIIIZZ && (c172a = c17aw.LJIIIZ) != null) {
                    ViewGroup viewGroup = c172a.LIZ;
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                    }
                    C17MI c17mi = c172a.LIZJ;
                    if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
                        c17neM8.load();
                    }
                    C17AU c17au = c172a.LIZIZ;
                    if (c17au != null) {
                        c17au.LIZ();
                    }
                }
            }
        }
    }
}
