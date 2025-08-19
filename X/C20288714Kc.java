package X;

import android.content.Context;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggModule;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.interaction.waterfall.digg.Story2FeedInteractionDiggModule$buildDiggModule$1;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Kc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20288714Kc {
    public static final /* synthetic */ int LIZ = 0;

    public static DiggModule LIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C14KU c14kuLIZ = new C20288914Ke("story2_digg_module", i).LIZ();
        c14kuLIZ.LJIIJJI = (Story2FeedInteractionDiggModule$buildDiggModule$1) new Function4<QModel, ConstraintLayout, ImageView, DuxTextView, Unit>() { // from class: com.ss.android.ugc.aweme.interaction.waterfall.digg.Story2FeedInteractionDiggModule$buildDiggModule$1
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(QModel qModel, ConstraintLayout constraintLayout, ImageView imageView, DuxTextView duxTextView) {
                DuxTextView textView = duxTextView;
                Intrinsics.checkNotNullParameter(qModel, "<unused var>");
                Intrinsics.checkNotNullParameter(constraintLayout, "<unused var>");
                Intrinsics.checkNotNullParameter(imageView, "<unused var>");
                Intrinsics.checkNotNullParameter(textView, "textView");
                ViewExtensionKt.LJFF(textView);
                return Unit.INSTANCE;
            }
        };
        c14kuLIZ.LJFF = new ALambdaS896S0100000_12(context, 501);
        c14kuLIZ.LIZ(new C20266114Bk());
        c14kuLIZ.LJIIIIZZ = true;
        return c14kuLIZ.LIZIZ();
    }
}
