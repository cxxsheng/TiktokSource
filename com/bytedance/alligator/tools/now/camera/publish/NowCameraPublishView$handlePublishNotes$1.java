package com.bytedance.alligator.tools.now.camera.publish;

import X.C1771850w6G;
import X.C1772090w6e;
import X.C1772360w75;
import X.C1772470w7G;
import X.C1772500w7J;
import X.C1773190w8Q;
import X.C1795780wir;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.fragment.app.DialogFragment;
import com.bytedance.alligator.tools.now.camera.shoot.NowSourceType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTab;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView$handlePublishNotes$1", f = "NowCameraPublishView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class NowCameraPublishView$handlePublishNotes$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $publishPage;
    public int label;
    public final /* synthetic */ NowCameraPublishView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NowCameraPublishView$handlePublishNotes$1(NowCameraPublishView nowCameraPublishView, String str, Continuation<? super NowCameraPublishView$handlePublishNotes$1> continuation) {
        super(2, continuation);
        this.this$0 = nowCameraPublishView;
        this.$publishPage = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NowCameraPublishView$handlePublishNotes$1(this.this$0, this.$publishPage, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair<Bitmap, String> pairLJ;
        int i;
        C1772090w6e c1772090w6e;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1772500w7J c1772500w7J = this.this$0.f5241J;
            if (c1772500w7J == null || (pairLJ = c1772500w7J.LJ()) == null) {
                pairLJ = TuplesKt.to(null, "");
            }
            Bitmap first = pairLJ.getFirst();
            String second = pairLJ.getSecond();
            if (first == null) {
                return Unit.INSTANCE;
            }
            if (StringsKt__StringsKt.isBlank(second)) {
                DialogFragment dialogFragment = this.this$0.D;
                if (dialogFragment != null) {
                    try {
                        dialogFragment.dismissAllowingStateLoss();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.pu.NowCameraPublishView$handlePublishNotes$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("dismiss PublishPermissionDialog when notes text is blank, e: ");
                        sb.append(e.getMessage());
                        C1771850w6G.LJIIIIZZ(StringBuilderCache.release(sb));
                    }
                }
                C1773190w8Q c1773190w8Q = CukaieToast.LJ;
                Context context = this.this$0.getContext();
                Context context2 = this.this$0.getContext();
                C1795780wir.LIZ().LJIIIIZZ().LJIJ();
                C1773190w8Q.LIZLLL(c1773190w8Q, context, context2.getString(R.string.__res_0x7f116456, "喊话")).LIZ();
                return Unit.INSTANCE;
            }
            Keva keva = C1772360w75.LIZ;
            NotesMomentTab tab = NotesMomentTab.TEXT;
            Intrinsics.checkNotNullParameter(tab, "tab");
            C1772360w75.LIZ.storeInt("notes_moment_tab", tab.getFlag());
            NowSourceType nowSourceType = NowSourceType.NotesPicture;
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(second);
            NowPublishViewModel nowPublishViewModel = this.this$0.f5243t;
            if (nowPublishViewModel != null && (c1772090w6e = nowPublishViewModel.f) != null) {
                i = c1772090w6e.LJIILLIIL;
            } else {
                i = C1772470w7G.LJ;
            }
            C1772090w6e c1772090w6e2 = new C1772090w6e(null, Boxing.boxInt(25), nowSourceType, first, first, null, 0, 0, 0.0f, null, false, false, arrayListArrayListOf, null, null, i, null, this.$publishPage, second, null, null, null, 60743649);
            NowCameraPublishView nowCameraPublishView = this.this$0;
            NowPublishViewModel nowPublishViewModel2 = nowCameraPublishView.f5243t;
            if (nowPublishViewModel2 != null) {
                nowPublishViewModel2.f = c1772090w6e2;
            }
            nowCameraPublishView.LJIILJJIL(c1772090w6e2, true);
            this.this$0.LIZ(nowSourceType);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
