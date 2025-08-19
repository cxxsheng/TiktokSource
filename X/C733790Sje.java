package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sje, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733790Sje {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZLLL(BubbleItemType[] types) {
        AFLambdaS315S0000000_17 needShowShakeAnim = AFLambdaS315S0000000_17.get$arr$(30);
        Intrinsics.checkNotNullParameter(types, "types");
        Intrinsics.checkNotNullParameter(needShowShakeAnim, "needShowShakeAnim");
        ArrayList arrayList = new ArrayList();
        for (BubbleItemType bubbleItemType : types) {
            arrayList.add(LIZ(bubbleItemType, needShowShakeAnim));
        }
        return arrayList;
    }

    public static List LIZIZ(List types, Function0 needShowShakeAnim) {
        Intrinsics.checkNotNullParameter(types, "types");
        Intrinsics.checkNotNullParameter(needShowShakeAnim, "needShowShakeAnim");
        ArrayList arrayList = new ArrayList();
        Iterator it = types.iterator();
        while (it.hasNext()) {
            arrayList.add(LIZ((BubbleItemType) it.next(), needShowShakeAnim));
        }
        return arrayList;
    }

    public static InterfaceC735680Smh LIZ(BubbleItemType bubbleItemType, final Function0 function0) {
        switch (C0SZG.LIZ[bubbleItemType.ordinal()]) {
            case 1:
                return new C733840Sjj();
            case 2:
                return new InterfaceC735680Smh(function0) { // from class: X.0Sjf
                    public final Function0<Boolean> LIZ;

                    @Override // X.InterfaceC735680Smh
                    public final int LIZ() {
                        return R.drawable.__res_0x7f081c95;
                    }

                    @Override // X.InterfaceC735680Smh
                    public final int LIZIZ() {
                        return R.string.__res_0x7f1120f6;
                    }

                    @Override // X.InterfaceC735680Smh
                    public final BubbleItemType getItemType() {
                        return BubbleItemType.READ_TEXT;
                    }

                    @Override // X.InterfaceC735680Smh
                    public final boolean LIZJ() {
                        return this.LIZ.invoke().booleanValue();
                    }

                    {
                        Intrinsics.checkNotNullParameter(function0, "needShowShakeAnim");
                        this.LIZ = function0;
                    }
                };
            case 3:
                return new InterfaceC735680Smh() { // from class: X.0Sji
                    @Override // X.InterfaceC735680Smh
                    public final int LIZ() {
                        return R.drawable.__res_0x7f08061c;
                    }

                    @Override // X.InterfaceC735680Smh
                    public final int LIZIZ() {
                        return R.string.__res_0x7f1120cb;
                    }

                    @Override // X.InterfaceC735680Smh
                    public final boolean LIZJ() {
                        return false;
                    }

                    @Override // X.InterfaceC735680Smh
                    public final BubbleItemType getItemType() {
                        return BubbleItemType.SET_TIME_RANGE;
                    }
                };
            case 4:
                return new C733700SjV();
            case 5:
                return new InterfaceC735680Smh() { // from class: X.0Sjg
                    @Override // X.InterfaceC735680Smh
                    public final int LIZ() {
                        return R.drawable.__res_0x7f080617;
                    }

                    @Override // X.InterfaceC735680Smh
                    public final int LIZIZ() {
                        return R.string.__res_0x7f1120dd;
                    }

                    @Override // X.InterfaceC735680Smh
                    public final boolean LIZJ() {
                        return false;
                    }

                    @Override // X.InterfaceC735680Smh
                    public final BubbleItemType getItemType() {
                        return BubbleItemType.PIN;
                    }
                };
            case 6:
                return new InterfaceC735680Smh() { // from class: X.0Sjh
                    @Override // X.InterfaceC735680Smh
                    public final int LIZ() {
                        return R.drawable.__res_0x7f080619;
                    }

                    @Override // X.InterfaceC735680Smh
                    public final int LIZIZ() {
                        return R.string.__res_0x7f1120e0;
                    }

                    @Override // X.InterfaceC735680Smh
                    public final boolean LIZJ() {
                        return false;
                    }

                    @Override // X.InterfaceC735680Smh
                    public final BubbleItemType getItemType() {
                        return BubbleItemType.PLAY_VIDEO;
                    }
                };
            case 7:
                return new C733710SjW();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
