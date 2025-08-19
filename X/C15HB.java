package X;

import android.content.Context;
import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideDialogFragmentHeaderView;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.header.AbsPushGuideHeaderBinder;
import com.ss.android.ugc.awemepushapi.PushGuideGroups;
import com.ss.android.ugc.awemepushapi.PushGuideSelection;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15HB, reason: invalid class name */
/* loaded from: classes38.dex */
public class C15HB extends AbsPushGuideHeaderBinder {
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.header.AbsPushGuideHeaderBinder
    public final void LIZ(int i) {
        LJFF(i);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.header.AbsPushGuideHeaderBinder
    public void LJFF(int i) {
        PushGuideSelection pushGuideSelection;
        List<PushGuideGroups> pushGroups;
        PushGuideGroups pushGuideGroups;
        List<PushGuideSelection> selections = this.LIZIZ.LIZIZ().getSelections();
        if (selections != null && (pushGuideSelection = selections.get(i)) != null && (pushGroups = pushGuideSelection.getPushGroups()) != null && (pushGuideGroups = pushGroups.get(0)) != null) {
            DmtTextView dmtTextViewLJ = LJ();
            if (dmtTextViewLJ != null) {
                dmtTextViewLJ.setText(pushGuideGroups.getPushTitle());
            }
            DmtTextView dmtTextViewLIZLLL = LIZLLL();
            if (dmtTextViewLIZLLL != null) {
                dmtTextViewLIZLLL.setText(pushGuideGroups.getPushContent());
            }
            PushGuideManager pushGuideManager = PushGuideManager.LIZ;
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) this.LJII.getValue();
            String avatarUrl = pushGuideGroups.getAvatarUrl();
            Context context = this.LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            pushGuideManager.getClass();
            PushGuideManager.LJIJI(simpleDraweeView, avatarUrl, context);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    public C15HB(PushGuideDialogFragmentHeaderView contentView, C15FB headerContext) {
        super(contentView, headerContext);
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(headerContext, "headerContext");
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42((View) contentView, 379));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19((View) contentView, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19((View) contentView, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
