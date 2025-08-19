package X;

import android.graphics.Typeface;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.feed.visual_speech.quick.bottom_area.VisualSpeechCommentModule$Companion$buildCommentModule$2;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.o.comment.core.presenter.BaseCommentPresenter;
import com.ss.android.ugc.aweme.o.comment.core.uimodule.CommentUIModule;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Ka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20288514Ka {
    public static CommentUIModule LIZ() {
        C14KW c14kwLIZ = C20289114Kg.LIZ(R.id._4x__res_0x7f0ac87a, "visual_speech");
        AFLambdaS417S0000000_4 commentDrawable = AFLambdaS417S0000000_4.get$arr$(57);
        Intrinsics.checkNotNullParameter(commentDrawable, "commentDrawable");
        c14kwLIZ.LIZLLL = commentDrawable;
        c14kwLIZ.LJI = (VisualSpeechCommentModule$Companion$buildCommentModule$2) new Function4<QModel, ConstraintLayout, DuxImageView, DuxTextView, Unit>() { // from class: com.ss.android.ugc.aweme.feed.visual_speech.quick.bottom_area.VisualSpeechCommentModule$Companion$buildCommentModule$2
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(QModel qModel, ConstraintLayout constraintLayout, DuxImageView duxImageView, DuxTextView duxTextView) {
                DuxTextView duxTextView2 = duxTextView;
                Intrinsics.checkNotNullParameter(qModel, "<unused var>");
                if (duxTextView2 != null) {
                    duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView2.getContext(), R.color.TextReverse));
                    duxTextView2.setTypeface(Typeface.create("sans-serif-medium", 0));
                }
                return Unit.INSTANCE;
            }
        };
        c14kwLIZ.LIZ(new BaseCommentPresenter() { // from class: X.14CH
            public final C14CG j = new InterfaceC20290214Kr() { // from class: X.14CG
                @Override // X.InterfaceC20290214Kr
                public final boolean LIZJ(QModel qModel, C14C6 commentParam) {
                    Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                    return false;
                }

                @Override // X.InterfaceC20290214Kr
                public final void LIZLLL(QModel qModel, C14C6 commentParam) {
                    C19VI c19vi;
                    MutableLiveData<String> mutableLiveData;
                    Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                    Fragment fragment = null;
                    if (qModel instanceof C19VI) {
                        c19vi = (C19VI) qModel;
                    } else {
                        c19vi = null;
                    }
                    if (c19vi != null) {
                        fragment = c19vi.a;
                    }
                    C19VF c19vfLIZ = C1344180kyT.LIZ(fragment);
                    if (c19vfLIZ != null && (mutableLiveData = c19vfLIZ.o) != null) {
                        mutableLiveData.setValue(UGCMonitor.EVENT_COMMENT);
                    }
                }

                @Override // X.InterfaceC20290214Kr
                public final void LIZIZ(QModel qModel, C14C6 commentParam, VideoCommentPageParam commentDialogParam) {
                    String str;
                    C19VI c19vi;
                    Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                    Intrinsics.checkNotNullParameter(commentDialogParam, "commentDialogParam");
                    if (!(qModel instanceof C19VI) || (c19vi = (C19VI) qModel) == null || (str = c19vi.e) == null) {
                        str = "ai_to_text";
                    }
                    commentDialogParam.setEnterMethod(str);
                }

                @Override // X.InterfaceC20290214Kr
                public final void LIZ(QModel qModel, C14C6 commentParam, InterfaceC1056080dTn interfaceC1056080dTn) {
                    C19VI c19vi;
                    MutableLiveData<Boolean> mutableLiveData;
                    Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                    Fragment fragment = null;
                    if (qModel instanceof C19VI) {
                        c19vi = (C19VI) qModel;
                    } else {
                        c19vi = null;
                    }
                    if (c19vi != null) {
                        fragment = c19vi.a;
                    }
                    C19VF c19vfLIZ = C1344180kyT.LIZ(fragment);
                    if (c19vfLIZ != null && (mutableLiveData = c19vfLIZ.f4513m) != null) {
                        mutableLiveData.setValue(Boolean.TRUE);
                    }
                }
            };

            @Override // com.ss.android.ugc.aweme.o.comment.core.presenter.BaseCommentPresenter
            public final InterfaceC20290214Kr LJJIJ() {
                return this.j;
            }
        });
        return c14kwLIZ.LIZIZ();
    }
}
