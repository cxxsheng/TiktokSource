package X;

import android.util.TypedValue;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.recuser.config.RecUserModelConfig;
import com.ss.android.ugc.aweme.recuser.config.RelationActionConfig;
import com.ss.android.ugc.aweme.recuser.config.RelationAdapterConfig;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.recuserbiz.familiartab.StoryListRecUserHorizontalHolder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10bT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19320010bT {
    public static C104P LIZ(LifecycleOwner lifecycleOwner) {
        C19320110bU c19320110bU = new C19320110bU();
        C192282104f c192282104f = C192282104f.LIZ;
        Intrinsics.checkNotNullParameter(c192282104f, "<set-?>");
        c19320110bU.LIZ = c192282104f;
        c19320110bU.LIZIZ(C102Z.LIZ);
        RelationItemViewMobParams.Builder builder = new RelationItemViewMobParams.Builder();
        builder.LIZ = "homepage_familiar";
        builder.LJJ = 51;
        c19320110bU.LIZLLL = new RelationItemViewMobParams(builder);
        RelationAdapterConfig.Builder builder2 = new RelationAdapterConfig.Builder();
        builder2.LIZ = lifecycleOwner;
        builder2.LJII = true;
        C19323410c1 c19323410c1 = new C19323410c1();
        C19321110be c19321110be = new C19321110be();
        c19321110be.LIZIZ = false;
        c19321110be.LJIIIZ = 18;
        c19323410c1.LJI = new RelationActionConfig(c19321110be);
        C19323710c4 c19323710c4 = new C19323710c4();
        c19323710c4.LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 86, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        c19323410c1.LIZLLL = new C19324110c8(c19323710c4);
        builder2.LIZLLL = new C19322910bw(c19323410c1);
        builder2.LJIILL = 17;
        C19320310bW c19320310bW = C19320310bW.LIZ;
        Intrinsics.checkNotNullParameter(c19320310bW, "<set-?>");
        builder2.LJIILJJIL = c19320310bW;
        C105J value = StoryListRecUserHorizontalHolder.n.getValue();
        Intrinsics.checkNotNullParameter(value, "<set-?>");
        builder2.LJIILIIL = value;
        builder2.LJIILLIIL = true;
        c19320110bU.LJ = new RelationAdapterConfig(builder2);
        RecUserModelConfig.Builder builder3 = new RecUserModelConfig.Builder();
        C19326610cX c19326610cX = new C19326610cX();
        c19326610cX.LIZIZ = 51;
        c19326610cX.LJIIJ = "homepage_familiar";
        builder3.LIZ = new C19326710cY(c19326610cX);
        builder3.LJFF = new C102G(false);
        builder3.LJI = new C192228102d(2);
        c19320110bU.LJFF = builder3.LIZ();
        return c19320110bU.LIZ();
    }
}
