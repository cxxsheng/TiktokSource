package com.bytedance.alligator.tools.now.camera.publish;

import X.C1771850w6G;
import X.C1772090w6e;
import X.C1772360w75;
import X.C1772500w7J;
import X.C1773190w8Q;
import X.C1795780wir;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.notes.NotesMomentAudioComponent;
import com.bytedance.alligator.tools.now.camera.shoot.NowSourceType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTab;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView$handlePublishNotesAudio$1", f = "NowCameraPublishView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class NowCameraPublishView$handlePublishNotesAudio$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $publishPage;
    public int label;
    public final /* synthetic */ NowCameraPublishView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NowCameraPublishView$handlePublishNotesAudio$1(NowCameraPublishView nowCameraPublishView, String str, Continuation<? super NowCameraPublishView$handlePublishNotesAudio$1> continuation) {
        super(2, continuation);
        this.this$0 = nowCameraPublishView;
        this.$publishPage = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NowCameraPublishView$handlePublishNotesAudio$1(this.this$0, this.$publishPage, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair<? extends List<Float>, Integer> pair;
        C1772090w6e c1772090w6e;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            NowPublishViewModel nowPublishViewModel = this.this$0.f5243t;
            if (nowPublishViewModel != null && (pair = nowPublishViewModel.w) != null) {
                List<Float> first = pair.getFirst();
                int iIntValue = pair.getSecond().intValue();
                if (!first.isEmpty() && iIntValue > 0) {
                    Keva keva = C1772360w75.LIZ;
                    NotesMomentTab tab = NotesMomentTab.AUDIO;
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    C1772360w75.LIZ.storeInt("notes_moment_tab", tab.getFlag());
                    C1772500w7J c1772500w7J = this.this$0.f5241J;
                    if (c1772500w7J != null) {
                        NotesMomentAudioComponent notesMomentAudioComponent = c1772500w7J.LJIJI;
                        FragmentActivity fragmentActivity = null;
                        if (notesMomentAudioComponent != null) {
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(notesMomentAudioComponent.f5237m.getMeasuredWidth(), notesMomentAudioComponent.f5237m.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                            try {
                                notesMomentAudioComponent.f5237m.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                                notesMomentAudioComponent.s.setImageDrawable(null);
                                NowPublishViewModel nowPublishViewModel2 = this.this$0.f5243t;
                                if (nowPublishViewModel2 != null && (c1772090w6e = nowPublishViewModel2.f) != null) {
                                    C1772090w6e c1772090w6eLIZ = C1772090w6e.LIZ(c1772090w6e, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0, 0, 0, null, this.$publishPage, 65011687);
                                    NowCameraPublishView nowCameraPublishView = this.this$0;
                                    NowPublishViewModel nowPublishViewModel3 = nowCameraPublishView.f5243t;
                                    if (nowPublishViewModel3 != null) {
                                        nowPublishViewModel3.f = c1772090w6eLIZ;
                                        Context context = nowCameraPublishView.getContext();
                                        if (context instanceof FragmentActivity) {
                                            fragmentActivity = (FragmentActivity) context;
                                        }
                                        nowPublishViewModel3.cl1(fragmentActivity, c1772090w6eLIZ, true);
                                    }
                                }
                                this.this$0.LIZ(NowSourceType.NotesAudio);
                                return Unit.INSTANCE;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.not8.not23", "capcon2", "java/lang/Exception", ProfileManager.VERSION);
                                C1771850w6G.LIZJ("NotesMoment", "captureContent fail!");
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
                C1773190w8Q c1773190w8Q = CukaieToast.LJ;
                Context context2 = this.this$0.getContext();
                Context context3 = this.this$0.getContext();
                C1795780wir.LIZ().LJIIIIZZ().LJIJ();
                C1773190w8Q.LIZLLL(c1773190w8Q, context2, context3.getString(R.string.__res_0x7f116456, "喊话")).LIZ();
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
