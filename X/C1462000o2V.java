package X;

import android.animation.ObjectAnimator;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.broadcastgame.openplatform.behavior.ToolbarInteractPlayControlBehavior;
import com.bytedance.android.live.profit.miniplay.SupportLiveScene;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Arrays;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o2V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462000o2V implements InterfaceC1461990o2U, C07VH {
    public final C1464610o6i a;
    public final C1461840o2F b;
    public final C1462060o2b c;
    public List<C1462040o2Z> d;
    public final C078V e;
    public final ToolbarInteractPlayControlBehavior f;
    public final CompositeDisposable g;
    public final SparseArray<String> h;

    @Override // X.C07VH
    public final void onStop() {
        this.e.LJFF(this.f, ToolbarButton.INTERACT_PLAY);
        C1462060o2b c1462060o2b = this.c;
        c1462060o2b.LIZ = false;
        c1462060o2b.LIZIZ = false;
        LIZLLL(c1462060o2b);
        LIZJ(this.c);
        this.g.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        boolean z;
        List<C1462040o2Z> listListOf;
        String str;
        boolean z2 = false;
        if (!this.a.LJII.LJIIL.contains(Integer.valueOf(SupportLiveScene.VIDEO_CHAT_ROOM.getValue())) && !this.a.LJII.LJIIL.contains(Integer.valueOf(SupportLiveScene.VIDEO_EQUAL_CHAT_ROOM.getValue()))) {
            z = false;
        } else {
            z = true;
        }
        int i = C1462020o2X.LIZ[this.a.LJFF.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    listListOf = CollectionsKt__CollectionsKt.emptyList();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C1462040o2Z(ToolbarButton.BROADCAST_EFFECT, false));
            }
        } else {
            boolean z3 = !z;
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C1462040o2Z[]{new C1462040o2Z(ToolbarButton.PK, true), new C1462040o2Z(ToolbarButton.INTERACTION, z3), new C1462040o2Z(ToolbarButton.INTERACTION_ROOM, z3), new C1462040o2Z(ToolbarButton.BROADCAST_EFFECT, false)});
        }
        this.d = listListOf;
        ToolbarInteractPlayControlBehavior toolbarInteractPlayControlBehavior = this.f;
        if (this.b.Zk1().getValue() == XplayScene.RevenueLink) {
            z2 = true;
        }
        toolbarInteractPlayControlBehavior.e = z2;
        ToolbarInteractPlayControlBehavior toolbarInteractPlayControlBehavior2 = this.f;
        C1465740o8X c1465740o8X = this.a.LJIIIZ;
        if (c1465740o8X != null) {
            str = c1465740o8X.LIZ;
        } else {
            str = null;
        }
        toolbarInteractPlayControlBehavior2.f = str;
        this.e.LIZJ(this.f, ToolbarButton.INTERACT_PLAY);
        C1462060o2b c1462060o2b = this.c;
        c1462060o2b.LIZ = true;
        LIZLLL(c1462060o2b);
        LIZJ(this.c);
    }

    @Override // X.InterfaceC1461990o2U
    public final void LIZ(boolean z) {
        C1462060o2b c1462060o2b = this.c;
        c1462060o2b.LIZIZ = z;
        LIZLLL(c1462060o2b);
        LIZJ(this.c);
    }

    public final String LIZIZ(int i) {
        String str = this.h.get(i);
        if (str != null) {
            return str;
        }
        String strLJJIII = C1621630sBy.LJJIII(i);
        this.h.put(i, strLJJIII);
        Intrinsics.checkNotNull(strLJJIII);
        return strLJJIII;
    }

    public final void LIZJ(C1462060o2b c1462060o2b) {
        if (c1462060o2b.LIZIZ) {
            this.f.LIZIZ();
            return;
        }
        ToolbarInteractPlayControlBehavior toolbarInteractPlayControlBehavior = this.f;
        ObjectAnimator objectAnimator = toolbarInteractPlayControlBehavior.c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        toolbarInteractPlayControlBehavior.c = null;
        toolbarInteractPlayControlBehavior.d.clear();
    }

    public final void LIZLLL(C1462060o2b c1462060o2b) {
        String strLIZIZ;
        boolean z;
        String titleStr;
        for (C1462040o2Z c1462040o2Z : this.d) {
            if (c1462060o2b.LIZIZ && c1462040o2Z.LIZJ) {
                strLIZIZ = LIZIZ(R.string.__res_0x7f11b3c4);
                z = false;
            } else {
                strLIZIZ = "";
                z = true;
                if (c1462060o2b.LIZ && c1462040o2Z.LIZIZ) {
                    strLIZIZ = LIZIZ(R.string.__res_0x7f11b3c6);
                    z = false;
                }
            }
            if (c1462040o2Z.LIZJ && c1462040o2Z.LIZIZ) {
                if (TextUtils.isEmpty(c1462040o2Z.LIZ.getTitleStr())) {
                    int i = C1462020o2X.LIZIZ[c1462040o2Z.LIZ.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            titleStr = "此功能";
                        } else {
                            titleStr = LIZIZ(R.string.__res_0x7f11a292);
                        }
                    } else {
                        titleStr = LIZIZ(R.string.__res_0x7f11a354);
                    }
                } else {
                    titleStr = c1462040o2Z.LIZ.getTitleStr();
                }
                strLIZIZ = String.format(LIZIZ(R.string.__res_0x7f11b3c5), Arrays.copyOf(new Object[]{titleStr}, 1));
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "format(...)");
            }
            if (z) {
                this.e.LJI(c1462040o2Z.LIZ.extended());
            } else {
                this.e.LJIIIZ(c1462040o2Z.LIZ.extended(), strLIZIZ);
            }
        }
    }

    public C1462000o2V(C1464610o6i newEnv, C1461840o2F xplayInternalContext) {
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        Intrinsics.checkNotNullParameter(xplayInternalContext, "xplayInternalContext");
        this.a = newEnv;
        this.b = xplayInternalContext;
        this.c = new C1462060o2b();
        this.d = CollectionsKt__CollectionsKt.emptyList();
        C078V c078vLJFF = C1673506aA.LJFF();
        Intrinsics.checkNotNullExpressionValue(c078vLJFF, "unfolded(...)");
        this.e = c078vLJFF;
        this.f = new ToolbarInteractPlayControlBehavior();
        this.g = new CompositeDisposable();
        this.h = new SparseArray<>();
    }
}
