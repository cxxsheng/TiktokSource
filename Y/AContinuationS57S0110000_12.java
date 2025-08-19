package Y;

import X.C526770KeW;
import X.C526780KeX;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import bytedance.io.BdMediaFileSystem;
import bytedance.util.BdFileUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class AContinuationS57S0110000_12 implements Continuation {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            default:
                return null;
        }
    }

    public static final Object then$2(AContinuationS57S0110000_12 aContinuationS57S0110000_12, Task task) {
        PublishVideoJumpActivity publishVideoJumpActivity = (PublishVideoJumpActivity) aContinuationS57S0110000_12.l0;
        boolean z = aContinuationS57S0110000_12.z1;
        publishVideoJumpActivity.getClass();
        List<AVChallenge> list = (List) task.getResult();
        Iterator<AVChallenge> it = list.iterator();
        while (it.hasNext()) {
            AVChallenge next = it.next();
            if (next == null || TextUtils.isEmpty(next.cid)) {
                it.remove();
            }
        }
        publishVideoJumpActivity.o4(list, z);
        return null;
    }

    public static final Object then$0(AContinuationS57S0110000_12 aContinuationS57S0110000_12, Task task) throws JSONException {
        Uri uri = (Uri) task.getResult();
        if (uri != null) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (BdMediaFileSystem.LJIIIZ(appContextManager.getApplicationContext(), uri)) {
                ApplicationHolder.getApplication().sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uri));
                if (aContinuationS57S0110000_12.z1) {
                    DmtToast.makePositiveToast(appContextManager.getApplicationContext(), appContextManager.getApplicationContext().getString(R.string.__res_0x7f117766), 1).show();
                }
                C526780KeX c526780KeX = (C526780KeX) aContinuationS57S0110000_12.l0;
                String strConvertUriToPath = BdFileUtils.convertUriToPath(appContextManager.getApplicationContext(), uri);
                Intrinsics.checkNotNullExpressionValue(strConvertUriToPath, "convertUriToPath(...)");
                c526780KeX.getClass();
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("type", "success");
                jSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strConvertUriToPath);
                jSONObject.put("data", jSONObject2);
                jSONObject.put("id", c526780KeX.d);
                jSONObject.put("eventName", "download_status_change");
                c526780KeX.LJIIJ(jSONObject);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS57S0110000_12 aContinuationS57S0110000_12, Task task) throws JSONException {
        Uri uri = (Uri) task.getResult();
        if (uri != null) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (BdMediaFileSystem.LJIIIZ(appContextManager.getApplicationContext(), uri)) {
                ApplicationHolder.getApplication().sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uri));
                if (aContinuationS57S0110000_12.z1) {
                    DmtToast.makePositiveToast(appContextManager.getApplicationContext(), appContextManager.getApplicationContext().getString(R.string.__res_0x7f117766), 1).show();
                }
                C526770KeW c526770KeW = (C526770KeW) aContinuationS57S0110000_12.l0;
                String strConvertUriToPath = BdFileUtils.convertUriToPath(appContextManager.getApplicationContext(), uri);
                Intrinsics.checkNotNullExpressionValue(strConvertUriToPath, "convertUriToPath(...)");
                c526770KeW.getClass();
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("type", "success");
                jSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strConvertUriToPath);
                jSONObject.put("data", jSONObject2);
                jSONObject.put("id", c526770KeW.d);
                jSONObject.put("eventName", "download_status_change");
                c526770KeW.sendEvent("notification", jSONObject);
            }
        }
        return Unit.INSTANCE;
    }

    public AContinuationS57S0110000_12(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
