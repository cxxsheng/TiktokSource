package X;

import android.content.Intent;
import android.os.Bundle;
import com.ss.android.ugc.aweme.data.CreationModel;
import com.ss.android.ugc.aweme.experiment.CreationModelExperiment;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CreationDataDraftExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.StartPublishPageFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.intentdata.OldIntentData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TJX, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TJX {
    public static final /* synthetic */ int LIZ = 0;

    public static PublishPageParams LIZ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Bundle extras = intent.getExtras();
        if (extras != null) {
            return LIZIZ(extras);
        }
        return null;
    }

    public static PublishPageParams LIZIZ(Bundle bundle) {
        StartPublishPageFrom startPublishPageFrom;
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        String string = bundle.getString("creation_model_creation_id");
        if (string != null && string.length() != 0) {
            CreationData creationData = (CreationData) C761880Tnr.LIZ().LIZ(string, C672990QLe.LIZ).LIZ(CreationData.class);
            OldIntentData oldIntentData = (OldIntentData) bundle.getParcelable("key_old_intent_data");
            ReeditData reeditData = (ReeditData) bundle.getParcelable("reedit_model");
            Serializable serializable = bundle.getSerializable("key_start_from");
            if (serializable instanceof StartPublishPageFrom) {
                startPublishPageFrom = (StartPublishPageFrom) serializable;
            } else {
                startPublishPageFrom = null;
            }
            if (creationData == null || oldIntentData == null) {
                return null;
            }
            CreationDataPublishData creationDataPublishDataLIZIZ = C722060SDx.LIZIZ(creationData, null, reeditData, 1);
            if (startPublishPageFrom == null) {
                startPublishPageFrom = StartPublishPageFrom.UNKNOWN;
            }
            return new PublishPageParams(creationDataPublishDataLIZIZ, oldIntentData, startPublishPageFrom, false);
        }
        return (PublishPageParams) bundle.getParcelable("key_page_params");
    }

    public static void LIZJ(Intent intent, PublishPageParams params) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        if (CreationModelExperiment.LIZ()) {
            PublishData publishData = params.a;
            if (publishData instanceof CreationDataPublishData) {
                String creationId = publishData.getCreationId();
                intent.putExtra("creation_model_creation_id", creationId);
                intent.putExtra("key_old_intent_data", params.b);
                intent.putExtra("key_start_from", params.c);
                ReeditData reeditData = params.a.getReeditData();
                if (reeditData != null) {
                    intent.putExtra("reedit_model", reeditData);
                }
                CreationModel creationModelLIZ = C761880Tnr.LIZ().LIZ(creationId, C672990QLe.LIZ);
                PublishData publishData2 = params.a;
                Intrinsics.checkNotNull(publishData2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData");
                creationModelLIZ.LIZIZ(CreationData.class, CreationDataDraftExtKt.LIZ(((CreationDataPublishData) publishData2).getCreationData()));
                return;
            }
        }
        Intrinsics.checkNotNull(intent.putExtra("key_page_params", params));
    }
}
