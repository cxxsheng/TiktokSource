package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.album.api.impl.AIGCUgcFusionToolsChosenResultImpl$onChosenResult$1;
import com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* renamed from: X.0GMh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418480GMh extends InfiniChosenResultImpl {
    public static final /* synthetic */ int l = 0;

    public final void LJIIZILJ(String str) {
        Activity activity = this.a;
        C677850Qbc c677850Qbc = new C677850Qbc();
        if (str == null) {
            str = this.a.getString(R.string.__res_0x7f1104dd);
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        }
        c677850Qbc.LIZ.LIZ = str;
        c677850Qbc.LIZ.LIZJ = new C676260QXt(48, 0.0d, 6);
        CreativeStyleToastFactory.LIZ(activity, c677850Qbc).show();
    }

    @Override // com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl, X.C0QLQ
    public final void LIZ(Intent data) {
        MediaModel mediaModel;
        Effect effect;
        AICreationRetryContext aICreationRetryContext;
        Intrinsics.checkNotNullParameter(data, "data");
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        this.g = null;
        ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("key_choose_media_data");
        if (parcelableArrayListExtra != null && (mediaModel = (MediaModel) CollectionsKt___CollectionsKt.firstOrNull((List) parcelableArrayListExtra)) != null) {
            AIGCUgcFusionToolsData aIGCUgcFusionToolsData = (AIGCUgcFusionToolsData) data.getParcelableExtra("aigc_ugc_fusion_tools_data");
            Parcelable parcelableExtra = data.getParcelableExtra("ai_creation_queue_effect");
            if (parcelableExtra instanceof Effect) {
                effect = (Effect) parcelableExtra;
            } else {
                effect = null;
            }
            AiPortraitModelListResponse aiPortraitModelListResponse = (AiPortraitModelListResponse) data.getParcelableExtra("ai_creation_multi_lora_portrait_data");
            Serializable serializableExtra = data.getSerializableExtra("retry_context");
            if (serializableExtra instanceof AICreationRetryContext) {
                aICreationRetryContext = (AICreationRetryContext) serializableExtra;
            } else {
                aICreationRetryContext = null;
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.b), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AIGCUgcFusionToolsChosenResultImpl$onChosenResult$1(mediaModel, this, aIGCUgcFusionToolsData, (ShortVideoContext) data.getParcelableExtra("key_short_video_context"), effect, data.getStringExtra("aigc_ugc_fusion_tools_generate_type"), aiPortraitModelListResponse, aICreationRetryContext, data, null), 2, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C418480GMh(Activity activity, LifecycleOwner lifecycleOwner) {
        super(activity, lifecycleOwner);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
    }
}
