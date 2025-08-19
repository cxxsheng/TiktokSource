package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.ss.android.ugc.aweme.services.binding.MaterialBindingResponse;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.DataConfig;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* renamed from: X.0KOt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC521040KOt {
    void LIZ(Intent intent, EditorComposer editorComposer);

    Intent LIZIZ(Context context, BaseShortVideoContext baseShortVideoContext, int i, Intent intent);

    void LIZJ(Intent intent, Creation creation);

    Object LIZLLL(Context context, VideoComposer videoComposer, Continuation<? super Intent> continuation);

    Object LJ(Activity activity, Intent intent, InfiniComposer infiniComposer, EditorComposer editorComposer, DataConfig dataConfig, CompositeDisposable compositeDisposable, String str, ContinuationImpl continuationImpl);

    void LJFF(Intent intent, MaterialBindingResponse materialBindingResponse);
}
