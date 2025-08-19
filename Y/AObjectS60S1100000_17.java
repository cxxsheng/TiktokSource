package Y;

import X.C0SXI;
import X.C0T3F;
import X.C1371370lgK;
import X.C1371380lgL;
import X.C1G59;
import X.C530450KkS;
import X.C712410RqG;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class AObjectS60S1100000_17 implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            default:
                return null;
        }
    }

    public AObjectS60S1100000_17(Function1 function1, int i) {
        this.$t = i;
        this.s0 = "inter-Bold.ttf";
        this.l1 = function1;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Boolean] */
    public static final Object invoke$0(AObjectS60S1100000_17 aObjectS60S1100000_17, Object obj) {
        ((Ref.ObjectRef) aObjectS60S1100000_17.l1).element = Boolean.valueOf(((C712410RqG) obj).LJII().LIZ().LJIIZILJ(aObjectS60S1100000_17.s0));
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, float[]] */
    public static final Object invoke$1(AObjectS60S1100000_17 aObjectS60S1100000_17, Object obj) {
        ((Ref.ObjectRef) aObjectS60S1100000_17.l1).element = ((C712410RqG) obj).LJII().LIZ().LJJIJIIJI(aObjectS60S1100000_17.s0);
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, float[]] */
    public static final Object invoke$11(AObjectS60S1100000_17 aObjectS60S1100000_17, Object obj) {
        ((Ref.ObjectRef) aObjectS60S1100000_17.l1).element = ((C712410RqG) obj).LJII().LIZ().LJIIJ(aObjectS60S1100000_17.s0);
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, float[]] */
    public static final Object invoke$3(AObjectS60S1100000_17 aObjectS60S1100000_17, Object obj) {
        ((Ref.ObjectRef) aObjectS60S1100000_17.l1).element = ((C712410RqG) obj).LJII().LIZ().LJIIJ(aObjectS60S1100000_17.s0);
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, float[]] */
    public static final Object invoke$4(AObjectS60S1100000_17 aObjectS60S1100000_17, Object obj) {
        ((Ref.ObjectRef) aObjectS60S1100000_17.l1).element = ((C712410RqG) obj).LJII().LIZ().LJIIJ(aObjectS60S1100000_17.s0);
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, float[]] */
    public static final Object invoke$7(AObjectS60S1100000_17 aObjectS60S1100000_17, Object obj) {
        ((Ref.ObjectRef) aObjectS60S1100000_17.l1).element = ((C712410RqG) obj).LJII().LIZ().LJIIJ(aObjectS60S1100000_17.s0);
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Boolean] */
    public static final Object invoke$8(AObjectS60S1100000_17 aObjectS60S1100000_17, Object obj) {
        ((Ref.ObjectRef) aObjectS60S1100000_17.l1).element = Boolean.valueOf(((C712410RqG) obj).LJII().LIZ().LJIIZILJ(aObjectS60S1100000_17.s0));
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, float[]] */
    public static final Object invoke$9(AObjectS60S1100000_17 aObjectS60S1100000_17, Object obj) {
        ((Ref.ObjectRef) aObjectS60S1100000_17.l1).element = ((C712410RqG) obj).LJII().LIZ().LJJIJIIJI(aObjectS60S1100000_17.s0);
        return null;
    }

    public static final Object invoke$10(AObjectS60S1100000_17 aObjectS60S1100000_17, Object obj) {
        String str = aObjectS60S1100000_17.s0;
        float[] fArr = (float[]) aObjectS60S1100000_17.l1;
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        ((C712410RqG) obj).LJII().LJIIL(arrayList, Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
        return null;
    }

    public static final Object invoke$12(AObjectS60S1100000_17 aObjectS60S1100000_17, Object obj) {
        String str = aObjectS60S1100000_17.s0;
        Function1 function1 = (Function1) aObjectS60S1100000_17.l1;
        Boolean bool = (Boolean) obj;
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch Font via net. result: ");
        sb.append(bool);
        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
        C1371370lgK.LJII((C1371380lgL) C0T3F.LIZ.get(str), C0T3F.LIZIZ, new AObjectS329S0200000_17(bool, function1, 6));
        return null;
    }

    public static final Object invoke$2(AObjectS60S1100000_17 aObjectS60S1100000_17, Object obj) {
        String str = aObjectS60S1100000_17.s0;
        float[] fArr = (float[]) aObjectS60S1100000_17.l1;
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        ((C712410RqG) obj).LJII().LJIIL(arrayList, Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
        return null;
    }

    public static final Object invoke$5(AObjectS60S1100000_17 aObjectS60S1100000_17, Object obj) {
        C0SXI c0sxi = (C0SXI) aObjectS60S1100000_17.l1;
        String str = aObjectS60S1100000_17.s0;
        EventMapBuilder eventMapBuilderLIZ = c0sxi.LIZ();
        eventMapBuilderLIZ.appendParam("enter_method", str);
        eventMapBuilderLIZ.appendParam("enter_from", "edit_post_page");
        eventMapBuilderLIZ.appendParam("is_subtitle", 0);
        ((EventMapBuilder) obj).appendParam(eventMapBuilderLIZ.builder());
        return null;
    }

    public static final Object invoke$6(AObjectS60S1100000_17 aObjectS60S1100000_17, Object obj) {
        C0SXI c0sxi = (C0SXI) aObjectS60S1100000_17.l1;
        String str = aObjectS60S1100000_17.s0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        EventMapBuilder eventMapBuilderLIZ = c0sxi.LIZ();
        if (str.equals("click_modify_entrance") && c0sxi.LIZLLL != null) {
            eventMapBuilderLIZ.appendParam("is_multi_content", MobUtilsKt.LJJJJLL(c0sxi.LIZLLL));
        }
        eventMapBuilder.appendParam(eventMapBuilderLIZ.builder());
        return null;
    }

    public AObjectS60S1100000_17(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
