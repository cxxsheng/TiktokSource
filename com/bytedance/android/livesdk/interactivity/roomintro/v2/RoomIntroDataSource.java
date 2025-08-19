package com.bytedance.android.livesdk.interactivity.roomintro.v2;

import X.AbstractC1443570nYm;
import X.C1442240nWd;
import X.C1442270nWg;
import X.C1442310nWk;
import X.C1442420nWv;
import X.C1443580nYn;
import X.C268420AXd;
import X.C920310Zwo;
import android.text.Editable;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.livesdk.interactivity.api.roomintro.api.IntroGuideButton;
import com.bytedance.android.livesdk.interactivity.api.roomintro.api.LabelGroup;
import com.bytedance.android.livesdk.widget.TextCorrectionEditText;
import com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel;
import com.bytedance.common.utility.UIUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class RoomIntroDataSource {
    public static final /* synthetic */ int LJJ = 0;
    public final C920310Zwo LIZ;
    public final C268420AXd LIZIZ;
    public final List<LabelGroup> LIZJ;
    public final List<RoomIntroLabel> LIZLLL;
    public final List<IntroGuideButton> LJ;
    public final PropertyOwner<List<RoomIntroLabel>> LJFF;
    public final PropertyOwner<Integer> LJI;
    public final PropertyOwner<Boolean> LJII;
    public final PropertyOwner<Boolean> LJIIIIZZ;
    public final PropertyOwner<C1442240nWd> LJIIIZ;
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(402));
    public final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(401));
    public C1442420nWv LJIIL;
    public final PropertyOwner<AbstractC1443570nYm<Unit>> LJIILIIL;
    public final PropertyOwner<AbstractC1443570nYm<Integer>> LJIILJJIL;
    public final PropertyOwner LJIILL;
    public final PropertyOwner LJIILLIIL;
    public final PropertyOwner<Unit> LJIIZILJ;
    public final PropertyOwner LJIJ;
    public final PropertyOwner LJIJI;
    public final PropertyOwner LJIJJ;
    public final PropertyOwner LJIJJLI;
    public final PropertyOwner LJIL;

    public final C1442270nWg LIZ() {
        Object value = this.LJIIJJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C1442270nWg) value;
    }

    public final C1442310nWk LIZIZ() {
        Object value = this.LJIIJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C1442310nWk) value;
    }

    public final String LIZJ() {
        Editable text;
        C1442420nWv c1442420nWv = this.LJIIL;
        if (c1442420nWv == null) {
            return null;
        }
        if (UIUtils.isViewVisible(c1442420nWv.LIZIZ)) {
            TextCorrectionEditText textCorrectionEditText = c1442420nWv.LIZIZ;
            if (textCorrectionEditText == null || (text = textCorrectionEditText.getText()) == null) {
                return null;
            }
            return text.toString();
        }
        return c1442420nWv.LJ;
    }

    public RoomIntroDataSource(C920310Zwo c920310Zwo, C268420AXd c268420AXd, List list, List list2, List list3, PropertyOwner propertyOwner, PropertyOwner propertyOwner2, PropertyOwner propertyOwner3, PropertyOwner propertyOwner4, PropertyOwner propertyOwner5) {
        this.LIZ = c920310Zwo;
        this.LIZIZ = c268420AXd;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = list3;
        this.LJFF = propertyOwner;
        this.LJI = propertyOwner2;
        this.LJII = propertyOwner3;
        this.LJIIIIZZ = propertyOwner4;
        this.LJIIIZ = propertyOwner5;
        C1443580nYn c1443580nYn = C1443580nYn.LIZ;
        this.LJIILIIL = new PropertyOwner<>(c1443580nYn);
        PropertyOwner<AbstractC1443570nYm<Integer>> propertyOwner6 = new PropertyOwner<>(c1443580nYn);
        this.LJIILJJIL = propertyOwner6;
        this.LJIILL = propertyOwner6;
        this.LJIILLIIL = propertyOwner;
        PropertyOwner<Unit> propertyOwner7 = new PropertyOwner<>(Unit.INSTANCE);
        this.LJIIZILJ = propertyOwner7;
        this.LJIJ = propertyOwner7;
        this.LJIJI = propertyOwner2;
        this.LJIJJ = propertyOwner3 == null ? null : propertyOwner3;
        this.LJIJJLI = propertyOwner4 == null ? null : propertyOwner4;
        this.LJIL = propertyOwner5 == null ? null : propertyOwner5;
    }
}
