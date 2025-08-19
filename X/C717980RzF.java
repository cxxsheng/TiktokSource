package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniTimeStampData;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverEditActivity;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RzF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717980RzF {
    public static void LIZ(Activity activity, CreationData creationData, String str, int i) {
        List<InfiniPackData> packData;
        InfiniTimeStampData timeStamp;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        InfiniProjectData editorData = creationData.getEditorData();
        if (editorData != null && (packData = editorData.getPackData()) != null && (!packData.isEmpty())) {
            Intent intent = new Intent(activity, (Class<?>) CoverEditActivity.class);
            intent.addFlags(603979776);
            InfiniProjectData editorData2 = creationData.getEditorData();
            if (editorData2 != null && (timeStamp = editorData2.getTimeStamp()) != null) {
                timeStamp.recordLaunchTime(System.currentTimeMillis(), System.currentTimeMillis(), System.currentTimeMillis());
            }
            if (intent.putExtra("creation_data", (Parcelable) creationData) != null) {
                intent.putExtra("enter_from", str);
                intent.putExtra("request_code", i);
                if (EnableLargeTransaction.LIZ()) {
                    LargeTransaction largeTransaction = LargeTransaction.LIZ;
                    boolean editBigIntentOpt = EditorPerfOptSwitch.LIZ().getEditBigIntentOpt();
                    largeTransaction.getClass();
                    LargeTransaction.LJIIJ(i, activity, intent, editBigIntentOpt);
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, i);
                return;
            }
            "Neither VideoPublishEditModel nor CreationData is valid.".toString();
            throw new IllegalStateException("Neither VideoPublishEditModel nor CreationData is valid.");
        }
    }
}
