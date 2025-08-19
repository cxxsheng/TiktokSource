package X;

import Y.ACListenerS49S0110000_24;
import android.content.DialogInterface;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.inputbar.aiclone.CommentAiCloneSwitchViewModel$setState$1;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.settings.CommentAiCloneSwitchSceneWhiteListSettings;
import com.ss.android.ugc.aweme.experiment.CommentEnableAiCloneSetting;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0dcM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061390dcM extends C1038620d1d<C1061440dcR> {
    public final C1047690dGG g;
    public boolean h;

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final boolean fl1() {
        return C1038630d1e.LIZ;
    }

    public final boolean ml1() {
        User userLIZIZ;
        VideoCommentPageParam videoCommentPageParam;
        if (CommentEnableAiCloneSetting.isOpen() && C10W6.LIZJ().isEnableAiClone()) {
            CommentRoot<?> commentRoot = this.g.d;
            String eventType = null;
            if (commentRoot != null) {
                userLIZIZ = commentRoot.LIZIZ();
            } else {
                userLIZIZ = null;
            }
            if (C10W6.LJIL(userLIZIZ) && Intrinsics.areEqual(C1052020dNF.LJIIJJI(this.g.d), "0") && (((videoCommentPageParam = this.g.h) == null || !videoCommentPageParam.isSlidesDetail()) && !this.g.f)) {
                ArrayList arrayList = (ArrayList) CommentAiCloneSwitchSceneWhiteListSettings.LIZIZ.getValue();
                VideoCommentPageParam videoCommentPageParam2 = this.g.h;
                if (videoCommentPageParam2 != null) {
                    eventType = videoCommentPageParam2.getEventType();
                }
                if (CollectionsKt___CollectionsKt.contains(arrayList, eventType) && !PadCommonServiceImpl.LIZJ().isPad() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Subscribe
    public final void onAiCloneSwitchEvent(C960250azE event) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZJ != this.g.b.hashCode() && (str = event.LIZ) != null) {
            CommentRoot<?> commentRoot = this.g.d;
            if (commentRoot != null) {
                str2 = commentRoot.LIZ;
            } else {
                str2 = null;
            }
            if (str.equals(str2)) {
                C1039590d3C.LIZLLL(this.g.d, event.LIZIZ);
                ll1(new CommentAiCloneSwitchViewModel$setState$1(ml1(), event.LIZIZ, false));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1038620d1d, com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void cl1(C08TW event) {
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = false;
        String str = null;
        if (event instanceof C2164108Tc) {
            EventBusWrapper.register(this);
            boolean zMl1 = ml1();
            boolean zLIZIZ = C1039590d3C.LIZIZ(this.g.d);
            if (zMl1 && !C1061510dcY.LIZIZ.LIZ().LIZ.getBoolean("comment_ai_clone_switch_guide", false)) {
                z = true;
            }
            ll1(new CommentAiCloneSwitchViewModel$setState$1(zMl1, zLIZIZ, z));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aiClone: show ai switch: ");
            sb.append(zMl1);
            sb.append(", state ");
            sb.append(zLIZIZ);
            sb.append(", group_id: ");
            CommentRoot<?> commentRoot = this.g.d;
            if (commentRoot != null) {
                str = commentRoot.LIZ;
            }
            sb.append(str);
            C1053000dOp.LJI(StringBuilderCache.release(sb));
            return;
        }
        if (event instanceof C2163908Ta) {
            if (C1033870cty.LIZ("ai_switch")) {
                return;
            }
            boolean z2 = !((C1061440dcR) bl1()).LIZIZ;
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this.g.b);
            if (z2) {
                i = R.string.__res_0x7f110926;
            } else {
                i = R.string.__res_0x7f110925;
            }
            duxAlertDialogBuilder.title(i);
            duxAlertDialogBuilder.message(R.string.__res_0x7f110924);
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "确认", new ACListenerS49S0110000_24(this, z2, 0), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "取消", new DialogInterface.OnClickListener() { // from class: X.0dcU
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    dialogInterface.cancel();
                }
            }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
            duxAlertDialogBuilder.autoDismiss(true);
            duxAlertDialogBuilder.show();
            return;
        }
        if (event instanceof C1047940dGf) {
            C1047940dGf c1047940dGf = (C1047940dGf) event;
            boolean zMl12 = ml1();
            boolean zLIZIZ2 = C1039590d3C.LIZIZ(c1047940dGf.LIZ);
            boolean zMl13 = ml1();
            boolean zLIZIZ3 = C1039590d3C.LIZIZ(c1047940dGf.LIZ);
            if (zMl12 && !C1061510dcY.LIZIZ.LIZ().LIZ.getBoolean("comment_ai_clone_switch_guide", false)) {
                z = true;
            }
            ll1(new CommentAiCloneSwitchViewModel$setState$1(zMl13, zLIZIZ3, z));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aiClone: show ai switch: ");
            sb2.append(zMl12);
            sb2.append(", state ");
            sb2.append(zLIZIZ2);
            sb2.append(", group_id: ");
            CommentRoot<?> commentRoot2 = this.g.d;
            if (commentRoot2 != null) {
                str = commentRoot2.LIZ;
            }
            sb2.append(str);
            C1053000dOp.LJI(StringBuilderCache.release(sb2));
            return;
        }
        if (!(event instanceof C1057430dVy)) {
            return;
        }
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1061390dcM(C1047690dGG cmtContext, C1061440dcR initialState) {
        super(initialState);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.g = cmtContext;
    }
}
