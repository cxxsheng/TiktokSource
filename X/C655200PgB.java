package X;

import X.InterfaceC654820PfZ;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.karaokestation.model.OrderSongOptionalConfig$6;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS477S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PgB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C655200PgB {
    public final Function0<Unit> LIZ;
    public final Function3<View, TabLayout, List<InterfaceC654820PfZ>, Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function3<Integer, List<? extends InterfaceC654820PfZ>, TabLayout, Unit> LJ;
    public final Function3<Integer, HSImageView, List<? extends InterfaceC654820PfZ>, Unit> LJFF;
    public final Function5<HSImageView, Function0<Unit>, FragmentActivity, List<? extends InterfaceC654820PfZ>, TabLayout, Unit> LJI;
    public final Integer LJII;
    public final Integer LJIIIIZZ;
    public final boolean LJIIIZ;
    public final Function1<FrameLayout, Unit> LJIIJ;
    public final Function3<TabLayout, FrameLayout, FrameLayout, Unit> LJIIJJI;
    public final Function0<Boolean> LJIIL;
    public final Function0<Boolean> LJIILIIL;
    public final Function0<Boolean> LJIILJJIL;
    public final Function0<Unit> LJIILL;

    public C655200PgB() {
        this(null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, 65535);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C655200PgB)) {
            return false;
        }
        C655200PgB c655200PgB = (C655200PgB) obj;
        return Intrinsics.areEqual(this.LIZ, c655200PgB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c655200PgB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c655200PgB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c655200PgB.LIZLLL) && Intrinsics.areEqual(this.LJ, c655200PgB.LJ) && Intrinsics.areEqual(this.LJFF, c655200PgB.LJFF) && Intrinsics.areEqual(this.LJI, c655200PgB.LJI) && Intrinsics.areEqual(this.LJII, c655200PgB.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c655200PgB.LJIIIIZZ) && this.LJIIIZ == c655200PgB.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c655200PgB.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c655200PgB.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c655200PgB.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c655200PgB.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c655200PgB.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c655200PgB.LJIILL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Function3<View, TabLayout, List<InterfaceC654820PfZ>, Unit> function3 = this.LIZIZ;
        int iHashCode2 = (((((((((((iHashCode + (function3 == null ? 0 : function3.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        Integer num = this.LJII;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJIIIIZZ;
        int iHashCode4 = (((iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        Function1<FrameLayout, Unit> function1 = this.LJIIJ;
        int iHashCode5 = (iHashCode4 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function3<TabLayout, FrameLayout, FrameLayout, Unit> function32 = this.LJIIJJI;
        return ((((((((iHashCode5 + (function32 != null ? function32.hashCode() : 0)) * 31) + this.LJIIL.hashCode()) * 31) + this.LJIILIIL.hashCode()) * 31) + this.LJIILJJIL.hashCode()) * 31) + this.LJIILL.hashCode();
    }

    public final String toString() {
        return "OrderSongOptionalConfig(postFillCustomTabAction=" + this.LIZ + ", setCartAnimAction=" + this.LIZIZ + ", selectDefaultFirstLevelTabAction=" + this.LIZJ + ", syncOrderedSongListAction=" + this.LIZLLL + ", firstLevelTabPageSelectedAction=" + this.LJ + ", showBusinessEntryIfNeedAction=" + this.LJFF + ", initBusinessEntryAction=" + this.LJI + ", dialogLayoutId=" + this.LJII + ", dialogHeight=" + this.LJIIIIZZ + ", shouldInitTopControlBar=" + this.LJIIIZ + ", initTopControlBarAction=" + this.LJIIJ + ", updateOrderSongDialogTopAreaAction=" + this.LJIIJJI + ", needBackBtn=" + this.LJIIL + ", needDividerLine=" + this.LJIILIIL + ", needTabIndicator=" + this.LJIILJJIL + ", clickBackAction=" + this.LJIILL + ')';
    }

    public C655200PgB(Function0 function0, Function3 function3, Function0 function02, Function0 function03, Function3 function32, Function3 function33, Function5 function5, Integer num, boolean z, Function1 function1, Function3 function34, Function0 function04, Function0 function05, Function0 function06, Function0 function07, int i) {
        Function3 function35 = function3;
        AFLambdaS312S0000000_15 postFillCustomTabAction = function0;
        AFLambdaS312S0000000_15 syncOrderedSongListAction = function03;
        AFLambdaS312S0000000_15 selectDefaultFirstLevelTabAction = function02;
        AFLambdaS477S0000000_15 showBusinessEntryIfNeedAction = function33;
        AFLambdaS477S0000000_15 firstLevelTabPageSelectedAction = function32;
        Integer num2 = num;
        Function5 initBusinessEntryAction = function5;
        Function1 function12 = function1;
        boolean z2 = z;
        AFLambdaS312S0000000_15 needBackBtn = function04;
        Function3 function36 = function34;
        AFLambdaS312S0000000_15 needTabIndicator = function06;
        AFLambdaS312S0000000_15 needDividerLine = function05;
        AFLambdaS312S0000000_15 clickBackAction = function07;
        postFillCustomTabAction = (i & 1) != 0 ? AFLambdaS312S0000000_15.get$arr$(45) : postFillCustomTabAction;
        function35 = (i & 2) != 0 ? null : function35;
        selectDefaultFirstLevelTabAction = (i & 4) != 0 ? AFLambdaS312S0000000_15.get$arr$(46) : selectDefaultFirstLevelTabAction;
        syncOrderedSongListAction = (i & 8) != 0 ? AFLambdaS312S0000000_15.get$arr$(47) : syncOrderedSongListAction;
        firstLevelTabPageSelectedAction = (i & 16) != 0 ? AFLambdaS477S0000000_15.get$arr$(0) : firstLevelTabPageSelectedAction;
        showBusinessEntryIfNeedAction = (i & 32) != 0 ? AFLambdaS477S0000000_15.get$arr$(1) : showBusinessEntryIfNeedAction;
        initBusinessEntryAction = (i & 64) != 0 ? (OrderSongOptionalConfig$6) new Function5<HSImageView, Function0<? extends Unit>, FragmentActivity, List<? extends InterfaceC654820PfZ>, TabLayout, Unit>() { // from class: com.bytedance.android.live.ktv.common.karaokestation.model.OrderSongOptionalConfig$6
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(HSImageView hSImageView, Function0<? extends Unit> function08, FragmentActivity fragmentActivity, List<? extends InterfaceC654820PfZ> list, TabLayout tabLayout) {
                List<? extends InterfaceC654820PfZ> firstLevelTabFragmentList = list;
                Intrinsics.checkNotNullParameter(firstLevelTabFragmentList, "firstLevelTabFragmentList");
                return Unit.INSTANCE;
            }
        } : initBusinessEntryAction;
        num2 = (i & 256) != 0 ? null : num2;
        z2 = (i & 512) != 0 ? false : z2;
        function12 = (i & 1024) != 0 ? null : function12;
        function36 = (i & 2048) != 0 ? null : function36;
        needBackBtn = (i & 4096) != 0 ? AFLambdaS312S0000000_15.get$arr$(48) : needBackBtn;
        needDividerLine = (i & 8192) != 0 ? AFLambdaS312S0000000_15.get$arr$(49) : needDividerLine;
        needTabIndicator = (i & 16384) != 0 ? AFLambdaS312S0000000_15.get$arr$(50) : needTabIndicator;
        clickBackAction = (i & 32768) != 0 ? AFLambdaS312S0000000_15.get$arr$(44) : clickBackAction;
        Intrinsics.checkNotNullParameter(postFillCustomTabAction, "postFillCustomTabAction");
        Intrinsics.checkNotNullParameter(selectDefaultFirstLevelTabAction, "selectDefaultFirstLevelTabAction");
        Intrinsics.checkNotNullParameter(syncOrderedSongListAction, "syncOrderedSongListAction");
        Intrinsics.checkNotNullParameter(firstLevelTabPageSelectedAction, "firstLevelTabPageSelectedAction");
        Intrinsics.checkNotNullParameter(showBusinessEntryIfNeedAction, "showBusinessEntryIfNeedAction");
        Intrinsics.checkNotNullParameter(initBusinessEntryAction, "initBusinessEntryAction");
        Intrinsics.checkNotNullParameter(needBackBtn, "needBackBtn");
        Intrinsics.checkNotNullParameter(needDividerLine, "needDividerLine");
        Intrinsics.checkNotNullParameter(needTabIndicator, "needTabIndicator");
        Intrinsics.checkNotNullParameter(clickBackAction, "clickBackAction");
        this.LIZ = postFillCustomTabAction;
        this.LIZIZ = function35;
        this.LIZJ = selectDefaultFirstLevelTabAction;
        this.LIZLLL = syncOrderedSongListAction;
        this.LJ = firstLevelTabPageSelectedAction;
        this.LJFF = showBusinessEntryIfNeedAction;
        this.LJI = initBusinessEntryAction;
        this.LJII = null;
        this.LJIIIIZZ = num2;
        this.LJIIIZ = z2;
        this.LJIIJ = function12;
        this.LJIIJJI = function36;
        this.LJIIL = needBackBtn;
        this.LJIILIIL = needDividerLine;
        this.LJIILJJIL = needTabIndicator;
        this.LJIILL = clickBackAction;
    }
}
