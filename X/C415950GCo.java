package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.draft.DraftBizKtKt$saveDraft$1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0GCo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C415950GCo {
    public static final void LIZ(VideoPublishEditModel model, DraftSaveFrom draftSaveFrom, DraftVisibility draftVisibility, Function1 onSuccess, Function1 onFail) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(draftSaveFrom, "draftSaveFrom");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new DraftBizKtKt$saveDraft$1(model, draftVisibility, draftSaveFrom, false, null, onSuccess, onFail, null), 2, null);
    }
}
