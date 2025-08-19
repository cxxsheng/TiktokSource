package X;

import android.content.Context;
import android.view.View;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCoverTag;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.VideoViewModel;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0bxP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC997560bxP {
    void LIZ(GuessLikeCoverTag guessLikeCoverTag, boolean z, boolean z2, boolean z3, boolean z4);

    View getView();

    void setPreloadTextViewProvider(Function1<? super Context, ? extends DuxTextView> function1);

    void setVideoViewModel(VideoViewModel videoViewModel);

    void startAnimation();

    void stopAnimation();
}
